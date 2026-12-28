package com.universalbrowser.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universalbrowser.app.data.AccentPreset
import com.universalbrowser.app.data.ThemeMode

// v9.0 "Rabbit OS — Flagship Obsidian Glass" semantic palette
val BraveOrange = Color(0xFFFF7A2F)
val CarrotEmberDeep = Color(0xFFF25C19)
val BravePurple = Color(0xFF936BFF)
val BravePrivateBar = Color(0xFF1A1228)
val BraveShieldGreen = Color(0xFF22C55E)
val CardSurface = Color(0xFF141418)
val CardSurfaceRaised = Color(0xFF1D1D23)
val HairlineDark = Color(0xFF282830)
val TextMutedDark = Color(0xFFA1A1AA)
val TextFaintDark = Color(0xFF71717A)
val NeonCyan = Color(0xFF38BDF8)
val NeonViolet = Color(0xFF9B7BFF)
val NeonPink = Color(0xFFF472B6)
val NeonDeepVoid = Color(0xFF09090B)
val NeonCardSurface = CardSurface
val GlassSurface = Color(0xD9151519)
val GlassElevated = Color(0xEB202026)

object RabbitShapes {
    val pill = RoundedCornerShape(percent = 50)
    val field = RoundedCornerShape(28.dp)
    val card = RoundedCornerShape(22.dp)
    val tile = RoundedCornerShape(22.dp)
    val row = RoundedCornerShape(18.dp)
}

object RabbitSpacing {
    val xxs = 4.dp
    val xs = 8.dp
    val sm = 12.dp
    val md = 16.dp
    val lg = 24.dp
    val xl = 32.dp
}

private val BaseTypography = Typography()

private val RabbitTypography = Typography(
    displayLarge = BaseTypography.displayLarge.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = (-1.0).sp),
    displayMedium = BaseTypography.displayMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.6).sp),
    displaySmall = BaseTypography.displaySmall.copy(fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.5).sp),
    headlineLarge = BaseTypography.headlineLarge.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.5).sp),
    headlineMedium = BaseTypography.headlineMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.4).sp),
    headlineSmall = BaseTypography.headlineSmall.copy(fontSize = 24.sp, lineHeight = 30.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.3).sp),
    titleLarge = BaseTypography.titleLarge.copy(fontSize = 20.sp, lineHeight = 26.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.3).sp),
    titleMedium = BaseTypography.titleMedium.copy(fontSize = 16.sp, lineHeight = 22.sp, fontWeight = FontWeight.SemiBold),
    titleSmall = BaseTypography.titleSmall.copy(fontSize = 14.5.sp, lineHeight = 20.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = BaseTypography.bodyLarge.copy(fontSize = 15.sp, lineHeight = 22.sp),
    bodyMedium = BaseTypography.bodyMedium.copy(fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = BaseTypography.bodySmall.copy(fontSize = 12.5.sp, lineHeight = 18.sp),
    labelLarge = BaseTypography.labelLarge.copy(fontSize = 13.sp, lineHeight = 16.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.15.sp),
    labelMedium = BaseTypography.labelMedium.copy(fontSize = 11.5.sp, lineHeight = 15.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.2.sp),
    labelSmall = BaseTypography.labelSmall.copy(fontSize = 10.5.sp, lineHeight = 14.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.4.sp)
)

private val RabbitShapesScheme = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

fun NeonAuroraBrush(alpha: Float = 1f): Brush {
    val a = alpha.coerceIn(0f, 1f)
    return Brush.linearGradient(
        colors = listOf(
            BraveOrange.copy(alpha = a),
            NeonViolet.copy(alpha = a * 0.85f),
            NeonCyan.copy(alpha = a * 0.85f)
        )
    )
}

fun GlassBorderBrush(
    accentColor: Color = BraveOrange,
    isPrivate: Boolean = false,
    alpha: Float = 0.35f
): Brush {
    val tone = if (isPrivate) BravePurple else accentColor
    return Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = (0.30f * alpha).coerceIn(0.06f, 0.32f)),
            tone.copy(alpha = (0.55f * alpha).coerceIn(0.08f, 0.48f)),
            Color.White.copy(alpha = (0.08f * alpha).coerceIn(0.02f, 0.14f))
        )
    )
}

fun ObsidianGlassBorderBrush(
    tint: Color? = null,
    strong: Boolean = false
): Brush {
    return if (tint != null) {
        Brush.verticalGradient(
            colors = listOf(
                tint.copy(alpha = if (strong) 0.58f else 0.32f),
                Color.White.copy(alpha = if (strong) 0.14f else 0.08f),
                tint.copy(alpha = if (strong) 0.22f else 0.10f)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                Color.White.copy(alpha = if (strong) 0.20f else 0.12f),
                Color.White.copy(alpha = if (strong) 0.07f else 0.04f)
            )
        )
    }
}

fun AccentGradientBrush(accentPreset: AccentPreset): Brush =
    Brush.linearGradient(colors = listOf(accentPreset.primary, accentPreset.secondary))

val TabularNumbers: TextStyle
    get() = TextStyle(fontFeatureSettings = "tnum")

@Composable
fun UniversalBrowserTheme(
    accentPreset: AccentPreset = AccentPreset.BRAVE_EMBER,
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    darkTheme: Boolean = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK, ThemeMode.AMOLED -> true
    },
    content: @Composable () -> Unit
) {
    val isAmoled = themeMode == ThemeMode.AMOLED
    val colorScheme = remember(accentPreset, darkTheme, isAmoled) {
        if (darkTheme) {
            val brandDark = if (accentPreset == AccentPreset.BRAVE_EMBER) Color(0xFFFF7A2F) else accentPreset.secondary
            val canvas = if (isAmoled) Color(0xFF000000) else Color(0xFF09090B)
            val surface = if (isAmoled) Color(0xFF0B0B0D) else Color(0xFF141418)
            val elevated = if (isAmoled) Color(0xFF141418) else Color(0xFF1D1D23)
            darkColorScheme(
                primary = brandDark,
                onPrimary = Color(0xFF140904),
                primaryContainer = brandDark.copy(alpha = 0.20f),
                onPrimaryContainer = Color(0xFFFFEDE4),
                secondary = Color(0xFF60A5FA),
                onSecondary = Color(0xFF07111F),
                secondaryContainer = Color(0xFF172235),
                onSecondaryContainer = Color(0xFFE6F0FF),
                tertiary = Color(0xFF22C55E),
                onTertiary = Color(0xFF052010),
                tertiaryContainer = Color(0xFF0E2B1A),
                onTertiaryContainer = Color(0xFFD1FAE5),
                background = canvas,
                onBackground = Color(0xFFF8F8FA),
                surface = surface,
                onSurface = Color(0xFFF8F8FA),
                surfaceVariant = elevated,
                onSurfaceVariant = Color(0xFFB4B4C0),
                error = Color(0xFFFF6B7A),
                onError = Color(0xFF2B080D),
                outline = Color(0xFF3A3A44),
                outlineVariant = Color(0xFF26262E),
                surfaceContainerLowest = canvas,
                surfaceContainerLow = surface,
                surfaceContainer = Color(0xFF18181D),
                surfaceContainerHigh = elevated,
                surfaceContainerHighest = Color(0xFF26262F)
            )
        } else {
            lightColorScheme(
                primary = accentPreset.primary,
                onPrimary = Color.White,
                primaryContainer = accentPreset.primary.copy(alpha = 0.14f),
                onPrimaryContainer = Color(0xFF2F1105),
                secondary = Color(0xFF2563EB),
                onSecondary = Color.White,
                secondaryContainer = Color(0xFFE8F0FF),
                onSecondaryContainer = Color(0xFF102042),
                tertiary = BraveShieldGreen,
                onTertiary = Color.White,
                tertiaryContainer = Color(0xFFD1FAE5),
                onTertiaryContainer = Color(0xFF064E3B),
                background = Color(0xFFF5F5F7),
                onBackground = Color(0xFF111114),
                surface = Color(0xFFFFFFFF),
                onSurface = Color(0xFF111114),
                surfaceVariant = Color(0xFFEAEAEF),
                onSurfaceVariant = Color(0xFF52525B),
                error = Color(0xFFDC2626),
                onError = Color.White,
                outline = Color(0xFFA1A1AA),
                outlineVariant = Color(0xFFD4D4DC),
                surfaceContainerLowest = Color(0xFFFFFFFF),
                surfaceContainerLow = Color(0xFFFAFAFC),
                surfaceContainer = Color(0xFFF1F1F5),
                surfaceContainerHigh = Color(0xFFE8E8EE),
                surfaceContainerHighest = Color(0xFFDFDFE7)
            )
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = RabbitShapesScheme,
        typography = RabbitTypography
    ) {
        CompositionLocalProvider(
            LocalContentColor provides colorScheme.onBackground
        ) {
            content()
        }
    }
}
