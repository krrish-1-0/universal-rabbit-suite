package com.universalbrowser.app.util

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat
import com.universalbrowser.app.MainActivity
import com.universalbrowser.app.R
import java.util.UUID

object ShortcutHelper {
    const val EXTRA_STANDALONE_PWA = "extra_standalone_pwa"

    fun addToHomeScreen(
        context: Context,
        title: String,
        url: String,
        standalonePwa: Boolean = false
    ) {
        if (!url.startsWith("http://", ignoreCase = true) &&
            !url.startsWith("https://", ignoreCase = true)
        ) {
            Toast.makeText(context, "Open a website first to create a shortcut.", Toast.LENGTH_SHORT).show()
            return
        }
        if (!ShortcutManagerCompat.isRequestPinShortcutSupported(context)) {
            Toast.makeText(context, "Your launcher does not support pinned shortcuts.", Toast.LENGTH_LONG).show()
            return
        }
        val label = title.trim().ifBlank { UrlUtils.displayHost(url) }.take(30)
        val launchIntent = Intent(context, MainActivity::class.java).apply {
            action = Intent.ACTION_VIEW
            data = Uri.parse(url)
            putExtra(EXTRA_STANDALONE_PWA, standalonePwa)
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val shortcut = ShortcutInfoCompat.Builder(context, "site_${UUID.randomUUID()}")
            .setShortLabel(label)
            .setLongLabel(label)
            .setIcon(IconCompat.createWithResource(context, R.drawable.ic_launcher_foreground))
            .setIntent(launchIntent)
            .build()
        val requested = ShortcutManagerCompat.requestPinShortcut(context, shortcut, null)
        Toast.makeText(
            context,
            if (requested) "Shortcut requested for $label" else "Could not create Home Screen shortcut",
            Toast.LENGTH_SHORT
        ).show()
    }
}
