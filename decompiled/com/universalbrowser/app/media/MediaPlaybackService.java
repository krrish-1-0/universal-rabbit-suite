package com.universalbrowser.app.media;

import android.R;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.ServiceCompat;
import androidx.core.content.ContextCompat;
import com.universalbrowser.app.MainActivity;
import com.universalbrowser.app.UniversalBrowserApp;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.mozilla.geckoview.GeckoSession;

/* JADX INFO: compiled from: MediaPlaybackService.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\"\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\tH\u0002J\b\u0010\u001a\u001a\u00020\u0007H\u0002J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/universalbrowser/app/media/MediaPlaybackService;", "Landroid/app/Service;", "<init>", "()V", "mediaSessionCompat", "Landroid/support/v4/media/session/MediaSessionCompat;", "onCreate", "", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "updatePlaybackNotification", "buildNotification", "Landroid/app/Notification;", "title", "", "artist", "isPlaying", "", "servicePendingIntent", "Landroid/app/PendingIntent;", "action", "requestCode", "createNotificationChannel", "onDestroy", "onBind", "Landroid/os/IBinder;", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MediaPlaybackService extends Service {
    private static final String ACTION_NEXT = "com.universalbrowser.media.NEXT";
    private static final String ACTION_PAUSE = "com.universalbrowser.media.PAUSE";
    private static final String ACTION_PLAY = "com.universalbrowser.media.PLAY";
    private static final String ACTION_PREV = "com.universalbrowser.media.PREV";
    private static final String ACTION_STOP = "com.universalbrowser.media.STOP";
    private static final String ACTION_UPDATE = "com.universalbrowser.media.UPDATE";
    private static final String CHANNEL_ID = "universal_browser_media_channel";
    private static final int NOTIFICATION_ID = 4201;
    private MediaSessionCompat mediaSessionCompat;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        MediaSessionCompat mediaSessionCompat = new MediaSessionCompat(this, "UniversalBrowserMedia");
        mediaSessionCompat.setCallback(new MediaSessionCompat.Callback() { // from class: com.universalbrowser.app.media.MediaPlaybackService$onCreate$1$1
            public void onPlay() {
                MediaSessionBridge.INSTANCE.play();
            }

            public void onPause() {
                MediaSessionBridge.INSTANCE.pause();
            }

            public void onSkipToNext() {
                MediaSessionBridge.INSTANCE.nextTrack();
            }

            public void onSkipToPrevious() {
                MediaSessionBridge.INSTANCE.previousTrack();
            }

            public void onStop() {
                MediaSessionBridge.INSTANCE.stop();
                this.this$0.stopSelf();
            }
        });
        mediaSessionCompat.setActive(true);
        this.mediaSessionCompat = mediaSessionCompat;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        GeckoSession backgroundPlayingSession;
        String action = intent != null ? intent.getAction() : null;
        if (action != null) {
            switch (action.hashCode()) {
                case -409788447:
                    if (action.equals(ACTION_NEXT)) {
                        MediaSessionBridge.INSTANCE.nextTrack();
                    }
                    break;
                case -409722846:
                    if (action.equals(ACTION_PLAY)) {
                        MediaSessionBridge.INSTANCE.play();
                    }
                    break;
                case -409716959:
                    if (action.equals(ACTION_PREV)) {
                        MediaSessionBridge.INSTANCE.previousTrack();
                    }
                    break;
                case -409625360:
                    if (action.equals(ACTION_STOP)) {
                        MediaSessionBridge.INSTANCE.stop();
                        Application application = getApplication();
                        UniversalBrowserApp universalBrowserApp = application instanceof UniversalBrowserApp ? (UniversalBrowserApp) application : null;
                        if (universalBrowserApp != null && (backgroundPlayingSession = universalBrowserApp.getBackgroundPlayingSession()) != null) {
                            if (backgroundPlayingSession.isOpen()) {
                                backgroundPlayingSession.close();
                            }
                            Application application2 = getApplication();
                            UniversalBrowserApp universalBrowserApp2 = application2 instanceof UniversalBrowserApp ? (UniversalBrowserApp) application2 : null;
                            if (universalBrowserApp2 != null) {
                                universalBrowserApp2.setBackgroundPlayingSession(null);
                            }
                        }
                        stopForeground(1);
                        stopSelf();
                        return 2;
                    }
                    break;
                case 183185064:
                    if (action.equals(ACTION_PAUSE)) {
                        MediaSessionBridge.INSTANCE.pause();
                    }
                    break;
                case 1540245047:
                    if (action.equals(ACTION_UPDATE)) {
                        updatePlaybackNotification();
                    }
                    break;
            }
        }
        return 1;
    }

    private final void updatePlaybackNotification() {
        String currentTitle = MediaSessionBridge.INSTANCE.getCurrentTitle();
        if (StringsKt.isBlank(currentTitle)) {
            currentTitle = "Playing media";
        }
        String title = currentTitle;
        String currentArtist = MediaSessionBridge.INSTANCE.getCurrentArtist();
        if (StringsKt.isBlank(currentArtist)) {
            currentArtist = "Rabbit Browser";
        }
        String artist = currentArtist;
        boolean isPlaying = MediaSessionBridge.INSTANCE.isPlaying();
        int fgType = 2;
        int state = isPlaying ? 3 : 2;
        MediaSessionCompat mediaSessionCompat = this.mediaSessionCompat;
        MediaSessionCompat mediaSessionCompat2 = null;
        if (mediaSessionCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSessionCompat");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setPlaybackState(new PlaybackStateCompat.Builder().setActions(567L).setState(state, -1L, 1.0f).build());
        MediaSessionCompat mediaSessionCompat3 = this.mediaSessionCompat;
        if (mediaSessionCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSessionCompat");
        } else {
            mediaSessionCompat2 = mediaSessionCompat3;
        }
        mediaSessionCompat2.setMetadata(new MediaMetadataCompat.Builder().putString("android.media.metadata.TITLE", title).putString("android.media.metadata.ARTIST", artist).build());
        if (Build.VERSION.SDK_INT < 29) {
            fgType = 0;
        }
        ServiceCompat.startForeground(this, NOTIFICATION_ID, buildNotification(title, artist, isPlaying), fgType);
    }

    private final Notification buildNotification(String title, String artist, boolean isPlaying) {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.setFlags(536870912);
        Unit unit = Unit.INSTANCE;
        PendingIntent contentIntent = PendingIntent.getActivity(this, 0, intent, 201326592);
        PendingIntent prevIntent = servicePendingIntent(ACTION_PREV, 1);
        PendingIntent playPauseIntent = servicePendingIntent(isPlaying ? ACTION_PAUSE : ACTION_PLAY, 2);
        PendingIntent nextIntent = servicePendingIntent(ACTION_NEXT, 3);
        PendingIntent stopIntent = servicePendingIntent(ACTION_STOP, 4);
        int playPauseIcon = isPlaying ? R.drawable.ic_media_pause : R.drawable.ic_media_play;
        NotificationCompat.Builder builderAddAction = new NotificationCompat.Builder(this, CHANNEL_ID).setSmallIcon(com.universalbrowser.app.R.drawable.ic_rabbit_mascot).setContentTitle(title).setContentText(artist).setContentIntent(contentIntent).setVisibility(1).setOngoing(isPlaying).addAction(R.drawable.ic_media_previous, "Previous", prevIntent).addAction(playPauseIcon, isPlaying ? "Pause" : "Play", playPauseIntent).addAction(R.drawable.ic_media_next, "Next", nextIntent).addAction(R.drawable.ic_menu_close_clear_cancel, "Stop", stopIntent);
        androidx.media.app.NotificationCompat.MediaStyle mediaStyle = new androidx.media.app.NotificationCompat.MediaStyle();
        MediaSessionCompat mediaSessionCompat = this.mediaSessionCompat;
        if (mediaSessionCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSessionCompat");
            mediaSessionCompat = null;
        }
        Notification notificationBuild = builderAddAction.setStyle(mediaStyle.setMediaSession(mediaSessionCompat.getSessionToken()).setShowActionsInCompactView(new int[]{0, 1, 2})).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final PendingIntent servicePendingIntent(String action, int requestCode) {
        Intent intent = new Intent(this, (Class<?>) MediaPlaybackService.class);
        intent.setAction(action);
        PendingIntent service = PendingIntent.getService(this, requestCode, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        return service;
    }

    private final void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Media Playback", 2);
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(channel);
    }

    @Override // android.app.Service
    public void onDestroy() {
        MediaSessionCompat mediaSessionCompat = this.mediaSessionCompat;
        MediaSessionCompat mediaSessionCompat2 = null;
        if (mediaSessionCompat == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSessionCompat");
            mediaSessionCompat = null;
        }
        mediaSessionCompat.setActive(false);
        MediaSessionCompat mediaSessionCompat3 = this.mediaSessionCompat;
        if (mediaSessionCompat3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaSessionCompat");
        } else {
            mediaSessionCompat2 = mediaSessionCompat3;
        }
        mediaSessionCompat2.release();
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX INFO: compiled from: MediaPlaybackService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/universalbrowser/app/media/MediaPlaybackService$Companion;", "", "<init>", "()V", "CHANNEL_ID", "", "NOTIFICATION_ID", "", "ACTION_UPDATE", "ACTION_PLAY", "ACTION_PAUSE", "ACTION_PREV", "ACTION_NEXT", "ACTION_STOP", "notifyUpdate", "", "context", "Landroid/content/Context;", "notifyStop", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void notifyUpdate(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MediaPlaybackService.class);
            intent.setAction(MediaPlaybackService.ACTION_UPDATE);
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                ContextCompat.startForegroundService(context, intent);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        public final void notifyStop(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MediaPlaybackService.class);
            intent.setAction(MediaPlaybackService.ACTION_STOP);
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                Result.constructor-impl(Boolean.valueOf(context.stopService(intent)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }
}
