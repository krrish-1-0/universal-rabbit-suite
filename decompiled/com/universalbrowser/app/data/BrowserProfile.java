package com.universalbrowser.app.data;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProfileStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016¨\u0006\""}, d2 = {"Lcom/universalbrowser/app/data/BrowserProfile;", "", "id", "", "name", "emoji", "colorHex", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getName", "getEmoji", "getColorHex", "getCreatedAt", "()J", "contextId", "getContextId", "isMain", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BrowserProfile {
    public static final int $stable = 0;
    private final String colorHex;
    private final long createdAt;
    private final String emoji;
    private final String id;
    private final String name;

    public static /* synthetic */ BrowserProfile copy$default(BrowserProfile browserProfile, String str, String str2, String str3, String str4, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = browserProfile.id;
        }
        if ((i & 2) != 0) {
            str2 = browserProfile.name;
        }
        if ((i & 4) != 0) {
            str3 = browserProfile.emoji;
        }
        if ((i & 8) != 0) {
            str4 = browserProfile.colorHex;
        }
        if ((i & 16) != 0) {
            j = browserProfile.createdAt;
        }
        long j2 = j;
        return browserProfile.copy(str, str2, str3, str4, j2);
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
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final BrowserProfile copy(String id, String name, String emoji, String colorHex, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        return new BrowserProfile(id, name, emoji, colorHex, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserProfile)) {
            return false;
        }
        BrowserProfile browserProfile = (BrowserProfile) other;
        return Intrinsics.areEqual(this.id, browserProfile.id) && Intrinsics.areEqual(this.name, browserProfile.name) && Intrinsics.areEqual(this.emoji, browserProfile.emoji) && Intrinsics.areEqual(this.colorHex, browserProfile.colorHex) && this.createdAt == browserProfile.createdAt;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.emoji.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + Long.hashCode(this.createdAt);
    }

    public String toString() {
        return "BrowserProfile(id=" + this.id + ", name=" + this.name + ", emoji=" + this.emoji + ", colorHex=" + this.colorHex + ", createdAt=" + this.createdAt + ")";
    }

    public BrowserProfile(String id, String name, String emoji, String colorHex, long createdAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        this.id = id;
        this.name = name;
        this.emoji = emoji;
        this.colorHex = colorHex;
        this.createdAt = createdAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BrowserProfile(String str, String str2, String str3, String str4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = "profile_" + StringsKt.take(string, 8);
        }
        this(str, str2, (i & 4) != 0 ? "👤" : str3, (i & 8) != 0 ? "#FF6B35" : str4, (i & 16) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getEmoji() {
        return this.emoji;
    }

    public final String getColorHex() {
        return this.colorHex;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final String getContextId() {
        String str = this.id;
        if (StringsKt.isBlank(str)) {
            str = "profile_main";
        }
        return str;
    }

    public final boolean isMain() {
        return Intrinsics.areEqual(this.id, "profile_main");
    }
}
