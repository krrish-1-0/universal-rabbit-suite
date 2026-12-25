package com.universalbrowser.app.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebApp.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/universalbrowser/app/data/InstalledWebApp;", "", "id", "", "name", "url", "createdAt", "", "iconUrl", "themeColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getUrl", "getCreatedAt", "()J", "getIconUrl", "getThemeColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InstalledWebApp {
    public static final int $stable = 0;
    private final long createdAt;
    private final String iconUrl;
    private final String id;
    private final String name;
    private final String themeColor;
    private final String url;

    public static /* synthetic */ InstalledWebApp copy$default(InstalledWebApp installedWebApp, String str, String str2, String str3, long j, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = installedWebApp.id;
        }
        if ((i & 2) != 0) {
            str2 = installedWebApp.name;
        }
        if ((i & 4) != 0) {
            str3 = installedWebApp.url;
        }
        if ((i & 8) != 0) {
            j = installedWebApp.createdAt;
        }
        if ((i & 16) != 0) {
            str4 = installedWebApp.iconUrl;
        }
        if ((i & 32) != 0) {
            str5 = installedWebApp.themeColor;
        }
        long j2 = j;
        String str6 = str3;
        return installedWebApp.copy(str, str2, str6, j2, str4, str5);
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
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getThemeColor() {
        return this.themeColor;
    }

    public final InstalledWebApp copy(String id, String name, String url, long createdAt, String iconUrl, String themeColor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        return new InstalledWebApp(id, name, url, createdAt, iconUrl, themeColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstalledWebApp)) {
            return false;
        }
        InstalledWebApp installedWebApp = (InstalledWebApp) other;
        return Intrinsics.areEqual(this.id, installedWebApp.id) && Intrinsics.areEqual(this.name, installedWebApp.name) && Intrinsics.areEqual(this.url, installedWebApp.url) && this.createdAt == installedWebApp.createdAt && Intrinsics.areEqual(this.iconUrl, installedWebApp.iconUrl) && Intrinsics.areEqual(this.themeColor, installedWebApp.themeColor);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + this.iconUrl.hashCode()) * 31) + this.themeColor.hashCode();
    }

    public String toString() {
        return "InstalledWebApp(id=" + this.id + ", name=" + this.name + ", url=" + this.url + ", createdAt=" + this.createdAt + ", iconUrl=" + this.iconUrl + ", themeColor=" + this.themeColor + ")";
    }

    public InstalledWebApp(String id, String name, String url, long createdAt, String iconUrl, String themeColor) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        this.id = id;
        this.name = name;
        this.url = url;
        this.createdAt = createdAt;
        this.iconUrl = iconUrl;
        this.themeColor = themeColor;
    }

    public /* synthetic */ InstalledWebApp(String str, String str2, String str3, long j, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? System.currentTimeMillis() : j, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "#38BDF8" : str5);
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

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getThemeColor() {
        return this.themeColor;
    }
}
