package com.universalbrowser.app.ui.shell

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.universalbrowser.app.ui.theme.CarrotEmberDeep

enum class SuiteDestination(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    BROWSE("Browse", Icons.Rounded.Explore, Icons.Outlined.Explore),
    LIBRARY("Library", Icons.Rounded.LibraryMusic, Icons.Outlined.LibraryMusic),
    APPS("Apps", Icons.Rounded.GridView, Icons.Outlined.GridView),
    MORE("Control", Icons.Rounded.Tune, Icons.Outlined.Tune)
}

enum class LibrarySegment(val label: String) {
    MUSIC("Music"),
    VIDEO("Video"),
    DOWNLOADS("Downloads"),
    PLAYLISTS("Lists")
}

enum class AppsSegment(val label: String) {
    WEB_APPS("Web apps"),
    WEB_CONTAINERS("Containers")
}

@Composable
fun SuiteBottomNavBar(
    selected: SuiteDestination,
    activeDownloadCount: Int = 0,
    reduceMotion: Boolean = false,
    onSelect: (SuiteDestination) -> Unit
) {
    val primary = MaterialTheme.colorScheme.primary
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val dockColor = if (isDark) Color(0xEB151519) else MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(999.dp),
        color = dockColor,
        tonalElevation = 0.dp,
        shadowElevation = 16.dp,
        border = BorderStroke(
            1.dp,
            Brush.verticalGradient(
                listOf(
                    if (isDark) Color.White.copy(alpha = 0.16f) else MaterialTheme.colorScheme.outlineVariant,
                    if (isDark) Color.White.copy(alpha = 0.04f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)
                )
            )
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            SuiteDestination.entries.forEach { dest ->
                val isSelected = selected == dest
                val iconVector = if (isSelected) dest.selectedIcon else dest.unselectedIcon
                val scale by animateFloatAsState(
                    targetValue = if (isSelected && !reduceMotion) 1.03f else 1f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessMedium
                    ),
                    label = "navDockScale_${dest.name}"
                )
                val contentColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                    animationSpec = tween(200),
                    label = "navDockContent_${dest.name}"
                )

                val pillModifier = if (isSelected) {
                    Modifier
                        .shadow(
                            elevation = 10.dp,
                            shape = RoundedCornerShape(999.dp),
                            ambientColor = primary.copy(alpha = 0.45f),
                            spotColor = primary.copy(alpha = 0.55f)
                        )
                        .clip(RoundedCornerShape(999.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(primary, primary.copy(alpha = 0.88f))
                            )
                        )
                } else {
                    Modifier.clip(RoundedCornerShape(999.dp))
                }

                Box(
                    modifier = Modifier
                        .weight(if (isSelected) 1.45f else 0.85f)
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                        }
                        .then(pillModifier)
                        .heightIn(min = 48.dp)
                        .semantics { this.selected = isSelected }
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            role = Role.Tab,
                            onClick = { onSelect(dest) }
                        )
                        .padding(horizontal = 10.dp, vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        if (dest == SuiteDestination.LIBRARY && activeDownloadCount > 0) {
                            BadgedBox(
                                badge = {
                                    Badge { Text(activeDownloadCount.coerceAtMost(99).toString()) }
                                }
                            ) {
                                Icon(
                                    imageVector = iconVector,
                                    contentDescription = dest.label,
                                    tint = contentColor,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        } else {
                            Icon(
                                imageVector = iconVector,
                                contentDescription = dest.label,
                                tint = contentColor,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        if (isSelected) {
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = dest.label,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = contentColor,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}
