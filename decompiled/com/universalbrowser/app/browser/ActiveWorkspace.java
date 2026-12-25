package com.universalbrowser.app.browser;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/universalbrowser/app/browser/ActiveWorkspace;", "", "<init>", "(Ljava/lang/String;I)V", "BROWSER", "STANDALONE_PWA", "EMBEDDED_NATIVE_APP", "VLC_PLAYER", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ActiveWorkspace {
    BROWSER,
    STANDALONE_PWA,
    EMBEDDED_NATIVE_APP,
    VLC_PLAYER;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<ActiveWorkspace> getEntries() {
        return $ENTRIES;
    }
}
