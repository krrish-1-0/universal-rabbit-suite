package com.universalbrowser.app.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.mozilla.geckoview.MediaSession;

/* JADX INFO: compiled from: MediaSessionBridge.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/universalbrowser/app/media/MediaSessionBridge;", "", "<init>", "()V", "activeMediaSession", "Lorg/mozilla/geckoview/MediaSession;", "getActiveMediaSession", "()Lorg/mozilla/geckoview/MediaSession;", "setActiveMediaSession", "(Lorg/mozilla/geckoview/MediaSession;)V", "currentTitle", "", "getCurrentTitle", "()Ljava/lang/String;", "setCurrentTitle", "(Ljava/lang/String;)V", "currentArtist", "getCurrentArtist", "setCurrentArtist", "isPlaying", "", "()Z", "setPlaying", "(Z)V", "play", "", "pause", "nextTrack", "previousTrack", "stop", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaSessionBridge {
    private static volatile MediaSession activeMediaSession;
    private static volatile boolean isPlaying;
    public static final MediaSessionBridge INSTANCE = new MediaSessionBridge();
    private static volatile String currentTitle = "Playing media";
    private static volatile String currentArtist = "Universal Browser";
    public static final int $stable = 8;

    private MediaSessionBridge() {
    }

    public final MediaSession getActiveMediaSession() {
        return activeMediaSession;
    }

    public final void setActiveMediaSession(MediaSession mediaSession) {
        activeMediaSession = mediaSession;
    }

    public final String getCurrentTitle() {
        return currentTitle;
    }

    public final void setCurrentTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        currentTitle = str;
    }

    public final String getCurrentArtist() {
        return currentArtist;
    }

    public final void setCurrentArtist(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        currentArtist = str;
    }

    public final boolean isPlaying() {
        return isPlaying;
    }

    public final void setPlaying(boolean z) {
        isPlaying = z;
    }

    public final void play() {
        MediaSession mediaSession = activeMediaSession;
        if (mediaSession != null) {
            mediaSession.play();
        }
    }

    public final void pause() {
        MediaSession mediaSession = activeMediaSession;
        if (mediaSession != null) {
            mediaSession.pause();
        }
    }

    public final void nextTrack() {
        MediaSession mediaSession = activeMediaSession;
        if (mediaSession != null) {
            mediaSession.nextTrack();
        }
    }

    public final void previousTrack() {
        MediaSession mediaSession = activeMediaSession;
        if (mediaSession != null) {
            mediaSession.previousTrack();
        }
    }

    public final void stop() {
        MediaSession mediaSession = activeMediaSession;
        if (mediaSession != null) {
            mediaSession.stop();
        }
    }
}
