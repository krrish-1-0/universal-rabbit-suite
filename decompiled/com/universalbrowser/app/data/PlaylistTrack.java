package com.universalbrowser.app.data;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaylistStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/universalbrowser/app/data/PlaylistTrack;", "", "id", "", "title", "url", "detectedPlatform", "durationSeconds", "", "thumbnailUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUrl", "getDetectedPlatform", "getDurationSeconds", "()J", "getThumbnailUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaylistTrack {
    public static final int $stable = 0;
    private final String detectedPlatform;
    private final long durationSeconds;
    private final String id;
    private final String thumbnailUrl;
    private final String title;
    private final String url;

    public static /* synthetic */ PlaylistTrack copy$default(PlaylistTrack playlistTrack, String str, String str2, String str3, String str4, long j, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playlistTrack.id;
        }
        if ((i & 2) != 0) {
            str2 = playlistTrack.title;
        }
        if ((i & 4) != 0) {
            str3 = playlistTrack.url;
        }
        if ((i & 8) != 0) {
            str4 = playlistTrack.detectedPlatform;
        }
        if ((i & 16) != 0) {
            j = playlistTrack.durationSeconds;
        }
        if ((i & 32) != 0) {
            str5 = playlistTrack.thumbnailUrl;
        }
        String str6 = str5;
        long j2 = j;
        return playlistTrack.copy(str, str2, str3, str4, j2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDetectedPlatform() {
        return this.detectedPlatform;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDurationSeconds() {
        return this.durationSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final PlaylistTrack copy(String id, String title, String url, String detectedPlatform, long durationSeconds, String thumbnailUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(detectedPlatform, "detectedPlatform");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        return new PlaylistTrack(id, title, url, detectedPlatform, durationSeconds, thumbnailUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaylistTrack)) {
            return false;
        }
        PlaylistTrack playlistTrack = (PlaylistTrack) other;
        return Intrinsics.areEqual(this.id, playlistTrack.id) && Intrinsics.areEqual(this.title, playlistTrack.title) && Intrinsics.areEqual(this.url, playlistTrack.url) && Intrinsics.areEqual(this.detectedPlatform, playlistTrack.detectedPlatform) && this.durationSeconds == playlistTrack.durationSeconds && Intrinsics.areEqual(this.thumbnailUrl, playlistTrack.thumbnailUrl);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + this.detectedPlatform.hashCode()) * 31) + Long.hashCode(this.durationSeconds)) * 31) + this.thumbnailUrl.hashCode();
    }

    public String toString() {
        return "PlaylistTrack(id=" + this.id + ", title=" + this.title + ", url=" + this.url + ", detectedPlatform=" + this.detectedPlatform + ", durationSeconds=" + this.durationSeconds + ", thumbnailUrl=" + this.thumbnailUrl + ")";
    }

    public PlaylistTrack(String id, String title, String url, String detectedPlatform, long durationSeconds, String thumbnailUrl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(detectedPlatform, "detectedPlatform");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        this.id = id;
        this.title = title;
        this.url = url;
        this.detectedPlatform = detectedPlatform;
        this.durationSeconds = durationSeconds;
        this.thumbnailUrl = thumbnailUrl;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PlaylistTrack(String str, String str2, String str3, String str4, long j, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str6 = string;
        } else {
            str6 = str;
        }
        this(str6, str2, str3, str4, (i & 16) != 0 ? 0L : j, (i & 32) != 0 ? "" : str5);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getDetectedPlatform() {
        return this.detectedPlatform;
    }

    public final long getDurationSeconds() {
        return this.durationSeconds;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }
}
