package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/universalbrowser/app/data/AppearanceStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "load", "Lcom/universalbrowser/app/data/AppearanceConfig;", "save", "", "config", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AppearanceStore {
    private static final String KEY_ACCENT_PRESET = "accent_preset";
    private static final String KEY_AUTO_APP_MODE = "auto_app_mode";
    private static final String KEY_BACKGROUND_PLAY = "background_play_enabled";
    private static final String KEY_BLOCK_SHORTS = "block_shorts";
    private static final String KEY_REDUCE_MOTION = "reduce_motion";
    private static final String KEY_SHOW_PRIVACY_STATS = "show_privacy_stats";
    private static final String KEY_SHOW_SPEED_DIAL = "show_speed_dial";
    private static final String KEY_URL_BAR_STYLE = "url_bar_style";
    private static final String KEY_WALLPAPER_PRESET = "wallpaper_preset";
    private static final String PREFS_NAME = "universal_browser_appearance";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public AppearanceStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final AppearanceConfig load() {
        return new AppearanceConfig(AccentPreset.INSTANCE.fromId(this.prefs.getString(KEY_ACCENT_PRESET, null)), WallpaperPreset.INSTANCE.fromId(this.prefs.getString(KEY_WALLPAPER_PRESET, null)), UrlBarStyle.INSTANCE.fromId(this.prefs.getString(KEY_URL_BAR_STYLE, null)), this.prefs.getBoolean(KEY_SHOW_PRIVACY_STATS, true), this.prefs.getBoolean(KEY_SHOW_SPEED_DIAL, true), this.prefs.getBoolean(KEY_REDUCE_MOTION, false), this.prefs.getBoolean(KEY_BACKGROUND_PLAY, true), this.prefs.getBoolean(KEY_BLOCK_SHORTS, true), this.prefs.getBoolean(KEY_AUTO_APP_MODE, false));
    }

    public final void save(AppearanceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.prefs.edit().putString(KEY_ACCENT_PRESET, config.getAccentPreset().getId()).putString(KEY_WALLPAPER_PRESET, config.getWallpaperPreset().getId()).putString(KEY_URL_BAR_STYLE, config.getUrlBarStyle().getId()).putBoolean(KEY_SHOW_PRIVACY_STATS, config.getShowPrivacyStats()).putBoolean(KEY_SHOW_SPEED_DIAL, config.getShowSpeedDial()).putBoolean(KEY_REDUCE_MOTION, config.getReduceMotion()).putBoolean(KEY_BACKGROUND_PLAY, config.getBackgroundPlayEnabled()).putBoolean(KEY_BLOCK_SHORTS, config.getBlockShorts()).putBoolean(KEY_AUTO_APP_MODE, config.getAutoAppMode()).apply();
    }
}
