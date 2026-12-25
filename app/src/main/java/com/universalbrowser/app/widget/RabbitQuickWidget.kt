package com.universalbrowser.app.widget

import android.content.Context
import android.content.Intent
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.universalbrowser.app.MainActivity
import com.universalbrowser.app.core.telemetry.RealTelemetryStore
import com.universalbrowser.app.data.WebAppStore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RabbitQuickWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = RabbitQuickWidget()
}

class RabbitAppsVpnWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = RabbitAppsVpnWidget()
}

private fun launchActionIntent(
    context: Context,
    action: String,
    appId: String? = null
): Intent = Intent(context, MainActivity::class.java).apply {
    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
    putExtra("rabbit_widget_action", action)
    if (appId != null) {
        putExtra("rabbit_widget_app_id", appId)
    }
}

class RabbitQuickWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val stats = RealTelemetryStore.readSnapshot(context)
        val updatedTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        provideContent {
            GlanceTheme {
                Row(
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .background(GlanceTheme.colors.surface)
                        .cornerRadius(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Search Rabbit",
                        modifier = GlanceModifier
                            .defaultWeight()
                            .clickable(actionStartActivity(launchActionIntent(context, "focus_search"))),
                        style = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.Medium),
                        maxLines = 1
                    )
                    Spacer(modifier = GlanceModifier.width(8.dp))
                    Text(
                        text = "Private",
                        modifier = GlanceModifier
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                            .clickable(actionStartActivity(launchActionIntent(context, "new_private_tab"))),
                        style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    )
                    Text(
                        text = "Est. ${stats.trackersBlocked} ($updatedTime)",
                        modifier = GlanceModifier.padding(horizontal = 6.dp),
                        style = TextStyle(fontSize = 11.sp)
                    )
                    Text(
                        text = if (stats.vpnConnected) "Proxy ON" else "Proxy OFF",
                        modifier = GlanceModifier
                            .padding(horizontal = 6.dp, vertical = 6.dp)
                            .clickable(actionStartActivity(launchActionIntent(context, "open_proxy"))),
                        style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    )
                }
            }
        }
    }
}

class RabbitAppsVpnWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val stats = RealTelemetryStore.readSnapshot(context)
        val apps = WebAppStore(context).getAll(stats.activeProfileId).take(4)
        provideContent {
            GlanceTheme {
                Column(
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .background(GlanceTheme.colors.surface)
                        .cornerRadius(20.dp)
                ) {
                    Row(
                        modifier = GlanceModifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val networkLabel = if (stats.vpnConnected) {
                            val loc = stats.vpnCountry.ifBlank { stats.vpnIp }
                            if (loc.isNotBlank()) "Proxy Active ($loc)" else "Proxy Active"
                        } else {
                            "Proxy Off"
                        }
                        Text(
                            text = networkLabel,
                            modifier = GlanceModifier
                                .defaultWeight()
                                .clickable(actionStartActivity(launchActionIntent(context, "open_proxy"))),
                            style = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "Downloads (${stats.activeDownloadsCount})",
                            modifier = GlanceModifier
                                .padding(horizontal = 6.dp, vertical = 4.dp)
                                .clickable(actionStartActivity(launchActionIntent(context, "open_downloads"))),
                            style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        )
                    }
                    Spacer(modifier = GlanceModifier.height(8.dp))
                    if (apps.isEmpty()) {
                        Text(
                            text = "Add web app shortcuts in Rabbit to see them here",
                            modifier = GlanceModifier
                                .clickable(actionStartActivity(launchActionIntent(context, "focus_search"))),
                            style = TextStyle(fontSize = 12.sp)
                        )
                    } else {
                        Row(
                            modifier = GlanceModifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            apps.forEach { app ->
                                Text(
                                    text = app.name.take(10),
                                    modifier = GlanceModifier
                                        .defaultWeight()
                                        .padding(4.dp)
                                        .clickable(
                                            actionStartActivity(
                                                launchActionIntent(context, "open_web_app", app.id)
                                            )
                                        ),
                                    style = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Medium),
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
