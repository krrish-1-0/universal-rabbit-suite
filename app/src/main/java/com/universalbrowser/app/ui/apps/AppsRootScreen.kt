package com.universalbrowser.app.ui.apps

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.universalbrowser.app.ui.designsystem.InfoBanner
import com.universalbrowser.app.ui.designsystem.RabbitPressCard
import com.universalbrowser.app.ui.shell.AppsSegment
import com.universalbrowser.app.util.ShortcutHelper
import com.universalbrowser.app.util.UrlUtils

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
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Apps",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                if (selectedSegment == AppsSegment.WEB_APPS) {
                    TextButton(onClick = { showAddWebAppDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text("Add web app")
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            InfoBanner(
                text = "Web apps are shortcuts that open a site in Rabbit. Web containers keep separate cookies and site storage for the same site. Rabbit does not clone native Android apps."
            )
        }

        TabRow(selectedTabIndex = selectedSegment.ordinal) {
            AppsSegment.entries.forEach { seg ->
                Tab(
                    selected = selectedSegment == seg,
                    onClick = { onSelectSegment(seg) },
                    text = { Text(seg.label, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                )
            }
        }

        AnimatedContent(
            targetState = selectedSegment,
            transitionSpec = {
                if (reduceMotion) {
                    fadeIn(tween(1)) togetherWith fadeOut(tween(1))
                } else {
                    val forward = targetState.ordinal >= initialState.ordinal
                    (fadeIn(tween(200)) + slideInHorizontally(tween(220)) { if (forward) it / 12 else -it / 12 }) togetherWith
                        (fadeOut(tween(150)) + slideOutHorizontally(tween(180)) { if (forward) -it / 12 else it / 12 })
                }
            },
            label = "appsSegmentTransition",
            modifier = Modifier.weight(1f)
        ) { seg ->
            when (seg) {
                AppsSegment.WEB_APPS -> {
                    if (uiState.installedWebApps.isEmpty()) {
                        EmptyState(
                            icon = Icons.Default.Apps,
                            title = "No web app shortcuts yet",
                            message = "Save any website as a shortcut that opens cleanly inside Rabbit without browser clutter.",
                            primaryLabel = if (uiState.currentUrl.startsWith("http")) "Save current page" else "Add web app",
                            onPrimaryClick = {
                                if (uiState.currentUrl.startsWith("http")) onInstallCurrentPwa()
                                else showAddWebAppDialog = true
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (uiState.currentUrl.startsWith("http")) {
                                item {
                                    Button(
                                        onClick = onInstallCurrentPwa,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Icon(Icons.Default.Add, contentDescription = null)
                                        Spacer(Modifier.width(6.dp))
                                        Text("Save \"${uiState.pageTitle.take(24)}\" as web app")
                                    }
                                }
                            }
                            items(uiState.installedWebApps, key = { it.id }) { app ->
                                RabbitPressCard(
                                    onClick = { onOpenWebApp(app) },
                                    reduceMotion = reduceMotion,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        RealSiteIcon(url = app.url, label = app.name, size = 38.dp, cornerRadius = 11.dp)
                                        Spacer(Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = app.name,
                                                fontWeight = FontWeight.SemiBold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "${UrlUtils.displayHost(app.url)} • Opens as app",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        IconButton(onClick = { onOpenUrlInBrowser(app.url) }) {
                                            Icon(Icons.Default.OpenInBrowser, contentDescription = "Open in browser")
                                        }
                                        IconButton(
                                            onClick = {
                                                ShortcutHelper.addToHomeScreen(
                                                    context = context,
                                                    title = app.name,
                                                    url = app.url,
                                                    standalonePwa = true
                                                )
                                            }
                                        ) {
                                            Icon(Icons.Default.PushPin, contentDescription = "Pin to home screen")
                                        }
                                        IconButton(onClick = { deleteWebAppTarget = app }) {
                                            Icon(Icons.Default.Delete, contentDescription = "Remove web app")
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
                        onCreateClone = onCreateContainer,
                        onLaunchClone = onLaunchContainer,
                        onRemoveClone = onRemoveContainer,
                        onRenameClone = onRenameContainer,
                        onSwitchRunningTab = onSwitchRunningTab,
                        onOpenSuiteSwitcher = null
                    )
                }
            }
        }
    }

    deleteWebAppTarget?.let { target ->
        ConfirmDialog(
            title = "Remove web app shortcut?",
            message = "This removes \"${target.name}\" from your Web Apps list. Your browsing history and saved files are not deleted.",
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
            title = { Text("Add web app shortcut") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Creates a shortcut inside Rabbit. It does not install a separate native app.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = newAppName,
                        onValueChange = { newAppName = it },
                        label = { Text("Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newAppUrl,
                        onValueChange = { newAppUrl = it },
                        label = { Text("Website URL") },
                        placeholder = { Text("https://example.com") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val rawUrl = newAppUrl.trim()
                        if (rawUrl.isNotEmpty()) {
                            val normalized = if (rawUrl.startsWith("http://") || rawUrl.startsWith("https://")) rawUrl else "https://$rawUrl"
                            onAddWebApp(newAppName.trim().ifBlank { UrlUtils.displayHost(normalized) }, normalized)
                            newAppName = ""
                            newAppUrl = ""
                            showAddWebAppDialog = false
                        }
                    }
                ) { Text("Add") }
            },
            dismissButton = {
                TextButton(onClick = { showAddWebAppDialog = false }) { Text("Cancel") }
            }
        )
    }
}
