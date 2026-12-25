package com.universalbrowser.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class DownloadRecord(
    val downloadId: Long,
    val fileName: String,
    val url: String,
    val mimeType: String,
    val createdAt: Long = System.currentTimeMillis()
)

class DownloadHistoryStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(): List<DownloadRecord> {
        val raw = prefs.getString(KEY_DOWNLOADS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        DownloadRecord(
                            downloadId = obj.getLong("downloadId"),
                            fileName = obj.getString("fileName"),
                            url = obj.getString("url"),
                            mimeType = obj.optString("mimeType", "*/*"),
                            createdAt = obj.optLong("createdAt", 0L)
                        )
                    )
                }
            }.sortedByDescending { it.createdAt }
        }.getOrDefault(emptyList())
    }

    fun add(record: DownloadRecord): List<DownloadRecord> {
        val updated = listOf(record) + getAll().take(49)
        save(updated)
        return updated
    }

    fun remove(downloadId: Long): List<DownloadRecord> {
        val updated = getAll().filterNot { it.downloadId == downloadId }
        save(updated)
        return updated
    }

    private fun save(records: List<DownloadRecord>) {
        val arr = JSONArray()
        records.forEach { r ->
            arr.put(
                JSONObject()
                    .put("downloadId", r.downloadId)
                    .put("fileName", r.fileName)
                    .put("url", r.url)
                    .put("mimeType", r.mimeType)
                    .put("createdAt", r.createdAt)
            )
        }
        prefs.edit().putString(KEY_DOWNLOADS, arr.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_downloads"
        private const val KEY_DOWNLOADS = "downloads_json"
    }
}
