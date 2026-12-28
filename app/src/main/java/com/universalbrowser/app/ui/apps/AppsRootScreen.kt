package com.universalbrowser.app.ui.apps

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.PushPin
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.icons.RealSiteIcon
import com.universalbrowser.app.data.ClonedApp
import com.universalbrowser.app.data.InstalledWebApp
import com.universalbrowser.app.ui.cloner.RabbitClonerScreen
import com.universalbrowser.app.ui.designsystem.ConfirmDialog
import com.universalbrowser.app.ui.designsystem.EmptyState
import com.universalbrowser.app.ui.designsystem.GlassSegmentedControl
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.designsystem.StatusLedDot
import com.universalbrowser.app.ui.shell.AppsSegment
import com.universalbrowser.app.ui.theme.ObsidianGlassBorderBrush
import com.universalbrowser.app.util.ShortcutHelper
import com.universalbrowser.app.util.UrlUtils
import java.util.Locale

private fun accentForWebApp(url: String): Color {
    val host = UrlUtils.displayHost(url).lowercase(Locale.ROOT)
    return when {
        host.contains("youtube") || host.contains("netflix") || host.contains("reddit") -> Color(0xFFEF4444)
        host.contains("spotify") || host.contains("whatsapp") -> Color(0xFF22C55E)
        host.contains("discord") || host.contains("twitch") || host.contains("instagram") -> Color(0xFF9B7BFF)
        host.contains("twitter") || host.contains("facebook") || host.contains("telegram") || host.contains("linkedin") -> Color(0xFF38BDF8)
        else -> Color(0xFFE4E4E7)
    }
}

@Composable
fun AppsRootScreen(
    uiState: BrowserUiState,
    selectedSegment: AppsSegment,
    onSelectSegment: (AppsSegment) -> Unit,
    onInstallCurrentPwa: () -> Unit,
    onAddWebApp: (name: String, url: String) -> Unit,
    onOpenWebApp: (InstalledWebApp) -> Unit,
    onUninstallWebApp: (String) -> Unit,
    onCreateContainer: (name: String, url: String, separateAccount: Boolean) -> Unit,
    onLaunchContainer: (ClonedApp) -> Unit,
    onRemoveContainer: (String) -> Unit,
    onRenameContainer: (id: String, newName: String) -> Unit,
    onSwitchRunningTab: (String) -> Unit,
    onOpenUrlInBrowser: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val reduceMotion = uiState.appearanceConfig.reduceMotion
    var deleteWebAppTarget by remember { mutableStateOf<InstalledWebApp?>(null) }
    var showAddWebAppDialog by remember { mutableStateOf(false) }
    var newAppName by remember { mutableStateOf("") }
    var newAppUrl by remember { mutableStateOf("") }

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "App Spaces",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                if (selectedSegment == AppsSegment.WEB_APPS) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                        border = BorderStroke(1.dp, ObsidianGlassBorderBrush(strong = false)),
                        modifier = Modifier.clickable { showAddWebAppDialog = true }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                Icons.Rounded.Add,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "New",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            GlassSegmentedControl(
                items = AppsSegment.entries.map { it.label },
                selectedIndex = selectedSegment.ordinal,
                onSelect = { idx -> onSelectSegment(AppsSegment.entries[idx]) },
                reduceMotion = reduceMotion
            )
        }

        AnimatedContent(
            targetState = selectedSegment,
            transitionSpec = {
                if (reduceMotion) {
                    fadeIn(tween(1)) togetherWith fadeOut(tween(1))
                } else {
                    val forward = targetState.ordinal >= initialState.ordinal
                    (fadeIn(tween(200)) + slideInHorizontally(tween(220)) { if (forward) it / 10 else -it / 10 }) togetherWith
                        (fadeOut(tween(150)) + slideOutHorizontally(tween(180)) { if (forward) -it / 10 else it / 10 })
                }
            },
            label = "appsSegmentTransition",
            modifier = Modifier.weight(1f)
        ) { seg ->
            when (seg) {
                AppsSegment.WEB_APPS -> {
                    if (uiState.installedWebApps.isEmpty()) {
                        EmptyState(
                            icon = Icons.Rounded.Apps,
                            title = "No web apps yet",
                            message = "Turn any website into a clean, full-screen standalone app inside Rabbit OS.",
                            primaryLabel = if (uiState.currentUrl.startsWith("http")) "Install current page" else "Add web app",
                            onPrimaryClick = {
                                if (uiState.currentUrl.startsWith("http")) onInstallCurrentPwa()
                                else showAddWebAppDialog = true
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            if (uiState.currentUrl.startsWith("http")) {
                                item {
                                    Button(
                                        onClick = onInstallCurrentPwa,
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Icon(Icons.Rounded.Add, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text("Save \"${uiState.pageTitle.take(24)}\" as web app")
                                    }
                                }
                            }
                            items(uiState.installedWebApps, key = { it.id }) { app ->
                                val appAccent = remember(app.url) { accentForWebApp(app.url) }
                                val isNeutral = appAccent == Color(0xFFE4E4E7)
                                RabbitPressCard(
                                    onClick = { onOpenWebApp(app) },
                                    reduceMotion = reduceMotion,
                                    shape = RoundedCornerShape(20.dp),
                                    accentBorderColor = if (isNeutral) null else appAccent,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Box(modifier = Modifier.fillMaxWidth()) {
                                        StatusLedDot(
                                            color = appAccent,
                                            active = true,
                                            size = 5.5.dp,
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(top = 8.dp, end = 10.dp)
                                        )
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 14.dp, vertical = 14.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            RealSiteIcon(
                                                url = app.url,
                                                label = app.name,
                                                size = 42.dp,
                                                cornerRadius = 12.dp
                                            )
                                            Spacer(Modifier.width(12.dp))
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = app.name,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                                Text(
                                                    text = UrlUtils.displayHost(app.url),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                            IconButton(
                                                onClick = {
                                                    ShortcutHelper.addToHomeScreen(context, app.name, app.url, standalonePwa = true)
                                                },
                                                modifier = Modifier.size(36.dp)
                                            ) {
                                                Icon(
                                                    Icons.Rounded.PushPin,
                                                    contentDescription = "Pin to home screen",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(19.dp)
                                                )
                                            }
                                            IconButton(
                                                onClick = { deleteWebAppTarget = app },
                                                modifier = Modifier.size(36.dp)
                                            ) {
                                                Icon(
                                                    Icons.Rounded.DeleteOutline,
                                                    contentDescription = "Remove",
                                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                AppsSegment.WEB_CONTAINERS -> {
                    RabbitClonerScreen(
                        uiState = uiState,
                        onLaunchClone = onLaunchContainer,
                        onCreateClone = { name, url, separate -> onCreateContainer(name, url, separate) },
                        onRemoveClone = onRemoveContainer,
                        onRenameClone = onRenameContainer,
                        onSwitchRunningTab = onSwitchRunningTab
                    )
                }
            }
        }
    }

    deleteWebAppTarget?.let { target ->
        ConfirmDialog(
            title = "Remove web app?",
            message = "Remove \"${target.name}\" from Rabbit OS? This will not delete your account on that website.",
            confirmLabel = "Remove",
            isDestructive = true,
            onConfirm = {
                onUninstallWebApp(target.id)
                deleteWebAppTarget = null
            },
            onDismiss = { deleteWebAppTarget = null }
        )
    }

    if (showAddWebAppDialog) {
        AlertDialog(
            onDismissRequest = { showAddWebAppDialog = false },
            title = { Text("Add Web App", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = newAppName,
                        onValueChange = { newAppName = it },
                        label = { Text("App Name") },
                        placeholder = { Text("e.g. YouTube, Wikipedia, X") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newAppUrl,
                        onValueChange = { newAppUrl = it },
                        label = { Text("Website URL") },
                        placeholder = { Text("https://...") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val name = newAppName.trim()
                        val rawUrl = newAppUrl.trim()
                        if (name.isNotEmpty() && rawUrl.isNotEmpty()) {
                            val normalized = if (rawUrl.startsWith("http://") || rawUrl.startsWith("https://")) {
                                rawUrl
                            } else {
                                "https://$rawUrl"
                            }
                            onAddWebApp(name, normalized)
                            newAppName = ""
                            newAppUrl = ""
                            showAddWebAppDialog = false
                        }
                    }
                ) {
                    Text("Add App")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddWebAppDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
