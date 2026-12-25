package com.universalbrowser.app.data;

import androidx.compose.ui.graphics.ColorKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppearanceStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0017B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000ej\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0018"}, d2 = {"Lcom/universalbrowser/app/data/AccentPreset;", "", "id", "", "displayName", "primary", "Landroidx/compose/ui/graphics/Color;", "secondary", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JJ)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getPrimary-0d7_KjU", "()J", "J", "getSecondary-0d7_KjU", "BRAVE_EMBER", "CYBER_NEON", "ROYAL_AMETHYST", "SAKURA_ROSE", "EMERALD_MINT", "SOLAR_GOLD", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum AccentPreset {
    BRAVE_EMBER("brave_ember", "Ember", ColorKt.Color(4292434744L), ColorKt.Color(4293428314L)),
    CYBER_NEON("cyber_neon", "Ocean Blue", ColorKt.Color(4282090230L), ColorKt.Color(4284524026L)),
    ROYAL_AMETHYST("royal_amethyst", "Amethyst", ColorKt.Color(4286343910L), ColorKt.Color(4288383984L)),
    SAKURA_ROSE("sakura_rose", "Soft Rose", ColorKt.Color(4292242062L), ColorKt.Color(4293233576L)),
    EMERALD_MINT("emerald_mint", "Emerald", ColorKt.Color(4281245275L), ColorKt.Color(4283152505L)),
    SOLAR_GOLD("solar_gold", "Warm Amber", ColorKt.Color(4292446763L), ColorKt.Color(4293437518L));

    private final String displayName;
    private final String id;
    private final long primary;
    private final long secondary;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<AccentPreset> getEntries() {
        return $ENTRIES;
    }

    AccentPreset(String id, String displayName, long primary, long secondary) {
        this.id = id;
        this.displayName = displayName;
        this.primary = primary;
        this.secondary = secondary;
    }

    public final String getId() {
        return this.id;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: getPrimary-0d7_KjU, reason: not valid java name and from getter */
    public final long getPrimary() {
        return this.primary;
    }

    /* JADX INFO: renamed from: getSecondary-0d7_KjU, reason: not valid java name and from getter */
    public final long getSecondary() {
        return this.secondary;
    }

    /* JADX INFO: compiled from: AppearanceStore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/universalbrowser/app/data/AccentPreset$Companion;", "", "<init>", "()V", "fromId", "Lcom/universalbrowser/app/data/AccentPreset;", "id", "", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AccentPreset fromId(String id) {
            Object next;
            Iterator it = AccentPreset.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((AccentPreset) next).getId(), id));
            AccentPreset accentPreset = (AccentPreset) next;
            return accentPreset == null ? AccentPreset.BRAVE_EMBER : accentPreset;
        }
    }
}
