package com.universalbrowser.app.media

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.Build
import android.os.IBinder
import android.support.v4.media.MediaMetadataCompat
import android.support.v4.media.session.MediaSessionCompat
import android.support.v4.media.session.PlaybackStateCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.universalbrowser.app.MainActivity
import com.universalbrowser.app.R
import com.universalbrowser.app.UniversalBrowserApp

class MediaPlaybackService : Service() {

    private lateinit var mediaSessionCompat: MediaSessionCompat

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        mediaSessionCompat = MediaSessionCompat(this, "UniversalBrowserMedia").apply {
            setCallback(object : MediaSessionCompat.Callback() {
                override fun onPlay() {
                    MediaSessionBridge.play()
                }

                override fun onPause() {
                    MediaSessionBridge.pause()
                }

                override fun onSkipToNext() {
                    MediaSessionBridge.nextTrack()
                }

                override fun onSkipToPrevious() {
                    MediaSessionBridge.previousTrack()
                }

                override fun onStop() {
                    MediaSessionBridge.stop()
                    stopSelf()
                }
            })
            isActive = true
        }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent == null) {
            stopSelf()
            return START_NOT_STICKY
        }
        when (intent.action) {
            ACTION_UPDATE -> updatePlaybackNotification()
            ACTION_PLAY -> {
                MediaSessionBridge.play()
                updatePlaybackNotification()
            }
            ACTION_PAUSE -> {
                MediaSessionBridge.pause()
                updatePlaybackNotification()
            }
            ACTION_PREV -> {
                MediaSessionBridge.previousTrack()
                updatePlaybackNotification()
            }
            ACTION_NEXT -> {
                MediaSessionBridge.nextTrack()
                updatePlaybackNotification()
            }
            ACTION_STOP -> {
                MediaSessionBridge.stop()
                val app = application as? UniversalBrowserApp
                val session = app?.backgroundPlayingSession
                if (session != null) {
                    if (session.isOpen) {
                        session.close()
                    }
                    app.backgroundPlayingSession = null
                }
                stopForeground(STOP_FOREGROUND_REMOVE)
                stopSelf()
                return START_NOT_STICKY
            }
            else -> updatePlaybackNotification()
        }
        return START_NOT_STICKY
    }

    private fun updatePlaybackNotification() {
        val title = MediaSessionBridge.currentTitle.ifBlank { "Playing media" }
        val artist = MediaSessionBridge.currentArtist.ifBlank { "Rabbit Browser" }
        val isPlaying = MediaSessionBridge.isPlaying

        val state = if (isPlaying) PlaybackStateCompat.STATE_PLAYING else PlaybackStateCompat.STATE_PAUSED
        mediaSessionCompat.setPlaybackState(
            PlaybackStateCompat.Builder()
                .setActions(
                    PlaybackStateCompat.ACTION_PLAY or
                        PlaybackStateCompat.ACTION_PAUSE or
                        PlaybackStateCompat.ACTION_STOP or
                        PlaybackStateCompat.ACTION_SKIP_TO_PREVIOUS or
                        PlaybackStateCompat.ACTION_SKIP_TO_NEXT or
                        PlaybackStateCompat.ACTION_PLAY_PAUSE
                )
                .setState(state, PlaybackStateCompat.PLAYBACK_POSITION_UNKNOWN, 1f)
                .build()
        )
        mediaSessionCompat.setMetadata(
            MediaMetadataCompat.Builder()
                .putString(MediaMetadataCompat.METADATA_KEY_TITLE, title)
                .putString(MediaMetadataCompat.METADATA_KEY_ARTIST, artist)
                .build()
        )

        val fgType = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
        } else {
            0
        }
        ServiceCompat.startForeground(
            this,
            NOTIFICATION_ID,
            buildNotification(title, artist, isPlaying),
            fgType
        )
    }

    private fun buildNotification(
        title: String,
        artist: String,
        isPlaying: Boolean
    ): Notification {
        val launchIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val contentIntent = PendingIntent.getActivity(
            this,
            0,
            launchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val prevIntent = servicePendingIntent(ACTION_PREV, 1)
        val playPauseIntent = servicePendingIntent(if (isPlaying) ACTION_PAUSE else ACTION_PLAY, 2)
        val nextIntent = servicePendingIntent(ACTION_NEXT, 3)
        val stopIntent = servicePendingIntent(ACTION_STOP, 4)

        val playPauseIcon = if (isPlaying) android.R.drawable.ic_media_pause else android.R.drawable.ic_media_play

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_rabbit_mascot)
            .setContentTitle(title)
            .setContentText(artist)
            .setContentIntent(contentIntent)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setOngoing(isPlaying)
            .addAction(android.R.drawable.ic_media_previous, "Previous", prevIntent)
            .addAction(playPauseIcon, if (isPlaying) "Pause" else "Play", playPauseIntent)
            .addAction(android.R.drawable.ic_media_next, "Next", nextIntent)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopIntent)
            .setStyle(
                androidx.media.app.NotificationCompat.MediaStyle()
                    .setMediaSession(mediaSessionCompat.sessionToken)
                    .setShowActionsInCompactView(0, 1, 2)
            )
            .build()
    }

    private fun servicePendingIntent(action: String, requestCode: Int): PendingIntent {
        val intent = Intent(this, MediaPlaybackService::class.java).setAction(action)
        return PendingIntent.getService(
            this,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Media Playback",
            NotificationManager.IMPORTANCE_LOW
        )
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)
    }

    override fun onDestroy() {
        mediaSessionCompat.isActive = false
        mediaSessionCompat.release()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        private const val CHANNEL_ID = "universal_browser_media_channel"
        private const val NOTIFICATION_ID = 4201
        private const val ACTION_UPDATE = "com.universalbrowser.media.UPDATE"
        private const val ACTION_PLAY = "com.universalbrowser.media.PLAY"
        private const val ACTION_PAUSE = "com.universalbrowser.media.PAUSE"
        private const val ACTION_PREV = "com.universalbrowser.media.PREV"
        private const val ACTION_NEXT = "com.universalbrowser.media.NEXT"
        private const val ACTION_STOP = "com.universalbrowser.media.STOP"

        fun notifyUpdate(context: Context) {
            val intent = Intent(context, MediaPlaybackService::class.java).setAction(ACTION_UPDATE)
            runCatching { ContextCompat.startForegroundService(context, intent) }
        }

        fun notifyStop(context: Context) {
            val intent = Intent(context, MediaPlaybackService::class.java).setAction(ACTION_STOP)
            runCatching { context.stopService(intent) }
        }
    }
}
