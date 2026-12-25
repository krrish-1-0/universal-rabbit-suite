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

/* JADX INFO: compiled from: WebAppStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000b\u001a\u00020\nJ:\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\nJ&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nJ\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nJ\u001e\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\nH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/universalbrowser/app/data/WebAppStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "keyFor", "", "profileId", "getAll", "", "Lcom/universalbrowser/app/data/InstalledWebApp;", "install", "name", "url", "iconUrl", "themeColor", "rename", "id", "newName", "uninstall", "clearProfile", "", "save", "apps", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebAppStore {
    private static final String KEY_APPS = "installed_webapps_json";
    private static final String PREFS_NAME = "universal_browser_webapps";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public WebAppStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    private final String keyFor(String profileId) {
        String str = profileId;
        if (StringsKt.isBlank(str)) {
            str = "profile_main";
        }
        String safe = str;
        return Intrinsics.areEqual(safe, "profile_main") ? KEY_APPS : "installed_webapps_json_" + safe;
    }

    public static /* synthetic */ List getAll$default(WebAppStore webAppStore, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "profile_main";
        }
        return webAppStore.getAll(str);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0164  */
    public final List<InstalledWebApp> getAll(String profileId) {
        Object obj;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        String key = keyFor(profileId);
        String raw = this.prefs.getString(key, null);
        if (raw == null) {
            if (!Intrinsics.areEqual(profileId, "profile_main")) {
                return CollectionsKt.emptyList();
            }
            List<InstalledWebApp> listListOf = CollectionsKt.listOf(new InstalledWebApp[]{new InstalledWebApp("default_yt", "YouTube", "https://m.youtube.com", 0L, "https://www.google.com/s2/favicons?domain=youtube.com&sz=128", "#FF0000", 8, null), new InstalledWebApp("default_wiki", "Wikipedia", "https://en.m.wikipedia.org", 0L, "https://www.google.com/s2/favicons?domain=wikipedia.org&sz=128", "#38BDF8", 8, null)});
            save(listListOf, profileId);
            return listListOf;
        }
        try {
            Result.Companion companion = Result.Companion;
            WebAppStore webAppStore = this;
            JSONArray jSONArray = new JSONArray(raw);
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i = 0;
            int length = jSONArray.length();
            while (i < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                ClonedAppStore.Companion companion2 = ClonedAppStore.INSTANCE;
                String strOptString = jSONObject.optString("url");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strNormalizeUrl$app_debug = companion2.normalizeUrl$app_debug(strOptString);
                if (!StringsKt.isBlank(strNormalizeUrl$app_debug)) {
                    String strOptString2 = jSONObject.optString("id");
                    if (StringsKt.isBlank(strOptString2)) {
                        try {
                            strOptString2 = UUID.randomUUID().toString();
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion3 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                            listEmptyList = CollectionsKt.emptyList();
                            if (Result.isFailure-impl(obj)) {
                                obj = listEmptyList;
                            }
                            return (List) obj;
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "ifBlank(...)");
                    String str = strOptString2;
                    String strOptString3 = jSONObject.optString("name", strNormalizeUrl$app_debug);
                    if (StringsKt.isBlank(strOptString3)) {
                        strOptString3 = strNormalizeUrl$app_debug;
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString3, "ifBlank(...)");
                    String str2 = strOptString3;
                    try {
                        long jOptLong = jSONObject.optLong("createdAt", 0L);
                        String strOptString4 = jSONObject.optString("iconUrl", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        String strOptString5 = jSONObject.optString("themeColor", "#38BDF8");
                        if (StringsKt.isBlank(strOptString5)) {
                            strOptString5 = "#38BDF8";
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "ifBlank(...)");
                        listCreateListBuilder.add(new InstalledWebApp(str, str2, strNormalizeUrl$app_debug, jOptLong, strOptString4, strOptString5));
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion4 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                        listEmptyList = CollectionsKt.emptyList();
                        if (Result.isFailure-impl(obj)) {
                            obj = listEmptyList;
                        }
                        return (List) obj;
                    }
                }
                i++;
                key = key;
                raw = raw;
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

    public final List<InstalledWebApp> install(String name, String url, String profileId, String iconUrl, String themeColor) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        String cleanUrl = ClonedAppStore.INSTANCE.normalizeUrl$app_debug(url);
        if (StringsKt.isBlank(cleanUrl)) {
            return getAll(profileId);
        }
        String string = StringsKt.trim(name).toString();
        if (StringsKt.isBlank(string)) {
            string = cleanUrl;
        }
        String cleanName = StringsKt.take(string, 40);
        Iterable all = getAll(profileId);
        Collection arrayList = new ArrayList();
        for (Object obj : all) {
            if (!StringsKt.equals(((InstalledWebApp) obj).getUrl(), cleanUrl, true)) {
                arrayList.add(obj);
            }
        }
        List filtered = (List) arrayList;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String str = themeColor;
        if (StringsKt.isBlank(str)) {
            str = "#38BDF8";
        }
        List<InstalledWebApp> listPlus = CollectionsKt.plus(CollectionsKt.listOf(new InstalledWebApp(string2, cleanName, cleanUrl, 0L, iconUrl, str, 8, null)), filtered);
        save(listPlus, profileId);
        return listPlus;
    }

    public static /* synthetic */ List rename$default(WebAppStore webAppStore, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "profile_main";
        }
        return webAppStore.rename(str, str2, str3);
    }

    public final List<InstalledWebApp> rename(String id, String newName, String profileId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        String clean = StringsKt.trim(newName).toString();
        if (StringsKt.isBlank(clean)) {
            return getAll(profileId);
        }
        Iterable<InstalledWebApp> all = getAll(profileId);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(all, 10));
        for (InstalledWebApp installedWebAppCopy$default : all) {
            if (Intrinsics.areEqual(installedWebAppCopy$default.getId(), id)) {
                installedWebAppCopy$default = InstalledWebApp.copy$default(installedWebAppCopy$default, null, StringsKt.take(clean, 40), null, 0L, null, null, 61, null);
            }
            arrayList.add(installedWebAppCopy$default);
        }
        List updated = (List) arrayList;
        save(updated, profileId);
        return updated;
    }

    public static /* synthetic */ List uninstall$default(WebAppStore webAppStore, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "profile_main";
        }
        return webAppStore.uninstall(str, str2);
    }

    public final List<InstalledWebApp> uninstall(String id, String profileId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Iterable all = getAll(profileId);
        Collection arrayList = new ArrayList();
        for (Object obj : all) {
            if (!Intrinsics.areEqual(((InstalledWebApp) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        save(updated, profileId);
        return updated;
    }

    public final void clearProfile(String profileId) {
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        if (Intrinsics.areEqual(profileId, "profile_main")) {
            return;
        }
        this.prefs.edit().remove(keyFor(profileId)).apply();
    }

    private final void save(List<InstalledWebApp> apps, String profileId) {
        JSONArray array = new JSONArray();
        for (InstalledWebApp installedWebApp : apps) {
            array.put(new JSONObject().put("id", installedWebApp.getId()).put("name", installedWebApp.getName()).put("url", installedWebApp.getUrl()).put("createdAt", installedWebApp.getCreatedAt()).put("iconUrl", installedWebApp.getIconUrl()).put("themeColor", installedWebApp.getThemeColor()));
        }
        this.prefs.edit().putString(keyFor(profileId), array.toString()).apply();
    }
}
