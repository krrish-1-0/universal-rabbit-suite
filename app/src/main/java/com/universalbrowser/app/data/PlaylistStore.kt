package com.universalbrowser.app.data

import android.content.Context
import android.net.Uri
import org.json.JSONArray
import org.json.JSONObject
import java.util.Locale
import java.util.UUID

enum class SocialPlatform(
    val id: String,
    val displayName: String,
    val searchTemplate: String
) {
    AUTO("auto", "Auto-Detect", "https://www.youtube.com/results?search_query=%s"),
    YOUTUBE("youtube", "YouTube", "https://m.youtube.com/results?search_query=%s"),
    YOUTUBE_MUSIC("ytmusic", "YouTube Music", "https://music.youtube.com/search?q=%s"),
    SPOTIFY("spotify", "Spotify", "https://open.spotify.com/search/%s"),
    SOUNDCLOUD("soundcloud", "SoundCloud", "https://soundcloud.com/search?q=%s");

    companion object {
        fun fromId(id: String?): SocialPlatform =
            entries.firstOrNull { it.id == id } ?: AUTO
    }
}

data class CustomPlatformRule(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val domains: List<String>,
    val searchTemplate: String
)

data class PlaylistTrack(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val url: String,
    val detectedPlatform: String,
    val durationSeconds: Long = 0L,
    val thumbnailUrl: String = ""
)

data class SmartPlaylist(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val triggerLikes: Int? = null,
    val tracks: List<PlaylistTrack> = emptyList()
)

object PlaylistCsvParser {
    fun detectPlatform(urlOrHint: String, customRules: List<CustomPlatformRule>): String {
        val lower = urlOrHint.lowercase(Locale.ROOT)
        for (rule in customRules) {
            if (rule.domains.any { d -> d.isNotBlank() && lower.contains(d.trim().lowercase(Locale.ROOT)) }) {
                return rule.name
            }
        }
        return when {
            lower.contains("music.youtube.com") -> "YouTube Music"
            lower.contains("youtube.com") || lower.contains("youtu.be") -> "YouTube"
            lower.contains("spotify.com") || lower.startsWith("spotify:") -> "Spotify"
            lower.contains("soundcloud.com") -> "SoundCloud"
            lower.contains("music.apple.com") -> "Apple Music"
            lower.contains("instagram.com") -> "Instagram"
            lower.contains("tiktok.com") -> "TikTok"
            lower.contains("x.com") || lower.contains("twitter.com") -> "X / Twitter"
            else -> "Web Link"
        }
    }

    fun parseCsvOrLinks(
        rawText: String,
        targetPlatform: SocialPlatform,
        activeCustomRule: CustomPlatformRule?,
        customRules: List<CustomPlatformRule>
    ): List<PlaylistTrack> {
        val lines = rawText.lineSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .toList()
        if (lines.isEmpty()) return emptyList()

        val result = mutableListOf<PlaylistTrack>()
        lines.forEachIndexed { idx, line ->
            val cols = splitCsvLine(line)
            if (idx == 0 && isHeaderRow(cols)) return@forEachIndexed

            val urlCol = cols.firstOrNull {
                it.startsWith("http://", ignoreCase = true) ||
                    it.startsWith("https://", ignoreCase = true) ||
                    it.startsWith("spotify:", ignoreCase = true)
            }
            if (urlCol != null) {
                val normalized = normalizeSpotifyUri(urlCol)
                val title = cols.firstOrNull { it != urlCol && it.isNotBlank() } ?: normalized
                result.add(
                    PlaylistTrack(
                        title = title,
                        url = normalized,
                        detectedPlatform = detectPlatform(normalized, customRules)
                    )
                )
            } else {
                val query = cols.joinToString(" ").trim()
                if (query.isNotBlank()) {
                    val template = activeCustomRule?.searchTemplate ?: targetPlatform.searchTemplate
                    val encoded = Uri.encode(query)
                    val targetUrl = if (template.contains("%s")) {
                        template.replace("%s", encoded)
                    } else {
                        template + encoded
                    }
                    val platformName = activeCustomRule?.name
                        ?: if (targetPlatform == SocialPlatform.AUTO) "YouTube" else targetPlatform.displayName
                    result.add(
                        PlaylistTrack(
                            title = query,
                            url = targetUrl,
                            detectedPlatform = platformName
                        )
                    )
                }
            }
        }
        return result
    }

    private fun normalizeSpotifyUri(raw: String): String {
        if (!raw.startsWith("spotify:", ignoreCase = true)) return raw
        val parts = raw.split(":")
        return if (parts.size >= 3) {
            "https://open.spotify.com/${parts[1]}/${parts[2]}"
        } else {
            "https://open.spotify.com"
        }
    }

    private fun isHeaderRow(cols: List<String>): Boolean {
        val joined = cols.joinToString(",").lowercase(Locale.ROOT)
        val hasName = joined.contains("title") || joined.contains("track") || joined.contains("name")
        val hasLink = joined.contains("url") || joined.contains("link") || joined.contains("artist")
        return hasName && hasLink
    }

    private fun splitCsvLine(line: String): List<String> {
        val out = mutableListOf<String>()
        val sb = StringBuilder()
        var inQuotes = false
        for (ch in line) {
            when {
                ch == '"' -> inQuotes = !inQuotes
                ch == ',' && !inQuotes -> {
                    out.add(sb.toString().trim())
                    sb.clear()
                }
                else -> sb.append(ch)
            }
        }
        out.add(sb.toString().trim())
        return out.filter { it.isNotEmpty() }
    }
}

class PlaylistStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadTracks(): List<PlaylistTrack> {
        val raw = prefs.getString(KEY_TRACKS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        PlaylistTrack(
                            id = obj.optString("id", UUID.randomUUID().toString()),
                            title = obj.getString("title"),
                            url = obj.getString("url"),
                            detectedPlatform = obj.optString("detectedPlatform", "Web Link"),
                            durationSeconds = obj.optLong("durationSeconds", 0L),
                            thumbnailUrl = obj.optString("thumbnailUrl", "")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveTracks(tracks: List<PlaylistTrack>) {
        val arr = JSONArray()
        tracks.forEach { t ->
            arr.put(
                JSONObject()
                    .put("id", t.id)
                    .put("title", t.title)
                    .put("url", t.url)
                    .put("detectedPlatform", t.detectedPlatform)
                    .put("durationSeconds", t.durationSeconds)
                    .put("thumbnailUrl", t.thumbnailUrl)
            )
        }
        prefs.edit().putString(KEY_TRACKS, arr.toString()).apply()
    }

    fun loadCustomPlatforms(): List<CustomPlatformRule> {
        val raw = prefs.getString(KEY_CUSTOM_PLATFORMS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val dArr = obj.optJSONArray("domains") ?: JSONArray()
                    val domains = buildList(dArr.length()) {
                        for (j in 0 until dArr.length()) add(dArr.getString(j))
                    }
                    add(
                        CustomPlatformRule(
                            id = obj.optString("id", UUID.randomUUID().toString()),
                            name = obj.getString("name"),
                            domains = domains,
                            searchTemplate = obj.getString("searchTemplate")
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveCustomPlatforms(rules: List<CustomPlatformRule>) {
        val arr = JSONArray()
        rules.forEach { rule ->
            val dArr = JSONArray().apply { rule.domains.forEach { put(it) } }
            arr.put(
                JSONObject()
                    .put("id", rule.id)
                    .put("name", rule.name)
                    .put("domains", dArr)
                    .put("searchTemplate", rule.searchTemplate)
            )
        }
        prefs.edit().putString(KEY_CUSTOM_PLATFORMS, arr.toString()).apply()
    }

    fun getTargetPlatform(): SocialPlatform =
        SocialPlatform.fromId(prefs.getString(KEY_TARGET_PLATFORM, SocialPlatform.AUTO.id))

    fun setTargetPlatform(platform: SocialPlatform) {
        prefs.edit().putString(KEY_TARGET_PLATFORM, platform.id).apply()
    }

    fun getAutoAddMode(): Boolean = prefs.getBoolean(KEY_AUTO_ADD, true)

    fun setAutoAddMode(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_AUTO_ADD, enabled).apply()
    }

    fun loadSmartPlaylists(): List<SmartPlaylist> {
        val raw = prefs.getString(KEY_SMART_PLAYLISTS, null)
        if (raw == null) {
            val defaults = listOf(
                SmartPlaylist(id = "pl_1", name = "Favorites", triggerLikes = 1),
                SmartPlaylist(id = "pl_3", name = "Top Picks", triggerLikes = 3),
                SmartPlaylist(id = "pl_5", name = "Mega Hits", triggerLikes = 5)
            )
            saveSmartPlaylists(defaults)
            return defaults
        }
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val tArr = obj.optJSONArray("tracks") ?: JSONArray()
                    val tracks = buildList(tArr.length()) {
                        for (j in 0 until tArr.length()) {
                            val tObj = tArr.getJSONObject(j)
                            add(
                                PlaylistTrack(
                                    id = tObj.optString("id", UUID.randomUUID().toString()),
                                    title = tObj.getString("title"),
                                    url = tObj.getString("url"),
                                    detectedPlatform = tObj.optString("detectedPlatform", "YouTube")
                                )
                            )
                        }
                    }
                    add(
                        SmartPlaylist(
                            id = obj.optString("id", UUID.randomUUID().toString()),
                            name = obj.getString("name"),
                            triggerLikes = if (obj.has("triggerLikes") && !obj.isNull("triggerLikes")) {
                                obj.getInt("triggerLikes")
                            } else {
                                null
                            },
                            tracks = tracks
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveSmartPlaylists(playlists: List<SmartPlaylist>) {
        val arr = JSONArray()
        playlists.forEach { pl ->
            val tArr = JSONArray()
            pl.tracks.forEach { t ->
                tArr.put(
                    JSONObject()
                        .put("id", t.id)
                        .put("title", t.title)
                        .put("url", t.url)
                        .put("detectedPlatform", t.detectedPlatform)
                )
            }
            val obj = JSONObject()
                .put("id", pl.id)
                .put("name", pl.name)
                .put("tracks", tArr)
            if (pl.triggerLikes != null) {
                obj.put("triggerLikes", pl.triggerLikes)
            }
            arr.put(obj)
        }
        prefs.edit().putString(KEY_SMART_PLAYLISTS, arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_playlist"
        private const val KEY_TRACKS = "tracks_json"
        private const val KEY_CUSTOM_PLATFORMS = "custom_platforms_json"
        private const val KEY_TARGET_PLATFORM = "target_platform"
        private const val KEY_AUTO_ADD = "auto_add_mode"
        private const val KEY_SMART_PLAYLISTS = "smart_playlists_json"
    }
}
