package com.universalbrowser.app.cloner;

import kotlin.Metadata;

/* JADX INFO: compiled from: CloneEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/universalbrowser/app/cloner/CloneEngine;", "", "engineType", "Lcom/universalbrowser/app/cloner/CloneEngineType;", "getEngineType", "()Lcom/universalbrowser/app/cloner/CloneEngineType;", "isAvailable", "", "statusLabel", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CloneEngine {
    CloneEngineType getEngineType();

    boolean isAvailable();

    String statusLabel();
}
