package com.universalbrowser.app.core.capability

enum class CapabilityStatus(val badgeLabel: String) {
    STABLE("Stable"),
    BETA("Beta"),
    EXPERIMENTAL("Experimental"),
    PERMISSION_REQUIRED("Permission required"),
    UNAVAILABLE("Unavailable")
}

data class Capability(
    val id: String,
    val label: String,
    val status: CapabilityStatus,
    val userSummary: String,
    val limitation: String? = null
)

/**
 * Single source of truth for v7 feature truthfulness.
 * Onboarding, settings badges, and UI visibility read from this registry so
 * unimplemented features are never presented as active protections.
 */
object CapabilityRegistry {
    val all: List<Capability> = listOf(
        Capability(
            id = "browse.gecko",
            label = "Web browsing",
            status = CapabilityStatus.STABLE,
            userSummary = "Search, tabs, private tabs, history, bookmarks, and find in page."
        ),
        Capability(
            id = "shield.tracking_protection",
            label = "Tracking protection",
            status = CapabilityStatus.STABLE,
            userSummary = "Uses GeckoView content blocking across browsing sessions."
        ),
        Capability(
            id = "shield.ad_cleanup",
            label = "Ad cleanup",
            status = CapabilityStatus.BETA,
            userSummary = "Blocks a limited static list of known ad hosts and page elements.",
            limitation = "Not a complete ad blocker; some sites may still show ads."
        ),
        Capability(
            id = "shield.https_only",
            label = "HTTPS-only mode",
            status = CapabilityStatus.BETA,
            userSummary = "Prefers encrypted HTTPS connections when available.",
            limitation = "Some HTTP-only sites may fail to load."
        ),
        Capability(
            id = "shield.hide_shorts",
            label = "Hide YouTube Shorts",
            status = CapabilityStatus.BETA,
            userSummary = "Hides Shorts shelves and links on YouTube.",
            limitation = "Site layout changes may affect this."
        ),
        Capability(
            id = "browse.reader_view",
            label = "Reader view",
            status = CapabilityStatus.BETA,
            userSummary = "Reformats supported articles into a cleaner layout.",
            limitation = "Site-dependent; may not work on every page."
        ),
        Capability(
            id = "media.background_audio",
            label = "Background media",
            status = CapabilityStatus.EXPERIMENTAL,
            userSummary = "Attempts to keep web audio playing when Rabbit is in the background.",
            limitation = "Site- and device-dependent."
        ),
        Capability(
            id = "network.proxy",
            label = "HTTP/HTTPS/SOCKS5 proxy",
            status = CapabilityStatus.EXPERIMENTAL,
            userSummary = "Routes browser traffic through a user-configured proxy server.",
            limitation = "A proxy is not a VPN and is not audited by Rabbit."
        ),
        Capability(
            id = "apps.web_containers",
            label = "Web containers",
            status = CapabilityStatus.BETA,
            userSummary = "Keeps separate cookies and site storage for websites inside Rabbit.",
            limitation = "Not native Android app cloning."
        ),
        Capability(
            id = "library.music",
            label = "Local music",
            status = CapabilityStatus.BETA,
            userSummary = "Plays audio files stored on your device with an optional sleep timer."
        ),
        Capability(
            id = "library.video",
            label = "Video player",
            status = CapabilityStatus.BETA,
            userSummary = "Plays local videos and network streams via libVLC."
        ),
        Capability(
            id = "library.downloads",
            label = "Downloads & playlists",
            status = CapabilityStatus.BETA,
            userSummary = "Saves supported media locally. Only download media you have the right to save."
        ),
        Capability(
            id = "more.notes",
            label = "Quick Notes",
            status = CapabilityStatus.STABLE,
            userSummary = "Keeps local notes and links on this device."
        ),
        Capability(
            id = "shield.fingerprint",
            label = "Fingerprint protection",
            status = CapabilityStatus.UNAVAILABLE,
            userSummary = "Not implemented in this release."
        ),
        Capability(
            id = "browse.split_screen",
            label = "Split screen",
            status = CapabilityStatus.UNAVAILABLE,
            userSummary = "Not implemented in this release."
        ),
        Capability(
            id = "music.equalizer",
            label = "Audio equalizer",
            status = CapabilityStatus.UNAVAILABLE,
            userSummary = "Not implemented in this release."
        )
    )

    fun byId(id: String): Capability? = all.firstOrNull { it.id == id }

    fun isAvailable(id: String): Boolean =
        byId(id)?.status != CapabilityStatus.UNAVAILABLE
}
