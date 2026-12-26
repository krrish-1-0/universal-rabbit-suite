package com.universalbrowser.app.data

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

data class LocalAudioTrack(
    val id: Long,
    val title: String,
    val artist: String,
    val durationMs: Long,
    val contentUri: Uri,
    val album: String = "Unknown Album"
)

object LocalMusicScanner {
    suspend fun scanPhoneAudio(context: Context): List<LocalAudioTrack> =
        withContext(Dispatchers.IO) {
            val tracks = mutableListOf<LocalAudioTrack>()
            val projection = arrayOf(
                MediaStore.Audio.Media._ID,
                MediaStore.Audio.Media.TITLE,
                MediaStore.Audio.Media.ARTIST,
                MediaStore.Audio.Media.ALBUM,
                MediaStore.Audio.Media.DURATION,
                MediaStore.Audio.Media.MIME_TYPE
            )
            runCatching {
                context.contentResolver.query(
                    MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                    projection,
                    "is_music != 0 OR mime_type LIKE 'audio/%'",
                    null,
                    "date_added DESC"
                )?.use { cursor ->
                    val idCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
                    val titleCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
                    val artistCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)
                    val albumCol = cursor.getColumnIndex(MediaStore.Audio.Media.ALBUM)
                    val durationCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION)
                    while (cursor.moveToNext()) {
                        val id = cursor.getLong(idCol)
                        val title = cursor.getString(titleCol)
                            ?.takeIf { it.isNotBlank() }
                            ?: "Unknown Track"
                        val artist = cursor.getString(artistCol)
                            ?.takeIf { it.isNotBlank() && it != "<unknown>" }
                            ?: "Phone Audio"
                        val album = if (albumCol >= 0) {
                            cursor.getString(albumCol)
                                ?.takeIf { it.isNotBlank() && it != "<unknown>" }
                                ?: "Singles"
                        } else {
                            "Singles"
                        }
                        val durationMs = cursor.getLong(durationCol)
                        val uri = ContentUris.withAppendedId(
                            MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
                            id
                        )
                        tracks.add(LocalAudioTrack(id, title, artist, durationMs, uri, album))
                    }
                }
            }
            tracks
        }
}

class MusicPlayCountStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getAll(): Map<Long, Int> =
        prefs.all.mapNotNull { (key, value) ->
            val id = key.toLongOrNull() ?: return@mapNotNull null
            val count = value as? Int ?: return@mapNotNull null
            id to count
        }.toMap()

    fun increment(trackId: Long): Map<Long, Int> {
        val key = trackId.toString()
        prefs.edit().putInt(key, prefs.getInt(key, 0) + 1).apply()
        return getAll()
    }

    fun reset(trackId: Long): Map<Long, Int> {
        prefs.edit().remove(trackId.toString()).apply()
        return getAll()
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_music_counts"
    }
}

class MusicFavoritesStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun load(): Set<Long> =
        prefs.getStringSet(KEY_IDS, emptySet())
            ?.mapNotNull { it.toLongOrNull() }
            ?.toSet()
            ?: emptySet()

    fun toggle(trackId: Long): Set<Long> {
        val current = load().toMutableSet()
        if (!current.add(trackId)) {
            current.remove(trackId)
        }
        prefs.edit().putStringSet(KEY_IDS, current.map { it.toString() }.toSet()).apply()
        return current
    }

    companion object {
        private const val PREFS_NAME = "universal_browser_music_favorites"
        private const val KEY_IDS = "favorite_track_ids"
    }
}
