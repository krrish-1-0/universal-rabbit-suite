package com.universalbrowser.app.core.telemetry

import android.content.Context

data class TelemetrySnapshot(
    val trackersBlocked: Long = 0L,
    val bytesSaved: Long = 0L,
    val activeProfileId: String = "profile_main",
    val activeProfileName: String = "Main Profile",
    val vpnConnected: Boolean = false,
    val vpnIp: String = "",
    val vpnCountry: String = "",
    val vpnLatencyMs: Long = 0L,
    val activeDownloadsCount: Int = 0
)

object RealTelemetryStore {
    private const val PREFS_NAME = "rabbit_real_telemetry"

    fun readSnapshot(context: Context): TelemetrySnapshot {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return TelemetrySnapshot(
            trackersBlocked = prefs.getLong("trackers_blocked", 0L),
            bytesSaved = prefs.getLong("bytes_saved", 0L),
            activeProfileId = prefs.getString("active_profile_id", "profile_main") ?: "profile_main",
            activeProfileName = prefs.getString("active_profile_name", "Main Profile") ?: "Main Profile",
            vpnConnected = prefs.getBoolean("vpn_connected", false),
            vpnIp = prefs.getString("vpn_ip", "") ?: "",
            vpnCountry = prefs.getString("vpn_country", "") ?: "",
            vpnLatencyMs = prefs.getLong("vpn_latency_ms", 0L),
            activeDownloadsCount = prefs.getInt("active_downloads_count", 0)
        )
    }

    fun writeSnapshot(
        context: Context,
        update: (TelemetrySnapshot) -> TelemetrySnapshot
    ) {
        val current = readSnapshot(context)
        val next = update(current)
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
            .putLong("trackers_blocked", next.trackersBlocked)
            .putLong("bytes_saved", next.bytesSaved)
            .putString("active_profile_id", next.activeProfileId)
            .putString("active_profile_name", next.activeProfileName)
            .putBoolean("vpn_connected", next.vpnConnected)
            .putString("vpn_ip", next.vpnIp)
            .putString("vpn_country", next.vpnCountry)
            .putLong("vpn_latency_ms", next.vpnLatencyMs)
            .putInt("active_downloads_count", next.activeDownloadsCount)
            .apply()
    }
}
