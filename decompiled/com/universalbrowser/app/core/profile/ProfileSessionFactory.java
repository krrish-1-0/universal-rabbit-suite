package com.universalbrowser.app.core.profile;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.mozilla.geckoview.GeckoSessionSettings;

/* JADX INFO: compiled from: ProfileSessionFactory.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005J:\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010J:\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/universalbrowser/app/core/profile/ProfileSessionFactory;", "", "<init>", "()V", "MAIN_PROFILE_ID", "", "USER_MAIN_PROFILE_ID", "MAIN_ALIASES", "", "normalizeProfileId", "profileId", "buildContextId", "appCloneId", "createSettings", "Lorg/mozilla/geckoview/GeckoSessionSettings;", "isPrivate", "", "suspendMediaWhenInactive", "useTrackingProtection", "buildSessionSettings", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProfileSessionFactory {
    public static final String MAIN_PROFILE_ID = "profile_main";
    public static final String USER_MAIN_PROFILE_ID = "profile_main";
    public static final ProfileSessionFactory INSTANCE = new ProfileSessionFactory();
    private static final Set<String> MAIN_ALIASES = SetsKt.setOf(new String[]{"", "default", "user_main", "profile_main"});
    public static final int $stable = 8;

    private ProfileSessionFactory() {
    }

    public final String normalizeProfileId(String profileId) {
        String trimmed = profileId != null ? StringsKt.trim(profileId).toString() : null;
        if (trimmed == null) {
            trimmed = "";
        }
        return MAIN_ALIASES.contains(trimmed) ? "profile_main" : trimmed;
    }

    public static /* synthetic */ String buildContextId$default(ProfileSessionFactory profileSessionFactory, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "profile_main";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return profileSessionFactory.buildContextId(str, str2);
    }

    public final String buildContextId(String profileId, String appCloneId) {
        String string;
        String safeProfile = normalizeProfileId(profileId);
        String safeClone = null;
        if (appCloneId != null && (string = StringsKt.trim(appCloneId).toString()) != null) {
            if (string.length() > 0) {
                safeClone = string;
            }
        }
        return safeClone != null ? safeProfile + "__app_" + safeClone : safeProfile;
    }

    public static /* synthetic */ GeckoSessionSettings createSettings$default(ProfileSessionFactory profileSessionFactory, String str, String str2, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "profile_main";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        return profileSessionFactory.createSettings(str, str2, z, z2, (i & 16) != 0 ? true : z3);
    }

    public final GeckoSessionSettings createSettings(String profileId, String appCloneId, boolean isPrivate, boolean suspendMediaWhenInactive, boolean useTrackingProtection) {
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        return buildSessionSettings(profileId, appCloneId, isPrivate, suspendMediaWhenInactive, useTrackingProtection);
    }

    public static /* synthetic */ GeckoSessionSettings buildSessionSettings$default(ProfileSessionFactory profileSessionFactory, String str, String str2, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "profile_main";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        return profileSessionFactory.buildSessionSettings(str, str2, z, z2, (i & 16) != 0 ? true : z3);
    }

    public final GeckoSessionSettings buildSessionSettings(String profileId, String appCloneId, boolean isPrivate, boolean suspendMediaWhenInactive, boolean useTrackingProtection) {
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        String contextKey = buildContextId(profileId, appCloneId);
        GeckoSessionSettings geckoSessionSettingsBuild = new GeckoSessionSettings.Builder().usePrivateMode(isPrivate).contextId(isPrivate ? null : contextKey).useTrackingProtection(useTrackingProtection).suspendMediaWhenInactive(suspendMediaWhenInactive).build();
        Intrinsics.checkNotNullExpressionValue(geckoSessionSettingsBuild, "build(...)");
        return geckoSessionSettingsBuild;
    }
}
