package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatsStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0015R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/universalbrowser/app/data/StatsStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "loadStats", "Lcom/universalbrowser/app/data/PrivacyStats;", "incrementTrackersBlocked", "delta", "", "incrementHttpsUpgrades", "getSearchEngine", "Lcom/universalbrowser/app/data/SearchEngine;", "setSearchEngine", "", "engine", "getFingerprintProtection", "", "setFingerprintProtection", "enabled", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class StatsStore {
    private static final String KEY_FINGERPRINT_PROTECTION = "fingerprint_protection";
    private static final String KEY_HTTPS_UPGRADES = "total_https_upgrades";
    private static final String KEY_SEARCH_ENGINE = "search_engine";
    private static final String KEY_TRACKERS_BLOCKED = "total_trackers_blocked";
    private static final String PREFS_NAME = "universal_browser_stats";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public StatsStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final PrivacyStats loadStats() {
        return new PrivacyStats(this.prefs.getLong(KEY_TRACKERS_BLOCKED, 0L), this.prefs.getLong(KEY_HTTPS_UPGRADES, 0L));
    }

    public static /* synthetic */ PrivacyStats incrementTrackersBlocked$default(StatsStore statsStore, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1;
        }
        return statsStore.incrementTrackersBlocked(j);
    }

    public final PrivacyStats incrementTrackersBlocked(long delta) {
        long next = this.prefs.getLong(KEY_TRACKERS_BLOCKED, 0L) + delta;
        this.prefs.edit().putLong(KEY_TRACKERS_BLOCKED, next).apply();
        return loadStats();
    }

    public static /* synthetic */ PrivacyStats incrementHttpsUpgrades$default(StatsStore statsStore, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 1;
        }
        return statsStore.incrementHttpsUpgrades(j);
    }

    public final PrivacyStats incrementHttpsUpgrades(long delta) {
        long next = this.prefs.getLong(KEY_HTTPS_UPGRADES, 0L) + delta;
        this.prefs.edit().putLong(KEY_HTTPS_UPGRADES, next).apply();
        return loadStats();
    }

    public final SearchEngine getSearchEngine() {
        return SearchEngine.INSTANCE.fromId(this.prefs.getString(KEY_SEARCH_ENGINE, SearchEngine.GOOGLE.getId()));
    }

    public final void setSearchEngine(SearchEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.prefs.edit().putString(KEY_SEARCH_ENGINE, engine.getId()).apply();
    }

    public final boolean getFingerprintProtection() {
        return this.prefs.getBoolean(KEY_FINGERPRINT_PROTECTION, true);
    }

    public final void setFingerprintProtection(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_FINGERPRINT_PROTECTION, enabled).apply();
    }
}
