package com.universalbrowser.app.ui.more

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.BuildConfig
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.capability.CapabilityRegistry
import com.universalbrowser.app.core.capability.CapabilityStatus
import com.universalbrowser.app.core.permissions.PermissionManager
import com.universalbrowser.app.ui.designsystem.BentoIconBadge
import com.universalbrowser.app.ui.designsystem.ConfirmDialog
import com.universalbrowser.app.ui.designsystem.ExplanationRow
import com.universalbrowser.app.ui.designsystem.InfoBanner
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.designsystem.SectionHeader
import com.universalbrowser.app.ui.designsystem.StatusBadge
import com.universalbrowser.app.ui.theme.BraveShieldGreen
import com.universalbrowser.app.ui.theme.NeonCyan
import com.universalbrowser.app.ui.theme.NeonViolet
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
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "Control Center",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "Shields, network, theme & live updates",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = primary.copy(alpha = 0.16f)
                            ) {
                                Text(
                                    text = "v${BuildConfig.VERSION_NAME}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    // 2-Column Instant Toggle Bento Row (Shields & HTTPS-Only)
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ControlToggleTile(
                                title = "Shields",
                                status = if (uiState.shieldEnabled) "Active" else "Off",
                                icon = Icons.Rounded.Shield,
                                active = uiState.shieldEnabled,
                                accent = BraveShieldGreen,
                                reduceMotion = reduceMotion,
                                onClick = { onToggleShield(!uiState.shieldEnabled) },
                                modifier = Modifier.weight(1f)
                            )
                            ControlToggleTile(
                                title = "HTTPS-Only",
                                status = if (uiState.httpsOnlyEnabled) "Enforced" else "Off",
                                icon = Icons.Rounded.Lock,
                                active = uiState.httpsOnlyEnabled,
                                accent = NeonCyan,
                                reduceMotion = reduceMotion,
                                onClick = { onToggleHttpsOnly(!uiState.httpsOnlyEnabled) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // Prominent Auto-Update Banner
                    item {
                        RabbitPressCard(
                            onClick = onCheckUpdates,
                            reduceMotion = reduceMotion,
                            selected = true,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(
                                                primary.copy(alpha = 0.22f),
                                                NeonViolet.copy(alpha = 0.14f)
                                            )
                                        )
                                    )
                                    .padding(14.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    BentoIconBadge(icon = Icons.Rounded.SystemUpdate, tint = primary, size = 42.dp)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Check for Updates",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "Installed: v${BuildConfig.VERSION_NAME} (build ${BuildConfig.VERSION_CODE}) • Force-update enabled",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                        contentDescription = null,
                                        tint = primary
                                    )
                                }
                            }
                        }
                    }

                    // Network & Proxy Glass Card
                    item {
                        val proxySummary = if (uiState.proxyConfig.enabled && uiState.proxyConfig.host.isNotBlank()) {
                            "Proxy on • ${uiState.proxyConfig.normalizedType().uppercase(Locale.ROOT)} ${uiState.proxyConfig.host}:${uiState.proxyConfig.port}"
                        } else {
                            "Proxy off"
                        }
                        val wgSummary = if (uiState.wireGuardStatus.isUp) "WireGuard tunnel active" else "WireGuard off"
                        RabbitPressCard(
                            onClick = onOpenProxySheet,
                            reduceMotion = reduceMotion,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        BentoIconBadge(icon = Icons.Rounded.VpnKey, tint = NeonViolet, size = 36.dp)
                                        Text("Network & Proxy", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    }
                                    StatusBadge(CapabilityStatus.EXPERIMENTAL)
                                }
                                Text(
                                    text = "$proxySummary  •  $wgSummary",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    item { SectionHeader("Workspace & Personalization") }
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
                val mediaGranted = PermissionManager.hasMediaPermissions(context)
                LazyColumn(
                    modifier = modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item { SubpageHeader("Permissions & Transparency") { subpage = MoreSubpage.OVERVIEW } }
                    item {
                        InfoBanner(
                            text = "Tabs, history, bookmarks, Quick Notes, themes, and privacy stats stay strictly on your device."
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
                            title = "Audio & Video access",
                            status = if (mediaGranted) "Granted" else "Not granted",
                            reason = "Used when scanning local music and videos in Media Studio."
                        )
                    }
                    item {
                        PermissionStatusCard(
                            title = "Downloads storage",
                            status = "Downloads/RabbitBrowser",
                            reason = "Completed media downloads are saved cleanly to your Downloads folder."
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
                        RabbitPressCard(
                            onClick = {},
                            reduceMotion = reduceMotion,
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
    RabbitPressCard(
        onClick = onClick,
        reduceMotion = reduceMotion,
        selected = active,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            BentoIconBadge(
                icon = icon,
                tint = if (active) accent else MaterialTheme.colorScheme.onSurfaceVariant,
                size = 38.dp
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
                Text(
                    text = status,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (active) accent else MaterialTheme.colorScheme.onSurfaceVariant
                )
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
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BentoIconBadge(icon = icon, tint = tint, size = 38.dp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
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
                tint = MaterialTheme.colorScheme.onSurfaceVariant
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
    RabbitPressCard(
        onClick = {},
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
