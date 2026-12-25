package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PlaylistStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\nJ\u0014\u0010\u0011\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\nJ\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0014J\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0018J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\nJ\u0014\u0010\u001d\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\nR\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/universalbrowser/app/data/PlaylistStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "loadTracks", "", "Lcom/universalbrowser/app/data/PlaylistTrack;", "saveTracks", "", "tracks", "loadCustomPlatforms", "Lcom/universalbrowser/app/data/CustomPlatformRule;", "saveCustomPlatforms", "rules", "getTargetPlatform", "Lcom/universalbrowser/app/data/SocialPlatform;", "setTargetPlatform", "platform", "getAutoAddMode", "", "setAutoAddMode", "enabled", "loadSmartPlaylists", "Lcom/universalbrowser/app/data/SmartPlaylist;", "saveSmartPlaylists", "playlists", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlaylistStore {
    private static final String KEY_AUTO_ADD = "auto_add_mode";
    private static final String KEY_CUSTOM_PLATFORMS = "custom_platforms_json";
    private static final String KEY_SMART_PLAYLISTS = "smart_playlists_json";
    private static final String KEY_TARGET_PLATFORM = "target_platform";
    private static final String KEY_TRACKS = "tracks_json";
    private static final String PREFS_NAME = "universal_browser_playlist";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public PlaylistStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c0  */
    public final List<PlaylistTrack> loadTracks() {
        Object obj;
        List listEmptyList;
        String str = "getString(...)";
        String raw = this.prefs.getString(KEY_TRACKS, null);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            PlaylistStore playlistStore = this;
            JSONArray jSONArray = new JSONArray(raw);
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i = 0;
            int length = jSONArray.length();
            while (i < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("id", UUID.randomUUID().toString());
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string = jSONObject.getString("title");
                Intrinsics.checkNotNullExpressionValue(string, str);
                String string2 = jSONObject.getString("url");
                Intrinsics.checkNotNullExpressionValue(string2, str);
                String str2 = str;
                String strOptString2 = jSONObject.optString("detectedPlatform", "Web Link");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String raw2 = raw;
                PlaylistStore playlistStore2 = playlistStore;
                try {
                    long jOptLong = jSONObject.optLong("durationSeconds", 0L);
                    String strOptString3 = jSONObject.optString("thumbnailUrl", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                    listCreateListBuilder.add(new PlaylistTrack(strOptString, string, string2, strOptString2, jOptLong, strOptString3));
                    i++;
                    str = str2;
                    raw = raw2;
                    playlistStore = playlistStore2;
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    listEmptyList = CollectionsKt.emptyList();
                    if (Result.isFailure-impl(obj)) {
                        obj = listEmptyList;
                    }
                    return (List) obj;
                }
            }
            obj = Result.constructor-impl(CollectionsKt.build(listCreateListBuilder));
        } catch (Throwable th2) {
            th = th2;
        }
        listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public final void saveTracks(List<PlaylistTrack> tracks) {
        Intrinsics.checkNotNullParameter(tracks, "tracks");
        JSONArray arr = new JSONArray();
        for (PlaylistTrack playlistTrack : tracks) {
            arr.put(new JSONObject().put("id", playlistTrack.getId()).put("title", playlistTrack.getTitle()).put("url", playlistTrack.getUrl()).put("detectedPlatform", playlistTrack.getDetectedPlatform()).put("durationSeconds", playlistTrack.getDurationSeconds()).put("thumbnailUrl", playlistTrack.getThumbnailUrl()));
        }
        this.prefs.edit().putString(KEY_TRACKS, arr.toString()).apply();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    public final List<CustomPlatformRule> loadCustomPlatforms() {
        Object obj;
        List listEmptyList;
        String raw = this.prefs.getString(KEY_CUSTOM_PLATFORMS, null);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            PlaylistStore playlistStore = this;
            JSONArray jSONArray = new JSONArray(raw);
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i = 0;
            int length = jSONArray.length();
            while (i < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("domains");
                if (jSONArrayOptJSONArray == null) {
                    try {
                        jSONArrayOptJSONArray = new JSONArray();
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj)) {
                            obj = listEmptyList;
                        }
                        return (List) obj;
                    }
                }
                List listCreateListBuilder2 = CollectionsKt.createListBuilder(jSONArrayOptJSONArray.length());
                int length2 = jSONArrayOptJSONArray.length();
                String raw2 = raw;
                int i2 = 0;
                while (i2 < length2) {
                    int i3 = length2;
                    try {
                        listCreateListBuilder2.add(jSONArrayOptJSONArray.getString(i2));
                        i2++;
                        length2 = i3;
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj)) {
                            obj = listEmptyList;
                        }
                        return (List) obj;
                    }
                }
                List listBuild = CollectionsKt.build(listCreateListBuilder2);
                String strOptString = jSONObject.optString("id", UUID.randomUUID().toString());
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("searchTemplate");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                listCreateListBuilder.add(new CustomPlatformRule(strOptString, string, listBuild, string2));
                i++;
                raw = raw2;
            }
            obj = Result.constructor-impl(CollectionsKt.build(listCreateListBuilder));
        } catch (Throwable th3) {
            th = th3;
        }
        listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public final void saveCustomPlatforms(List<CustomPlatformRule> rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        JSONArray arr = new JSONArray();
        for (CustomPlatformRule customPlatformRule : rules) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = customPlatformRule.getDomains().iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            arr.put(new JSONObject().put("id", customPlatformRule.getId()).put("name", customPlatformRule.getName()).put("domains", jSONArray).put("searchTemplate", customPlatformRule.getSearchTemplate()));
        }
        this.prefs.edit().putString(KEY_CUSTOM_PLATFORMS, arr.toString()).apply();
    }

    public final SocialPlatform getTargetPlatform() {
        return SocialPlatform.INSTANCE.fromId(this.prefs.getString(KEY_TARGET_PLATFORM, SocialPlatform.AUTO.getId()));
    }

    public final void setTargetPlatform(SocialPlatform platform) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.prefs.edit().putString(KEY_TARGET_PLATFORM, platform.getId()).apply();
    }

    public final boolean getAutoAddMode() {
        return this.prefs.getBoolean(KEY_AUTO_ADD, true);
    }

    public final void setAutoAddMode(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_AUTO_ADD, enabled).apply();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0181  */
    public final List<SmartPlaylist> loadSmartPlaylists() throws JSONException {
        Object obj;
        List listEmptyList;
        String raw;
        PlaylistStore playlistStore;
        int i;
        String raw2 = this.prefs.getString(KEY_SMART_PLAYLISTS, null);
        if (raw2 == null) {
            List<SmartPlaylist> listListOf = CollectionsKt.listOf(new SmartPlaylist[]{new SmartPlaylist("pl_1", "Favorites", 1, null, 8, null), new SmartPlaylist("pl_3", "Top Picks", 3, null, 8, null), new SmartPlaylist("pl_5", "Mega Hits", 5, null, 8, null)});
            saveSmartPlaylists(listListOf);
            return listListOf;
        }
        try {
            Result.Companion companion = Result.Companion;
            PlaylistStore playlistStore2 = this;
            int i2 = 0;
            JSONArray jSONArray = new JSONArray(raw2);
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i3 = 0;
            int length = jSONArray.length();
            while (i3 < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tracks");
                if (jSONArrayOptJSONArray == null) {
                    try {
                        jSONArrayOptJSONArray = new JSONArray();
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj)) {
                            obj = listEmptyList;
                        }
                        return (List) obj;
                    }
                }
                List listCreateListBuilder2 = CollectionsKt.createListBuilder(jSONArrayOptJSONArray.length());
                int length2 = jSONArrayOptJSONArray.length();
                int i4 = 0;
                while (true) {
                    raw = raw2;
                    playlistStore = playlistStore2;
                    i = i2;
                    if (i4 >= length2) {
                        break;
                    }
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                        int i5 = i4;
                        String strOptString = jSONObject2.optString("id", UUID.randomUUID().toString());
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        String string = jSONObject2.getString("title");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = jSONObject2.getString("url");
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String strOptString2 = jSONObject2.optString("detectedPlatform", "YouTube");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        listCreateListBuilder2.add(new PlaylistTrack(strOptString, string, string2, strOptString2, 0L, null, 48, null));
                        i4 = i5 + 1;
                        raw2 = raw;
                        playlistStore2 = playlistStore;
                        i2 = i;
                        length2 = length2;
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj)) {
                            obj = listEmptyList;
                        }
                        return (List) obj;
                    }
                }
                List listBuild = CollectionsKt.build(listCreateListBuilder2);
                String strOptString3 = jSONObject.optString("id", UUID.randomUUID().toString());
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String string3 = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                listCreateListBuilder.add(new SmartPlaylist(strOptString3, string3, (!jSONObject.has("triggerLikes") || jSONObject.isNull("triggerLikes")) ? null : Integer.valueOf(jSONObject.getInt("triggerLikes")), listBuild));
                i3++;
                raw2 = raw;
                playlistStore2 = playlistStore;
                i2 = i;
            }
            obj = Result.constructor-impl(CollectionsKt.build(listCreateListBuilder));
        } catch (Throwable th3) {
            th = th3;
        }
        listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public final void saveSmartPlaylists(List<SmartPlaylist> playlists) throws JSONException {
        Intrinsics.checkNotNullParameter(playlists, "playlists");
        JSONArray arr = new JSONArray();
        List<SmartPlaylist> list = playlists;
        for (SmartPlaylist smartPlaylist : list) {
            JSONArray jSONArray = new JSONArray();
            for (PlaylistTrack playlistTrack : smartPlaylist.getTracks()) {
                jSONArray.put(new JSONObject().put("id", playlistTrack.getId()).put("title", playlistTrack.getTitle()).put("url", playlistTrack.getUrl()).put("detectedPlatform", playlistTrack.getDetectedPlatform()));
                list = list;
            }
            Iterable iterable = list;
            JSONObject jSONObjectPut = new JSONObject().put("id", smartPlaylist.getId()).put("name", smartPlaylist.getName()).put("tracks", jSONArray);
            if (smartPlaylist.getTriggerLikes() != null) {
                jSONObjectPut.put("triggerLikes", smartPlaylist.getTriggerLikes().intValue());
            }
            arr.put(jSONObjectPut);
            list = iterable;
        }
        this.prefs.edit().putString(KEY_SMART_PLAYLISTS, arr.toString()).apply();
    }
}
