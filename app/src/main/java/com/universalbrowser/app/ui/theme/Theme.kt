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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universalbrowser.app.data.AccentPreset
import com.universalbrowser.app.data.ThemeMode

// v8.0 "Rabbit OS — Spatial Liquid Glass" semantic palette
val BraveOrange = Color(0xFFFF6B35)
val BravePurple = Color(0xFF8B5CF6)
val BravePrivateBar = Color(0xFF1A122B)
val BraveShieldGreen = Color(0xFF10B981)
val CardSurface = Color(0xFF101522)
val CardSurfaceRaised = Color(0xFF171E30)
val HairlineDark = Color(0xFF263047)
val TextMutedDark = Color(0xFFA7B4CC)
val TextFaintDark = Color(0xFF6B7894)
val NeonCyan = Color(0xFF38BDF8)
val NeonViolet = Color(0xFFA78BFA)
val NeonPink = Color(0xFFF472B6)
val NeonDeepVoid = Color(0xFF06080F)
val NeonCardSurface = CardSurface
val GlassSurface = Color(0xCC111726)
val GlassElevated = Color(0xE6182136)

object RabbitShapes {
    val pill = RoundedCornerShape(percent = 50)
    val field = RoundedCornerShape(26.dp)
    val card = RoundedCornerShape(22.dp)
    val tile = RoundedCornerShape(20.dp)
    val row = RoundedCornerShape(16.dp)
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
    titleLarge = BaseTypography.titleLarge.copy(fontSize = 19.sp, lineHeight = 25.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.2).sp),
    titleMedium = BaseTypography.titleMedium.copy(fontSize = 16.sp, lineHeight = 22.sp, fontWeight = FontWeight.SemiBold),
    titleSmall = BaseTypography.titleSmall.copy(fontSize = 14.sp, lineHeight = 19.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = BaseTypography.bodyLarge.copy(fontSize = 15.sp, lineHeight = 22.sp),
    bodyMedium = BaseTypography.bodyMedium.copy(fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = BaseTypography.bodySmall.copy(fontSize = 12.5.sp, lineHeight = 18.sp),
    labelLarge = BaseTypography.labelLarge.copy(fontSize = 13.sp, lineHeight = 16.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.2.sp),
    labelMedium = BaseTypography.labelMedium.copy(fontSize = 11.5.sp, lineHeight = 15.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.2.sp),
    labelSmall = BaseTypography.labelSmall.copy(fontSize = 10.5.sp, lineHeight = 14.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.3.sp)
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
            NeonViolet.copy(alpha = a),
            NeonCyan.copy(alpha = a),
            NeonPink.copy(alpha = a * 0.85f)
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
            Color.White.copy(alpha = (0.28f * alpha).coerceIn(0.06f, 0.35f)),
            tone.copy(alpha = (0.65f * alpha).coerceIn(0.10f, 0.55f)),
            Color.White.copy(alpha = (0.10f * alpha).coerceIn(0.03f, 0.18f))
        )
    )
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
            val brandDark = if (accentPreset == AccentPreset.BRAVE_EMBER) Color(0xFFFF7A45) else accentPreset.secondary
            val canvas = if (isAmoled) Color(0xFF000000) else Color(0xFF06080F)
            val surface = if (isAmoled) Color(0xFF080A10) else Color(0xFF0F1422)
            val elevated = if (isAmoled) Color(0xFF121622) else Color(0xFF171F33)
            darkColorScheme(
                primary = brandDark,
                onPrimary = Color(0xFF0D0806),
                primaryContainer = brandDark.copy(alpha = 0.22f),
                onPrimaryContainer = Color(0xFFFFEDE4),
                secondary = Color(0xFF93C5FD),
                onSecondary = Color(0xFF061120),
                secondaryContainer = Color(0xFF162038),
                onSecondaryContainer = Color(0xFFE6EEFF),
                tertiary = Color(0xFF34D399),
                onTertiary = Color(0xFF052419),
                tertiaryContainer = Color(0xFF103326),
                onTertiaryContainer = Color(0xFFD1FAE5),
                background = canvas,
                onBackground = Color(0xFFF3F6FC),
                surface = surface,
                onSurface = Color(0xFFF3F6FC),
                surfaceVariant = elevated,
                onSurfaceVariant = Color(0xFFA7B4CC),
                error = Color(0xFFFF6B7A),
                onError = Color(0xFF2B080D),
                outline = Color(0xFF33415E),
                outlineVariant = Color(0xFF222C42),
                surfaceContainerLowest = canvas,
                surfaceContainerLow = surface,
                surfaceContainer = Color(0xFF131A2B),
                surfaceContainerHigh = elevated,
                surfaceContainerHighest = Color(0xFF202A42)
            )
        } else {
            lightColorScheme(
                primary = accentPreset.primary,
                onPrimary = Color.White,
                primaryContainer = accentPreset.primary.copy(alpha = 0.14f),
                onPrimaryContainer = Color(0xFF2F1105),
                secondary = Color(0xFF4F46E5),
                onSecondary = Color.White,
                secondaryContainer = Color(0xFFE8EAFF),
                onSecondaryContainer = Color(0xFF151240),
                tertiary = BraveShieldGreen,
                onTertiary = Color.White,
                tertiaryContainer = Color(0xFFD1FAE5),
                onTertiaryContainer = Color(0xFF064E3B),
                background = Color(0xFFF3F6FB),
                onBackground = Color(0xFF0F172A),
                surface = Color(0xFFFFFFFF),
                onSurface = Color(0xFF0F172A),
                surfaceVariant = Color(0xFFE7ECF5),
                onSurfaceVariant = Color(0xFF475569),
                error = Color(0xFFDC2626),
                onError = Color.White,
                outline = Color(0xFF94A3B8),
                outlineVariant = Color(0xFFD5DEEC),
                surfaceContainerLowest = Color(0xFFFFFFFF),
                surfaceContainerLow = Color(0xFFF8FAFD),
                surfaceContainer = Color(0xFFEEF2F8),
                surfaceContainerHigh = Color(0xFFE5ECF6),
                surfaceContainerHighest = Color(0xFFDCE4F0)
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
