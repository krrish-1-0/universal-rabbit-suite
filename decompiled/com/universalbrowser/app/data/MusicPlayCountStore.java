package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LocalMusicScanner.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nJ\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000e\u001a\u00020\u000bJ\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u000e\u001a\u00020\u000bR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/universalbrowser/app/data/MusicPlayCountStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getAll", "", "", "", "increment", "trackId", "reset", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MusicPlayCountStore {
    private static final String PREFS_NAME = "universal_browser_music_counts";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public MusicPlayCountStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final Map<Long, Integer> getAll() {
        Map<String, ?> all = this.prefs.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        Collection arrayList = new ArrayList();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(key);
            Long longOrNull = StringsKt.toLongOrNull(key);
            Pair pair = null;
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                Integer num = value instanceof Integer ? (Integer) value : null;
                if (num != null) {
                    pair = TuplesKt.to(Long.valueOf(jLongValue), Integer.valueOf(num.intValue()));
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
            all = all;
        }
        return MapsKt.toMap((List) arrayList);
    }

    public final Map<Long, Integer> increment(long trackId) {
        String key = String.valueOf(trackId);
        int next = this.prefs.getInt(key, 0) + 1;
        this.prefs.edit().putInt(key, next).apply();
        return getAll();
    }

    public final Map<Long, Integer> reset(long trackId) {
        this.prefs.edit().remove(String.valueOf(trackId)).apply();
        return getAll();
    }
}
