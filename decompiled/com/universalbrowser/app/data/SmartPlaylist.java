package com.universalbrowser.app.data;

import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaylistStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J>\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/universalbrowser/app/data/SmartPlaylist;", "", "id", "", "name", "triggerLikes", "", "tracks", "", "Lcom/universalbrowser/app/data/PlaylistTrack;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getName", "getTriggerLikes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTracks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/universalbrowser/app/data/SmartPlaylist;", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SmartPlaylist {
    public static final int $stable = 8;
    private final String id;
    private final String name;
    private final List<PlaylistTrack> tracks;
    private final Integer triggerLikes;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmartPlaylist copy$default(SmartPlaylist smartPlaylist, String str, String str2, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = smartPlaylist.id;
        }
        if ((i & 2) != 0) {
            str2 = smartPlaylist.name;
        }
        if ((i & 4) != 0) {
            num = smartPlaylist.triggerLikes;
        }
        if ((i & 8) != 0) {
            list = smartPlaylist.tracks;
        }
        return smartPlaylist.copy(str, str2, num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTriggerLikes() {
        return this.triggerLikes;
    }

    public final List<PlaylistTrack> component4() {
        return this.tracks;
    }

    public final SmartPlaylist copy(String id, String name, Integer triggerLikes, List<PlaylistTrack> tracks) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        return new SmartPlaylist(id, name, triggerLikes, tracks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartPlaylist)) {
            return false;
        }
        SmartPlaylist smartPlaylist = (SmartPlaylist) other;
        return Intrinsics.areEqual(this.id, smartPlaylist.id) && Intrinsics.areEqual(this.name, smartPlaylist.name) && Intrinsics.areEqual(this.triggerLikes, smartPlaylist.triggerLikes) && Intrinsics.areEqual(this.tracks, smartPlaylist.tracks);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + (this.triggerLikes == null ? 0 : this.triggerLikes.hashCode())) * 31) + this.tracks.hashCode();
    }

    public String toString() {
        return "SmartPlaylist(id=" + this.id + ", name=" + this.name + ", triggerLikes=" + this.triggerLikes + ", tracks=" + this.tracks + ")";
    }

    public SmartPlaylist(String id, String name, Integer triggerLikes, List<PlaylistTrack> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "tracks");
        this.id = id;
        this.name = name;
        this.triggerLikes = triggerLikes;
        this.tracks = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SmartPlaylist(String str, String str2, Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getTriggerLikes() {
        return this.triggerLikes;
    }

    public final List<PlaylistTrack> getTracks() {
        return this.tracks;
    }
}
