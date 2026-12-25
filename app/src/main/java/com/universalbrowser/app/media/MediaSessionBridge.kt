package com.universalbrowser.app.media

import org.mozilla.geckoview.MediaSession

object MediaSessionBridge {
    @Volatile
    var activeMediaSession: MediaSession? = null

    @Volatile
    var currentTitle: String = "Playing media"

    @Volatile
    var currentArtist: String = "Universal Browser"

    @Volatile
    var isPlaying: Boolean = false

    fun play() {
        activeMediaSession?.play()
    }

    fun pause() {
        activeMediaSession?.pause()
    }

    fun nextTrack() {
        activeMediaSession?.nextTrack()
    }

    fun previousTrack() {
        activeMediaSession?.previousTrack()
    }

    fun stop() {
        activeMediaSession?.stop()
    }
}
