package com.universalbrowser.app.data;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/universalbrowser/app/data/WallpaperPreset;", "", "id", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "AURORA_MESH", "MIDNIGHT_OLED", "NEBULA_GLOW", "MINIMAL_SLATE", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum WallpaperPreset {
    AURORA_MESH("aurora_mesh", "Soft Gradient"),
    MIDNIGHT_OLED("midnight_oled", "Pure Black"),
    NEBULA_GLOW("nebula_glow", "Deep Indigo"),
    MINIMAL_SLATE("minimal_slate", "Minimal Slate");

    private final String displayName;
    private final String id;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<WallpaperPreset> getEntries() {
        return $ENTRIES;
    }

    WallpaperPreset(String id, String displayName) {
        this.id = id;
        this.displayName = displayName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: compiled from: AppearanceStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/universalbrowser/app/data/WallpaperPreset$Companion;", "", "<init>", "()V", "fromId", "Lcom/universalbrowser/app/data/WallpaperPreset;", "id", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WallpaperPreset fromId(String id) {
            Object next;
            Iterator it = WallpaperPreset.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((WallpaperPreset) next).getId(), id));
            WallpaperPreset wallpaperPreset = (WallpaperPreset) next;
            return wallpaperPreset == null ? WallpaperPreset.AURORA_MESH : wallpaperPreset;
        }
    }
}
