package com.universalbrowser.app.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaDownloadEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/universalbrowser/app/util/PlaylistImportResult;", "", "title", "", "entries", "", "Lcom/universalbrowser/app/util/PlaylistImportEntry;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaylistImportResult {
    public static final int $stable = 8;
    private final List<PlaylistImportEntry> entries;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaylistImportResult copy$default(PlaylistImportResult playlistImportResult, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playlistImportResult.title;
        }
        if ((i & 2) != 0) {
            list = playlistImportResult.entries;
        }
        return playlistImportResult.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<PlaylistImportEntry> component2() {
        return this.entries;
    }

    public final PlaylistImportResult copy(String title, List<PlaylistImportEntry> entries) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new PlaylistImportResult(title, entries);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaylistImportResult)) {
            return false;
        }
        PlaylistImportResult playlistImportResult = (PlaylistImportResult) other;
        return Intrinsics.areEqual(this.title, playlistImportResult.title) && Intrinsics.areEqual(this.entries, playlistImportResult.entries);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.entries.hashCode();
    }

    public String toString() {
        return "PlaylistImportResult(title=" + this.title + ", entries=" + this.entries + ")";
    }

    public PlaylistImportResult(String title, List<PlaylistImportEntry> list) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "entries");
        this.title = title;
        this.entries = list;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<PlaylistImportEntry> getEntries() {
        return this.entries;
    }
}
