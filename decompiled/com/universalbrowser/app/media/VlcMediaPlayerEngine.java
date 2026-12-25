package com.universalbrowser.app.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.videolan.libvlc.LibVLC;
import org.videolan.libvlc.Media;
import org.videolan.libvlc.MediaPlayer;
import org.videolan.libvlc.interfaces.AbstractVLCEvent;
import org.videolan.libvlc.interfaces.IMedia;
import org.videolan.libvlc.util.DisplayManager;
import org.videolan.libvlc.util.VLCVideoLayout;

/* JADX INFO: compiled from: VlcMediaPlayerEngine.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010 \u001a\u00020\tH\u0002J\b\u0010!\u001a\u00020\u0007H\u0002J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\u0007J\"\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020+J\"\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00062\b\b\u0002\u0010)\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020+J\u0006\u0010.\u001a\u00020\tJ\u000e\u0010/\u001a\u00020\u00072\u0006\u0010*\u001a\u00020+J\u000e\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020+J\u0006\u00102\u001a\u00020\u0007J\u0006\u00103\u001a\u00020\u0007R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/universalbrowser/app/media/VlcMediaPlayerEngine;", "", "context", "Landroid/content/Context;", "onError", "Lkotlin/Function1;", "", "", "onPlaybackStateChanged", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "appContext", "kotlin.jvm.PlatformType", "mainHandler", "Landroid/os/Handler;", "audioManager", "Landroid/media/AudioManager;", "reportError", "message", "focusRequest", "Landroid/media/AudioFocusRequest;", "lastVolume", "", "libVlc", "Lorg/videolan/libvlc/LibVLC;", "mediaPlayer", "Lorg/videolan/libvlc/MediaPlayer;", "getMediaPlayer", "()Lorg/videolan/libvlc/MediaPlayer;", "focusListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "requestAudioFocus", "abandonAudioFocus", "attachVideoLayout", "layout", "Lorg/videolan/libvlc/util/VLCVideoLayout;", "detachVideoLayout", "playUri", "uri", "Landroid/net/Uri;", "loop", "speed", "", "playUrl", "url", "togglePlayPause", "setRate", "seekPercent", "percent", "stop", "release", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VlcMediaPlayerEngine {
    public static final int $stable = 8;
    private final Context appContext;
    private final AudioManager audioManager;
    private final AudioManager.OnAudioFocusChangeListener focusListener;
    private AudioFocusRequest focusRequest;
    private int lastVolume;
    private final LibVLC libVlc;
    private final Handler mainHandler;
    private final MediaPlayer mediaPlayer;
    private final Function1<String, Unit> onError;
    private final Function1<Boolean, Unit> onPlaybackStateChanged;

    /* JADX WARN: Multi-variable type inference failed */
    public VlcMediaPlayerEngine(Context context, Function1<? super String, Unit> function1, Function1<? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.onError = function1;
        this.onPlaybackStateChanged = function2;
        this.appContext = context.getApplicationContext();
        this.mainHandler = new Handler(Looper.getMainLooper());
        Object systemService = this.appContext.getSystemService("audio");
        this.audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.lastVolume = 100;
        this.libVlc = new LibVLC(this.appContext, CollectionsKt.arrayListOf(new String[]{"--no-drop-late-frames", "--no-skip-frames", "--rtsp-tcp", "--network-caching=1000"}));
        this.mediaPlayer = new MediaPlayer(this.libVlc);
        this.focusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.universalbrowser.app.media.VlcMediaPlayerEngine$$ExternalSyntheticLambda0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                VlcMediaPlayerEngine.focusListener$lambda$0(this.f$0, i);
            }
        };
        this.mediaPlayer.setEventListener(new MediaPlayer.EventListener() { // from class: com.universalbrowser.app.media.VlcMediaPlayerEngine$$ExternalSyntheticLambda1
            public final void onEvent(AbstractVLCEvent abstractVLCEvent) {
                VlcMediaPlayerEngine._init_$lambda$0(this.f$0, (MediaPlayer.Event) abstractVLCEvent);
            }
        });
    }

    public /* synthetic */ VlcMediaPlayerEngine(Context context, Function1 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : function1, (i & 4) != 0 ? null : function2);
    }

    private final void reportError(final String message) {
        if (this.onError != null) {
            this.onError.invoke(message);
        } else {
            this.mainHandler.post(new Runnable() { // from class: com.universalbrowser.app.media.VlcMediaPlayerEngine$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    VlcMediaPlayerEngine.reportError$lambda$0(this.f$0, message);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reportError$lambda$0(VlcMediaPlayerEngine this$0, String $message) {
        Toast.makeText(this$0.appContext, $message, 0).show();
    }

    public final MediaPlayer getMediaPlayer() {
        return this.mediaPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void focusListener$lambda$0(VlcMediaPlayerEngine this$0, int focusChange) {
        switch (focusChange) {
            case -3:
                try {
                    Result.Companion companion = Result.Companion;
                    this$0.lastVolume = this$0.mediaPlayer.getVolume();
                    this$0.mediaPlayer.setVolume(30);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                break;
            case -2:
            case -1:
                if (this$0.mediaPlayer.isPlaying()) {
                    try {
                        Result.Companion companion3 = Result.Companion;
                        this$0.mediaPlayer.pause();
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th2));
                        return;
                    }
                }
                break;
            case 1:
                try {
                    Result.Companion companion5 = Result.Companion;
                    this$0.mediaPlayer.setVolume(RangesKt.coerceIn(this$0.lastVolume, 30, 100));
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th3));
                    return;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(VlcMediaPlayerEngine this$0, MediaPlayer.Event event) {
        switch (event.type) {
            case 260:
                Function1<Boolean, Unit> function1 = this$0.onPlaybackStateChanged;
                if (function1 != null) {
                    function1.invoke(true);
                }
                break;
            case 261:
            case 262:
            case 265:
                Function1<Boolean, Unit> function2 = this$0.onPlaybackStateChanged;
                if (function2 != null) {
                    function2.invoke(false);
                }
                break;
            case 266:
                Function1<Boolean, Unit> function3 = this$0.onPlaybackStateChanged;
                if (function3 != null) {
                    function3.invoke(false);
                }
                this$0.reportError("Unable to play media stream or file.");
                break;
        }
    }

    private final boolean requestAudioFocus() {
        AudioManager am = this.audioManager;
        if (am == null) {
            return true;
        }
        AudioFocusRequest req = this.focusRequest;
        if (req == null) {
            req = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setOnAudioFocusChangeListener(this.focusListener).build();
            this.focusRequest = req;
        }
        return am.requestAudioFocus(req) == 1;
    }

    private final void abandonAudioFocus() {
        AudioFocusRequest audioFocusRequest;
        Object obj;
        AudioManager am = this.audioManager;
        if (am != null && (audioFocusRequest = this.focusRequest) != null) {
            try {
                Result.Companion companion = Result.Companion;
                VlcMediaPlayerEngine vlcMediaPlayerEngine = this;
                obj = Result.constructor-impl(Integer.valueOf(am.abandonAudioFocusRequest(audioFocusRequest)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.box-impl(obj);
        }
    }

    public final void attachVideoLayout(VLCVideoLayout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        try {
            Result.Companion companion = Result.Companion;
            this.mediaPlayer.attachViews(layout, (DisplayManager) null, false, false);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void detachVideoLayout() {
        try {
            Result.Companion companion = Result.Companion;
            this.mediaPlayer.detachViews();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public static /* synthetic */ void playUri$default(VlcMediaPlayerEngine vlcMediaPlayerEngine, Uri uri, boolean z, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        vlcMediaPlayerEngine.playUri(uri, z, f);
    }

    public final void playUri(Uri uri, boolean loop, float speed) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.Companion;
            VlcMediaPlayerEngine vlcMediaPlayerEngine = this;
            vlcMediaPlayerEngine.requestAudioFocus();
            IMedia media = new Media(vlcMediaPlayerEngine.libVlc, uri);
            media.setHWDecoderEnabled(true, false);
            if (loop) {
                media.addOption(":input-repeat=65535");
            }
            vlcMediaPlayerEngine.mediaPlayer.setMedia(media);
            media.release();
            vlcMediaPlayerEngine.mediaPlayer.setRate(speed);
            vlcMediaPlayerEngine.mediaPlayer.play();
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            String message = th2.getMessage();
            if (message == null) {
                message = "Failed to start media playback.";
            }
            reportError(message);
        }
    }

    public static /* synthetic */ void playUrl$default(VlcMediaPlayerEngine vlcMediaPlayerEngine, String str, boolean z, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        vlcMediaPlayerEngine.playUrl(str, z, f);
    }

    public final void playUrl(String url, boolean loop, float speed) {
        Intrinsics.checkNotNullParameter(url, "url");
        String trimmed = StringsKt.trim(url).toString();
        if (trimmed.length() == 0) {
            reportError("Media URL is empty.");
            return;
        }
        Uri uri = Uri.parse(trimmed);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        playUri(uri, loop, speed);
    }

    public final boolean togglePlayPause() {
        if (this.mediaPlayer.isPlaying()) {
            try {
                Result.Companion companion = Result.Companion;
                this.mediaPlayer.pause();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return false;
        }
        requestAudioFocus();
        try {
            Result.Companion companion3 = Result.Companion;
            this.mediaPlayer.play();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return true;
    }

    public final void setRate(float speed) {
        try {
            Result.Companion companion = Result.Companion;
            this.mediaPlayer.setRate(speed);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void seekPercent(float percent) {
        try {
            Result.Companion companion = Result.Companion;
            this.mediaPlayer.setPosition(RangesKt.coerceIn(percent, 0.0f, 1.0f));
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void stop() {
        try {
            Result.Companion companion = Result.Companion;
            this.mediaPlayer.stop();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        abandonAudioFocus();
    }

    public final void release() {
        try {
            Result.Companion companion = Result.Companion;
            VlcMediaPlayerEngine vlcMediaPlayerEngine = this;
            vlcMediaPlayerEngine.mediaPlayer.setEventListener((MediaPlayer.EventListener) null);
            vlcMediaPlayerEngine.mediaPlayer.stop();
            vlcMediaPlayerEngine.mediaPlayer.detachViews();
            vlcMediaPlayerEngine.mediaPlayer.release();
            vlcMediaPlayerEngine.libVlc.release();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        abandonAudioFocus();
    }
}
