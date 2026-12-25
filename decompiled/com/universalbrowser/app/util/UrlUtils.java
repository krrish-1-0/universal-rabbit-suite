package com.universalbrowser.app.util;

import android.net.Uri;
import android.util.Patterns;
import com.universalbrowser.app.data.SearchEngine;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UrlUtils.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/universalbrowser/app/util/UrlUtils;", "", "<init>", "()V", "HOME_URL", "", "DEFAULT_HOME_URL", "isHomeUrl", "", "url", "toNavigableUrl", "rawInput", "searchEngine", "Lcom/universalbrowser/app/data/SearchEngine;", "displayHost", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class UrlUtils {
    public static final int $stable = 0;
    public static final String DEFAULT_HOME_URL = "universal://home";
    public static final String HOME_URL = "universal://home";
    public static final UrlUtils INSTANCE = new UrlUtils();

    private UrlUtils() {
    }

    public final boolean isHomeUrl(String url) {
        String str = url;
        return (str == null || StringsKt.isBlank(str)) || StringsKt.equals(url, "universal://home", true) || StringsKt.equals(url, "about:blank", true);
    }

    public static /* synthetic */ String toNavigableUrl$default(UrlUtils urlUtils, String str, SearchEngine searchEngine, int i, Object obj) {
        if ((i & 2) != 0) {
            searchEngine = SearchEngine.GOOGLE;
        }
        return urlUtils.toNavigableUrl(str, searchEngine);
    }

    public final String toNavigableUrl(String rawInput, SearchEngine searchEngine) {
        Intrinsics.checkNotNullParameter(rawInput, "rawInput");
        Intrinsics.checkNotNullParameter(searchEngine, "searchEngine");
        String trimmed = StringsKt.trim(rawInput).toString();
        boolean hasSpace = false;
        if ((trimmed.length() == 0) || StringsKt.equals(trimmed, "universal://home", true)) {
            return "universal://home";
        }
        if (StringsKt.startsWith(trimmed, "http://", true) || StringsKt.startsWith(trimmed, "https://", true) || StringsKt.startsWith(trimmed, "about:", true)) {
            return trimmed;
        }
        String str = trimmed;
        for (int i = 0; i < str.length(); i++) {
            if (CharsKt.isWhitespace(str.charAt(i))) {
                hasSpace = true;
                break;
            }
        }
        if (!hasSpace && (Patterns.WEB_URL.matcher(trimmed).matches() || StringsKt.startsWith(trimmed, "localhost", true))) {
            return "https://" + trimmed;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(searchEngine.getSearchUrlTemplate(), Arrays.copyOf(new Object[]{Uri.encode(trimmed)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final String displayHost(String url) {
        Object obj;
        Intrinsics.checkNotNullParameter(url, "url");
        if (isHomeUrl(url)) {
            return "New Tab";
        }
        try {
            Result.Companion companion = Result.Companion;
            UrlUtils urlUtils = this;
            String host = Uri.parse(url).getHost();
            String str = host;
            obj = Result.constructor-impl(!(str == null || StringsKt.isBlank(str)) ? StringsKt.removePrefix(host, "www.") : url);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = url;
        }
        return (String) obj;
    }
}
