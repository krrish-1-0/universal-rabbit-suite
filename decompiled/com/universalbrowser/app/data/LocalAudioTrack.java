package com.universalbrowser.app.data;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalMusicScanner.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/universalbrowser/app/data/LocalAudioTrack;", "", "id", "", "title", "", "artist", "durationMs", "contentUri", "Landroid/net/Uri;", "<init>", "(JLjava/lang/String;Ljava/lang/String;JLandroid/net/Uri;)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getArtist", "getDurationMs", "getContentUri", "()Landroid/net/Uri;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalAudioTrack {
    public static final int $stable = 8;
    private final String artist;
    private final Uri contentUri;
    private final long durationMs;
    private final long id;
    private final String title;

    public static /* synthetic */ LocalAudioTrack copy$default(LocalAudioTrack localAudioTrack, long j, String str, String str2, long j2, Uri uri, int i, Object obj) {
        if ((i & 1) != 0) {
            j = localAudioTrack.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = localAudioTrack.title;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = localAudioTrack.artist;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            j2 = localAudioTrack.durationMs;
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            uri = localAudioTrack.contentUri;
        }
        return localAudioTrack.copy(j3, str3, str4, j4, uri);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getArtist() {
        return this.artist;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Uri getContentUri() {
        return this.contentUri;
    }

    public final LocalAudioTrack copy(long id, String title, String artist, long durationMs, Uri contentUri) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        return new LocalAudioTrack(id, title, artist, durationMs, contentUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalAudioTrack)) {
            return false;
        }
        LocalAudioTrack localAudioTrack = (LocalAudioTrack) other;
        return this.id == localAudioTrack.id && Intrinsics.areEqual(this.title, localAudioTrack.title) && Intrinsics.areEqual(this.artist, localAudioTrack.artist) && this.durationMs == localAudioTrack.durationMs && Intrinsics.areEqual(this.contentUri, localAudioTrack.contentUri);
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.artist.hashCode()) * 31) + Long.hashCode(this.durationMs)) * 31) + this.contentUri.hashCode();
    }

    public String toString() {
        return "LocalAudioTrack(id=" + this.id + ", title=" + this.title + ", artist=" + this.artist + ", durationMs=" + this.durationMs + ", contentUri=" + this.contentUri + ")";
    }

    public LocalAudioTrack(long id, String title, String artist, long durationMs, Uri contentUri) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(contentUri, "contentUri");
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.durationMs = durationMs;
        this.contentUri = contentUri;
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final Uri getContentUri() {
        return this.contentUri;
    }
}
