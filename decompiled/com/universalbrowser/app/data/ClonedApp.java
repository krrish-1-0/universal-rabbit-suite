package com.universalbrowser.app.data;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClonedAppStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\rHÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/universalbrowser/app/data/ClonedApp;", "", "id", "", "name", "url", "contextId", "profileId", "themeColor", "iconUrl", "usesProfileLogin", "", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getId", "()Ljava/lang/String;", "getName", "getUrl", "getContextId", "getProfileId", "getThemeColor", "getIconUrl", "getUsesProfileLogin", "()Z", "getCreatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ClonedApp {
    public static final int $stable = 0;
    private final String contextId;
    private final long createdAt;
    private final String iconUrl;
    private final String id;
    private final String name;
    private final String profileId;
    private final String themeColor;
    private final String url;
    private final boolean usesProfileLogin;

    public static /* synthetic */ ClonedApp copy$default(ClonedApp clonedApp, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = clonedApp.id;
        }
        if ((i & 2) != 0) {
            str2 = clonedApp.name;
        }
        if ((i & 4) != 0) {
            str3 = clonedApp.url;
        }
        if ((i & 8) != 0) {
            str4 = clonedApp.contextId;
        }
        if ((i & 16) != 0) {
            str5 = clonedApp.profileId;
        }
        if ((i & 32) != 0) {
            str6 = clonedApp.themeColor;
        }
        if ((i & 64) != 0) {
            str7 = clonedApp.iconUrl;
        }
        if ((i & 128) != 0) {
            z = clonedApp.usesProfileLogin;
        }
        if ((i & 256) != 0) {
            j = clonedApp.createdAt;
        }
        long j2 = j;
        String str8 = str7;
        boolean z2 = z;
        String str9 = str5;
        String str10 = str6;
        return clonedApp.copy(str, str2, str3, str4, str9, str10, str8, z2, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContextId() {
        return this.contextId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProfileId() {
        return this.profileId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getThemeColor() {
        return this.themeColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getUsesProfileLogin() {
        return this.usesProfileLogin;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final ClonedApp copy(String id, String name, String url, String contextId, String profileId, String themeColor, String iconUrl, boolean usesProfileLogin, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(contextId, "contextId");
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new ClonedApp(id, name, url, contextId, profileId, themeColor, iconUrl, usesProfileLogin, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClonedApp)) {
            return false;
        }
        ClonedApp clonedApp = (ClonedApp) other;
        return Intrinsics.areEqual(this.id, clonedApp.id) && Intrinsics.areEqual(this.name, clonedApp.name) && Intrinsics.areEqual(this.url, clonedApp.url) && Intrinsics.areEqual(this.contextId, clonedApp.contextId) && Intrinsics.areEqual(this.profileId, clonedApp.profileId) && Intrinsics.areEqual(this.themeColor, clonedApp.themeColor) && Intrinsics.areEqual(this.iconUrl, clonedApp.iconUrl) && this.usesProfileLogin == clonedApp.usesProfileLogin && this.createdAt == clonedApp.createdAt;
    }

    public int hashCode() {
        return (((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31) + this.contextId.hashCode()) * 31) + this.profileId.hashCode()) * 31) + this.themeColor.hashCode()) * 31) + this.iconUrl.hashCode()) * 31) + Boolean.hashCode(this.usesProfileLogin)) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "ClonedApp(id=" + this.id + ", name=" + this.name + ", url=" + this.url + ", contextId=" + this.contextId + ", profileId=" + this.profileId + ", themeColor=" + this.themeColor + ", iconUrl=" + this.iconUrl + ", usesProfileLogin=" + this.usesProfileLogin + ", createdAt=" + this.createdAt + ")";
    }

    public ClonedApp(String id, String name, String url, String contextId, String profileId, String themeColor, String iconUrl, boolean usesProfileLogin, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(contextId, "contextId");
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.id = id;
        this.name = name;
        this.url = url;
        this.contextId = contextId;
        this.profileId = profileId;
        this.themeColor = themeColor;
        this.iconUrl = iconUrl;
        this.usesProfileLogin = usesProfileLogin;
        this.createdAt = createdAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ClonedApp(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        if ((i & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str8 = string;
        } else {
            str8 = str;
        }
        this(str8, str2, str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "profile_main" : str5, (i & 32) != 0 ? "#38BDF8" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? true : z, (i & 256) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getContextId() {
        return this.contextId;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getThemeColor() {
        return this.themeColor;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final boolean getUsesProfileLogin() {
        return this.usesProfileLogin;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }
}
