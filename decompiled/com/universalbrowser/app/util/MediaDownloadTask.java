package com.universalbrowser.app.util;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaDownloadEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0085\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00104\u001a\u00020\nHÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00066"}, d2 = {"Lcom/universalbrowser/app/util/MediaDownloadTask;", "", "id", "", "title", "url", "kind", "Lcom/universalbrowser/app/util/RabbitMediaKind;", "playlistName", "progress", "", "speedText", "etaText", "status", "Lcom/universalbrowser/app/util/MediaDownloadStatus;", "savedPath", "thumbnailUrl", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/universalbrowser/app/util/RabbitMediaKind;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/universalbrowser/app/util/MediaDownloadStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUrl", "getKind", "()Lcom/universalbrowser/app/util/RabbitMediaKind;", "getPlaylistName", "getProgress", "()I", "getSpeedText", "getEtaText", "getStatus", "()Lcom/universalbrowser/app/util/MediaDownloadStatus;", "getSavedPath", "getThumbnailUrl", "getError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MediaDownloadTask {
    public static final int $stable = 0;
    private final String error;
    private final String etaText;
    private final String id;
    private final RabbitMediaKind kind;
    private final String playlistName;
    private final int progress;
    private final String savedPath;
    private final String speedText;
    private final MediaDownloadStatus status;
    private final String thumbnailUrl;
    private final String title;
    private final String url;

    public static /* synthetic */ MediaDownloadTask copy$default(MediaDownloadTask mediaDownloadTask, String str, String str2, String str3, RabbitMediaKind rabbitMediaKind, String str4, int i, String str5, String str6, MediaDownloadStatus mediaDownloadStatus, String str7, String str8, String str9, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mediaDownloadTask.id;
        }
        if ((i2 & 2) != 0) {
            str2 = mediaDownloadTask.title;
        }
        if ((i2 & 4) != 0) {
            str3 = mediaDownloadTask.url;
        }
        if ((i2 & 8) != 0) {
            rabbitMediaKind = mediaDownloadTask.kind;
        }
        if ((i2 & 16) != 0) {
            str4 = mediaDownloadTask.playlistName;
        }
        if ((i2 & 32) != 0) {
            i = mediaDownloadTask.progress;
        }
        if ((i2 & 64) != 0) {
            str5 = mediaDownloadTask.speedText;
        }
        if ((i2 & 128) != 0) {
            str6 = mediaDownloadTask.etaText;
        }
        if ((i2 & 256) != 0) {
            mediaDownloadStatus = mediaDownloadTask.status;
        }
        if ((i2 & 512) != 0) {
            str7 = mediaDownloadTask.savedPath;
        }
        if ((i2 & 1024) != 0) {
            str8 = mediaDownloadTask.thumbnailUrl;
        }
        if ((i2 & 2048) != 0) {
            str9 = mediaDownloadTask.error;
        }
        String str10 = str8;
        String str11 = str9;
        MediaDownloadStatus mediaDownloadStatus2 = mediaDownloadStatus;
        String str12 = str7;
        String str13 = str5;
        String str14 = str6;
        String str15 = str4;
        int i3 = i;
        return mediaDownloadTask.copy(str, str2, str3, rabbitMediaKind, str15, i3, str13, str14, mediaDownloadStatus2, str12, str10, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSavedPath() {
        return this.savedPath;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getError() {
        return this.error;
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
    public final RabbitMediaKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaylistName() {
        return this.playlistName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSpeedText() {
        return this.speedText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEtaText() {
        return this.etaText;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MediaDownloadStatus getStatus() {
        return this.status;
    }

    public final MediaDownloadTask copy(String id, String title, String url, RabbitMediaKind kind, String playlistName, int progress, String speedText, String etaText, MediaDownloadStatus status, String savedPath, String thumbnailUrl, String error) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(speedText, "speedText");
        Intrinsics.checkNotNullParameter(etaText, "etaText");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(savedPath, "savedPath");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        return new MediaDownloadTask(id, title, url, kind, playlistName, progress, speedText, etaText, status, savedPath, thumbnailUrl, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaDownloadTask)) {
            return false;
        }
        MediaDownloadTask mediaDownloadTask = (MediaDownloadTask) other;
        return Intrinsics.areEqual(this.id, mediaDownloadTask.id) && Intrinsics.areEqual(this.title, mediaDownloadTask.title) && Intrinsics.areEqual(this.url, mediaDownloadTask.url) && this.kind == mediaDownloadTask.kind && Intrinsics.areEqual(this.playlistName, mediaDownloadTask.playlistName) && this.progress == mediaDownloadTask.progress && Intrinsics.areEqual(this.speedText, mediaDownloadTask.speedText) && Intrinsics.areEqual(this.etaText, mediaDownloadTask.etaText) && this.status == mediaDownloadTask.status && Intrinsics.areEqual(this.savedPath, mediaDownloadTask.savedPath) && Intrinsics.areEqual(this.thumbnailUrl, mediaDownloadTask.thumbnailUrl) && Intrinsics.areEqual(this.error, mediaDownloadTask.error);
    }

    public int hashCode() {
        return (((((((((((((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + this.kind.hashCode()) * 31) + (this.playlistName == null ? 0 : this.playlistName.hashCode())) * 31) + Integer.hashCode(this.progress)) * 31) + this.speedText.hashCode()) * 31) + this.etaText.hashCode()) * 31) + this.status.hashCode()) * 31) + this.savedPath.hashCode()) * 31) + this.thumbnailUrl.hashCode()) * 31) + (this.error != null ? this.error.hashCode() : 0);
    }

    public String toString() {
        return "MediaDownloadTask(id=" + this.id + ", title=" + this.title + ", url=" + this.url + ", kind=" + this.kind + ", playlistName=" + this.playlistName + ", progress=" + this.progress + ", speedText=" + this.speedText + ", etaText=" + this.etaText + ", status=" + this.status + ", savedPath=" + this.savedPath + ", thumbnailUrl=" + this.thumbnailUrl + ", error=" + this.error + ")";
    }

    public MediaDownloadTask(String id, String title, String url, RabbitMediaKind kind, String playlistName, int progress, String speedText, String etaText, MediaDownloadStatus status, String savedPath, String thumbnailUrl, String error) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(speedText, "speedText");
        Intrinsics.checkNotNullParameter(etaText, "etaText");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(savedPath, "savedPath");
        Intrinsics.checkNotNullParameter(thumbnailUrl, "thumbnailUrl");
        this.id = id;
        this.title = title;
        this.url = url;
        this.kind = kind;
        this.playlistName = playlistName;
        this.progress = progress;
        this.speedText = speedText;
        this.etaText = etaText;
        this.status = status;
        this.savedPath = savedPath;
        this.thumbnailUrl = thumbnailUrl;
        this.error = error;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MediaDownloadTask(String str, String str2, String str3, RabbitMediaKind rabbitMediaKind, String str4, int i, String str5, String str6, MediaDownloadStatus mediaDownloadStatus, String str7, String str8, String str9, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str10;
        if ((i2 & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str10 = string;
        } else {
            str10 = str;
        }
        this(str10, str2, str3, rabbitMediaKind, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? MediaDownloadStatus.QUEUED : mediaDownloadStatus, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? "" : str8, (i2 & 2048) != 0 ? null : str9);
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

    public final RabbitMediaKind getKind() {
        return this.kind;
    }

    public final String getPlaylistName() {
        return this.playlistName;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final String getSpeedText() {
        return this.speedText;
    }

    public final String getEtaText() {
        return this.etaText;
    }

    public final MediaDownloadStatus getStatus() {
        return this.status;
    }

    public final String getSavedPath() {
        return this.savedPath;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public final String getError() {
        return this.error;
    }
}
