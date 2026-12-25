package com.universalbrowser.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class BookmarkStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(): List<Bookmark> {
        val raw = prefs.getString(KEY_BOOKMARKS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    val url = obj.getString("url")
                    add(
                        Bookmark(
                            id = obj.optString("id", UUID.randomUUID().toString()),
                            title = obj.optString("title", url),
                            url = url,
                            createdAt = obj.optLong("createdAt", 0L)
                        )
                    )
                }
            }.sortedByDescending { it.createdAt }
        }.getOrDefault(emptyList())
    }

    fun isBookmarked(url: String): Boolean {
        val cleanUrl = url.trim()
        return getAll().any { it.url.equals(cleanUrl, ignoreCase = true) }
    }

    fun add(title: String, url: String): List<Bookmark> {
        val cleanUrl = url.trim()
        if (cleanUrl.isBlank()) return getAll()
        val cleanTitle = title.trim().ifBlank { cleanUrl }
        val current = getAll().filterNot { it.url.equals(cleanUrl, ignoreCase = true) }
        val updated = listOf(Bookmark(UUID.randomUUID().toString(), cleanTitle, cleanUrl)) + current
        save(updated)
        return updated
    }

    fun remove(url: String): List<Bookmark> {
        val cleanUrl = url.trim()
        val updated = getAll().filterNot { it.url.equals(cleanUrl, ignoreCase = true) }
        save(updated)
        return updated
    }

    private fun save(bookmarks: List<Bookmark>) {
        val arr = JSONArray()
        bookmarks.forEach { b ->
            arr.put(
                JSONObject()
                    .put("id", b.id)
                    .put("title", b.title)
                    .put("url", b.url)
                    .put("createdAt", b.createdAt)
            )
        }
        prefs.edit().putString(KEY_BOOKMARKS, arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_bookmarks"
        private const val KEY_BOOKMARKS = "bookmarks_json"
    }
}
