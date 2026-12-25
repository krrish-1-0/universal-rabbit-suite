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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ClonedAppStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\rJN\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\rJ\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rJ,\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\rJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/universalbrowser/app/data/ClonedAppStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getAll", "", "Lcom/universalbrowser/app/data/ClonedApp;", "profileId", "", "getById", "id", "cloneApp", "name", "url", "profileContextId", "useProfileLogin", "", "themeColor", "iconUrl", "rename", "newName", "updateMeta", "remove", "clearProfile", "", "save", "clones", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ClonedAppStore {
    private static final String KEY_CLONES = "clones_json";
    private static final String PREFS_NAME = "universal_browser_cloned_apps";
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ClonedAppStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public static /* synthetic */ List getAll$default(ClonedAppStore clonedAppStore, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return clonedAppStore.getAll(str);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x018b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0191  */
    /* JADX WARN: Code duplicated, block: B:43:0x0193  */
    /* JADX WARN: Code duplicated, block: B:46:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a4 A[SYNTHETIC] */
    public final List<ClonedApp> getAll(String profileId) {
        Object obj;
        List listEmptyList;
        List<ClonedApp> list;
        Collection arrayList;
        String strSanitizeContextSegment$app_debug;
        String str = "#38BDF8";
        String str2 = "profile_main";
        String raw = this.prefs.getString(KEY_CLONES, null);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            ClonedAppStore clonedAppStore = this;
            int i = 0;
            JSONArray jSONArray = new JSONArray(raw);
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i2 = 0;
            int length = jSONArray.length();
            while (i2 < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                int i3 = length;
                String raw2 = raw;
                try {
                    String strOptString = jSONObject.optString("id");
                    if (StringsKt.isBlank(strOptString)) {
                        strOptString = UUID.randomUUID().toString();
                    }
                    String str3 = strOptString;
                    ClonedAppStore clonedAppStore2 = clonedAppStore;
                    Companion companion2 = INSTANCE;
                    int i4 = i;
                    String strOptString2 = jSONObject.optString("url");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String strNormalizeUrl$app_debug = companion2.normalizeUrl$app_debug(strOptString2);
                    if (!StringsKt.isBlank(strNormalizeUrl$app_debug)) {
                        Companion companion3 = INSTANCE;
                        String strOptString3 = jSONObject.optString("profileId", str2);
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        String strSanitizeContextSegment$app_debug2 = companion3.sanitizeContextSegment$app_debug(strOptString3, str2);
                        boolean zOptBoolean = jSONObject.optBoolean("usesProfileLogin", true);
                        String strOptString4 = jSONObject.optString("contextId", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        String string = StringsKt.trim(strOptString4).toString();
                        if (!StringsKt.isBlank(string)) {
                            strSanitizeContextSegment$app_debug = INSTANCE.sanitizeContextSegment$app_debug(string, strSanitizeContextSegment$app_debug2);
                        } else if (zOptBoolean) {
                            strSanitizeContextSegment$app_debug = strSanitizeContextSegment$app_debug2;
                        } else {
                            Intrinsics.checkNotNull(str3);
                            strSanitizeContextSegment$app_debug = strSanitizeContextSegment$app_debug2 + "__clone_" + StringsKt.take(str3, 8);
                        }
                        Intrinsics.checkNotNull(str3);
                        String strOptString5 = jSONObject.optString("name", "App");
                        if (StringsKt.isBlank(strOptString5)) {
                            strOptString5 = "App";
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "ifBlank(...)");
                        String str4 = strOptString5;
                        String strOptString6 = jSONObject.optString("themeColor", str);
                        if (StringsKt.isBlank(strOptString6)) {
                            strOptString6 = str;
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString6, "ifBlank(...)");
                        String str5 = strOptString6;
                        String strOptString7 = jSONObject.optString("iconUrl", "");
                        Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                        listCreateListBuilder.add(new ClonedApp(str3, str4, strNormalizeUrl$app_debug, strSanitizeContextSegment$app_debug, strSanitizeContextSegment$app_debug2, str5, strOptString7, zOptBoolean, jSONObject.optLong("createdAt", 0L)));
                    }
                    i2++;
                    str = str;
                    length = i3;
                    clonedAppStore = clonedAppStore2;
                    raw = raw2;
                    i = i4;
                    str2 = str2;
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    listEmptyList = CollectionsKt.emptyList();
                    if (Result.isFailure-impl(obj)) {
                        obj = listEmptyList;
                    }
                    list = (List) obj;
                    if (profileId == null) {
                        return list;
                    }
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (Intrinsics.areEqual(((ClonedApp) obj2).getProfileId(), profileId)) {
                            arrayList.add(obj2);
                        }
                    }
                    return (List) arrayList;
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
        list = (List) obj;
        if (profileId == null) {
            return list;
        }
        arrayList = new ArrayList();
        while (r7.hasNext()) {
            if (Intrinsics.areEqual(((ClonedApp) obj2).getProfileId(), profileId)) {
                arrayList.add(obj2);
            }
        }
        return (List) arrayList;
    }

    public final ClonedApp getById(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Object obj = null;
        for (Object obj2 : getAll$default(this, null, 1, null)) {
            if (Intrinsics.areEqual(((ClonedApp) obj2).getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (ClonedApp) obj;
    }

    public static /* synthetic */ List cloneApp$default(ClonedAppStore clonedAppStore, String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "profile_main";
        }
        if ((i & 8) != 0) {
            str4 = "profile_main";
        }
        if ((i & 16) != 0) {
            z = true;
        }
        if ((i & 32) != 0) {
            str5 = "#38BDF8";
        }
        if ((i & 64) != 0) {
            str6 = "";
        }
        return clonedAppStore.cloneApp(str, str2, str3, str4, z, str5, str6);
    }

    public final List<ClonedApp> cloneApp(String name, String url, String profileId, String profileContextId, boolean useProfileLogin, String themeColor, String iconUrl) throws JSONException {
        int i;
        String label;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(profileContextId, "profileContextId");
        Intrinsics.checkNotNullParameter(themeColor, "themeColor");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        String cleanUrl = INSTANCE.normalizeUrl$app_debug(url);
        if (StringsKt.isBlank(cleanUrl)) {
            return getAll$default(this, null, 1, null);
        }
        String safeProfileId = INSTANCE.sanitizeContextSegment$app_debug(profileId, "profile_main");
        Companion companion = INSTANCE;
        String str = profileContextId;
        if (StringsKt.isBlank(str)) {
            str = safeProfileId;
        }
        String safeProfileContext = companion.sanitizeContextSegment$app_debug(str, safeProfileId);
        Iterable existing = getAll$default(this, null, 1, null);
        Iterable<ClonedApp> iterable = existing;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (ClonedApp clonedApp : iterable) {
                if (Intrinsics.areEqual(clonedApp.getProfileId(), safeProfileId) && StringsKt.equals(clonedApp.getUrl(), cleanUrl, true)) {
                    i++;
                    if (i < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        int sameCount = i;
        String string = StringsKt.trim(name).toString();
        if (StringsKt.isBlank(string)) {
            string = cleanUrl;
        }
        String baseName = StringsKt.take(string, 52);
        if (sameCount > 0 && !StringsKt.contains$default(baseName, "#", false, 2, (Object) null)) {
            label = baseName + " #" + (sameCount + 1);
        } else {
            label = baseName;
        }
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        String contextKey = useProfileLogin ? safeProfileContext : safeProfileContext + "__clone_" + StringsKt.take(id, 8);
        String str2 = themeColor;
        if (StringsKt.isBlank(str2)) {
            str2 = "#38BDF8";
        }
        ClonedApp clone = new ClonedApp(id, label, cleanUrl, contextKey, safeProfileId, str2, iconUrl, useProfileLogin, 0L, 256, null);
        List<ClonedApp> listPlus = CollectionsKt.plus(CollectionsKt.listOf(clone), existing);
        save(listPlus);
        return listPlus;
    }

    public final List<ClonedApp> rename(String id, String newName) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newName, "newName");
        String clean = StringsKt.trim(newName).toString();
        if (StringsKt.isBlank(clean)) {
            return getAll$default(this, null, 1, null);
        }
        Iterable<ClonedApp> all$default = getAll$default(this, null, 1, null);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(all$default, 10));
        for (ClonedApp clonedAppCopy$default : all$default) {
            if (Intrinsics.areEqual(clonedAppCopy$default.getId(), id)) {
                clonedAppCopy$default = ClonedApp.copy$default(clonedAppCopy$default, null, StringsKt.take(clean, 60), null, null, null, null, null, false, 0L, 509, null);
            }
            arrayList.add(clonedAppCopy$default);
        }
        List updated = (List) arrayList;
        save(updated);
        return updated;
    }

    public static /* synthetic */ List updateMeta$default(ClonedAppStore clonedAppStore, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return clonedAppStore.updateMeta(str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    public final List<ClonedApp> updateMeta(String id, String themeColor, String iconUrl) throws JSONException {
        String themeColor2;
        String iconUrl2;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable<ClonedApp> all$default = getAll$default(this, null, 1, null);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(all$default, 10));
        for (ClonedApp clonedAppCopy$default : all$default) {
            if (Intrinsics.areEqual(clonedAppCopy$default.getId(), id)) {
                if (themeColor == null) {
                    themeColor2 = clonedAppCopy$default.getThemeColor();
                } else {
                    themeColor2 = !StringsKt.isBlank(themeColor) ? themeColor : null;
                    if (themeColor2 == null) {
                        themeColor2 = clonedAppCopy$default.getThemeColor();
                    }
                }
                String str = themeColor2;
                if (iconUrl == null) {
                    iconUrl2 = clonedAppCopy$default.getIconUrl();
                } else {
                    iconUrl2 = !StringsKt.isBlank(iconUrl) ? iconUrl : null;
                    if (iconUrl2 == null) {
                        iconUrl2 = clonedAppCopy$default.getIconUrl();
                    }
                }
                clonedAppCopy$default = ClonedApp.copy$default(clonedAppCopy$default, null, null, null, null, null, str, iconUrl2, false, 0L, 415, null);
            }
            arrayList.add(clonedAppCopy$default);
        }
        List updated = (List) arrayList;
        save(updated);
        return updated;
    }

    public final List<ClonedApp> remove(String id) throws JSONException {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable all$default = getAll$default(this, null, 1, null);
        Collection arrayList = new ArrayList();
        for (Object obj : all$default) {
            if (!Intrinsics.areEqual(((ClonedApp) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        save(updated);
        return updated;
    }

    public final void clearProfile(String profileId) throws JSONException {
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Iterable all$default = getAll$default(this, null, 1, null);
        Collection arrayList = new ArrayList();
        for (Object obj : all$default) {
            if (!Intrinsics.areEqual(((ClonedApp) obj).getProfileId(), profileId)) {
                arrayList.add(obj);
            }
        }
        save((List) arrayList);
    }

    private final void save(List<ClonedApp> clones) throws JSONException {
        String str;
        JSONArray arr = new JSONArray();
        for (ClonedApp clonedApp : clones) {
            String str2 = "profile_main";
            if (clonedApp.getUsesProfileLogin()) {
                String profileId = clonedApp.getProfileId();
                if (!StringsKt.isBlank(profileId)) {
                    str2 = profileId;
                }
                str = str2;
            } else {
                String profileId2 = clonedApp.getProfileId();
                if (!StringsKt.isBlank(profileId2)) {
                    str2 = profileId2;
                }
                str = ((Object) str2) + "__clone_" + StringsKt.take(clonedApp.getId(), 8);
            }
            JSONObject jSONObjectPut = new JSONObject().put("id", clonedApp.getId()).put("name", clonedApp.getName()).put("url", clonedApp.getUrl());
            Companion companion = INSTANCE;
            String contextId = clonedApp.getContextId();
            if (StringsKt.isBlank(contextId)) {
                contextId = str;
            }
            arr.put(jSONObjectPut.put("contextId", companion.sanitizeContextSegment$app_debug(contextId, str)).put("profileId", clonedApp.getProfileId()).put("themeColor", clonedApp.getThemeColor()).put("iconUrl", clonedApp.getIconUrl()).put("usesProfileLogin", clonedApp.getUsesProfileLogin()).put("createdAt", clonedApp.getCreatedAt()));
        }
        this.prefs.edit().putString(KEY_CLONES, arr.toString()).apply();
    }

    /* JADX INFO: compiled from: ClonedAppStore.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\tJ\u001d\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/universalbrowser/app/data/ClonedAppStore$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_CLONES", "normalizeUrl", "raw", "normalizeUrl$app_debug", "sanitizeContextSegment", "fallback", "sanitizeContextSegment$app_debug", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String normalizeUrl$app_debug(String raw) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            String trimmed = StringsKt.trim(raw).toString();
            boolean z = true;
            if (trimmed.length() == 0) {
                return "";
            }
            if (StringsKt.startsWith(trimmed, "http://", true) || StringsKt.startsWith(trimmed, "https://", true)) {
                return trimmed;
            }
            String str = trimmed;
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    if (CharsKt.isWhitespace(str.charAt(i))) {
                        break;
                    }
                    i++;
                } else {
                    z = false;
                    break;
                }
            }
            if (!z && StringsKt.contains$default(trimmed, ".", false, 2, (Object) null)) {
                return "https://" + trimmed;
            }
            return trimmed;
        }

        public final String sanitizeContextSegment$app_debug(String raw, String fallback) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(fallback, "fallback");
            String cleaned = StringsKt.trim(new Regex("_+").replace(new Regex("[^a-zA-Z0-9_-]").replace(StringsKt.trim(raw).toString(), "_"), "_"), new char[]{'_'});
            String str = cleaned;
            if (StringsKt.isBlank(str)) {
                str = fallback;
            }
            return str;
        }
    }
}
