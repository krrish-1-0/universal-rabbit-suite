package com.universalbrowser.app.media

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import org.videolan.libvlc.LibVLC
import org.videolan.libvlc.Media
import org.videolan.libvlc.MediaPlayer
import org.videolan.libvlc.util.VLCVideoLayout

class VlcMediaPlayerEngine(
    context: Context,
    private val onError: ((String) -> Unit)? = null,
    private val onPlaybackStateChanged: ((Boolean) -> Unit)? = null
) {
    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    private var focusRequest: AudioFocusRequest? = null
    private var lastVolume: Int = 100
    @Volatile
    private var released: Boolean = false

    private val libVlc = LibVLC(
        appContext,
        arrayListOf(
            "--no-drop-late-frames",
            "--no-skip-frames",
            "--rtsp-tcp",
            "--network-caching=1000"
        )
    )

    val mediaPlayer: MediaPlayer = MediaPlayer(libVlc)

    private val focusListener = AudioManager.OnAudioFocusChangeListener { focusChange ->
        if (released) return@OnAudioFocusChangeListener
        when (focusChange) {
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> runCatching {
                lastVolume = mediaPlayer.volume
                mediaPlayer.volume = 30
            }
            AudioManager.AUDIOFOCUS_LOSS,
            AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> runCatching {
                if (mediaPlayer.isPlaying) {
                    mediaPlayer.pause()
                }
            }
            AudioManager.AUDIOFOCUS_GAIN -> runCatching {
                mediaPlayer.volume = lastVolume.coerceIn(30, 100)
            }
        }
    }

    init {
        mediaPlayer.setEventListener { event ->
            if (released) return@setEventListener
            when (event.type) {
                MediaPlayer.Event.Playing -> postPlaybackState(true)
                MediaPlayer.Event.Paused,
                MediaPlayer.Event.Stopped,
                MediaPlayer.Event.EndReached -> postPlaybackState(false)
                MediaPlayer.Event.EncounteredError -> {
                    postPlaybackState(false)
                    reportError("Unable to play media stream or file.")
                }
            }
        }
    }

    private fun postPlaybackState(isPlaying: Boolean) {
        val cb = onPlaybackStateChanged ?: return
        mainHandler.post {
            if (!released) cb(isPlaying)
        }
    }

    private fun reportError(message: String) {
        mainHandler.post {
            if (released) return@post
            val cb = onError
            if (cb != null) {
                cb(message)
            } else {
                Toast.makeText(appContext, message, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun requestAudioFocus(): Boolean {
        val am = audioManager ?: return true
        val req = focusRequest ?: AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN)
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MOVIE)
                    .build()
            )
            .setOnAudioFocusChangeListener(focusListener)
            .build()
            .also { focusRequest = it }
        return am.requestAudioFocus(req) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
    }

    private fun abandonAudioFocus() {
        val am = audioManager ?: return
        val req = focusRequest ?: return
        runCatching { am.abandonAudioFocusRequest(req) }
    }

    fun attachVideoLayout(layout: VLCVideoLayout) {
        runCatching { mediaPlayer.attachViews(layout, null, false, false) }
    }

    fun detachVideoLayout() {
        runCatching { mediaPlayer.detachViews() }
    }

    fun playUri(uri: Uri, loop: Boolean = false, speed: Float = 1f) {
        if (released) return
        runCatching {
            requestAudioFocus()
            val media = Media(libVlc, uri)
            media.setHWDecoderEnabled(true, false)
            if (loop) {
                media.addOption(":input-repeat=65535")
            }
            mediaPlayer.media = media
            media.release()
            mediaPlayer.rate = speed
            mediaPlayer.play()
        }.onFailure { err ->
            reportError(err.message ?: "Failed to start media playback.")
        }
    }

    fun playUrl(url: String, loop: Boolean = false, speed: Float = 1f) {
        val trimmed = url.trim()
        if (trimmed.isEmpty()) {
            reportError("Media URL is empty.")
            return
        }
        playUri(Uri.parse(trimmed), loop, speed)
    }

    fun togglePlayPause(): Boolean {
        if (released) return false
        return runCatching {
            if (mediaPlayer.isPlaying) {
                mediaPlayer.pause()
                false
            } else {
                requestAudioFocus()
                mediaPlayer.play()
                true
            }
        }.getOrDefault(false)
    }

    fun setRate(speed: Float) {
        if (released) return
        runCatching { mediaPlayer.rate = speed }
    }

    /**
     * Applies real libVLC video scaling/aspect ratio.
     * 0 = Fit (best fit), 1 = Fill (crop/stretch), 2 = 16:9, 3 = 4:3
     */
    fun setAspectMode(mode: Int): String {
        return runCatching {
            when (mode % 4) {
                1 -> {
                    mediaPlayer.videoScale = MediaPlayer.ScaleType.SURFACE_FILL
                    mediaPlayer.aspectRatio = null
                    "Fill"
                }
                2 -> {
                    mediaPlayer.videoScale = MediaPlayer.ScaleType.SURFACE_BEST_FIT
                    mediaPlayer.aspectRatio = "16:9"
                    "16:9"
                }
                3 -> {
                    mediaPlayer.videoScale = MediaPlayer.ScaleType.SURFACE_BEST_FIT
                    mediaPlayer.aspectRatio = "4:3"
                    "4:3"
                }
                else -> {
                    mediaPlayer.videoScale = MediaPlayer.ScaleType.SURFACE_BEST_FIT
                    mediaPlayer.aspectRatio = null
                    "Fit"
                }
            }
        }.getOrDefault("Fit")
    }

    fun seekPercent(percent: Float) {
        if (released) return
        runCatching { mediaPlayer.position = percent.coerceIn(0f, 1f) }
    }

    fun stop() {
        if (released) return
        runCatching { mediaPlayer.stop() }
        abandonAudioFocus()
    }

    fun release() {
        if (released) return
        released = true
        runCatching {
            mediaPlayer.setEventListener(null)
            mediaPlayer.stop()
            mediaPlayer.detachViews()
            mediaPlayer.release()
            libVlc.release()
        }
        abandonAudioFocus()
    }
}
