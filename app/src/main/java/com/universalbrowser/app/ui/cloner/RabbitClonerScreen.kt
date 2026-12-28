package com.universalbrowser.app.ui.cloner

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PushPin
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.cloner.InstalledPhoneApp
import com.universalbrowser.app.cloner.IsolatedWebCloneEngine
import com.universalbrowser.app.cloner.NativeVirtualAppEngine
import com.universalbrowser.app.data.ClonedApp
import com.universalbrowser.app.util.ShortcutHelper
import com.universalbrowser.app.util.UrlUtils

@Composable
fun RabbitClonerScreen(
    uiState: BrowserUiState,
    onCreateClone: (name: String, url: String, separateAccount: Boolean) -> Unit,
    onLaunchClone: (ClonedApp) -> Unit,
    onRemoveClone: (String) -> Unit,
    onRenameClone: (id: String, newName: String) -> Unit,
    onSwitchRunningTab: (String) -> Unit,
    onOpenSuiteSwitcher: (() -> Unit)? = null
) {
    val context = LocalContext.current
    var showPickerDialog by remember { mutableStateOf(false) }
    var renameTarget by remember { mutableStateOf<ClonedApp?>(null) }
    var renameValue by remember { mutableStateOf("") }
    var deleteTarget by remember { mutableStateOf<ClonedApp?>(null) }
    var phoneApps by remember { mutableStateOf<List<InstalledPhoneApp>>(emptyList()) }
    var pickerTab by remember { mutableIntStateOf(0) }
    var pickerSearch by remember { mutableStateOf("") }
    var customName by remember { mutableStateOf("") }
    var customUrl by remember { mutableStateOf("") }
    var separateAccount by remember { mutableStateOf(true) }

    LaunchedEffect(showPickerDialog) {
        if (showPickerDialog && phoneApps.isEmpty()) {
            phoneApps = IsolatedWebCloneEngine.queryLaunchableApps(context)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showPickerDialog = true },
                shape = RoundedCornerShape(18.dp),
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "New Web Container")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${uiState.clonedApps.size} isolated containers • Separate cookies & sessions",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                onOpenSuiteSwitcher?.let { onSwitch ->
                    IconButton(onClick = onSwitch) {
                        Icon(Icons.Default.Apps, contentDescription = "Switch Suite App")
                    }
                }
            }

            if (uiState.cloneTabs.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "Running Containers",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    uiState.cloneTabs.forEach { tab ->
                        FilterChip(
                            selected = tab.isActive,
                            onClick = { onSwitchRunningTab(tab.tabId) },
                            label = { Text(tab.name, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            if (uiState.clonedApps.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ContentCopy,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "No web containers yet",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "Web containers keep separate cookies and site storage for websites inside Rabbit. Rabbit does not clone native Android apps.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Engine: Web containers (Beta)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(onClick = { showPickerDialog = true }) {
                            Icon(Icons.Default.Add, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("New Web Container")
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 84.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(uiState.clonedApps, key = { it.id }) { clone ->
                        CloneAppCard(
                            clone = clone,
                            onLaunch = { onLaunchClone(clone) },
                            onCloneSecondAccount = {
                                onCreateClone("${clone.name} #2", clone.url, true)
                            },
                            onRename = {
                                renameTarget = clone
                                renameValue = clone.name
                            },
                            onPin = {
                                ShortcutHelper.addToHomeScreen(
                                    context = context,
                                    title = clone.name,
                                    url = clone.url,
                                    standalonePwa = true
                                )
                            },
                            onDelete = { deleteTarget = clone }
                        )
                    }
                }
            }
        }
    }

    if (showPickerDialog) {
        AlertDialog(
            onDismissRequest = { showPickerDialog = false },
            title = { Text("New Web Container") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Separate Account Login", style = MaterialTheme.typography.labelLarge)
                            Text(
                                "Isolate cookies & storage from main profile",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Switch(checked = separateAccount, onCheckedChange = { separateAccount = it })
                    }

                    TabRow(selectedTabIndex = pickerTab) {
                        Tab(selected = pickerTab == 0, onClick = { pickerTab = 0 }, text = { Text("Presets") })
                        Tab(selected = pickerTab == 1, onClick = { pickerTab = 1 }, text = { Text("Web Versions") })
                        Tab(selected = pickerTab == 2, onClick = { pickerTab = 2 }, text = { Text("Custom URL") })
                    }

                    when (pickerTab) {
                        0 -> {
                            LazyColumn(
                                modifier = Modifier.height(240.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(IsolatedWebCloneEngine.quickPresets) { (name, url) ->
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                onCreateClone(name, url, separateAccount)
                                                showPickerDialog = false
                                            },
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(name, fontWeight = FontWeight.SemiBold)
                                                Text(
                                                    UrlUtils.displayHost(url),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Icon(Icons.Default.Add, contentDescription = null)
                                        }
                                    }
                                }
                            }
                        }
                        1 -> {
                            OutlinedTextField(
                                value = pickerSearch,
                                onValueChange = { pickerSearch = it },
                                placeholder = { Text("Filter installed apps…") },
                                leadingIcon = { Icon(Icons.Default.Search, null) },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            val filtered = remember(phoneApps, pickerSearch) {
                                val q = pickerSearch.trim().lowercase()
                                if (q.isEmpty()) phoneApps
                                else phoneApps.filter {
                                    it.appName.lowercase().contains(q) || it.packageName.lowercase().contains(q)
                                }
                            }
                            LazyColumn(
                                modifier = Modifier.height(190.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                items(filtered, key = { it.packageName }) { app ->
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                val webUrl = IsolatedWebCloneEngine.resolveWebUrl(app.packageName, app.appName)
                                                onCreateClone(app.appName, webUrl, separateAccount)
                                                showPickerDialog = false
                                            },
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(app.appName, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                                Text(
                                                    if (app.hasWebApp) "Direct web container available" else app.packageName,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                            Icon(Icons.Default.Add, contentDescription = null)
                                        }
                                    }
                                }
                            }
                        }
                        else -> {
                            OutlinedTextField(
                                value = customName,
                                onValueChange = { customName = it },
                                label = { Text("App Name") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = customUrl,
                                onValueChange = { customUrl = it },
                                label = { Text("Website URL") },
                                placeholder = { Text("https://example.com") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Button(
                                onClick = {
                                    if (customUrl.isNotBlank()) {
                                        onCreateClone(
                                            customName.ifBlank { UrlUtils.displayHost(customUrl) },
                                            customUrl,
                                            separateAccount
                                        )
                                        customName = ""
                                        customUrl = ""
                                        showPickerDialog = false
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Create Clone")
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPickerDialog = false }) { Text("Close") }
            }
        )
    }

    renameTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { renameTarget = null },
            title = { Text("Rename Clone") },
            text = {
                OutlinedTextField(
                    value = renameValue,
                    onValueChange = { renameValue = it },
                    singleLine = true,
                    label = { Text("Display Name") }
                )
            },
            confirmButton = {
                Button(onClick = {
                    if (renameValue.isNotBlank()) onRenameClone(target.id, renameValue)
                    renameTarget = null
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { renameTarget = null }) { Text("Cancel") }
            }
        )
    }

    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Remove ${target.name}?") },
            text = {
                Text(
                    if (target.usesProfileLogin) "This removes the app shortcut from your Cloner hub."
                    else "This permanently deletes its isolated cookies, login session, and site storage."
                )
            },
            confirmButton = {
                Button(onClick = {
                    onRemoveClone(target.id)
                    deleteTarget = null
                }) { Text("Remove") }
            },
            dismissButton = {
                TextButton(onClick = { deleteTarget = null }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun CloneAppCard(
    clone: ClonedApp,
    onLaunch: () -> Unit,
    onCloneSecondAccount: () -> Unit,
    onRename: () -> Unit,
    onPin: () -> Unit,
    onDelete: () -> Unit
) {
    val tint = remember(clone.themeColor) {
        runCatching { Color(android.graphics.Color.parseColor(clone.themeColor)) }
            .getOrDefault(Color(0xFF38BDF8))
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onLaunch),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (clone.iconUrl.startsWith("http://", true) || clone.iconUrl.startsWith("https://", true)) {
                SubcomposeAsyncImage(
                    model = clone.iconUrl,
                    contentDescription = clone.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    loading = { CloneInitialBadge(clone.name, tint) },
                    error = { CloneInitialBadge(clone.name, tint) }
                )
            } else {
                CloneInitialBadge(clone.name, tint)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = clone.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = UrlUtils.displayHost(clone.url),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (clone.usesProfileLogin) "Shared profile session" else "Isolated account sandbox",
                    style = MaterialTheme.typography.labelSmall,
                    color = tint
                )
            }
            IconButton(onClick = onCloneSecondAccount) {
                Icon(Icons.Default.ContentCopy, contentDescription = "Duplicate Account", modifier = Modifier.size(18.dp))
            }
            IconButton(onClick = onRename) {
                Icon(Icons.Default.Edit, contentDescription = "Rename", modifier = Modifier.size(18.dp))
            }
            IconButton(onClick = onPin) {
                Icon(Icons.Default.PushPin, contentDescription = "Pin to Home", modifier = Modifier.size(18.dp))
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun CloneInitialBadge(name: String, tint: Color) {
    Box(
        modifier = Modifier
            .size(46.dp)
            .clip(CircleShape)
            .background(tint.copy(alpha = 0.2f)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name.firstOrNull()?.uppercaseChar()?.toString() ?: "A",
            color = tint,
            fontWeight = FontWeight.Bold
        )
    }
}
