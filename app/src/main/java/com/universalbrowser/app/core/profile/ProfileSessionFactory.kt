package com.universalbrowser.app.core.profile

import org.mozilla.geckoview.GeckoSessionSettings

object ProfileSessionFactory {
    const val MAIN_PROFILE_ID = "profile_main"
    const val USER_MAIN_PROFILE_ID = "profile_main"

    private val MAIN_ALIASES = setOf("", "default", "user_main", "profile_main")

    fun normalizeProfileId(profileId: String?): String {
        val trimmed = profileId?.trim().orEmpty()
        return if (trimmed in MAIN_ALIASES) MAIN_PROFILE_ID else trimmed
    }

    fun buildContextId(profileId: String? = MAIN_PROFILE_ID, appCloneId: String? = null): String {
        val safeProfile = normalizeProfileId(profileId)
        val safeClone = appCloneId?.trim()?.takeIf { it.isNotEmpty() }
        return if (safeClone != null) "${safeProfile}__app_$safeClone" else safeProfile
    }

    fun createSettings(
        profileId: String = MAIN_PROFILE_ID,
        appCloneId: String? = null,
        isPrivate: Boolean = false,
        suspendMediaWhenInactive: Boolean = true,
        useTrackingProtection: Boolean = true
    ): GeckoSessionSettings = buildSessionSettings(
        profileId = profileId,
        appCloneId = appCloneId,
        isPrivate = isPrivate,
        suspendMediaWhenInactive = suspendMediaWhenInactive,
        useTrackingProtection = useTrackingProtection
    )

    fun buildSessionSettings(
        profileId: String = MAIN_PROFILE_ID,
        appCloneId: String? = null,
        isPrivate: Boolean = false,
        suspendMediaWhenInactive: Boolean = true,
        useTrackingProtection: Boolean = true
    ): GeckoSessionSettings {
        val contextKey = buildContextId(profileId, appCloneId)
        return GeckoSessionSettings.Builder()
            .usePrivateMode(isPrivate)
            .contextId(if (isPrivate) null else contextKey)
            .useTrackingProtection(useTrackingProtection)
            .suspendMediaWhenInactive(suspendMediaWhenInactive)
            .build()
    }
}
