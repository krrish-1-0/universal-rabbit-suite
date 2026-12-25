package com.universalbrowser.app.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: RabbitStorage.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/universalbrowser/app/util/RabbitMediaKind;", "", "folder", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getFolder", "()Ljava/lang/String;", "VIDEO", "AUDIO", "FILE", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RabbitMediaKind {
    VIDEO("Videos"),
    AUDIO("Audio"),
    FILE("Files");

    private final String folder;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<RabbitMediaKind> getEntries() {
        return $ENTRIES;
    }

    RabbitMediaKind(String folder) {
        this.folder = folder;
    }

    public final String getFolder() {
        return this.folder;
    }
}
