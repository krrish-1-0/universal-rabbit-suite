package com.universalbrowser.app.data

import android.content.Context
import androidx.compose.ui.graphics.Color

enum class ThemeMode(
    val id: String,
    val displayName: String
) {
    SYSTEM("system", "System"),
    LIGHT("light", "Light"),
    DARK("dark", "Dark"),
    AMOLED("amoled", "AMOLED Black");

    companion object {
        fun fromId(id: String?): ThemeMode =
            entries.firstOrNull { it.id == id } ?: SYSTEM
    }
}

enum class AccentPreset(
    val id: String,
    val displayName: String,
    val primary: Color,
    val secondary: Color
) {
    RABBIT_VOLT("rabbit_volt", "Rabbit Volt", Color(0xFF4A6300), Color(0xFFC8F526)),
    BRAVE_EMBER("brave_ember", "Carrot", Color(0xFFC4511B), Color(0xFFFF8A4C)),
    CYBER_NEON("cyber_neon", "Ocean Blue", Color(0xFF2563EB), Color(0xFF60A5FA)),
    ROYAL_AMETHYST("royal_amethyst", "Amethyst", Color(0xFF6D48D6), Color(0xFF986FF0)),
    SAKURA_ROSE("sakura_rose", "Soft Rose", Color(0xFFC03A7A), Color(0xFFE270A8)),
    EMERALD_MINT("emerald_mint", "Emerald", Color(0xFF236E52), Color(0xFF48A079)),
    SOLAR_GOLD("solar_gold", "Warm Amber", Color(0xFFB46E18), Color(0xFFE5B14E));

    companion object {
        fun fromId(id: String?): AccentPreset =
            entries.firstOrNull { it.id == id } ?: RABBIT_VOLT
    }
}

enum class WallpaperPreset(
    val id: String,
    val displayName: String
) {
    AURORA_MESH("aurora_mesh", "Warm Paper"),
    MIDNIGHT_OLED("midnight_oled", "Pure Black"),
    NEBULA_GLOW("nebula_glow", "Deep Indigo"),
    MINIMAL_SLATE("minimal_slate", "Minimal Slate");

    companion object {
        fun fromId(id: String?): WallpaperPreset =
            entries.firstOrNull { it.id == id } ?: AURORA_MESH
    }
}

enum class UrlBarStyle(
    val id: String,
    val displayName: String
) {
    FLOATING("floating", "Pill"),
    COMPACT("compact", "Rounded");

    companion object {
        fun fromId(id: String?): UrlBarStyle =
            entries.firstOrNull { it.id == id } ?: FLOATING
    }
}

data class AppearanceConfig(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val accentPreset: AccentPreset = AccentPreset.RABBIT_VOLT,
    val wallpaperPreset: WallpaperPreset = WallpaperPreset.AURORA_MESH,
    val urlBarStyle: UrlBarStyle = UrlBarStyle.FLOATING,
    val showPrivacyStats: Boolean = true,
    val showSpeedDial: Boolean = true,
    val reduceMotion: Boolean = false,
    val backgroundPlayEnabled: Boolean = false,
    val blockShorts: Boolean = false,
    val autoAppMode: Boolean = false
)

class AppearanceStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): AppearanceConfig = AppearanceConfig(
        themeMode = ThemeMode.fromId(prefs.getString(KEY_THEME_MODE, ThemeMode.DARK.id)),
        accentPreset = AccentPreset.fromId(prefs.getString(KEY_ACCENT_PRESET, null)),
        wallpaperPreset = WallpaperPreset.fromId(prefs.getString(KEY_WALLPAPER_PRESET, null)),
        urlBarStyle = UrlBarStyle.fromId(prefs.getString(KEY_URL_BAR_STYLE, null)),
        showPrivacyStats = prefs.getBoolean(KEY_SHOW_PRIVACY_STATS, true),
        showSpeedDial = prefs.getBoolean(KEY_SHOW_SPEED_DIAL, true),
        reduceMotion = prefs.getBoolean(KEY_REDUCE_MOTION, false),
        backgroundPlayEnabled = prefs.getBoolean(KEY_BACKGROUND_PLAY, false),
        blockShorts = prefs.getBoolean(KEY_BLOCK_SHORTS, false),
        autoAppMode = prefs.getBoolean(KEY_AUTO_APP_MODE, false)
    )

    fun save(config: AppearanceConfig) {
        prefs.edit()
            .putString(KEY_THEME_MODE, config.themeMode.id)
            .putString(KEY_ACCENT_PRESET, config.accentPreset.id)
            .putString(KEY_WALLPAPER_PRESET, config.wallpaperPreset.id)
            .putString(KEY_URL_BAR_STYLE, config.urlBarStyle.id)
            .putBoolean(KEY_SHOW_PRIVACY_STATS, config.showPrivacyStats)
            .putBoolean(KEY_SHOW_SPEED_DIAL, config.showSpeedDial)
            .putBoolean(KEY_REDUCE_MOTION, config.reduceMotion)
            .putBoolean(KEY_BACKGROUND_PLAY, config.backgroundPlayEnabled)
            .putBoolean(KEY_BLOCK_SHORTS, config.blockShorts)
            .putBoolean(KEY_AUTO_APP_MODE, config.autoAppMode)
            .apply()
    }

    fun resetAppearance(current: AppearanceConfig): AppearanceConfig {
        val reset = current.copy(
            themeMode = ThemeMode.DARK,
            accentPreset = AccentPreset.RABBIT_VOLT,
            wallpaperPreset = WallpaperPreset.AURORA_MESH,
            urlBarStyle = UrlBarStyle.FLOATING,
            showPrivacyStats = true,
            showSpeedDial = true,
            reduceMotion = false
        )
        save(reset)
        return reset
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_appearance"
        private const val KEY_THEME_MODE = "theme_mode_v7"
        private const val KEY_ACCENT_PRESET = "accent_preset"
        private const val KEY_WALLPAPER_PRESET = "wallpaper_preset"
        private const val KEY_URL_BAR_STYLE = "url_bar_style"
        private const val KEY_SHOW_PRIVACY_STATS = "show_privacy_stats"
        private const val KEY_SHOW_SPEED_DIAL = "show_speed_dial"
        private const val KEY_REDUCE_MOTION = "reduce_motion"
        private const val KEY_BACKGROUND_PLAY = "background_play_enabled"
        private const val KEY_BLOCK_SHORTS = "block_shorts"
        private const val KEY_AUTO_APP_MODE = "auto_app_mode"
    }
}
