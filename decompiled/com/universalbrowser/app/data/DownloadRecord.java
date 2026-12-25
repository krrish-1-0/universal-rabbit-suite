package com.universalbrowser.app.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadRecord.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/universalbrowser/app/data/DownloadRecord;", "", "downloadId", "", "fileName", "", "url", "mimeType", "createdAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getDownloadId", "()J", "getFileName", "()Ljava/lang/String;", "getUrl", "getMimeType", "getCreatedAt", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DownloadRecord {
    public static final int $stable = 0;
    private final long createdAt;
    private final long downloadId;
    private final String fileName;
    private final String mimeType;
    private final String url;

    public static /* synthetic */ DownloadRecord copy$default(DownloadRecord downloadRecord, long j, String str, String str2, String str3, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = downloadRecord.downloadId;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = downloadRecord.fileName;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = downloadRecord.url;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = downloadRecord.mimeType;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            j2 = downloadRecord.createdAt;
        }
        return downloadRecord.copy(j3, str4, str5, str6, j2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDownloadId() {
        return this.downloadId;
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
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final DownloadRecord copy(long downloadId, String fileName, String url, String mimeType, long createdAt) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        return new DownloadRecord(downloadId, fileName, url, mimeType, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadRecord)) {
            return false;
        }
        DownloadRecord downloadRecord = (DownloadRecord) other;
        return this.downloadId == downloadRecord.downloadId && Intrinsics.areEqual(this.fileName, downloadRecord.fileName) && Intrinsics.areEqual(this.url, downloadRecord.url) && Intrinsics.areEqual(this.mimeType, downloadRecord.mimeType) && this.createdAt == downloadRecord.createdAt;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.downloadId) * 31) + this.fileName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "DownloadRecord(downloadId=" + this.downloadId + ", fileName=" + this.fileName + ", url=" + this.url + ", mimeType=" + this.mimeType + ", createdAt=" + this.createdAt + ")";
    }

    public DownloadRecord(long downloadId, String fileName, String url, String mimeType, long createdAt) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.downloadId = downloadId;
        this.fileName = fileName;
        this.url = url;
        this.mimeType = mimeType;
        this.createdAt = createdAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DownloadRecord(long j, String str, String str2, String str3, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long jCurrentTimeMillis;
        if ((i & 16) == 0) {
            jCurrentTimeMillis = j2;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this(j, str, str2, str3, jCurrentTimeMillis);
    }

    public final long getDownloadId() {
        return this.downloadId;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }
}
