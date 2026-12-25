package com.universalbrowser.app.ui.shell

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

enum class SuiteDestination(
    val label: String,
    val icon: ImageVector
) {
    BROWSE("Browse", Icons.Default.Public),
    LIBRARY("Library", Icons.Default.LibraryMusic),
    APPS("Apps", Icons.Default.Apps),
    MORE("More", Icons.Default.MoreHoriz)
}

enum class LibrarySegment(val label: String) {
    MUSIC("Music"),
    VIDEO("Video"),
    DOWNLOADS("Downloads"),
    PLAYLISTS("Playlists")
}

enum class AppsSegment(val label: String) {
    WEB_APPS("Web apps"),
    WEB_CONTAINERS("Web containers")
}

@Composable
fun SuiteBottomNavBar(
    selected: SuiteDestination,
    activeDownloadCount: Int = 0,
    onSelect: (SuiteDestination) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp
    ) {
        SuiteDestination.entries.forEach { dest ->
            NavigationBarItem(
                selected = selected == dest,
                onClick = { onSelect(dest) },
                icon = {
                    if (dest == SuiteDestination.LIBRARY && activeDownloadCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge { Text(activeDownloadCount.coerceAtMost(99).toString()) }
                            }
                        ) {
                            Icon(dest.icon, contentDescription = dest.label)
                        }
                    } else {
                        Icon(dest.icon, contentDescription = dest.label)
                    }
                },
                label = { Text(dest.label, maxLines = 1) },
                alwaysShowLabel = true
            )
        }
    }
}
