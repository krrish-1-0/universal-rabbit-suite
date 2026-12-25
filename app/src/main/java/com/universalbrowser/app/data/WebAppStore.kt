package com.universalbrowser.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class WebAppStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private fun keyFor(profileId: String): String {
        val safe = profileId.ifBlank { "profile_main" }
        return if (safe == "profile_main") KEY_APPS else "${KEY_APPS}_$safe"
    }

    fun getAll(profileId: String = "profile_main"): List<InstalledWebApp> {
        val raw = prefs.getString(keyFor(profileId), null)
        if (raw == null) {
            if (profileId != "profile_main") return emptyList()
            val defaults = listOf(
                InstalledWebApp(
                    id = "default_yt",
                    name = "YouTube",
                    url = "https://m.youtube.com",
                    iconUrl = "https://www.google.com/s2/favicons?domain=youtube.com&sz=128",
                    themeColor = "#FF0000"
                ),
                InstalledWebApp(
                    id = "default_wiki",
                    name = "Wikipedia",
                    url = "https://en.m.wikipedia.org",
                    iconUrl = "https://www.google.com/s2/favicons?domain=wikipedia.org&sz=128",
                    themeColor = "#38BDF8"
                )
            )
            save(defaults, profileId)
            return defaults
        }

        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val url = ClonedAppStore.normalizeUrl(obj.optString("url"))
                    if (url.isNotBlank()) {
                        add(
                            InstalledWebApp(
                                id = obj.optString("id").ifBlank { UUID.randomUUID().toString() },
                                name = obj.optString("name", url).ifBlank { url },
                                url = url,
                                createdAt = obj.optLong("createdAt", 0L),
                                iconUrl = obj.optString("iconUrl", ""),
                                themeColor = obj.optString("themeColor", "#38BDF8").ifBlank { "#38BDF8" }
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())
    }

    fun install(
        name: String,
        url: String,
        profileId: String = "profile_main",
        iconUrl: String = "",
        themeColor: String = "#38BDF8"
    ): List<InstalledWebApp> {
        val cleanUrl = ClonedAppStore.normalizeUrl(url)
        if (cleanUrl.isBlank()) return getAll(profileId)
        val cleanName = name.trim().ifBlank { cleanUrl }.take(40)
        val filtered = getAll(profileId).filterNot { it.url.equals(cleanUrl, ignoreCase = true) }
        val updated = listOf(
            InstalledWebApp(
                id = UUID.randomUUID().toString(),
                name = cleanName,
                url = cleanUrl,
                iconUrl = iconUrl,
                themeColor = themeColor.ifBlank { "#38BDF8" }
            )
        ) + filtered
        save(updated, profileId)
        return updated
    }

    fun rename(
        id: String,
        newName: String,
        profileId: String = "profile_main"
    ): List<InstalledWebApp> {
        val clean = newName.trim()
        if (clean.isBlank()) return getAll(profileId)
        val updated = getAll(profileId).map { app ->
            if (app.id == id) app.copy(name = clean.take(40)) else app
        }
        save(updated, profileId)
        return updated
    }

    fun uninstall(
        id: String,
        profileId: String = "profile_main"
    ): List<InstalledWebApp> {
        val updated = getAll(profileId).filterNot { it.id == id }
        save(updated, profileId)
        return updated
    }

    fun clearProfile(profileId: String) {
        if (profileId == "profile_main") return
        prefs.edit().remove(keyFor(profileId)).apply()
    }

    private fun save(apps: List<InstalledWebApp>, profileId: String) {
        val arr = JSONArray()
        apps.forEach { app ->
            arr.put(
                JSONObject()
                    .put("id", app.id)
                    .put("name", app.name)
                    .put("url", app.url)
                    .put("createdAt", app.createdAt)
                    .put("iconUrl", app.iconUrl)
                    .put("themeColor", app.themeColor)
            )
        }
        prefs.edit().putString(keyFor(profileId), arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_webapps"
        private const val KEY_APPS = "installed_webapps_json"
    }
}
