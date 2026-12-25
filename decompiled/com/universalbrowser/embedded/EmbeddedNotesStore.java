package com.universalbrowser.embedded;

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
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: EmbeddedAppEntry.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u000eJ\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/universalbrowser/embedded/EmbeddedNotesStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "loadNotes", "", "Lcom/universalbrowser/embedded/EmbeddedNote;", "addNote", "text", "", "deleteNote", "id", "save", "", "notes", "embedded_app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class EmbeddedNotesStore {
    private final SharedPreferences prefs;

    public EmbeddedNotesStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.prefs = context.getSharedPreferences("embedded_app_notes", 0);
    }

    public final List<EmbeddedNote> loadNotes() {
        Object obj;
        String raw = this.prefs.getString("notes", null);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            EmbeddedNotesStore embeddedNotesStore = this;
            JSONArray arr = new JSONArray(raw);
            List $this$loadNotes_u24lambda_u240_u240 = CollectionsKt.createListBuilder(arr.length());
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject obj2 = arr.getJSONObject(i);
                String string = obj2.getString("id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = obj2.getString("text");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                $this$loadNotes_u24lambda_u240_u240.add(new EmbeddedNote(string, string2));
            }
            obj = Result.constructor-impl(CollectionsKt.build($this$loadNotes_u24lambda_u240_u240));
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

    public final List<EmbeddedNote> addNote(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        List<EmbeddedNote> listPlus = CollectionsKt.plus(CollectionsKt.listOf(new EmbeddedNote(string, text)), loadNotes());
        save(listPlus);
        return listPlus;
    }

    public final List<EmbeddedNote> deleteNote(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$filterNot$iv = loadNotes();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            EmbeddedNote it = (EmbeddedNote) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List updated = (List) destination$iv$iv;
        save(updated);
        return updated;
    }

    private final void save(List<EmbeddedNote> notes) {
        JSONArray arr = new JSONArray();
        List<EmbeddedNote> $this$forEach$iv = notes;
        for (Object element$iv : $this$forEach$iv) {
            EmbeddedNote it = (EmbeddedNote) element$iv;
            arr.put(new JSONObject().put("id", it.getId()).put("text", it.getText()));
        }
        this.prefs.edit().putString("notes", arr.toString()).apply();
    }
}
