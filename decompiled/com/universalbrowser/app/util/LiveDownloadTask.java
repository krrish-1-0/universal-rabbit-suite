package com.universalbrowser.app.util;

import com.ketch.Status;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KetchDownloadBridge.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\u0010HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003Jw\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0005HÆ\u0001J\u0014\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00106\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010$\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0017¨\u00067"}, d2 = {"Lcom/universalbrowser/app/util/LiveDownloadTask;", "", "id", "", "fileName", "", "url", "path", "progress", "totalBytes", "", "downloadedBytes", "speedBytesPerSec", "", "etaSeconds", "status", "Lcom/ketch/Status;", "failureReason", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IJJFJLcom/ketch/Status;Ljava/lang/String;)V", "getId", "()I", "getFileName", "()Ljava/lang/String;", "getUrl", "getPath", "getProgress", "getTotalBytes", "()J", "getDownloadedBytes", "getSpeedBytesPerSec", "()F", "getEtaSeconds", "getStatus", "()Lcom/ketch/Status;", "getFailureReason", "kindFolder", "getKindFolder", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LiveDownloadTask {
    public static final int $stable = 0;
    private final long downloadedBytes;
    private final long etaSeconds;
    private final String failureReason;
    private final String fileName;
    private final int id;
    private final String path;
    private final int progress;
    private final float speedBytesPerSec;
    private final Status status;
    private final long totalBytes;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTotalBytes() {
        return this.totalBytes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getSpeedBytesPerSec() {
        return this.speedBytesPerSec;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getEtaSeconds() {
        return this.etaSeconds;
    }

    public final LiveDownloadTask copy(int id, String fileName, String url, String path, int progress, long totalBytes, long downloadedBytes, float speedBytesPerSec, long etaSeconds, Status status, String failureReason) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        return new LiveDownloadTask(id, fileName, url, path, progress, totalBytes, downloadedBytes, speedBytesPerSec, etaSeconds, status, failureReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveDownloadTask)) {
            return false;
        }
        LiveDownloadTask liveDownloadTask = (LiveDownloadTask) other;
        return this.id == liveDownloadTask.id && Intrinsics.areEqual(this.fileName, liveDownloadTask.fileName) && Intrinsics.areEqual(this.url, liveDownloadTask.url) && Intrinsics.areEqual(this.path, liveDownloadTask.path) && this.progress == liveDownloadTask.progress && this.totalBytes == liveDownloadTask.totalBytes && this.downloadedBytes == liveDownloadTask.downloadedBytes && Float.compare(this.speedBytesPerSec, liveDownloadTask.speedBytesPerSec) == 0 && this.etaSeconds == liveDownloadTask.etaSeconds && this.status == liveDownloadTask.status && Intrinsics.areEqual(this.failureReason, liveDownloadTask.failureReason);
    }

    public int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.id) * 31) + this.fileName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.path.hashCode()) * 31) + Integer.hashCode(this.progress)) * 31) + Long.hashCode(this.totalBytes)) * 31) + Long.hashCode(this.downloadedBytes)) * 31) + Float.hashCode(this.speedBytesPerSec)) * 31) + Long.hashCode(this.etaSeconds)) * 31) + this.status.hashCode()) * 31) + this.failureReason.hashCode();
    }

    public String toString() {
        return "LiveDownloadTask(id=" + this.id + ", fileName=" + this.fileName + ", url=" + this.url + ", path=" + this.path + ", progress=" + this.progress + ", totalBytes=" + this.totalBytes + ", downloadedBytes=" + this.downloadedBytes + ", speedBytesPerSec=" + this.speedBytesPerSec + ", etaSeconds=" + this.etaSeconds + ", status=" + this.status + ", failureReason=" + this.failureReason + ")";
    }

    public LiveDownloadTask(int id, String fileName, String url, String path, int progress, long totalBytes, long downloadedBytes, float speedBytesPerSec, long etaSeconds, Status status, String failureReason) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        this.id = id;
        this.fileName = fileName;
        this.url = url;
        this.path = path;
        this.progress = progress;
        this.totalBytes = totalBytes;
        this.downloadedBytes = downloadedBytes;
        this.speedBytesPerSec = speedBytesPerSec;
        this.etaSeconds = etaSeconds;
        this.status = status;
        this.failureReason = failureReason;
    }

    public /* synthetic */ LiveDownloadTask(int i, String str, String str2, String str3, int i2, long j, long j2, float f, long j3, Status status, String str4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, str3, i2, j, (i3 & 64) != 0 ? 0L : j2, f, (i3 & 256) != 0 ? 0L : j3, status, (i3 & 1024) != 0 ? "" : str4);
    }

    public final int getId() {
        return this.id;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    public final float getSpeedBytesPerSec() {
        return this.speedBytesPerSec;
    }

    public final long getEtaSeconds() {
        return this.etaSeconds;
    }

    public final Status getStatus() {
        return this.status;
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        if (r0.equals("flac") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r0.equals("wav") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r0.equals("ogg") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        if (r0.equals("mov") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (r0.equals("mp4") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        if (r0.equals("mp3") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r0.equals("mkv") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        if (r0.equals("m4v") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        if (r0.equals("m4a") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008e, code lost:
    
        if (r0.equals("aac") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return com.universalbrowser.app.util.RabbitMediaKind.VIDEO.getFolder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return com.universalbrowser.app.util.RabbitMediaKind.AUDIO.getFolder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r0.equals("webm") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        if (r0.equals("opus") == false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getKindFolder() {
        String lowerCase = StringsKt.substringAfterLast(this.fileName, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 96323:
                break;
            case 106458:
                break;
            case 106479:
                break;
            case 108184:
                break;
            case 108272:
                break;
            case 108273:
                break;
            case 108308:
                break;
            case 109967:
                break;
            case 117484:
                break;
            case 3145576:
                break;
            case 3418175:
                break;
            case 3645337:
                break;
            default:
                return RabbitMediaKind.FILE.getFolder();
        }
    }
}
