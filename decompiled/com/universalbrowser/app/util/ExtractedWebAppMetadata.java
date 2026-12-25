package com.universalbrowser.app.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebAppManifestExtractor.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/universalbrowser/app/util/ExtractedWebAppMetadata;", "", "name", "", "url", "iconUrl", "themeColorHex", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getUrl", "getIconUrl", "getThemeColorHex", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtractedWebAppMetadata {
    public static final int $stable = 0;
    private final String iconUrl;
    private final String name;
    private final String themeColorHex;
    private final String url;

    public static /* synthetic */ ExtractedWebAppMetadata copy$default(ExtractedWebAppMetadata extractedWebAppMetadata, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = extractedWebAppMetadata.name;
        }
        if ((i & 2) != 0) {
            str2 = extractedWebAppMetadata.url;
        }
        if ((i & 4) != 0) {
            str3 = extractedWebAppMetadata.iconUrl;
        }
        if ((i & 8) != 0) {
            str4 = extractedWebAppMetadata.themeColorHex;
        }
        return extractedWebAppMetadata.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThemeColorHex() {
        return this.themeColorHex;
    }

    public final ExtractedWebAppMetadata copy(String name, String url, String iconUrl, String themeColorHex) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(themeColorHex, "themeColorHex");
        return new ExtractedWebAppMetadata(name, url, iconUrl, themeColorHex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtractedWebAppMetadata)) {
            return false;
        }
        ExtractedWebAppMetadata extractedWebAppMetadata = (ExtractedWebAppMetadata) other;
        return Intrinsics.areEqual(this.name, extractedWebAppMetadata.name) && Intrinsics.areEqual(this.url, extractedWebAppMetadata.url) && Intrinsics.areEqual(this.iconUrl, extractedWebAppMetadata.iconUrl) && Intrinsics.areEqual(this.themeColorHex, extractedWebAppMetadata.themeColorHex);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.url.hashCode()) * 31) + this.iconUrl.hashCode()) * 31) + this.themeColorHex.hashCode();
    }

    public String toString() {
        return "ExtractedWebAppMetadata(name=" + this.name + ", url=" + this.url + ", iconUrl=" + this.iconUrl + ", themeColorHex=" + this.themeColorHex + ")";
    }

    public ExtractedWebAppMetadata(String name, String url, String iconUrl, String themeColorHex) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(themeColorHex, "themeColorHex");
        this.name = name;
        this.url = url;
        this.iconUrl = iconUrl;
        this.themeColorHex = themeColorHex;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getThemeColorHex() {
        return this.themeColorHex;
    }
}
