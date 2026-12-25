package com.universalbrowser.app.browser;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mozilla.geckoview.GeckoSession;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b(\b\u0002\u0018\u00002\u00020\u0001BÍ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\"R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u001d\"\u0004\b)\u0010*R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010*R\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010*R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u001d\"\u0004\b/\u0010*R\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010*R\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u0010*R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001c\"\u0004\b7\u0010\"R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010\"R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001c\"\u0004\b;\u0010\"R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001c\"\u0004\b=\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?¨\u0006@"}, d2 = {"Lcom/universalbrowser/app/browser/ManagedTab;", "", "id", "", "isPrivate", "", "profileId", "contextId", "url", "title", "progress", "", "isLoading", "canGoBack", "canGoForward", "isSecure", "blockedCount", "desktopMode", "scriptsBlocked", "cloneId", "cloneName", "themeColor", "iconUrl", "session", "Lorg/mozilla/geckoview/GeckoSession;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZZZIZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/mozilla/geckoview/GeckoSession;)V", "getId", "()Ljava/lang/String;", "()Z", "getProfileId", "getContextId", "getUrl", "setUrl", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getProgress", "()I", "setProgress", "(I)V", "setLoading", "(Z)V", "getCanGoBack", "setCanGoBack", "getCanGoForward", "setCanGoForward", "setSecure", "getBlockedCount", "setBlockedCount", "getDesktopMode", "setDesktopMode", "getScriptsBlocked", "setScriptsBlocked", "getCloneId", "setCloneId", "getCloneName", "setCloneName", "getThemeColor", "setThemeColor", "getIconUrl", "setIconUrl", "getSession", "()Lorg/mozilla/geckoview/GeckoSession;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class ManagedTab {
    private int blockedCount;
    private boolean canGoBack;
    private boolean canGoForward;
    private String cloneId;
    private String cloneName;
    private final String contextId;
    private boolean desktopMode;
    private String iconUrl;
    private final String id;
    private boolean isLoading;
    private final boolean isPrivate;
    private boolean isSecure;
    private final String profileId;
    private int progress;
    private boolean scriptsBlocked;
    private final GeckoSession session;
    private String themeColor;
    private String title;
    private String url;

    public ManagedTab(String id, boolean isPrivate, String profileId, String contextId, String url, String title, int progress, boolean isLoading, boolean canGoBack, boolean canGoForward, boolean isSecure, int blockedCount, boolean desktopMode, boolean scriptsBlocked, String cloneId, String cloneName, String themeColor, String iconUrl, GeckoSession session) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(session, "session");
        this.id = id;
        this.isPrivate = isPrivate;
        this.profileId = profileId;
        this.contextId = contextId;
        this.url = url;
        this.title = title;
        this.progress = progress;
        this.isLoading = isLoading;
        this.canGoBack = canGoBack;
        this.canGoForward = canGoForward;
        this.isSecure = isSecure;
        this.blockedCount = blockedCount;
        this.desktopMode = desktopMode;
        this.scriptsBlocked = scriptsBlocked;
        this.cloneId = cloneId;
        this.cloneName = cloneName;
        this.themeColor = themeColor;
        this.iconUrl = iconUrl;
        this.session = session;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ManagedTab(String str, boolean z, String str2, String str3, String str4, String str5, int i, boolean z2, boolean z3, boolean z4, boolean z5, int i2, boolean z6, boolean z7, String str6, String str7, String str8, String str9, GeckoSession geckoSession, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str10;
        if ((i3 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str10 = string;
        } else {
            str10 = str;
        }
        this(str10, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? "profile_main" : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? "universal://home" : str4, (i3 & 32) != 0 ? "New Tab" : str5, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? false : z2, (i3 & 256) != 0 ? false : z3, (i3 & 512) != 0 ? false : z4, (i3 & 1024) != 0 ? true : z5, (i3 & 2048) != 0 ? 0 : i2, (i3 & 4096) != 0 ? false : z6, (i3 & 8192) != 0 ? false : z7, (i3 & 16384) != 0 ? null : str6, (32768 & i3) != 0 ? null : str7, (65536 & i3) != 0 ? null : str8, (i3 & 131072) != 0 ? null : str9, geckoSession);
    }

    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: isPrivate, reason: from getter */
    public final boolean getIsPrivate() {
        return this.isPrivate;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final String getContextId() {
        return this.contextId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    /* JADX INFO: renamed from: isLoading, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public final void setLoading(boolean z) {
        this.isLoading = z;
    }

    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    public final void setCanGoBack(boolean z) {
        this.canGoBack = z;
    }

    public final boolean getCanGoForward() {
        return this.canGoForward;
    }

    public final void setCanGoForward(boolean z) {
        this.canGoForward = z;
    }

    /* JADX INFO: renamed from: isSecure, reason: from getter */
    public final boolean getIsSecure() {
        return this.isSecure;
    }

    public final void setSecure(boolean z) {
        this.isSecure = z;
    }

    public final int getBlockedCount() {
        return this.blockedCount;
    }

    public final void setBlockedCount(int i) {
        this.blockedCount = i;
    }

    public final boolean getDesktopMode() {
        return this.desktopMode;
    }

    public final void setDesktopMode(boolean z) {
        this.desktopMode = z;
    }

    public final boolean getScriptsBlocked() {
        return this.scriptsBlocked;
    }

    public final void setScriptsBlocked(boolean z) {
        this.scriptsBlocked = z;
    }

    public final String getCloneId() {
        return this.cloneId;
    }

    public final void setCloneId(String str) {
        this.cloneId = str;
    }

    public final String getCloneName() {
        return this.cloneName;
    }

    public final void setCloneName(String str) {
        this.cloneName = str;
    }

    public final String getThemeColor() {
        return this.themeColor;
    }

    public final void setThemeColor(String str) {
        this.themeColor = str;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final GeckoSession getSession() {
        return this.session;
    }
}
