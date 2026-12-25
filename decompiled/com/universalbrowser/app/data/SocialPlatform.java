package com.universalbrowser.app.data;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaylistStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/universalbrowser/app/data/SocialPlatform;", "", "id", "", "displayName", "searchTemplate", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getSearchTemplate", "AUTO", "YOUTUBE", "YOUTUBE_MUSIC", "SPOTIFY", "SOUNDCLOUD", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum SocialPlatform {
    AUTO("auto", "Auto-Detect", "https://www.youtube.com/results?search_query=%s"),
    YOUTUBE("youtube", "YouTube", "https://m.youtube.com/results?search_query=%s"),
    YOUTUBE_MUSIC("ytmusic", "YouTube Music", "https://music.youtube.com/search?q=%s"),
    SPOTIFY("spotify", "Spotify", "https://open.spotify.com/search/%s"),
    SOUNDCLOUD("soundcloud", "SoundCloud", "https://soundcloud.com/search?q=%s");

    private final String displayName;
    private final String id;
    private final String searchTemplate;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<SocialPlatform> getEntries() {
        return $ENTRIES;
    }

    SocialPlatform(String id, String displayName, String searchTemplate) {
        this.id = id;
        this.displayName = displayName;
        this.searchTemplate = searchTemplate;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getSearchTemplate() {
        return this.searchTemplate;
    }

    /* JADX INFO: compiled from: PlaylistStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/universalbrowser/app/data/SocialPlatform$Companion;", "", "<init>", "()V", "fromId", "Lcom/universalbrowser/app/data/SocialPlatform;", "id", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SocialPlatform fromId(String id) {
            Object next;
            Iterator it = SocialPlatform.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((SocialPlatform) next).getId(), id));
            SocialPlatform socialPlatform = (SocialPlatform) next;
            return socialPlatform == null ? SocialPlatform.AUTO : socialPlatform;
        }
    }
}
