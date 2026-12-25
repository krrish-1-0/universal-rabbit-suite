package com.universalbrowser.app.data

import android.content.Context

data class PrivacyStats(
    val totalTrackersBlocked: Long = 0L,
    val totalHttpsUpgrades: Long = 0L
) {
    val estimatedDataSavedMb: Double
        get() = totalTrackersBlocked * 0.12

    val estimatedTimeSavedSeconds: Long
        get() = totalTrackersBlocked / 20
}

enum class SearchEngine(
    val id: String,
    val displayName: String,
    val searchUrlTemplate: String
) {
    BRAVE("brave", "Brave Search", "https://search.brave.com/search?q=%s"),
    DUCKDUCKGO("ddg", "DuckDuckGo", "https://duckduckgo.com/?q=%s"),
    GOOGLE("google", "Google", "https://www.google.com/search?q=%s"),
    STARTPAGE("startpage", "Startpage", "https://www.startpage.com/do/search?q=%s"),
    QWANT("qwant", "Qwant", "https://www.qwant.com/?q=%s");

    companion object {
        fun fromId(id: String?): SearchEngine =
            entries.firstOrNull { it.id == id } ?: GOOGLE
    }
}

class StatsStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadStats(): PrivacyStats = PrivacyStats(
        totalTrackersBlocked = prefs.getLong(KEY_TRACKERS_BLOCKED, 0L),
        totalHttpsUpgrades = prefs.getLong(KEY_HTTPS_UPGRADES, 0L)
    )

    fun incrementTrackersBlocked(delta: Long = 1L): PrivacyStats {
        val next = prefs.getLong(KEY_TRACKERS_BLOCKED, 0L) + delta
        prefs.edit().putLong(KEY_TRACKERS_BLOCKED, next).apply()
        return loadStats()
    }

    fun incrementHttpsUpgrades(delta: Long = 1L): PrivacyStats {
        val next = prefs.getLong(KEY_HTTPS_UPGRADES, 0L) + delta
        prefs.edit().putLong(KEY_HTTPS_UPGRADES, next).apply()
        return loadStats()
    }

    fun resetStats(): PrivacyStats {
        prefs.edit()
            .putLong(KEY_TRACKERS_BLOCKED, 0L)
            .putLong(KEY_HTTPS_UPGRADES, 0L)
            .apply()
        return PrivacyStats()
    }

    fun getSearchEngine(): SearchEngine =
        SearchEngine.fromId(prefs.getString(KEY_SEARCH_ENGINE, SearchEngine.GOOGLE.id))

    fun setSearchEngine(engine: SearchEngine) {
        prefs.edit().putString(KEY_SEARCH_ENGINE, engine.id).apply()
    }

    fun getFingerprintProtection(): Boolean =
        prefs.getBoolean(KEY_FINGERPRINT_PROTECTION, true)

    fun setFingerprintProtection(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_FINGERPRINT_PROTECTION, enabled).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_stats"
        private const val KEY_TRACKERS_BLOCKED = "total_trackers_blocked"
        private const val KEY_HTTPS_UPGRADES = "total_https_upgrades"
        private const val KEY_SEARCH_ENGINE = "search_engine"
        private const val KEY_FINGERPRINT_PROTECTION = "fingerprint_protection"
    }
}
