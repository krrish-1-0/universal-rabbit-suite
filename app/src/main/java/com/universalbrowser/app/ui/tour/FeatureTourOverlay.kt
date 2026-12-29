package com.universalbrowser.app.ui.tour

import android.content.Context
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.core.capability.CapabilityRegistry
import com.universalbrowser.app.ui.designsystem.BentoIconBadge
import com.universalbrowser.app.ui.theme.BraveShieldGreen
import com.universalbrowser.app.ui.theme.NeonCyan
import com.universalbrowser.app.ui.theme.NeonPink
import com.universalbrowser.app.ui.theme.NeonViolet

object FeatureTourPrefs {
    private const val PREFS_NAME = "rabbit_prefs"
    private const val KEY_ONBOARDING_V8 = "onboarding_v8_seen"

    fun isCompleted(context: Context): Boolean =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean(KEY_ONBOARDING_V8, false)

    fun markCompleted(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_ONBOARDING_V8, true).apply()
    }

    fun reset(context: Context) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit().putBoolean(KEY_ONBOARDING_V8, false).apply()
    }
}

private data class TourStep(
    val title: String,
    val badge: String,
    val description: String,
    val tip: String,
    val icon: ImageVector,
    val accent: Color
)

private val RabbitOsTourSteps: List<TourStep> = listOf(
    TourStep(
        title = "Browse Home & Shields",
        badge = "BROWSE",
        description = CapabilityRegistry.byId("browse.gecko")?.userSummary
            ?: "Search, tabs, private tabs, history, bookmarks, and find in page.",
        tip = "Tap the Shields pill at the top to toggle tracking protection and static ad cleanup (beta).",
        icon = Icons.Rounded.Explore,
        accent = NeonCyan
    ),
    TourStep(
        title = "Local Music, Video & Downloads",
        badge = "MEDIA LIBRARY",
        description = "Play local audio files with sleep timer controls, watch local videos or network streams in libVLC, and save supported downloads to Downloads/RabbitBrowser.",
        tip = "Audio and video permissions are requested separately only when you open each library.",
        icon = Icons.Rounded.LibraryMusic,
        accent = NeonPink
    ),
    TourStep(
        title = "Web Apps & Isolated Containers",
        badge = "APP SPACES",
        description = CapabilityRegistry.byId("apps.web_containers")?.userSummary
            ?: "Keep separate cookies and site storage for websites inside Rabbit (not native Android app cloning).",
        tip = "Pin your favorite web apps to your Android home screen or switch profiles anytime.",
        icon = Icons.Rounded.Apps,
        accent = NeonViolet
    ),
    TourStep(
        title = "Control Center & Verified Updates",
        badge = "CONTROL",
        description = "Manage Shields, HTTPS-Only mode, WireGuard tunnels, experimental browser proxy settings, themes, and in-app update downloads with Android installer confirmation.",
        tip = "No Rabbit account required. Local browsing data stays on this device; websites, proxies, and update checks connect directly to their servers.",
        icon = Icons.Rounded.Shield,
        accent = BraveShieldGreen
    )
)

@Composable
fun FeatureTourOverlay(
    visible: Boolean,
    onDismiss: () -> Unit,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentStep by remember { mutableIntStateOf(0) }
    val steps = RabbitOsTourSteps
    val totalSteps = steps.size

    LaunchedEffect(visible) {
        if (visible) currentStep = 0
    }

    val animatedProgress by animateFloatAsState(
        targetValue = (currentStep + 1).toFloat() / totalSteps,
        animationSpec = tween(240, easing = FastOutSlowInEasing),
        label = "onboardingProgress"
    )

    AnimatedVisibility(
        visible = visible,
        modifier = modifier.fillMaxSize(),
        enter = fadeIn(tween(200)),
        exit = fadeOut(tween(160))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.72f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                )
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(200)) + scaleIn(tween(220), initialScale = 0.94f),
                exit = fadeOut(tween(150)) + scaleOut(tween(150), targetScale = 0.96f)
            ) {
                val step = steps[currentStep]
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 420.dp),
                    shape = RoundedCornerShape(28.dp),
                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                    shadowElevation = 16.dp,
                    border = BorderStroke(
                        1.25.dp,
                        Brush.linearGradient(
                            listOf(
                                step.accent.copy(alpha = 0.7f),
                                Color.White.copy(alpha = 0.16f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
                            )
                        )
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = step.accent.copy(alpha = 0.18f)
                            ) {
                                Text(
                                    text = "RABBIT SUITE • ${currentStep + 1}/$totalSteps",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = step.accent,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            if (currentStep < totalSteps - 1) {
                                TextButton(onClick = onDismiss) {
                                    Text("Skip")
                                }
                            }
                        }

                        LinearProgressIndicator(
                            progress = { animatedProgress },
                            color = step.accent,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(999.dp)),
                            strokeCap = StrokeCap.Round
                        )

                        AnimatedContent(
                            targetState = currentStep,
                            transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(140)) },
                            label = "tourStepContent"
                        ) { index ->
                            val s = steps[index]
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    BentoIconBadge(icon = s.icon, tint = s.accent, size = 50.dp)
                                    Column {
                                        Text(
                                            text = s.badge,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = s.accent,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = s.title,
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                                Text(
                                    text = s.description,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = s.accent.copy(alpha = 0.10f),
                                    border = BorderStroke(1.dp, s.accent.copy(alpha = 0.25f))
                                ) {
                                    Text(
                                        text = s.tip,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (currentStep > 0) {
                                TextButton(onClick = { currentStep-- }) {
                                    Text("Back")
                                }
                            } else {
                                Spacer(Modifier.width(1.dp))
                            }

                            Button(
                                shape = RoundedCornerShape(16.dp),
                                onClick = {
                                    if (currentStep < totalSteps - 1) {
                                        currentStep++
                                    } else {
                                        onFinish()
                                    }
                                }
                            ) {
                                Text(if (currentStep < totalSteps - 1) "Next" else "Get Started")
                                Spacer(Modifier.width(6.dp))
                                Icon(
                                    imageVector = if (currentStep < totalSteps - 1) {
                                        Icons.AutoMirrored.Rounded.ArrowForward
                                    } else {
                                        Icons.Rounded.Check
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
