package com.universalbrowser.app.media

import org.mozilla.geckoview.MediaSession

object MediaSessionBridge {
    @Volatile
    var activeMediaSession: MediaSession? = null

    @Volatile
    var isLocalAudioActive: Boolean = false

    @Volatile
    var onLocalPlay: (() -> Unit)? = null

    @Volatile
    var onLocalPause: (() -> Unit)? = null

    @Volatile
    var onLocalNext: (() -> Unit)? = null

    @Volatile
    var onLocalPrev: (() -> Unit)? = null

    @Volatile
    var onLocalStop: (() -> Unit)? = null

    @Volatile
    var currentTitle: String = "Playing media"

    @Volatile
    var currentArtist: String = "Universal Rabbit"

    @Volatile
    var isPlaying: Boolean = false

    fun play() {
        if (isLocalAudioActive) onLocalPlay?.invoke() else activeMediaSession?.play()
    }

    fun pause() {
        if (isLocalAudioActive) onLocalPause?.invoke() else activeMediaSession?.pause()
    }

    fun nextTrack() {
        if (isLocalAudioActive) onLocalNext?.invoke() else activeMediaSession?.nextTrack()
    }

    fun previousTrack() {
        if (isLocalAudioActive) onLocalPrev?.invoke() else activeMediaSession?.previousTrack()
    }

    fun stop() {
        if (isLocalAudioActive) {
            onLocalStop?.invoke()
            isLocalAudioActive = false
        } else {
            activeMediaSession?.stop()
        }
    }
}
