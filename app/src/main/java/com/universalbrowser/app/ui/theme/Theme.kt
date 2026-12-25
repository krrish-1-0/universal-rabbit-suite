package com.universalbrowser.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universalbrowser.app.data.AccentPreset
import com.universalbrowser.app.data.ThemeMode

// v7 "Quiet Burrow" semantic palette tokens (kept compatible with existing references)
val BraveOrange = Color(0xFFC4511B)
val BravePurple = Color(0xFF6D48D6)
val BravePrivateBar = Color(0xFF211C2E)
val BraveShieldGreen = Color(0xFF236E52)
val CardSurface = Color(0xFF171B1E)
val CardSurfaceRaised = Color(0xFF20262A)
val HairlineDark = Color(0xFF2D3539)
val TextMutedDark = Color(0xFFB6C0BD)
val TextFaintDark = Color(0xFF75807D)
val NeonCyan = Color(0xFF3882F6)
val NeonViolet = Color(0xFF6D48D6)
val NeonPink = Color(0xFFC03A7A)
val NeonDeepVoid = Color(0xFF0E1113)
val NeonCardSurface = CardSurface
val GlassSurface = CardSurface
val GlassElevated = CardSurfaceRaised

object RabbitShapes {
    val pill = RoundedCornerShape(percent = 50)
    val field = RoundedCornerShape(24.dp)
    val card = RoundedCornerShape(14.dp)
    val tile = RoundedCornerShape(14.dp)
    val row = RoundedCornerShape(12.dp)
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
    displayLarge = BaseTypography.displayLarge,
    displayMedium = BaseTypography.displayMedium,
    displaySmall = BaseTypography.displaySmall.copy(fontSize = 30.sp, lineHeight = 36.sp, fontWeight = FontWeight.Bold),
    headlineLarge = BaseTypography.headlineLarge.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.4).sp),
    headlineMedium = BaseTypography.headlineMedium.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.3).sp),
    headlineSmall = BaseTypography.headlineSmall.copy(fontSize = 24.sp, lineHeight = 30.sp, fontWeight = FontWeight.SemiBold),
    titleLarge = BaseTypography.titleLarge.copy(fontSize = 18.sp, lineHeight = 24.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = BaseTypography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    titleSmall = BaseTypography.titleSmall.copy(fontWeight = FontWeight.Medium),
    bodyLarge = BaseTypography.bodyLarge.copy(fontSize = 15.sp, lineHeight = 22.sp),
    bodyMedium = BaseTypography.bodyMedium.copy(fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = BaseTypography.bodySmall.copy(fontSize = 13.sp, lineHeight = 18.sp),
    labelLarge = BaseTypography.labelLarge.copy(fontSize = 13.sp, lineHeight = 16.sp, fontWeight = FontWeight.SemiBold),
    labelMedium = BaseTypography.labelMedium.copy(fontSize = 12.sp, lineHeight = 16.sp, fontWeight = FontWeight.Medium),
    labelSmall = BaseTypography.labelSmall.copy(fontSize = 11.sp, lineHeight = 15.sp, fontWeight = FontWeight.Medium)
)

private val RabbitShapesScheme = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

fun NeonAuroraBrush(alpha: Float = 1f): Brush =
    SolidColor(NeonCyan.copy(alpha = alpha.coerceIn(0f, 1f)))

fun GlassBorderBrush(
    accentColor: Color = BraveOrange,
    isPrivate: Boolean = false,
    alpha: Float = 0.22f
): Brush {
    val tone = if (isPrivate) BravePurple else accentColor
    return SolidColor(tone.copy(alpha = (0.55f * alpha).coerceIn(0.08f, 0.35f)))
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
            val brandDark = if (accentPreset == AccentPreset.BRAVE_EMBER) Color(0xFFFF8A4C) else accentPreset.secondary
            val canvas = if (isAmoled) Color(0xFF000000) else Color(0xFF0E1113)
            val surface = if (isAmoled) Color(0xFF0A0C0E) else Color(0xFF171B1E)
            val elevated = if (isAmoled) Color(0xFF14181B) else Color(0xFF20262A)
            darkColorScheme(
                primary = brandDark,
                onPrimary = Color(0xFF1A0F0A),
                primaryContainer = brandDark.copy(alpha = 0.20f),
                onPrimaryContainer = Color(0xFFFFE6D6),
                secondary = Color(0xFFB6C0BD),
                onSecondary = Color(0xFF0E1113),
                secondaryContainer = Color(0xFF1B2124),
                onSecondaryContainer = Color(0xFFECEFEA),
                tertiary = Color(0xFF4ADE80),
                onTertiary = Color(0xFF0A2616),
                tertiaryContainer = Color(0xFF183929),
                onTertiaryContainer = Color(0xFFD8F3E5),
                background = canvas,
                onBackground = Color(0xFFECEFEA),
                surface = surface,
                onSurface = Color(0xFFECEFEA),
                surfaceVariant = elevated,
                onSurfaceVariant = Color(0xFFB6C0BD),
                error = Color(0xFFF28B82),
                onError = Color(0xFF2B0B0A),
                outline = Color(0xFF3A4449),
                outlineVariant = Color(0xFF2D3539),
                surfaceContainerLowest = canvas,
                surfaceContainerLow = surface,
                surfaceContainer = Color(0xFF1B2124),
                surfaceContainerHigh = elevated,
                surfaceContainerHighest = Color(0xFF283035)
            )
        } else {
            lightColorScheme(
                primary = accentPreset.primary,
                onPrimary = Color.White,
                primaryContainer = accentPreset.primary.copy(alpha = 0.14f),
                onPrimaryContainer = Color(0xFF3E1806),
                secondary = Color(0xFF566067),
                onSecondary = Color.White,
                secondaryContainer = Color(0xFFEEEAE2),
                onSecondaryContainer = Color(0xFF1A1D1F),
                tertiary = BraveShieldGreen,
                onTertiary = Color.White,
                tertiaryContainer = Color(0xFFD7F0E5),
                onTertiaryContainer = Color(0xFF103828),
                background = Color(0xFFF7F4EE),
                onBackground = Color(0xFF1A1D1F),
                surface = Color(0xFFFFFDF9),
                onSurface = Color(0xFF1A1D1F),
                surfaceVariant = Color(0xFFEEEAE2),
                onSurfaceVariant = Color(0xFF566067),
                error = Color(0xFFB91C1C),
                onError = Color.White,
                outline = Color(0xFFB8B2A6),
                outlineVariant = Color(0xFFDAD5CB),
                surfaceContainerLowest = Color(0xFFFFFFFF),
                surfaceContainerLow = Color(0xFFFFFDF9),
                surfaceContainer = Color(0xFFF3EFE7),
                surfaceContainerHigh = Color(0xFFEEEAE2),
                surfaceContainerHighest = Color(0xFFE5E0D6)
            )
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        shapes = RabbitShapesScheme,
        typography = RabbitTypography,
        content = content
    )
}
