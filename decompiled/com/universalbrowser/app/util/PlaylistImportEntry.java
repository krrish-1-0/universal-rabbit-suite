package com.universalbrowser.app.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaDownloadEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/universalbrowser/app/util/PlaylistImportEntry;", "", "title", "", "url", "durationSeconds", "", "thumbnailUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "getDurationSeconds", "()J", "getThumbnailUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaylistImportEntry {
    public static final int $stable = 0;
    private final long durationSeconds;
    private final String thumbnailUrl;
    private final String title;
    private final String url;

    public static /* synthetic */ PlaylistImportEntry copy$default(PlaylistImportEntry playlistImportEntry, String str, String str2, long j, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playlistImportEntry.title;
        }
        if ((i & 2) != 0) {
            str2 = playlistImportEntry.url;
        }
        if ((i & 4) != 0) {
            j = playlistImportEntry.durationSeconds;
        }
        if ((i & 8) != 0) {
            str3 = playlistImportEntry.thumbnailUrl;
        }
        String str4 = str3;
        return playlistImportEntry.copy(str, str2, j, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getDurationSeconds() {
        return this.durationSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final PlaylistImportEntry copy(String title, String url, long durationSeconds, String thumbnailUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        return new PlaylistImportEntry(title, url, durationSeconds, thumbnailUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaylistImportEntry)) {
            return false;
        }
        PlaylistImportEntry playlistImportEntry = (PlaylistImportEntry) other;
        return Intrinsics.areEqual(this.title, playlistImportEntry.title) && Intrinsics.areEqual(this.url, playlistImportEntry.url) && this.durationSeconds == playlistImportEntry.durationSeconds && Intrinsics.areEqual(this.thumbnailUrl, playlistImportEntry.thumbnailUrl);
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.durationSeconds)) * 31) + this.thumbnailUrl.hashCode();
    }

    public String toString() {
        return "PlaylistImportEntry(title=" + this.title + ", url=" + this.url + ", durationSeconds=" + this.durationSeconds + ", thumbnailUrl=" + this.thumbnailUrl + ")";
    }

    public PlaylistImportEntry(String title, String url, long durationSeconds, String thumbnailUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        this.title = title;
        this.url = url;
        this.durationSeconds = durationSeconds;
        this.thumbnailUrl = thumbnailUrl;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PlaylistImportEntry(String str, String str2, long j, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j2;
        String str4;
        if ((i & 4) == 0) {
            j2 = j;
        } else {
            j2 = 0;
        }
        if ((i & 8) == 0) {
            str4 = str3;
        } else {
            str4 = "";
        }
        this(str, str2, j2, str4);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getDurationSeconds() {
        return this.durationSeconds;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }
}
