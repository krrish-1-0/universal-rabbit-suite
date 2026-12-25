package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProfileStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\rJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\rJ\u0016\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/universalbrowser/app/data/ProfileStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getAll", "", "Lcom/universalbrowser/app/data/BrowserProfile;", "getActiveId", "", "setActiveId", "", "id", "create", "name", "emoji", "colorHex", "remove", "save", "profiles", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProfileStore {
    private static final String KEY_ACTIVE_PROFILE = "active_profile_id";
    private static final String KEY_PROFILES = "profiles_json";
    private static final String PREFS_NAME = "universal_browser_profiles";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public ProfileStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final List<BrowserProfile> getAll() {
        Object objListOf;
        String str = "optString(...)";
        String raw = this.prefs.getString(KEY_PROFILES, null);
        if (raw == null) {
            BrowserProfile defaultProfile = new BrowserProfile("profile_main", "Main Profile", "🐰", "#FF6B35", 0L, 16, null);
            save(CollectionsKt.listOf(defaultProfile));
            setActiveId(defaultProfile.getId());
            return CollectionsKt.listOf(defaultProfile);
        }
        try {
            Result.Companion companion = Result.Companion;
            ProfileStore profileStore = this;
            JSONArray jSONArray = new JSONArray(raw);
            boolean z = false;
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i = 0;
            int length = jSONArray.length();
            while (true) {
                String str2 = "profile_main";
                if (i >= length) {
                    break;
                }
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("id");
                if (Intrinsics.areEqual(string, "default")) {
                    z = true;
                } else {
                    str2 = string;
                }
                String str3 = str2;
                Intrinsics.checkNotNull(str3);
                String string2 = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String strOptString = jSONObject.optString("emoji", "👤");
                Intrinsics.checkNotNullExpressionValue(strOptString, str);
                String strOptString2 = jSONObject.optString("colorHex", "#FF6B35");
                Intrinsics.checkNotNullExpressionValue(strOptString2, str);
                listCreateListBuilder.add(new BrowserProfile(str3, string2, strOptString, strOptString2, jSONObject.optLong("createdAt", 0L)));
                i++;
                str = str;
            }
            List listBuild = CollectionsKt.build(listCreateListBuilder);
            if (listBuild.isEmpty()) {
                listBuild = CollectionsKt.listOf(new BrowserProfile("profile_main", "Main Profile", "🐰", "#FF6B35", 0L, 16, null));
            }
            List list = listBuild;
            if (z) {
                profileStore.save(list);
                if (Intrinsics.areEqual(profileStore.getActiveId(), "default")) {
                    profileStore.setActiveId("profile_main");
                }
            }
            objListOf = Result.constructor-impl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objListOf = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(objListOf) != null) {
            objListOf = CollectionsKt.listOf(new BrowserProfile("profile_main", "Main Profile", "🐰", "#FF6B35", 0L, 16, null));
        }
        return (List) objListOf;
    }

    public final String getActiveId() {
        String stored = this.prefs.getString(KEY_ACTIVE_PROFILE, "profile_main");
        String str = stored;
        return ((str == null || StringsKt.isBlank(str)) || Intrinsics.areEqual(stored, "default")) ? "profile_main" : stored;
    }

    public final void setActiveId(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        String str = id;
        if (StringsKt.isBlank(str)) {
            str = "profile_main";
        }
        String safeId = str;
        this.prefs.edit().putString(KEY_ACTIVE_PROFILE, safeId).apply();
    }

    public static /* synthetic */ List create$default(ProfileStore profileStore, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "👤";
        }
        if ((i & 4) != 0) {
            str3 = "#3B82F6";
        }
        return profileStore.create(str, str2, str3);
    }

    public final List<BrowserProfile> create(String name, String emoji, String colorHex) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        String string = StringsKt.trim(name).toString();
        if (StringsKt.isBlank(string)) {
            string = "Profile " + (getAll().size() + 1);
        }
        String clean = string;
        List<BrowserProfile> all = getAll();
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        List<BrowserProfile> listPlus = CollectionsKt.plus(all, new BrowserProfile("profile_" + StringsKt.take(string2, 8), clean, emoji, colorHex, 0L, 16, null));
        save(listPlus);
        return listPlus;
    }

    public final List<BrowserProfile> remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (Intrinsics.areEqual(id, "profile_main")) {
            return getAll();
        }
        List<BrowserProfile> all = getAll();
        if (all.size() <= 1) {
            return all;
        }
        Collection arrayList = new ArrayList();
        for (Object obj : all) {
            if (!Intrinsics.areEqual(((BrowserProfile) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        save(updated);
        if (Intrinsics.areEqual(getActiveId(), id)) {
            setActiveId("profile_main");
        }
        return updated;
    }

    private final void save(List<BrowserProfile> profiles) {
        JSONArray arr = new JSONArray();
        for (BrowserProfile browserProfile : profiles) {
            arr.put(new JSONObject().put("id", browserProfile.getId()).put("name", browserProfile.getName()).put("emoji", browserProfile.getEmoji()).put("colorHex", browserProfile.getColorHex()).put("createdAt", browserProfile.getCreatedAt()));
        }
        this.prefs.edit().putString(KEY_PROFILES, arr.toString()).apply();
    }
}
