package com.universalbrowser.app.util

import android.content.Context
import android.content.Intent

object ShareHelper {
    fun sharePage(context: Context, title: String, url: String) {
        if (url.isBlank()) return
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title.ifBlank { url })
            putExtra(Intent.EXTRA_TEXT, url)
        }
        context.startActivity(Intent.createChooser(shareIntent, "Share webpage"))
    }
}
