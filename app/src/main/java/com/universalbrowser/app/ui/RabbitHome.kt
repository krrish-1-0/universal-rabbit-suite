package com.universalbrowser.app.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.ui.platform.LocalContext
import com.universalbrowser.app.data.SpeedDialStore
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.R
import com.universalbrowser.app.browser.BrowserUiState
import com.universalbrowser.app.core.icons.RealSiteIcon
import com.universalbrowser.app.ui.theme.RabbitShapes
import com.universalbrowser.app.ui.theme.TabularNumbers
import java.util.Locale

private data class SpeedDialItem(
    val label: String,
    val url: String,
    val tint: Color
)

private val DefaultSpeedDialItems = listOf(
    SpeedDialItem("YouTube", "https://m.youtube.com", Color(0xFFD65E38)),
    SpeedDialItem("Spotify", "https://open.spotify.com", Color(0xFF2B7A5B)),
    SpeedDialItem("WhatsApp", "https://web.whatsapp.com", Color(0xFF2B7A5B)),
    SpeedDialItem("GitHub", "https://github.com", Color(0xFF6B7280)),
    SpeedDialItem("Reddit", "https://www.reddit.com", Color(0xFFE05D44)),
    SpeedDialItem("Wikipedia", "https://en.m.wikipedia.org", Color(0xFF2684FF)),
    SpeedDialItem("DuckDuckGo", "https://duckduckgo.com", Color(0xFFDE5833))
)

@Composable
fun RabbitHomeDashboard(
    uiState: BrowserUiState,
    onSearchOrUrl: (String) -> Unit,
    onOpenSearchEnginePicker: () -> Unit,
    onOpenShields: () -> Unit,
    onNewPrivateTab: () -> Unit,
    onOpenAppearance: () -> Unit,
    onOpenDownloads: () -> Unit,
    onStartTour: () -> Unit = {}
) {
    val context = LocalContext.current
    val speedDialStore = remember { SpeedDialStore(context) }
    var speedDialItems by remember { mutableStateOf(speedDialStore.load()) }
    var editSpeedDial by remember { mutableStateOf(false) }
    var showAddShortcutDialog by remember { mutableStateOf(false) }
    var newShortcutName by remember { mutableStateOf("") }
    var newShortcutUrl by remember { mutableStateOf("") }
    var homeQuery by remember { mutableStateOf("") }
    val hasQuery = homeQuery.isNotBlank()
    val accent = uiState.appearanceConfig.accentPreset.primary
    val surfaceColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    val borderColor = MaterialTheme.colorScheme.outlineVariant

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(14.dp))
        Image(
            painter = painterResource(R.drawable.ic_rabbit_mascot),
            contentDescription = "Universal Rabbit",
            modifier = Modifier.size(64.dp)
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = if (uiState.isPrivateMode) "Private Window" else "Universal Rabbit",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = if (uiState.isPrivateMode) {
                "History, cookies, and site data clear when closed"
            } else {
                "Fast, private browsing with built-in shields & tools"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(20.dp))

        // Search / URL omnibox
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RabbitShapes.field,
            color = surfaceColor,
            border = BorderStroke(1.dp, borderColor)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 2.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RabbitShapes.pill,
                    color = accent.copy(alpha = 0.14f),
                    modifier = Modifier.clickable(onClick = onOpenSearchEnginePicker)
                ) {
                    Text(
                        text = uiState.searchEngine.displayName.substringBefore(' '),
                        color = accent,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
                TextField(
                    value = homeQuery,
                    onValueChange = { homeQuery = it },
                    placeholder = { Text("Search or enter website") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                    keyboardActions = KeyboardActions(
                        onGo = {
                            if (hasQuery) {
                                onSearchOrUrl(homeQuery.trim())
                                homeQuery = ""
                            }
                        }
                    )
                )
                IconButton(
                    onClick = {
                        if (hasQuery) {
                            onSearchOrUrl(homeQuery.trim())
                            homeQuery = ""
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (hasQuery) Icons.AutoMirrored.Filled.ArrowForward else Icons.Default.Search,
                        contentDescription = "Go",
                        tint = if (hasQuery) accent else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (uiState.appearanceConfig.showPrivacyStats) {
            Spacer(Modifier.height(18.dp))
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onOpenShields),
                shape = RabbitShapes.card,
                color = surfaceColor,
                border = BorderStroke(1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp, horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    HomeMetric(
                        value = uiState.privacyStats.totalTrackersBlocked.toString(),
                        label = "Trackers Blocked",
                        valueColor = accent,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    MetricDivider(color = borderColor)
                    HomeMetric(
                        value = String.format(Locale.US, "%.1f MB", uiState.privacyStats.estimatedDataSavedMb),
                        label = "Est. Data Saved",
                        valueColor = MaterialTheme.colorScheme.onSurface,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    MetricDivider(color = borderColor)
                    HomeMetric(
                        value = if (uiState.httpsOnlyEnabled) "On" else "Off",
                        label = "HTTPS-Only",
                        valueColor = MaterialTheme.colorScheme.onSurface,
                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        if (uiState.appearanceConfig.showSpeedDial) {
            Spacer(Modifier.height(22.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Shortcuts",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    TextButton(onClick = { showAddShortcutDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Add")
                    }
                    if (speedDialItems.isNotEmpty()) {
                        TextButton(onClick = { editSpeedDial = !editSpeedDial }) {
                            Text(if (editSpeedDial) "Done" else "Edit")
                        }
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
            if (speedDialItems.isEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RabbitShapes.tile,
                    color = surfaceColor,
                    border = BorderStroke(1.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "No shortcuts pinned yet.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        TextButton(onClick = { speedDialItems = speedDialStore.resetDefaults() }) {
                            Text("Restore defaults")
                        }
                    }
                }
            } else {
                speedDialItems.chunked(4).forEach { rowItems ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowItems.forEach { item ->
                            Box(modifier = Modifier.weight(1f)) {
                                SpeedTile(
                                    label = item.label,
                                    url = item.url,
                                    tint = accent,
                                    tileColor = surfaceColor,
                                    tileBorder = borderColor,
                                    labelColor = MaterialTheme.colorScheme.onSurface,
                                    onClick = {
                                        if (editSpeedDial) {
                                            speedDialItems = speedDialStore.remove(item.id)
                                        } else {
                                            onSearchOrUrl(item.url)
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                )
                                if (editSpeedDial) {
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.error,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .size(20.dp)
                                            .clickable { speedDialItems = speedDialStore.remove(item.id) }
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                Icons.Default.Close,
                                                contentDescription = "Remove ${item.label}",
                                                tint = MaterialTheme.colorScheme.onError,
                                                modifier = Modifier.size(12.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                        repeat(4 - rowItems.size) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HomeAction(
                label = "Shields",
                icon = Icons.Default.Shield,
                tint = Color(0xFF2B7A5B),
                surfaceColor = surfaceColor,
                borderColor = borderColor,
                labelColor = MaterialTheme.colorScheme.onSurface,
                onClick = onOpenShields,
                modifier = Modifier.weight(1f)
            )
            HomeAction(
                label = "Private",
                icon = Icons.Default.VisibilityOff,
                tint = Color(0xFF794FE6),
                surfaceColor = surfaceColor,
                borderColor = borderColor,
                labelColor = MaterialTheme.colorScheme.onSurface,
                onClick = onNewPrivateTab,
                modifier = Modifier.weight(1f)
            )
            HomeAction(
                label = "Theme",
                icon = Icons.Default.Palette,
                tint = accent,
                surfaceColor = surfaceColor,
                borderColor = borderColor,
                labelColor = MaterialTheme.colorScheme.onSurface,
                onClick = onOpenAppearance,
                modifier = Modifier.weight(1f)
            )
            HomeAction(
                label = "Downloads",
                icon = Icons.Default.Download,
                tint = Color(0xFF3882F6),
                surfaceColor = surfaceColor,
                borderColor = borderColor,
                labelColor = MaterialTheme.colorScheme.onSurface,
                onClick = onOpenDownloads,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(14.dp))
        Surface(
            modifier = Modifier.clickable(onClick = onStartTour),
            shape = RabbitShapes.pill,
            color = Color.Transparent
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.HelpOutline,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    "How Rabbit works",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(24.dp))
    }

    if (showAddShortcutDialog) {
        AlertDialog(
            onDismissRequest = { showAddShortcutDialog = false },
            title = { Text("Add shortcut") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = newShortcutName,
                        onValueChange = { newShortcutName = it },
                        label = { Text("Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newShortcutUrl,
                        onValueChange = { newShortcutUrl = it },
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
                        if (newShortcutUrl.isNotBlank()) {
                            speedDialItems = speedDialStore.add(newShortcutName, newShortcutUrl)
                            newShortcutName = ""
                            newShortcutUrl = ""
                            showAddShortcutDialog = false
                        }
                    }
                ) { Text("Add") }
            },
            dismissButton = {
                TextButton(onClick = { showAddShortcutDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun HomeMetric(
    value: String,
    label: String,
    valueColor: Color,
    labelColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.merge(TabularNumbers),
            color = valueColor,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = labelColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun MetricDivider(color: Color) {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(28.dp)
            .background(color)
    )
}

@Composable
private fun SpeedTile(
    label: String,
    url: String,
    tint: Color,
    tileColor: Color,
    tileBorder: Color,
    labelColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RabbitShapes.tile)
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(52.dp),
            shape = RabbitShapes.tile,
            color = tileColor,
            border = BorderStroke(1.dp, tileBorder)
        ) {
            Box(contentAlignment = Alignment.Center) {
                RealSiteIcon(url = url, label = label, size = 32.dp, cornerRadius = 8.dp)
            }
        }
        Spacer(Modifier.height(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = labelColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun HomeAction(
    label: String,
    icon: ImageVector,
    tint: Color,
    surfaceColor: Color,
    borderColor: Color,
    labelColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RabbitShapes.tile,
        color = surfaceColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(tint.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = label, tint = tint, modifier = Modifier.size(18.dp))
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = labelColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
