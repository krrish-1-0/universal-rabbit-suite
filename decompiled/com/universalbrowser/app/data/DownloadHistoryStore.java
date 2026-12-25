package com.universalbrowser.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DownloadRecord.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000bJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/universalbrowser/app/data/DownloadHistoryStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getAll", "", "Lcom/universalbrowser/app/data/DownloadRecord;", "add", "record", "remove", "downloadId", "", "save", "", "records", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DownloadHistoryStore {
    private static final String KEY_DOWNLOADS = "downloads_json";
    private static final String PREFS_NAME = "universal_browser_downloads";
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    public DownloadHistoryStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences(PREFS_NAME, 0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00b7  */
    public final List<DownloadRecord> getAll() {
        Object obj;
        List listEmptyList;
        String str = "getString(...)";
        String raw = this.prefs.getString(KEY_DOWNLOADS, null);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            DownloadHistoryStore downloadHistoryStore = this;
            JSONArray jSONArray = new JSONArray(raw);
            List listCreateListBuilder = CollectionsKt.createListBuilder(jSONArray.length());
            int i = 0;
            int length = jSONArray.length();
            while (i < length) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                long j = jSONObject.getLong("downloadId");
                String string = jSONObject.getString("fileName");
                Intrinsics.checkNotNullExpressionValue(string, str);
                String string2 = jSONObject.getString("url");
                Intrinsics.checkNotNullExpressionValue(string2, str);
                String str2 = str;
                String strOptString = jSONObject.optString("mimeType", "*/*");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String raw2 = raw;
                DownloadHistoryStore downloadHistoryStore2 = downloadHistoryStore;
                try {
                    listCreateListBuilder.add(new DownloadRecord(j, string, string2, strOptString, jSONObject.optLong("createdAt", 0L)));
                    i++;
                    str = str2;
                    raw = raw2;
                    downloadHistoryStore = downloadHistoryStore2;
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
            obj = Result.constructor-impl(CollectionsKt.sortedWith(CollectionsKt.build(listCreateListBuilder), new Comparator() { // from class: com.universalbrowser.app.data.DownloadHistoryStore$getAll$lambda$0$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((DownloadRecord) t2).getCreatedAt()), Long.valueOf(((DownloadRecord) t).getCreatedAt()));
                }
            }));
        } catch (Throwable th2) {
            th = th2;
        }
        listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }

    public final List<DownloadRecord> add(DownloadRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        List<DownloadRecord> listPlus = CollectionsKt.plus(CollectionsKt.listOf(record), CollectionsKt.take(getAll(), 49));
        save(listPlus);
        return listPlus;
    }

    public final List<DownloadRecord> remove(long downloadId) {
        Iterable all = getAll();
        Collection arrayList = new ArrayList();
        for (Object obj : all) {
            if (!(((DownloadRecord) obj).getDownloadId() == downloadId)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        save(updated);
        return updated;
    }

    private final void save(List<DownloadRecord> records) {
        JSONArray array = new JSONArray();
        for (DownloadRecord downloadRecord : records) {
            array.put(new JSONObject().put("downloadId", downloadRecord.getDownloadId()).put("fileName", downloadRecord.getFileName()).put("url", downloadRecord.getUrl()).put("mimeType", downloadRecord.getMimeType()).put("createdAt", downloadRecord.getCreatedAt()));
        }
        this.prefs.edit().putString(KEY_DOWNLOADS, array.toString()).apply();
    }
}
