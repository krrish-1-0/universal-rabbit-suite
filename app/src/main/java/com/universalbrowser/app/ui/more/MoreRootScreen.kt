package com.universalbrowser.app.ui.more

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NoteAlt
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material.icons.rounded.VpnKey
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.universalbrowser.app.BuildConfig
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.capability.CapabilityRegistry
import com.universalbrowser.app.core.capability.CapabilityStatus
import com.universalbrowser.app.core.permissions.MediaAccessLevel
import com.universalbrowser.app.core.permissions.PermissionManager
import com.universalbrowser.app.ui.designsystem.BentoIconBadge
import com.universalbrowser.app.ui.designsystem.ConfirmDialog
import com.universalbrowser.app.ui.designsystem.ExplanationRow
import com.universalbrowser.app.ui.designsystem.InfoBanner
import com.universalbrowser.app.ui.designsystem.RabbitInfoCard
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.designsystem.SectionHeader
import com.universalbrowser.app.ui.designsystem.StatusBadge
import com.universalbrowser.app.ui.designsystem.StatusLedDot
import com.universalbrowser.app.ui.theme.BraveShieldGreen
import com.universalbrowser.app.ui.theme.NeonCyan
import com.universalbrowser.app.ui.theme.NeonViolet
import com.universalbrowser.app.ui.theme.ObsidianGlassBorderBrush
import java.util.Locale

private enum class MoreSubpage {
    OVERVIEW,
    PRIVACY_DATA,
    PERMISSIONS,
    ABOUT
}

@Composable
fun MoreRootScreen(
    uiState: BrowserUiState,
    onOpenProxySheet: () -> Unit,
    onOpenQuickNotes: () -> Unit,
    onOpenAppearanceSheet: () -> Unit,
    onOpenSearchEngineSheet: () -> Unit,
    onToggleShield: (Boolean) -> Unit,
    onToggleHttpsOnly: (Boolean) -> Unit,
    onResetPrivacyStats: () -> Unit,
    onClearBrowsingData: () -> Unit,
    onReplayOnboarding: () -> Unit,
    onCheckUpdates: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var subpage by remember { mutableStateOf(MoreSubpage.OVERVIEW) }
    var showClearDataConfirm by remember { mutableStateOf(false) }
    var showResetStatsConfirm by remember { mutableStateOf(false) }

    val reduceMotion = uiState.appearanceConfig.reduceMotion
    val primary = MaterialTheme.colorScheme.primary
    val shortVersion = remember {
        val base = BuildConfig.VERSION_NAME.substringBefore('-')
        val parts = base.split('.')
        if (parts.size >= 2) "v${parts[0]}.${parts[1]}" else "v$base"
    }

    AnimatedContent(
        targetState = subpage,
        transitionSpec = {
            if (reduceMotion) {
                fadeIn(tween(1)) togetherWith fadeOut(tween(1))
            } else {
                val forward = targetState != MoreSubpage.OVERVIEW
                (fadeIn(tween(200)) + slideInHorizontally(tween(220)) { if (forward) it / 10 else -it / 10 }) togetherWith
                    (fadeOut(tween(150)) + slideOutHorizontally(tween(180)) { if (forward) -it / 10 else it / 10 })
            }
        },
        label = "moreSubpageTransition"
    ) { currentSubpage ->
        when (currentSubpage) {
            MoreSubpage.OVERVIEW -> {
                LazyColumn(
                    modifier = modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Control Center",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                border = BorderStroke(1.dp, ObsidianGlassBorderBrush())
                            ) {
                                Text(
                                    text = shortVersion,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    // Universal Shield Hero Ring Card (Reference Screen 08)
                    item {
                        val ringAccent = if (uiState.shieldEnabled) primary else MaterialTheme.colorScheme.outline
                        RabbitPressCard(
                            onClick = { onToggleShield(!uiState.shieldEnabled) },
                            reduceMotion = reduceMotion,
                            selected = uiState.shieldEnabled,
                            accentBorderColor = if (uiState.shieldEnabled) primary else null,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Box(
                                    modifier = Modifier.size(68.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        drawCircle(
                                            color = ringAccent.copy(alpha = 0.14f),
                                            radius = size.minDimension / 2f
                                        )
                                        drawCircle(
                                            color = ringAccent,
                                            radius = (size.minDimension / 2f) - 4.dp.toPx(),
                                            style = Stroke(width = 4.5.dp.toPx(), cap = StrokeCap.Round)
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.Rounded.Shield,
                                        contentDescription = null,
                                        tint = ringAccent,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = if (uiState.shieldEnabled) "Protected" else "Shield Paused",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (uiState.shieldEnabled) {
                                            "${uiState.privacyStats.totalTrackersBlocked} trackers blocked • Tap to toggle"
                                        } else {
                                            "Tap to enable tracker & ad blocking"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }

                    // 2-Column Flagship Quick-Toggle Bento Row (Shields & HTTPS-Only with glowing LEDs)
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ControlToggleTile(
                                title = "Shields",
                                status = if (uiState.shieldEnabled) "ACTIVE" else "OFF",
                                icon = Icons.Rounded.Shield,
                                active = uiState.shieldEnabled,
                                accent = primary,
                                reduceMotion = reduceMotion,
                                onClick = { onToggleShield(!uiState.shieldEnabled) },
                                modifier = Modifier.weight(1f)
                            )
                            ControlToggleTile(
                                title = "HTTPS-Only",
                                status = if (uiState.httpsOnlyEnabled) "ENFORCED" else "OFF",
                                icon = Icons.Rounded.Lock,
                                active = uiState.httpsOnlyEnabled,
                                accent = NeonCyan,
                                reduceMotion = reduceMotion,
                                onClick = { onToggleHttpsOnly(!uiState.httpsOnlyEnabled) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // Unified Flagship Settings Stack
                    item {
                        MoreRowCard(
                            icon = Icons.Rounded.SystemUpdate,
                            tint = primary,
                            title = "Check for Updates",
                            subtitle = "Installed: v${BuildConfig.VERSION_NAME} (build ${BuildConfig.VERSION_CODE})",
                            reduceMotion = reduceMotion,
                            onClick = onCheckUpdates
                        )
                    }

                    item {
                        val proxySummary = if (uiState.proxyConfig.enabled && uiState.proxyConfig.host.isNotBlank()) {
                            "Proxy on • ${uiState.proxyConfig.normalizedType().uppercase(Locale.ROOT)}"
                        } else {
                            "Proxy off"
                        }
                        val wgSummary = if (uiState.wireGuardStatus.isUp) "WireGuard on" else "WireGuard off"
                        MoreRowCard(
                            icon = Icons.Rounded.VpnKey,
                            tint = NeonViolet,
                            title = "Network & Proxy",
                            subtitle = "$proxySummary • $wgSummary",
                            reduceMotion = reduceMotion,
                            onClick = onOpenProxySheet
                        )
                    }

                    item {
                        MoreRowCard(
                            icon = Icons.Rounded.Palette,
                            tint = primary,
                            title = "Theme Studio",
                            subtitle = "${uiState.appearanceConfig.themeMode.displayName} • ${uiState.appearanceConfig.accentPreset.displayName}",
                            reduceMotion = reduceMotion,
                            onClick = onOpenAppearanceSheet
                        )
                    }

                    item {
                        MoreRowCard(
                            icon = Icons.Rounded.NoteAlt,
                            tint = NeonCyan,
                            title = "Quick Notes",
                            subtitle = "Local scratchpad for links and snippets",
                            reduceMotion = reduceMotion,
                            onClick = onOpenQuickNotes
                        )
                    }

                    item {
                        MoreRowCard(
                            icon = Icons.Rounded.Search,
                            tint = BraveShieldGreen,
                            title = "Search Engine",
                            subtitle = "Default: ${uiState.searchEngine.displayName}",
                            reduceMotion = reduceMotion,
                            onClick = onOpenSearchEngineSheet
                        )
                    }

                    item { SectionHeader("Privacy & System") }
                    item {
                        MoreRowCard(
                            icon = Icons.Rounded.Shield,
                            tint = BraveShieldGreen,
                            title = "Privacy & Data",
                            subtitle = "Trackers blocked: ${uiState.privacyStats.totalTrackersBlocked} • Clear browsing data",
                            reduceMotion = reduceMotion,
                            onClick = { subpage = MoreSubpage.PRIVACY_DATA }
                        )
                    }
                    item {
                        MoreRowCard(
                            icon = Icons.Rounded.Security,
                            tint = NeonViolet,
                            title = "Permissions & Transparency",
                            subtitle = "Review device permissions and local storage",
                            reduceMotion = reduceMotion,
                            onClick = { subpage = MoreSubpage.PERMISSIONS }
                        )
                    }
                    item {
                        MoreRowCard(
                            icon = Icons.Rounded.Info,
                            tint = MaterialTheme.colorScheme.secondary,
                            title = "About Rabbit OS",
                            subtitle = "v${BuildConfig.VERSION_NAME} • Feature status & tour",
                            reduceMotion = reduceMotion,
                            onClick = { subpage = MoreSubpage.ABOUT }
                        )
                    }
                }
            }

            MoreSubpage.PRIVACY_DATA -> {
                LazyColumn(
                    modifier = modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item { SubpageHeader("Privacy & Data") { subpage = MoreSubpage.OVERVIEW } }
                    item {
                        ExplanationRow(
                            title = "Tracking protection & ad cleanup",
                            subtitle = "Gecko content blocking plus static ad filters.",
                            checked = uiState.shieldEnabled,
                            onCheckedChange = onToggleShield,
                            badge = CapabilityStatus.BETA
                        )
                    }
                    item {
                        ExplanationRow(
                            title = "HTTPS-only mode",
                            subtitle = "Upgrades connections to encrypted HTTPS whenever available.",
                            checked = uiState.httpsOnlyEnabled,
                            onCheckedChange = onToggleHttpsOnly,
                            badge = CapabilityStatus.BETA
                        )
                    }
                    item { HorizontalDivider() }
                    item {
                        SectionHeader("Local Privacy Statistics")
                        InfoBanner(
                            text = "Requests blocked: ${uiState.privacyStats.totalTrackersBlocked} (stored only on this device). Estimated data saved: ${String.format(Locale.US, "%.1f", uiState.privacyStats.estimatedDataSavedMb)} MB."
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = { showResetStatsConfirm = true },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Reset statistics only")
                        }
                    }
                    item { HorizontalDivider() }
                    item {
                        SectionHeader("Clear Browsing Data")
                        Text(
                            text = "Clears browsing history, cookies, site storage, and cache inside Rabbit. Downloaded files and Quick Notes stay safe.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Button(
                            onClick = { showClearDataConfirm = true },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Rounded.DeleteForever, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Clear browsing data")
                        }
                    }
                }
            }

            MoreSubpage.PERMISSIONS -> {
                val notifGranted = PermissionManager.hasNotificationPermission(context)
                val audioGranted = PermissionManager.hasAudioReadAccess(context)
                val videoLevel = PermissionManager.videoAccessLevel(context)
                val videoStatusText = when (videoLevel) {
                    MediaAccessLevel.FULL -> "Full access"
                    MediaAccessLevel.PARTIAL -> "Selected videos"
                    MediaAccessLevel.DENIED -> "Not granted"
                }
                LazyColumn(
                    modifier = modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item { SubpageHeader("Permissions & Transparency") { subpage = MoreSubpage.OVERVIEW } }
                    item {
                        InfoBanner(
                            text = "Local tabs, history, bookmarks, Quick Notes, and themes stay on this device. Websites, proxies, and update checks connect directly to their external servers."
                        )
                    }
                    item {
                        PermissionStatusCard(
                            title = "Notifications",
                            status = if (notifGranted) "Granted" else "Not granted",
                            reason = "Used for download progress and background media controls."
                        )
                    }
                    item {
                        PermissionStatusCard(
                            title = "Local audio access",
                            status = if (audioGranted) "Granted" else "Not granted",
                            reason = "Requested separately only when scanning local music in Library."
                        )
                    }
                    item {
                        PermissionStatusCard(
                            title = "Local video access",
                            status = videoStatusText,
                            reason = "Requested separately for local videos; supports Android 14+ selected-video access."
                        )
                    }
                    item {
                        PermissionStatusCard(
                            title = "Downloads storage",
                            status = "Downloads/RabbitBrowser",
                            reason = "Completed downloads are published through Android MediaStore to Downloads/RabbitBrowser."
                        )
                    }
                    item {
                        Button(
                            onClick = { PermissionManager.openAppSettings(context) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Open Android app settings")
                        }
                    }
                }
            }

            MoreSubpage.ABOUT -> {
                LazyColumn(
                    modifier = modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item { SubpageHeader("About Rabbit OS") { subpage = MoreSubpage.OVERVIEW } }
                    item {
                        RabbitPressCard(
                            onClick = onCheckUpdates,
                            reduceMotion = reduceMotion,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("Universal Rabbit Suite", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold)
                                Text("Version ${BuildConfig.VERSION_NAME} (build ${BuildConfig.VERSION_CODE})", style = MaterialTheme.typography.bodySmall)
                                Text(
                                    "GeckoView browser • libVLC 4K cinema • Offline Music Studio • App Containers",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(Modifier.height(6.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = onCheckUpdates, shape = RoundedCornerShape(14.dp)) {
                                        Text("Check for updates")
                                    }
                                    TextButton(onClick = onReplayOnboarding) {
                                        Text("Replay tour")
                                    }
                                }
                            }
                        }
                    }
                    item { SectionHeader("Feature Status Ledger") }
                    items(CapabilityRegistry.all, key = { it.id }) { cap ->
                        RabbitInfoCard(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(cap.label, fontWeight = FontWeight.Bold)
                                    StatusBadge(cap.status)
                                }
                                Text(cap.userSummary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                cap.limitation?.let { lim ->
                                    Text(lim, style = MaterialTheme.typography.labelSmall, color = primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showResetStatsConfirm) {
        ConfirmDialog(
            title = "Reset privacy statistics?",
            message = "Resets only local blocked-request counters. Your history, bookmarks, and cookies stay untouched.",
            confirmLabel = "Reset stats",
            onConfirm = {
                onResetPrivacyStats()
                showResetStatsConfirm = false
            },
            onDismiss = { showResetStatsConfirm = false }
        )
    }

    if (showClearDataConfirm) {
        ConfirmDialog(
            title = "Clear browsing data?",
            message = "Removes browsing history, cookies, site storage, and cache. Downloads and Quick Notes are kept.",
            confirmLabel = "Clear data",
            isDestructive = true,
            onConfirm = {
                onClearBrowsingData()
                showClearDataConfirm = false
            },
            onDismiss = { showClearDataConfirm = false }
        )
    }
}

@Composable
private fun ControlToggleTile(
    title: String,
    status: String,
    icon: ImageVector,
    active: Boolean,
    accent: Color,
    reduceMotion: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    RabbitPressCard(
        onClick = onClick,
        reduceMotion = reduceMotion,
        selected = active,
        accentBorderColor = if (active) accent else null,
        shape = RoundedCornerShape(22.dp),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    if (active && isDark) {
                        Brush.verticalGradient(
                            listOf(
                                accent.copy(alpha = 0.14f),
                                Color.Transparent
                            )
                        )
                    } else {
                        Brush.verticalGradient(listOf(Color.Transparent, Color.Transparent))
                    }
                )
                .padding(14.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    BentoIconBadge(
                        icon = icon,
                        tint = if (active) accent else MaterialTheme.colorScheme.onSurfaceVariant,
                        size = 40.dp
                    )
                    StatusLedDot(
                        color = accent,
                        active = active,
                        size = 6.5.dp
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Text(
                        text = status,
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.7.sp),
                        fontWeight = FontWeight.Bold,
                        color = if (active) accent else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun SubpageHeader(
    title: String,
    onBack: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
        }
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun MoreRowCard(
    icon: ImageVector,
    tint: Color,
    title: String,
    subtitle: String,
    reduceMotion: Boolean,
    onClick: () -> Unit
) {
    RabbitPressCard(
        onClick = onClick,
        reduceMotion = reduceMotion,
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BentoIconBadge(icon = icon, tint = tint, size = 38.dp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun PermissionStatusCard(
    title: String,
    status: String,
    reason: String
) {
    RabbitInfoCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = status,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Text(reason, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
