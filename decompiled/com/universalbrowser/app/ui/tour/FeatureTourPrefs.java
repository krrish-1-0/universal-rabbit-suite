package com.universalbrowser.app.ui.tour;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureTourOverlay.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/universalbrowser/app/ui/tour/FeatureTourPrefs;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_TOUR_COMPLETED", "isCompleted", "", "context", "Landroid/content/Context;", "markCompleted", "", "reset", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeatureTourPrefs {
    public static final int $stable = 0;
    public static final FeatureTourPrefs INSTANCE = new FeatureTourPrefs();
    private static final String KEY_TOUR_COMPLETED = "tour_v7_completed";
    private static final String PREFS_NAME = "rabbit_prefs";

    private FeatureTourPrefs() {
    }

    public final boolean isCompleted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS_NAME, 0).getBoolean(KEY_TOUR_COMPLETED, false);
    }

    public final void markCompleted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putBoolean(KEY_TOUR_COMPLETED, true).apply();
    }

    public final void reset(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().putBoolean(KEY_TOUR_COMPLETED, false).apply();
    }
}
