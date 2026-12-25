package com.universalbrowser.app.ui.video;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitVideoScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/universalbrowser/app/ui/video/LocalVideoItem;", "", "id", "", "title", "", "folder", "uri", "Landroid/net/Uri;", "durationMs", "sizeBytes", "resolution", "<init>", "(JLjava/lang/String;Ljava/lang/String;Landroid/net/Uri;JJLjava/lang/String;)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getFolder", "getUri", "()Landroid/net/Uri;", "getDurationMs", "getSizeBytes", "getResolution", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LocalVideoItem {
    public static final int $stable = 8;
    private final long durationMs;
    private final String folder;
    private final long id;
    private final String resolution;
    private final long sizeBytes;
    private final String title;
    private final Uri uri;

    public static /* synthetic */ LocalVideoItem copy$default(LocalVideoItem localVideoItem, long j, String str, String str2, Uri uri, long j2, long j3, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = localVideoItem.id;
        }
        long j4 = j;
        if ((i & 2) != 0) {
            str = localVideoItem.title;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = localVideoItem.folder;
        }
        return localVideoItem.copy(j4, str4, str2, (i & 8) != 0 ? localVideoItem.uri : uri, (i & 16) != 0 ? localVideoItem.durationMs : j2, (i & 32) != 0 ? localVideoItem.sizeBytes : j3, (i & 64) != 0 ? localVideoItem.resolution : str3);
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
    public final String getFolder() {
        return this.folder;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getResolution() {
        return this.resolution;
    }

    public final LocalVideoItem copy(long id, String title, String folder, Uri uri, long durationMs, long sizeBytes, String resolution) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return new LocalVideoItem(id, title, folder, uri, durationMs, sizeBytes, resolution);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalVideoItem)) {
            return false;
        }
        LocalVideoItem localVideoItem = (LocalVideoItem) other;
        return this.id == localVideoItem.id && Intrinsics.areEqual(this.title, localVideoItem.title) && Intrinsics.areEqual(this.folder, localVideoItem.folder) && Intrinsics.areEqual(this.uri, localVideoItem.uri) && this.durationMs == localVideoItem.durationMs && this.sizeBytes == localVideoItem.sizeBytes && Intrinsics.areEqual(this.resolution, localVideoItem.resolution);
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31) + this.folder.hashCode()) * 31) + this.uri.hashCode()) * 31) + Long.hashCode(this.durationMs)) * 31) + Long.hashCode(this.sizeBytes)) * 31) + this.resolution.hashCode();
    }

    public String toString() {
        return "LocalVideoItem(id=" + this.id + ", title=" + this.title + ", folder=" + this.folder + ", uri=" + this.uri + ", durationMs=" + this.durationMs + ", sizeBytes=" + this.sizeBytes + ", resolution=" + this.resolution + ")";
    }

    public LocalVideoItem(long id, String title, String folder, Uri uri, long durationMs, long sizeBytes, String resolution) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.id = id;
        this.title = title;
        this.folder = folder;
        this.uri = uri;
        this.durationMs = durationMs;
        this.sizeBytes = sizeBytes;
        this.resolution = resolution;
    }

    public final long getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getFolder() {
        return this.folder;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public final String getResolution() {
        return this.resolution;
    }
}
