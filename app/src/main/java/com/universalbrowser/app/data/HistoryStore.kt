package com.universalbrowser.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

data class HistoryItem(
    val id: String,
    val title: String,
    val url: String,
    val visitedAt: Long = System.currentTimeMillis()
)

class HistoryStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(): List<HistoryItem> {
        val raw = prefs.getString(KEY_HISTORY, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val url = obj.getString("url")
                    add(
                        HistoryItem(
                            id = obj.optString("id", UUID.randomUUID().toString()),
                            title = obj.optString("title", url),
                            url = url,
                            visitedAt = obj.optLong("visitedAt", 0L)
                        )
                    )
                }
            }.sortedByDescending { it.visitedAt }
        }.getOrDefault(emptyList())
    }

    fun record(title: String, url: String): List<HistoryItem> {
        val cleanUrl = url.trim()
        if (cleanUrl.isBlank() ||
            cleanUrl.startsWith("universal://", ignoreCase = true) ||
            cleanUrl.startsWith("about:", ignoreCase = true)
        ) {
            return getAll()
        }
        val cleanTitle = title.trim().ifBlank { cleanUrl }
        val filtered = getAll().filterNot { it.url.equals(cleanUrl, ignoreCase = true) }
        val updated = (listOf(HistoryItem(UUID.randomUUID().toString(), cleanTitle, cleanUrl)) + filtered)
            .take(MAX_ITEMS)
        save(updated)
        return updated
    }

    fun remove(id: String): List<HistoryItem> {
        val updated = getAll().filterNot { it.id == id }
        save(updated)
        return updated
    }

    fun clearAll(): List<HistoryItem> {
        prefs.edit().remove(KEY_HISTORY).apply()
        return emptyList()
    }

    private fun save(items: List<HistoryItem>) {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(
                JSONObject()
                    .put("id", item.id)
                    .put("title", item.title)
                    .put("url", item.url)
                    .put("visitedAt", item.visitedAt)
            )
        }
        prefs.edit().putString(KEY_HISTORY, arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_history"
        private const val KEY_HISTORY = "history_json"
        private const val MAX_ITEMS = 200
    }
}
