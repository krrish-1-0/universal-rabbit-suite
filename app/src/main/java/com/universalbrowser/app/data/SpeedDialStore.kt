package com.universalbrowser.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class SpeedDialEntry(
    val id: String = UUID.randomUUID().toString(),
    val label: String,
    val url: String
)

class SpeedDialStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): List<SpeedDialEntry> {
        if (!prefs.contains(KEY_ITEMS)) {
            return defaultEntries()
        }
        val raw = prefs.getString(KEY_ITEMS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val label = obj.optString("label").trim()
                    val url = obj.optString("url").trim()
                    if (label.isNotEmpty() && url.isNotEmpty()) {
                        add(
                            SpeedDialEntry(
                                id = obj.optString("id").ifBlank { UUID.randomUUID().toString() },
                                label = label,
                                url = url
                            )
                        )
                    }
                }
            }
        }.getOrDefault(defaultEntries())
    }

    fun add(label: String, url: String): List<SpeedDialEntry> {
        val normalizedUrl = normalizeUrl(url)
        val cleanLabel = label.trim().ifBlank { normalizedUrl.removePrefix("https://").removePrefix("http://").substringBefore("/") }
        val updated = load() + SpeedDialEntry(label = cleanLabel, url = normalizedUrl)
        save(updated)
        return updated
    }

    fun remove(id: String): List<SpeedDialEntry> {
        val updated = load().filterNot { it.id == id }
        save(updated)
        return updated
    }

    fun resetDefaults(): List<SpeedDialEntry> {
        val defaults = defaultEntries()
        save(defaults)
        return defaults
    }

    private fun save(items: List<SpeedDialEntry>) {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(
                JSONObject()
                    .put("id", item.id)
                    .put("label", item.label)
                    .put("url", item.url)
            )
        }
        prefs.edit().putString(KEY_ITEMS, arr.toString()).apply()
    }

    private fun normalizeUrl(raw: String): String {
        val trimmed = raw.trim()
        return when {
            trimmed.startsWith("http://", ignoreCase = true) ||
                trimmed.startsWith("https://", ignoreCase = true) -> trimmed
            else -> "https://$trimmed"
        }
    }

    companion object {
        private const val PREFS_NAME = "rabbit_speed_dial_v7"
        private const val KEY_ITEMS = "items"

        fun defaultEntries(): List<SpeedDialEntry> = listOf(
            SpeedDialEntry("sd_youtube", "YouTube", "https://m.youtube.com"),
            SpeedDialEntry("sd_wikipedia", "Wikipedia", "https://en.m.wikipedia.org"),
            SpeedDialEntry("sd_github", "GitHub", "https://github.com"),
            SpeedDialEntry("sd_duckduckgo", "DuckDuckGo", "https://duckduckgo.com")
        )
    }
}
