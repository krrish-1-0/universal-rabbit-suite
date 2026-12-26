package com.universalbrowser.app.ui.more

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material.icons.rounded.SystemUpdate
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.BuildConfig
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.capability.CapabilityRegistry
import com.universalbrowser.app.core.capability.CapabilityStatus
import com.universalbrowser.app.core.permissions.PermissionManager
import com.universalbrowser.app.ui.designsystem.ConfirmDialog
import com.universalbrowser.app.ui.designsystem.ExplanationRow
import com.universalbrowser.app.ui.designsystem.InfoBanner
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.designsystem.SectionHeader
import com.universalbrowser.app.ui.designsystem.StatusBadge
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
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Text(
                        text = "More",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                }

                // Network status card (never conflates Proxy and WireGuard into one ambiguous VPN badge)
                item {
                    val proxySummary = if (uiState.proxyConfig.enabled && uiState.proxyConfig.host.isNotBlank()) {
                        "Proxy on • ${uiState.proxyConfig.normalizedType().uppercase(Locale.ROOT)} ${uiState.proxyConfig.host}:${uiState.proxyConfig.port}"
                    } else {
                        "Proxy off"
                    }
                    val wgSummary = if (uiState.wireGuardStatus.isUp) "WireGuard tunnel active" else "WireGuard off"
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onOpenProxySheet),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                        )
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
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.VpnKey, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                    Spacer(Modifier.width(8.dp))
                                    Text("Network & Proxy", fontWeight = FontWeight.SemiBold)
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

                item { SectionHeader("Tools") }
                item {
                    MoreRowCard(
                        icon = Icons.Default.NoteAlt,
                        title = "Quick Notes",
                        subtitle = "Keep local links and snippets on this device",
                        onClick = onOpenQuickNotes
                    )
                }

                item { SectionHeader("Settings") }
                item {
                    MoreRowCard(
                        icon = Icons.Default.Palette,
                        title = "Appearance",
                        subtitle = "${uiState.appearanceConfig.themeMode.displayName} • ${uiState.appearanceConfig.accentPreset.displayName}",
                        onClick = onOpenAppearanceSheet
                    )
                }
                item {
                    MoreRowCard(
                        icon = Icons.Default.Shield,
                        title = "Privacy & data",
                        subtitle = "Shields, local stats, and clear browsing data",
                        onClick = { subpage = MoreSubpage.PRIVACY_DATA }
                    )
                }
                item {
                    MoreRowCard(
                        icon = Icons.Default.Search,
                        title = "Search engine",
                        subtitle = "Default: ${uiState.searchEngine.displayName}",
                        onClick = onOpenSearchEngineSheet
                    )
                }
                item {
                    MoreRowCard(
                        icon = Icons.Default.Security,
                        title = "Permissions & transparency",
                        subtitle = "Review granted permissions and what stays on device",
                        onClick = { subpage = MoreSubpage.PERMISSIONS }
                    )
                }

                item { SectionHeader("Updates & About") }
                item {
                    MoreRowCard(
                        icon = Icons.Rounded.SystemUpdate,
                        title = "Check for Updates",
                        subtitle = "Installed: v${BuildConfig.VERSION_NAME} (build ${BuildConfig.VERSION_CODE}) • Tap to check GitHub",
                        onClick = onCheckUpdates
                    )
                }
                item {
                    MoreRowCard(
                        icon = Icons.Default.Info,
                        title = "About & how Rabbit works",
                        subtitle = "Version ${BuildConfig.VERSION_NAME} • Feature status ledger",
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
                item {
                    SubpageHeader("Privacy & data") { subpage = MoreSubpage.OVERVIEW }
                }
                item {
                    ExplanationRow(
                        title = "Tracking protection & ad cleanup",
                        subtitle = "Gecko content blocking plus a limited static ad list. Not a complete ad blocker.",
                        checked = uiState.shieldEnabled,
                        onCheckedChange = onToggleShield,
                        badge = CapabilityStatus.BETA
                    )
                }
                item {
                    ExplanationRow(
                        title = "HTTPS-only mode",
                        subtitle = "Prefers encrypted connections. Some HTTP sites may fail to load.",
                        checked = uiState.httpsOnlyEnabled,
                        onCheckedChange = onToggleHttpsOnly,
                        badge = CapabilityStatus.BETA
                    )
                }
                item { HorizontalDivider() }
                item {
                    SectionHeader("Local privacy statistics")
                    InfoBanner(
                        text = "Requests blocked: ${uiState.privacyStats.totalTrackersBlocked} (stored only on this device). Estimated data saved (${String.format(Locale.US, "%.1f", uiState.privacyStats.estimatedDataSavedMb)} MB) is an approximation based on blocked request count."
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = { showResetStatsConfirm = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Reset statistics only")
                    }
                }
                item { HorizontalDivider() }
                item {
                    SectionHeader("Clear browsing data")
                    Text(
                        text = "Clears browsing history, cookies, site storage, and cache inside Rabbit. Downloaded files in Downloads/RabbitBrowser and Quick Notes are kept.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { showClearDataConfirm = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.DeleteForever, contentDescription = null)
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
                item { SubpageHeader("Permissions & transparency") { subpage = MoreSubpage.OVERVIEW } }
                item {
                    InfoBanner(
                        text = "What stays on this device: open tabs, history, bookmarks, Quick Notes, appearance settings, and local privacy counters. Web requests go only to the sites, search engine, or proxy server you choose."
                    )
                }
                item {
                    PermissionStatusCard(
                        title = "Notifications",
                        status = if (notifGranted) "Granted" else "Not granted",
                        reason = "Used for download progress and media playback controls when active."
                    )
                }
                item {
                    PermissionStatusCard(
                        title = "Audio & Video access",
                        status = if (mediaGranted) "Granted" else "Not granted",
                        reason = "Requested only when you open Music or Video to scan local device media."
                    )
                }
                item {
                    PermissionStatusCard(
                        title = "Downloads storage",
                        status = "App-scoped / Downloads",
                        reason = "Completed media downloads are published to Downloads/RabbitBrowser. Only download media you have the right to save."
                    )
                }
                item {
                    Button(
                        onClick = { PermissionManager.openAppSettings(context) },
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
                item { SubpageHeader("About & how Rabbit works") { subpage = MoreSubpage.OVERVIEW } }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Universal Rabbit Suite", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text("Version ${BuildConfig.VERSION_NAME} (code ${BuildConfig.VERSION_CODE})", style = MaterialTheme.typography.bodySmall)
                            Text(
                                "GeckoView browser • libVLC video • local media & notes",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.height(6.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = onCheckUpdates) {
                                    Text("Check for updates")
                                }
                                TextButton(onClick = onReplayOnboarding) {
                                    Text("View welcome guide")
                                }
                            }
                        }
                    }
                }
                item { SectionHeader("Feature status ledger") }
                items(CapabilityRegistry.all, key = { it.id }) { cap ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(cap.label, fontWeight = FontWeight.SemiBold)
                                StatusBadge(cap.status)
                            }
                            Text(cap.userSummary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            cap.limitation?.let { lim ->
                                Text(lim, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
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
            message = "This resets only the local blocked-request counters. Your browsing history, bookmarks, and cookies will not be touched.",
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
            message = "This removes browsing history, cookies, site storage, and cache. Downloaded files and Quick Notes are kept.",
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
private fun SubpageHeader(
    title: String,
    onBack: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun MoreRowCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    RabbitPressCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(11.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Medium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun PermissionStatusCard(
    title: String,
    status: String,
    reason: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Text(status, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            }
            Text(reason, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
