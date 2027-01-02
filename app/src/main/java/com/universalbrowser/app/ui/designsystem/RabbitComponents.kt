package com.universalbrowser.app.ui.designsystem

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.core.capability.CapabilityStatus
import com.universalbrowser.app.ui.theme.ObsidianGlassBorderBrush
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun RabbitPressCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(22.dp),
    selected: Boolean = false,
    reduceMotion: Boolean = false,
    accentBorderColor: Color? = null,
    containerColor: Color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f),
    content: @Composable ColumnScope.() -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && !reduceMotion) 0.968f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "pressCardScale"
    )
    val animatedBg by animateColorAsState(
        targetValue = if (selected) {
            (accentBorderColor ?: MaterialTheme.colorScheme.primary).copy(alpha = if (isDark) 0.14f else 0.10f)
        } else {
            containerColor
        },
        animationSpec = tween(220),
        label = "pressCardBg"
    )
    val borderBrush = when {
        accentBorderColor != null -> ObsidianGlassBorderBrush(tint = accentBorderColor, strong = selected)
        selected -> ObsidianGlassBorderBrush(tint = MaterialTheme.colorScheme.primary, strong = true)
        isDark -> ObsidianGlassBorderBrush(tint = null, strong = false)
        else -> Brush.verticalGradient(
            listOf(
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f),
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
            )
        )
    }

    Surface(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .semantics { this.selected = selected }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick
            ),
        shape = shape,
        color = animatedBg,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, borderBrush)
    ) {
        Column(content = content)
    }
}

@Composable
fun RabbitInfoCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(22.dp),
    accentBorderColor: Color? = null,
    containerColor: Color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f),
    content: @Composable ColumnScope.() -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val borderBrush = when {
        accentBorderColor != null -> ObsidianGlassBorderBrush(tint = accentBorderColor, strong = false)
        isDark -> ObsidianGlassBorderBrush(tint = null, strong = false)
        else -> Brush.verticalGradient(
            listOf(
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f),
                MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
            )
        )
    }
    Surface(
        modifier = modifier,
        shape = shape,
        color = containerColor,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(1.dp, borderBrush)
    ) {
        Column(content = content)
    }
}

@Composable
fun StatusLedDot(
    color: Color,
    active: Boolean = true,
    size: Dp = 8.dp,
    modifier: Modifier = Modifier
) {
    val inactiveDotColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.30f)
    Canvas(modifier = modifier.size(size * 2.4f)) {
        val center = Offset(this.size.width / 2f, this.size.height / 2f)
        val dotRadius = size.toPx() / 2f
        if (active) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        color.copy(alpha = 0.55f),
                        color.copy(alpha = 0.14f),
                        Color.Transparent
                    ),
                    center = center,
                    radius = dotRadius * 2.4f
                ),
                radius = dotRadius * 2.4f,
                center = center
            )
            drawCircle(
                color = color,
                radius = dotRadius,
                center = center
            )
            drawCircle(
                color = Color.White.copy(alpha = 0.65f),
                radius = dotRadius * 0.36f,
                center = Offset(center.x - dotRadius * 0.22f, center.y - dotRadius * 0.22f)
            )
        } else {
            drawCircle(
                color = inactiveDotColor,
                radius = dotRadius * 0.85f,
                center = center
            )
        }
    }
}

@Composable
fun GlowingVinylDisc(
    accentColor: Color = MaterialTheme.colorScheme.primary,
    isSpinning: Boolean = false,
    reduceMotion: Boolean = false,
    size: Dp = 176.dp,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "vinylHero")
    val haloPulse by transition.animateFloat(
        initialValue = 0.88f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(
            animation = tween(3200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "vinylHalo"
    )
    val spinAngle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "vinylSpin"
    )
    val activeHalo = if (reduceMotion) 0.96f else haloPulse
    val activeAngle = if (isSpinning && !reduceMotion) spinAngle else 0f

    Canvas(modifier = modifier.size(size)) {
        val c = Offset(this.size.width / 2f, this.size.height / 2f)
        val discRadius = this.size.minDimension * 0.35f
        val haloRadius = this.size.minDimension * 0.50f * activeHalo

        // Warm radial ambient halo behind the vinyl
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    accentColor.copy(alpha = 0.48f),
                    accentColor.copy(alpha = 0.20f),
                    Color.Transparent
                ),
                center = c,
                radius = haloRadius
            ),
            radius = haloRadius,
            center = c
        )

        // Outer glass rim
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(
                    Color(0xFFFFD8B8).copy(alpha = 0.72f),
                    accentColor.copy(alpha = 0.55f),
                    Color(0xFF4A2A1A).copy(alpha = 0.80f),
                    Color(0xFFFFC599).copy(alpha = 0.65f)
                ),
                start = Offset(c.x - discRadius, c.y - discRadius),
                end = Offset(c.x + discRadius, c.y + discRadius)
            ),
            radius = discRadius,
            center = c
        )

        // Brushed bronze-metallic vinyl body
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFF7D5944),
                    Color(0xFF473328),
                    Color(0xFF281E18),
                    Color(0xFF5A3B2A)
                ),
                center = c,
                radius = discRadius * 0.96f
            ),
            radius = discRadius * 0.96f,
            center = c
        )

        // Specular diagonal sheen (rotates subtly when spinning)
        val rad = (activeAngle - 35f) * (PI / 180.0)
        val dx = (cos(rad) * discRadius * 0.85f).toFloat()
        val dy = (sin(rad) * discRadius * 0.85f).toFloat()
        drawCircle(
            brush = Brush.linearGradient(
                colors = listOf(
                    Color.Transparent,
                    Color.White.copy(alpha = 0.24f),
                    Color.Transparent,
                    Color.White.copy(alpha = 0.14f),
                    Color.Transparent
                ),
                start = Offset(c.x - dx, c.y - dy),
                end = Offset(c.x + dx, c.y + dy)
            ),
            radius = discRadius * 0.94f,
            center = c
        )

        // Fine concentric vinyl grooves
        val grooveFractions = listOf(0.84f, 0.75f, 0.66f, 0.57f, 0.48f)
        grooveFractions.forEachIndexed { idx, frac ->
            drawCircle(
                color = Color.White.copy(alpha = if (idx % 2 == 0) 0.16f else 0.08f),
                radius = discRadius * frac,
                center = c,
                style = Stroke(width = 1.2f)
            )
        }

        // Inner metallic hub ring
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFFE7CFC0),
                    Color(0xFF9C7B68),
                    Color(0xFF4E3A2F)
                ),
                center = c,
                radius = discRadius * 0.32f
            ),
            radius = discRadius * 0.32f,
            center = c
        )

        // Crisp center spindle hole
        drawCircle(
            color = Color(0xFF14100E),
            radius = discRadius * 0.11f,
            center = c
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.35f),
            radius = discRadius * 0.11f,
            center = c,
            style = Stroke(width = 1.2f)
        )
    }
}

@Composable
fun GlassSegmentedControl(
    items: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
    reduceMotion: Boolean = false
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val trackColor = if (isDark) Color(0xFF131317).copy(alpha = 0.92f) else MaterialTheme.colorScheme.surfaceContainerHigh
    val activePillColor = if (isDark) Color(0xFF2A2A32) else MaterialTheme.colorScheme.surface

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(999.dp),
        color = trackColor,
        contentColor = MaterialTheme.colorScheme.onSurface,
        border = BorderStroke(
            1.dp,
            if (isDark) ObsidianGlassBorderBrush() else Brush.verticalGradient(
                listOf(MaterialTheme.colorScheme.outlineVariant, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            )
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, label ->
                val isSelected = index == selectedIndex
                val bgColor by animateColorAsState(
                    targetValue = if (isSelected) activePillColor else Color.Transparent,
                    animationSpec = tween(if (reduceMotion) 1 else 220),
                    label = "segBg_$index"
                )
                val fgColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                    animationSpec = tween(if (reduceMotion) 1 else 200),
                    label = "segFg_$index"
                )
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .semantics { this.selected = isSelected }
                        .clickable(role = Role.Tab) { onSelect(index) },
                    shape = RoundedCornerShape(999.dp),
                    color = bgColor,
                    contentColor = fgColor,
                    border = if (isSelected && isDark) {
                        BorderStroke(
                            0.8.dp,
                            Brush.verticalGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.18f),
                                    Color.White.copy(alpha = 0.04f)
                                )
                            )
                        )
                    } else null
                ) {
                    Box(
                        modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            color = fgColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BentoIconBadge(
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 42.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(13.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        tint.copy(alpha = 0.24f),
                        tint.copy(alpha = 0.09f)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(size * 0.50f)
        )
    }
}

@Composable
fun PulsingEqualizerBars(
    isPlaying: Boolean,
    color: Color = MaterialTheme.colorScheme.primary,
    reduceMotion: Boolean = false,
    modifier: Modifier = Modifier
) {
    val barHeights = if (isPlaying && !reduceMotion) {
        val transition = rememberInfiniteTransition(label = "eqBars")
        val h1 by transition.animateFloat(
            initialValue = 0.25f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(360, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bar1"
        )
        val h2 by transition.animateFloat(
            initialValue = 0.95f,
            targetValue = 0.28f,
            animationSpec = infiniteRepeatable(
                animation = tween(440, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bar2"
        )
        val h3 by transition.animateFloat(
            initialValue = 0.35f,
            targetValue = 0.92f,
            animationSpec = infiniteRepeatable(
                animation = tween(300, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bar3"
        )
        listOf(h1, h2, h3)
    } else if (isPlaying) {
        listOf(0.55f, 0.9f, 0.45f)
    } else {
        listOf(0.28f, 0.28f, 0.28f)
    }

    Row(
        modifier = modifier.height(16.dp),
        horizontalArrangement = Arrangement.spacedBy(2.5.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        barHeights.forEach { fraction ->
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height((16f * fraction).dp.coerceAtLeast(4.dp))
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@Composable
fun AnimatedLoadingBar(
    progress: Float,
    accentColor: Color = MaterialTheme.colorScheme.primary,
    height: Dp = 3.dp,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(200, easing = FastOutSlowInEasing),
        label = "browserProgress"
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedProgress)
                .height(height)
                .clip(RoundedCornerShape(topEnd = 999.dp, bottomEnd = 999.dp))
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            accentColor.copy(alpha = 0.65f),
                            accentColor,
                            Color(0xFFFFB27A)
                        )
                    )
                )
        )
    }
}

@Composable
fun StatusBadge(
    status: CapabilityStatus,
    modifier: Modifier = Modifier
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val (bg, fg) = when (status) {
        CapabilityStatus.STABLE -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        CapabilityStatus.BETA -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        CapabilityStatus.EXPERIMENTAL -> if (isDark) Color(0xFF2D1E10) to Color(0xFFFFBD73) else Color(0xFFFFEDD5) to Color(0xFF9A3412)
        CapabilityStatus.PERMISSION_REQUIRED -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        CapabilityStatus.UNAVAILABLE -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = bg
    ) {
        Text(
            text = status.badgeLabel,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontWeight = FontWeight.Bold,
        modifier = modifier.padding(top = 10.dp, bottom = 4.dp, start = 4.dp).semantics { heading() }
    )
}

@Composable
fun ExplanationRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    badge: CapabilityStatus? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold
                )
                if (badge != null) {
                    StatusBadge(status = badge)
                }
            }
            Spacer(Modifier.height(2.dp))
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Spacer(Modifier.width(12.dp))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun EmptyState(
    icon: ImageVector,
    title: String,
    message: String,
    primaryLabel: String? = null,
    onPrimaryClick: (() -> Unit)? = null,
    secondaryLabel: String? = null,
    onSecondaryClick: (() -> Unit)? = null,
    heroContent: (@Composable () -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (heroContent != null) {
                heroContent()
            } else {
                BentoIconBadge(
                    icon = icon,
                    tint = primary,
                    size = 68.dp
                )
            }
            Spacer(Modifier.height(2.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 12.dp)
            )
            if (primaryLabel != null && onPrimaryClick != null) {
                Spacer(Modifier.height(6.dp))
                Button(
                    onClick = onPrimaryClick,
                    shape = RoundedCornerShape(999.dp),
                    contentPadding = PaddingValues(horizontal = 32.dp, vertical = 13.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.shadow(
                        elevation = 14.dp,
                        shape = RoundedCornerShape(999.dp),
                        ambientColor = primary.copy(alpha = 0.55f),
                        spotColor = primary.copy(alpha = 0.65f)
                    )
                ) {
                    Text(
                        text = primaryLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (secondaryLabel != null && onSecondaryClick != null) {
                    TextButton(onClick = onSecondaryClick) {
                        Text(
                            text = secondaryLabel,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ConfirmDialog(
    title: String,
    message: String,
    confirmLabel: String,
    isDestructive: Boolean = false,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, fontWeight = FontWeight.Bold) },
        text = { Text(message, style = MaterialTheme.typography.bodyMedium) },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = if (isDestructive) {
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                } else {
                    ButtonDefaults.buttonColors()
                }
            ) {
                Text(confirmLabel)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
fun InfoBanner(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, ObsidianGlassBorderBrush())
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(12.dp)
        )
    }
}
