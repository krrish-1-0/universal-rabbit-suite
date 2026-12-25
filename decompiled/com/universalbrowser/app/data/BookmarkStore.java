package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BookmarkStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/universalbrowser/app/data/BookmarkStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getAll", "", "Lcom/universalbrowser/app/data/Bookmark;", "isBookmarked", "", "url", "", "add", "title", "remove", "save", "", "bookmarks", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookmarkStore {
    private static final String KEY_BOOKMARKS = "bookmarks_json";
    private static final String PREFS_NAME = "universal_browser_bookmarks";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public BookmarkStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final List<Bookmark> getAll() {
        Object obj;
        String str = "url";
        String str2 = "optString(...)";
        String raw = this.prefs.getString(KEY_BOOKMARKS, null);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            BookmarkStore bookmarkStore = this;
            JSONArray jSONArray = new JSONArray(raw);
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i = 0;
            int length = jSONArray.length();
            while (i < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("id", UUID.randomUUID().toString());
                Intrinsics.checkNotNullExpressionValue(strOptString, str2);
                String strOptString2 = jSONObject.optString("title", jSONObject.optString(str, ""));
                Intrinsics.checkNotNullExpressionValue(strOptString2, str2);
                String string = jSONObject.getString(str);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                listCreateListBuilder.add(new Bookmark(strOptString, strOptString2, string, jSONObject.optLong("createdAt", 0L)));
                i++;
                str = str;
                str2 = str2;
            }
            obj = Result.constructor-impl(CollectionsKt.sortedWith(CollectionsKt.build(listCreateListBuilder), new Comparator() { // from class: com.universalbrowser.app.data.BookmarkStore$getAll$lambda$0$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((Bookmark) t2).getCreatedAt()), Long.valueOf(((Bookmark) t).getCreatedAt()));
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public final boolean isBookmarked(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Iterable all = getAll();
        if ((all instanceof Collection) && ((Collection) all).isEmpty()) {
            return false;
        }
        Iterator it = all.iterator();
        while (it.hasNext()) {
            if (StringsKt.equals(((Bookmark) it.next()).getUrl(), StringsKt.trim(url).toString(), true)) {
                return true;
            }
        }
        return false;
    }

    public final List<Bookmark> add(String title, String url) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        String cleanUrl = StringsKt.trim(url).toString();
        if (StringsKt.isBlank(cleanUrl)) {
            return getAll();
        }
        String string = StringsKt.trim(title).toString();
        if (StringsKt.isBlank(string)) {
            string = cleanUrl;
        }
        String cleanTitle = string;
        Iterable all = getAll();
        Collection arrayList = new ArrayList();
        for (Object obj : all) {
            if (!StringsKt.equals(((Bookmark) obj).getUrl(), cleanUrl, true)) {
                arrayList.add(obj);
            }
        }
        List current = (List) arrayList;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        List<Bookmark> listPlus = CollectionsKt.plus(CollectionsKt.listOf(new Bookmark(string2, cleanTitle, cleanUrl, 0L, 8, null)), current);
        save(listPlus);
        return listPlus;
    }

    public final List<Bookmark> remove(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Iterable all = getAll();
        Collection arrayList = new ArrayList();
        for (Object obj : all) {
            if (!StringsKt.equals(((Bookmark) obj).getUrl(), StringsKt.trim(url).toString(), true)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        save(updated);
        return updated;
    }

    private final void save(List<Bookmark> bookmarks) {
        JSONArray array = new JSONArray();
        for (Bookmark bookmark : bookmarks) {
            array.put(new JSONObject().put("id", bookmark.getId()).put("title", bookmark.getTitle()).put("url", bookmark.getUrl()).put("createdAt", bookmark.getCreatedAt()));
        }
        this.prefs.edit().putString(KEY_BOOKMARKS, array.toString()).apply();
    }
}
