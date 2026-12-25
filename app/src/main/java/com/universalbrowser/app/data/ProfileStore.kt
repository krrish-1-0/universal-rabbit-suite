package com.universalbrowser.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class BrowserProfile(
    val id: String = "profile_${UUID.randomUUID().toString().take(8)}",
    val name: String,
    val emoji: String = "👤",
    val colorHex: String = "#FF6B35",
    val createdAt: Long = System.currentTimeMillis()
) {
    val contextId: String
        get() = id.ifBlank { "profile_main" }

    val isMain: Boolean
        get() = id == "profile_main"
}

class ProfileStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(): List<BrowserProfile> {
        val raw = prefs.getString(KEY_PROFILES, null)
        if (raw == null) {
            val defaultProfile = BrowserProfile(
                id = "profile_main",
                name = "Main Profile",
                emoji = "🐰",
                colorHex = "#FF6B35"
            )
            save(listOf(defaultProfile))
            setActiveId(defaultProfile.id)
            return listOf(defaultProfile)
        }
        return runCatching {
            val arr = JSONArray(raw)
            var migrated = false
            val loaded = buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val rawId = obj.getString("id")
                    val id = if (rawId == "default") {
                        migrated = true
                        "profile_main"
                    } else {
                        rawId
                    }
                    add(
                        BrowserProfile(
                            id = id,
                            name = obj.getString("name"),
                            emoji = obj.optString("emoji", "👤"),
                            colorHex = obj.optString("colorHex", "#FF6B35"),
                            createdAt = obj.optLong("createdAt", 0L)
                        )
                    )
                }
            }.ifEmpty {
                listOf(
                    BrowserProfile(
                        id = "profile_main",
                        name = "Main Profile",
                        emoji = "🐰",
                        colorHex = "#FF6B35"
                    )
                )
            }
            if (migrated) {
                save(loaded)
                if (getActiveId() == "default") {
                    setActiveId("profile_main")
                }
            }
            loaded
        }.getOrElse {
            listOf(
                BrowserProfile(
                    id = "profile_main",
                    name = "Main Profile",
                    emoji = "🐰",
                    colorHex = "#FF6B35"
                )
            )
        }
    }

    fun getActiveId(): String {
        val stored = prefs.getString(KEY_ACTIVE_PROFILE, "profile_main")
        return if (stored.isNullOrBlank() || stored == "default") "profile_main" else stored
    }

    fun setActiveId(id: String) {
        val safeId = id.ifBlank { "profile_main" }
        prefs.edit().putString(KEY_ACTIVE_PROFILE, safeId).apply()
    }

    fun create(
        name: String,
        emoji: String = "👤",
        colorHex: String = "#3B82F6"
    ): List<BrowserProfile> {
        val clean = name.trim().ifBlank { "Profile ${getAll().size + 1}" }
        val updated = getAll() + BrowserProfile(
            id = "profile_${UUID.randomUUID().toString().take(8)}",
            name = clean,
            emoji = emoji,
            colorHex = colorHex
        )
        save(updated)
        return updated
    }

    fun remove(id: String): List<BrowserProfile> {
        if (id == "profile_main") return getAll()
        val all = getAll()
        if (all.size <= 1) return all
        val updated = all.filterNot { it.id == id }
        save(updated)
        if (getActiveId() == id) {
            setActiveId("profile_main")
        }
        return updated
    }

    private fun save(profiles: List<BrowserProfile>) {
        val arr = JSONArray()
        profiles.forEach { p ->
            arr.put(
                JSONObject()
                    .put("id", p.id)
                    .put("name", p.name)
                    .put("emoji", p.emoji)
                    .put("colorHex", p.colorHex)
                    .put("createdAt", p.createdAt)
            )
        }
        prefs.edit().putString(KEY_PROFILES, arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_profiles"
        private const val KEY_PROFILES = "profiles_json"
        private const val KEY_ACTIVE_PROFILE = "active_profile_id"
    }
}
