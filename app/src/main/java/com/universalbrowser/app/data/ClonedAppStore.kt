package com.universalbrowser.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class ClonedApp(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val url: String,
    val contextId: String = "",
    val profileId: String = "profile_main",
    val themeColor: String = "#38BDF8",
    val iconUrl: String = "",
    val usesProfileLogin: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

class ClonedAppStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(profileId: String? = null): List<ClonedApp> {
        val raw = prefs.getString(KEY_CLONES, null) ?: return emptyList()
        val list = runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val id = obj.optString("id").ifBlank { UUID.randomUUID().toString() }
                    val url = normalizeUrl(obj.optString("url"))
                    if (url.isNotBlank()) {
                        val safeProfileId = sanitizeContextSegment(
                            obj.optString("profileId", "profile_main"),
                            "profile_main"
                        )
                        val usesProfileLogin = obj.optBoolean("usesProfileLogin", true)
                        val rawContext = obj.optString("contextId", "").trim()
                        val contextId = when {
                            rawContext.isNotBlank() -> sanitizeContextSegment(rawContext, safeProfileId)
                            usesProfileLogin -> safeProfileId
                            else -> "${safeProfileId}__clone_${id.take(8)}"
                        }
                        add(
                            ClonedApp(
                                id = id,
                                name = obj.optString("name", "App").ifBlank { "App" },
                                url = url,
                                contextId = contextId,
                                profileId = safeProfileId,
                                themeColor = obj.optString("themeColor", "#38BDF8").ifBlank { "#38BDF8" },
                                iconUrl = obj.optString("iconUrl", ""),
                                usesProfileLogin = usesProfileLogin,
                                createdAt = obj.optLong("createdAt", 0L)
                            )
                        )
                    }
                }
            }
        }.getOrDefault(emptyList())

        return if (profileId == null) list else list.filter { it.profileId == profileId }
    }

    fun getById(id: String): ClonedApp? = getAll().firstOrNull { it.id == id }

    fun cloneApp(
        name: String,
        url: String,
        profileId: String = "profile_main",
        profileContextId: String = "profile_main",
        useProfileLogin: Boolean = true,
        themeColor: String = "#38BDF8",
        iconUrl: String = ""
    ): List<ClonedApp> {
        val cleanUrl = normalizeUrl(url)
        if (cleanUrl.isBlank()) return getAll()
        val safeProfileId = sanitizeContextSegment(profileId, "profile_main")
        val safeProfileContext = sanitizeContextSegment(
            profileContextId.ifBlank { safeProfileId },
            safeProfileId
        )
        val existing = getAll()
        val sameCount = existing.count {
            it.profileId == safeProfileId && it.url.equals(cleanUrl, ignoreCase = true)
        }
        val baseName = name.trim().ifBlank { cleanUrl }.take(52)
        val label = if (sameCount > 0 && !baseName.contains("#")) {
            "$baseName #${sameCount + 1}"
        } else {
            baseName
        }
        val id = UUID.randomUUID().toString()
        val contextKey = if (useProfileLogin) {
            safeProfileContext
        } else {
            "${safeProfileContext}__clone_${id.take(8)}"
        }
        val clone = ClonedApp(
            id = id,
            name = label,
            url = cleanUrl,
            contextId = contextKey,
            profileId = safeProfileId,
            themeColor = themeColor.ifBlank { "#38BDF8" },
            iconUrl = iconUrl,
            usesProfileLogin = useProfileLogin
        )
        val updated = listOf(clone) + existing
        save(updated)
        return updated
    }

    fun rename(id: String, newName: String): List<ClonedApp> {
        val clean = newName.trim()
        if (clean.isBlank()) return getAll()
        val updated = getAll().map { app ->
            if (app.id == id) app.copy(name = clean.take(60)) else app
        }
        save(updated)
        return updated
    }

    fun updateMeta(
        id: String,
        themeColor: String? = null,
        iconUrl: String? = null
    ): List<ClonedApp> {
        val updated = getAll().map { app ->
            if (app.id == id) {
                app.copy(
                    themeColor = themeColor?.takeIf { it.isNotBlank() } ?: app.themeColor,
                    iconUrl = iconUrl?.takeIf { it.isNotBlank() } ?: app.iconUrl
                )
            } else {
                app
            }
        }
        save(updated)
        return updated
    }

    fun remove(id: String): List<ClonedApp> {
        val updated = getAll().filterNot { it.id == id }
        save(updated)
        return updated
    }

    fun clearProfile(profileId: String) {
        save(getAll().filterNot { it.profileId == profileId })
    }

    private fun save(clones: List<ClonedApp>) {
        val arr = JSONArray()
        clones.forEach { clone ->
            val fallbackProfile = clone.profileId.ifBlank { "profile_main" }
            val fallbackContext = if (clone.usesProfileLogin) {
                fallbackProfile
            } else {
                "${fallbackProfile}__clone_${clone.id.take(8)}"
            }
            arr.put(
                JSONObject()
                    .put("id", clone.id)
                    .put("name", clone.name)
                    .put("url", clone.url)
                    .put(
                        "contextId",
                        sanitizeContextSegment(clone.contextId.ifBlank { fallbackContext }, fallbackContext)
                    )
                    .put("profileId", clone.profileId)
                    .put("themeColor", clone.themeColor)
                    .put("iconUrl", clone.iconUrl)
                    .put("usesProfileLogin", clone.usesProfileLogin)
                    .put("createdAt", clone.createdAt)
            )
        }
        prefs.edit().putString(KEY_CLONES, arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_cloned_apps"
        private const val KEY_CLONES = "clones_json"

        internal fun normalizeUrl(raw: String): String {
            val trimmed = raw.trim()
            if (trimmed.isEmpty()) return ""
            if (trimmed.startsWith("http://", ignoreCase = true) ||
                trimmed.startsWith("https://", ignoreCase = true)
            ) {
                return trimmed
            }
            return if (trimmed.none { it.isWhitespace() } && trimmed.contains(".")) {
                "https://$trimmed"
            } else {
                trimmed
            }
        }

        internal fun sanitizeContextSegment(raw: String, fallback: String): String {
            val cleaned = raw.trim()
                .replace(Regex("[^a-zA-Z0-9_-]"), "_")
                .replace(Regex("_+"), "_")
                .trim('_')
            return cleaned.ifBlank { fallback }
        }
    }
}
