package com.universalbrowser.app.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WebAppManifestExtractor.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J(\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0018\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0002J*\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/universalbrowser/app/util/WebAppManifestExtractor;", "", "<init>", "()V", "CHROME_MOBILE_UA", "", "MAX_HTML_BYTES", "", "MAX_MANIFEST_BYTES", "MAX_REDIRECTS", "palette", "", "normalizeUrl", "rawUrl", "fallbackIconUrl", "host", "extract", "Lcom/universalbrowser/app/util/ExtractedWebAppMetadata;", "targetUrl", "fallbackTitle", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseIconSize", "sizes", "scoreIcon", "url", "size", "sourceBonus", "type", "normalizeHexColor", "value", "decodeHtmlEntities", "input", "attr", "tag", "name", "fetchWithRedirects", "Lcom/universalbrowser/app/util/WebAppManifestExtractor$FetchResult;", "urlStr", "accept", "timeoutMs", "maxBytes", "FetchResult", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebAppManifestExtractor {
    private static final String CHROME_MOBILE_UA = "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Mobile Safari/537.36";
    private static final int MAX_HTML_BYTES = 160000;
    private static final int MAX_MANIFEST_BYTES = 64000;
    private static final int MAX_REDIRECTS = 5;
    public static final WebAppManifestExtractor INSTANCE = new WebAppManifestExtractor();
    private static final List<String> palette = CollectionsKt.listOf(new String[]{"#38BDF8", "#818CF8", "#FB6A3D", "#34D399", "#FB7185", "#A78BFA", "#FBBF24"});
    public static final int $stable = 8;

    private WebAppManifestExtractor() {
    }

    /* JADX INFO: compiled from: WebAppManifestExtractor.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/universalbrowser/app/util/WebAppManifestExtractor$FetchResult;", "", "finalUrl", "", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFinalUrl", "()Ljava/lang/String;", "getBody", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final /* data */ class FetchResult {
        private final String body;
        private final String finalUrl;

        public static /* synthetic */ FetchResult copy$default(FetchResult fetchResult, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fetchResult.finalUrl;
            }
            if ((i & 2) != 0) {
                str2 = fetchResult.body;
            }
            return fetchResult.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFinalUrl() {
            return this.finalUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final FetchResult copy(String finalUrl, String body) {
            Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
            Intrinsics.checkNotNullParameter(body, "body");
            return new FetchResult(finalUrl, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FetchResult)) {
                return false;
            }
            FetchResult fetchResult = (FetchResult) other;
            return Intrinsics.areEqual(this.finalUrl, fetchResult.finalUrl) && Intrinsics.areEqual(this.body, fetchResult.body);
        }

        public int hashCode() {
            return (this.finalUrl.hashCode() * 31) + this.body.hashCode();
        }

        public String toString() {
            return "FetchResult(finalUrl=" + this.finalUrl + ", body=" + this.body + ")";
        }

        public FetchResult(String finalUrl, String body) {
            Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
            Intrinsics.checkNotNullParameter(body, "body");
            this.finalUrl = finalUrl;
            this.body = body;
        }

        public final String getFinalUrl() {
            return this.finalUrl;
        }

        public final String getBody() {
            return this.body;
        }
    }

    public final String normalizeUrl(String rawUrl) {
        boolean z;
        Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
        String trimmed = StringsKt.trim(rawUrl).toString();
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
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (!z && (StringsKt.contains$default(trimmed, ".", false, 2, (Object) null) || StringsKt.startsWith(trimmed, "localhost", true))) {
            return "https://" + trimmed;
        }
        return trimmed;
    }

    public final String fallbackIconUrl(String host) {
        Object obj;
        Intrinsics.checkNotNullParameter(host, "host");
        String clean = StringsKt.trim(host).toString();
        if (StringsKt.isBlank(clean)) {
            return "";
        }
        try {
            Result.Companion companion = Result.Companion;
            WebAppManifestExtractor webAppManifestExtractor = this;
            obj = Result.constructor-impl(URLEncoder.encode(clean, "UTF-8"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = clean;
        }
        String encoded = (String) obj;
        return "https://www.google.com/s2/favicons?domain=" + encoded + "&sz=128";
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.util.WebAppManifestExtractor$extract$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebAppManifestExtractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/universalbrowser/app/util/ExtractedWebAppMetadata;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.util.WebAppManifestExtractor$extract$2", f = "WebAppManifestExtractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExtractedWebAppMetadata>, Object> {
        final /* synthetic */ String $fallbackTitle;
        final /* synthetic */ String $targetUrl;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$targetUrl = str;
            this.$fallbackTitle = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$targetUrl, this.$fallbackTitle, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExtractedWebAppMetadata> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0302 A[Catch: all -> 0x0331, TRY_LEAVE, TryCatch #12 {all -> 0x0331, blocks: (B:90:0x02bb, B:93:0x02ce, B:96:0x02e0, B:98:0x02ea, B:100:0x0302), top: B:301:0x02bb }] */
        /* JADX WARN: Code duplicated, block: B:104:0x032b  */
        /* JADX WARN: Code duplicated, block: B:105:0x032d  */
        /* JADX WARN: Code duplicated, block: B:108:0x0335  */
        /* JADX WARN: Code duplicated, block: B:116:0x0390 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:114:0x035d, B:116:0x0390, B:119:0x03ad, B:124:0x03d3), top: B:277:0x035d }] */
        /* JADX WARN: Code duplicated, block: B:119:0x03ad A[Catch: all -> 0x04a1, TRY_LEAVE, TryCatch #0 {all -> 0x04a1, blocks: (B:114:0x035d, B:116:0x0390, B:119:0x03ad, B:124:0x03d3), top: B:277:0x035d }] */
        /* JADX WARN: Code duplicated, block: B:128:0x03ea A[Catch: all -> 0x0471, TRY_LEAVE, TryCatch #11 {all -> 0x0471, blocks: (B:126:0x03e4, B:128:0x03ea), top: B:299:0x03e4 }] */
        /* JADX WARN: Code duplicated, block: B:134:0x042a  */
        /* JADX WARN: Code duplicated, block: B:137:0x0446 A[Catch: all -> 0x0467, TRY_LEAVE, TryCatch #5 {all -> 0x0467, blocks: (B:135:0x043e, B:137:0x0446), top: B:287:0x043e }] */
        /* JADX WARN: Code duplicated, block: B:157:0x04f2 A[Catch: all -> 0x06f0, TRY_LEAVE, TryCatch #10 {all -> 0x06f0, blocks: (B:155:0x04eb, B:157:0x04f2, B:160:0x0500, B:167:0x0534, B:171:0x0553, B:177:0x057b, B:179:0x0584), top: B:297:0x04eb }] */
        /* JADX WARN: Code duplicated, block: B:162:0x0523  */
        /* JADX WARN: Code duplicated, block: B:173:0x0566 A[Catch: all -> 0x052a, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x052a, blocks: (B:163:0x0524, B:173:0x0566), top: B:291:0x0524 }] */
        /* JADX WARN: Code duplicated, block: B:176:0x0579  */
        /* JADX WARN: Code duplicated, block: B:223:0x06c9  */
        /* JADX WARN: Code duplicated, block: B:226:0x06dd  */
        /* JADX WARN: Code duplicated, block: B:240:0x0713  */
        /* JADX WARN: Code duplicated, block: B:258:0x0768  */
        /* JADX WARN: Code duplicated, block: B:260:0x0779  */
        /* JADX WARN: Code duplicated, block: B:261:0x077b  */
        /* JADX WARN: Code duplicated, block: B:263:0x077e  */
        /* JADX WARN: Code duplicated, block: B:264:0x07b7  */
        /* JADX WARN: Code duplicated, block: B:267:0x07c0  */
        /* JADX WARN: Code duplicated, block: B:271:0x07cf  */
        /* JADX WARN: Code duplicated, block: B:274:0x07f2  */
        /* JADX WARN: Code duplicated, block: B:277:0x035d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:301:0x02bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:307:0x04ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:329:0x02b2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:330:0x02a6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:345:0x04b3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:347:0x0479 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:348:0x0399 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x019f  */
        /* JADX WARN: Code duplicated, block: B:67:0x01d3 A[Catch: all -> 0x015f, TRY_ENTER, TryCatch #25 {all -> 0x015f, blocks: (B:47:0x015a, B:54:0x0172, B:67:0x01d3, B:69:0x023b, B:71:0x0243, B:73:0x024d, B:75:0x0255, B:77:0x0266, B:79:0x026e, B:82:0x0286, B:84:0x028e, B:121:0x03c5, B:102:0x0309, B:59:0x0194, B:56:0x0182), top: B:327:0x015a, inners: #21 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x023b A[Catch: all -> 0x015f, TryCatch #25 {all -> 0x015f, blocks: (B:47:0x015a, B:54:0x0172, B:67:0x01d3, B:69:0x023b, B:71:0x0243, B:73:0x024d, B:75:0x0255, B:77:0x0266, B:79:0x026e, B:82:0x0286, B:84:0x028e, B:121:0x03c5, B:102:0x0309, B:59:0x0194, B:56:0x0182), top: B:327:0x015a, inners: #21 }] */
        /* JADX WARN: Code duplicated, block: B:92:0x02c5  */
        /* JADX WARN: Code duplicated, block: B:93:0x02ce A[Catch: all -> 0x0331, TryCatch #12 {all -> 0x0331, blocks: (B:90:0x02bb, B:93:0x02ce, B:96:0x02e0, B:98:0x02ea, B:100:0x0302), top: B:301:0x02bb }] */
        /* JADX WARN: Code duplicated, block: B:95:0x02d8  */
        /* JADX WARN: Code duplicated, block: B:96:0x02e0 A[Catch: all -> 0x0331, TryCatch #12 {all -> 0x0331, blocks: (B:90:0x02bb, B:93:0x02ce, B:96:0x02e0, B:98:0x02ea, B:100:0x0302), top: B:301:0x02bb }] */
        /* JADX WARN: Code duplicated, block: B:98:0x02ea A[Catch: all -> 0x0331, TryCatch #12 {all -> 0x0331, blocks: (B:90:0x02bb, B:93:0x02ce, B:96:0x02e0, B:98:0x02ea, B:100:0x0302), top: B:301:0x02bb }] */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            Object name;
            CharSequence charSequenceFallbackIconUrl;
            String base;
            boolean z;
            String string;
            String str;
            String value;
            URL url;
            Object obj2;
            Object name2;
            Sequence sequenceFindAll$default;
            Iterator it;
            boolean zHasNext;
            String str2;
            String str3;
            URL url2;
            String str4;
            MatchResult matchResultFind$default;
            Iterator it2;
            CoroutineScope $this$withContext;
            String str5;
            URL url3;
            String normalized;
            String str6;
            FetchResult fetchResultFetchWithRedirects;
            JSONObject jSONObject;
            String strOptString;
            Object string2;
            String strNormalizeHexColor;
            String str7;
            JSONArray jSONArrayOptJSONArray;
            Ref.IntRef bestIconScore;
            Object obj3;
            int i;
            Object obj4;
            CoroutineScope $this$withContext2;
            URL url4;
            Ref.IntRef bestIconScore2;
            String str8;
            MatchResult matchResult;
            String lowerCase;
            String strAttr;
            String str9;
            CoroutineScope $this$withContext3;
            URL url5;
            String normalized2;
            String normalized3;
            String str10;
            Ref.IntRef bestIconScore3;
            String str11;
            URL url6;
            List listSplit;
            String str12;
            Ref.ObjectRef bestIconUrl;
            String lowerCase2;
            String lowerCase3;
            String string3;
            CoroutineScope $this$withContext4 = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String normalized4 = WebAppManifestExtractor.INSTANCE.normalizeUrl(this.$targetUrl);
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(new URL(normalized4));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    URL parsed = (URL) obj;
                    String str13 = "";
                    if (parsed == null) {
                        String string4 = StringsKt.trim(this.$fallbackTitle).toString();
                        String str14 = this.$targetUrl;
                        if (StringsKt.isBlank(string4)) {
                            string4 = str14;
                        }
                        String strTake = StringsKt.take(string4, 48);
                        String str15 = normalized4;
                        String str16 = this.$targetUrl;
                        if (StringsKt.isBlank(str15)) {
                            str15 = str16;
                        }
                        return new ExtractedWebAppMetadata(strTake, str15, "", "#38BDF8");
                    }
                    URL url7 = parsed;
                    String host = parsed.getHost();
                    Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
                    String strRemovePrefix = StringsKt.removePrefix(host, "www.");
                    String string5 = StringsKt.trim(this.$fallbackTitle).toString();
                    boolean hasExplicitFallback = (StringsKt.isBlank(string5) || StringsKt.startsWith(string5, "http://", true) || StringsKt.startsWith(string5, "https://", true) || StringsKt.equals(string5, strRemovePrefix, true)) ? false : true;
                    Object themeColor = "";
                    Ref.ObjectRef bestIconUrl2 = new Ref.ObjectRef();
                    bestIconUrl2.element = "";
                    Ref.IntRef bestIconScore4 = new Ref.IntRef();
                    bestIconScore4.element = -1;
                    Object name3 = string5;
                    try {
                        Result.Companion companion3 = Result.Companion;
                        WebAppManifestExtractor webAppManifestExtractor = WebAppManifestExtractor.INSTANCE;
                        String string6 = parsed.toString();
                        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                        CoroutineScope $this$withContext5 = $this$withContext4;
                        try {
                            FetchResult fetchResultFetchWithRedirects2 = webAppManifestExtractor.fetchWithRedirects(string6, "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8", 5000, WebAppManifestExtractor.MAX_HTML_BYTES);
                            try {
                                if (fetchResultFetchWithRedirects2 != null) {
                                    try {
                                        Result.Companion companion4 = Result.Companion;
                                        url7 = new URL(fetchResultFetchWithRedirects2.getFinalUrl());
                                        String host2 = url7.getHost();
                                        Intrinsics.checkNotNullExpressionValue(host2, "getHost(...)");
                                        strRemovePrefix = StringsKt.removePrefix(host2, "www.");
                                        Result.constructor-impl(Unit.INSTANCE);
                                        break;
                                    } catch (Throwable th2) {
                                        Result.Companion companion5 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th2));
                                        break;
                                    }
                                    URL url8 = url7;
                                    String str17 = strRemovePrefix;
                                    try {
                                        String body = fetchResultFetchWithRedirects2.getBody();
                                        URL url9 = url8;
                                        MatchResult matchResultFind$default2 = Regex.find$default(new Regex("<base\\b[^>]*>", RegexOption.IGNORE_CASE), body, 0, 2, (Object) null);
                                        if (matchResultFind$default2 != null) {
                                            try {
                                                value = matchResultFind$default2.getValue();
                                            } catch (Throwable th3) {
                                                th = th3;
                                                name = name3;
                                                strRemovePrefix = str17;
                                                Result.Companion companion6 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th));
                                                if (StringsKt.isBlank((CharSequence) name)) {
                                                    base = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null);
                                                    if (base.length() > 0) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    if (z) {
                                                        StringBuilder sb = new StringBuilder();
                                                        String strValueOf = String.valueOf(base.charAt(0));
                                                        Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                                                        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                                                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                                        StringBuilder sbAppend = sb.append((Object) upperCase);
                                                        String strSubstring = base.substring(1);
                                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                        string = sbAppend.append(strSubstring).toString();
                                                    } else {
                                                        string = base;
                                                    }
                                                    str = string;
                                                    if (StringsKt.isBlank(str)) {
                                                        str = "App";
                                                    }
                                                    name = str;
                                                }
                                                if (StringsKt.isBlank((CharSequence) themeColor)) {
                                                    int idx = (strRemovePrefix.hashCode() & Integer.MAX_VALUE) % WebAppManifestExtractor.palette.size();
                                                    themeColor = WebAppManifestExtractor.palette.get(idx);
                                                }
                                                charSequenceFallbackIconUrl = (CharSequence) bestIconUrl2.element;
                                                if (StringsKt.isBlank(charSequenceFallbackIconUrl)) {
                                                    charSequenceFallbackIconUrl = WebAppManifestExtractor.INSTANCE.fallbackIconUrl(strRemovePrefix);
                                                }
                                                String iconUrl = (String) charSequenceFallbackIconUrl;
                                                String strTake2 = StringsKt.take((String) name, 48);
                                                String string7 = parsed.toString();
                                                Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                                                return new ExtractedWebAppMetadata(strTake2, string7, iconUrl, (String) themeColor);
                                            }
                                        } else {
                                            value = null;
                                        }
                                        String str18 = value;
                                        String str19 = "href";
                                        if (str18 != null) {
                                            String strAttr2 = WebAppManifestExtractor.INSTANCE.attr(str18, "href");
                                            if (StringsKt.isBlank(strAttr2)) {
                                                url = url9;
                                            } else {
                                                try {
                                                    Result.Companion companion7 = Result.Companion;
                                                    url9 = new URL(url8, strAttr2);
                                                    Result.constructor-impl(Unit.INSTANCE);
                                                } catch (Throwable th4) {
                                                    Result.Companion companion8 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th4));
                                                }
                                                url = url9;
                                            }
                                            obj2 = "";
                                            name2 = "";
                                            sequenceFindAll$default = Regex.findAll$default(new Regex("<meta\\b[^>]*>", RegexOption.IGNORE_CASE), body, 0, 2, (Object) null);
                                            it = sequenceFindAll$default.iterator();
                                            while (true) {
                                                zHasNext = it.hasNext();
                                                it = it;
                                                str2 = "\\s+";
                                                sequenceFindAll$default = sequenceFindAll$default;
                                                String str20 = "toLowerCase(...)";
                                                if (!zHasNext) {
                                                    str3 = str13;
                                                    url2 = url;
                                                    if (!hasExplicitFallback) {
                                                        str4 = "name";
                                                    } else {
                                                        try {
                                                            if (!StringsKt.isBlank((CharSequence) obj2)) {
                                                                name3 = obj2;
                                                                str4 = "name";
                                                            } else if (!StringsKt.isBlank((CharSequence) name2)) {
                                                                name3 = name2;
                                                                str4 = "name";
                                                            } else if (StringsKt.isBlank((CharSequence) name3)) {
                                                                str4 = "name";
                                                                matchResultFind$default = Regex.find$default(new Regex("<title[^>]*>([\\s\\S]{1,200}?)</title>", RegexOption.IGNORE_CASE), body, 0, 2, (Object) null);
                                                                if (matchResultFind$default != null) {
                                                                    name3 = StringsKt.trim(new Regex("\\s+").replace(WebAppManifestExtractor.INSTANCE.decodeHtmlEntities((String) matchResultFind$default.getGroupValues().get(1)), " ")).toString();
                                                                }
                                                            } else {
                                                                str4 = "name";
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            name = name3;
                                                            strRemovePrefix = str17;
                                                        }
                                                    }
                                                    it2 = Regex.findAll$default(new Regex("<link\\b[^>]*>", RegexOption.IGNORE_CASE), body, 0, 2, (Object) null).iterator();
                                                    while (true) {
                                                        String str21 = "type";
                                                        String str22 = "sizes";
                                                        if (!it2.hasNext()) {
                                                            Ref.IntRef bestIconScore5 = bestIconScore4;
                                                            $this$withContext = $this$withContext5;
                                                            str5 = str3;
                                                            url3 = url2;
                                                            normalized = str4;
                                                            try {
                                                                if (StringsKt.isBlank(str5)) {
                                                                    name = name3;
                                                                    strRemovePrefix = str17;
                                                                } else {
                                                                    try {
                                                                        Result.Companion companion9 = Result.Companion;
                                                                        String string8 = new URL(url3, str5).toString();
                                                                        Intrinsics.checkNotNullExpressionValue(string8, "toString(...)");
                                                                        str6 = string8;
                                                                        CoroutineScope $this$withContext6 = $this$withContext;
                                                                        try {
                                                                            fetchResultFetchWithRedirects = WebAppManifestExtractor.INSTANCE.fetchWithRedirects(str6, "application/manifest+json,application/json,*/*;q=0.8", 4000, WebAppManifestExtractor.MAX_MANIFEST_BYTES);
                                                                            if (fetchResultFetchWithRedirects != null) {
                                                                                try {
                                                                                    jSONObject = new JSONObject(StringsKt.trim(StringsKt.trimStart(fetchResultFetchWithRedirects.getBody(), new char[]{65279})).toString());
                                                                                    strOptString = jSONObject.optString("short_name");
                                                                                    if (StringsKt.isBlank(strOptString)) {
                                                                                        try {
                                                                                            strOptString = jSONObject.optString(normalized);
                                                                                        } catch (Throwable th6) {
                                                                                            th = th6;
                                                                                            name = name3;
                                                                                            try {
                                                                                                Result.Companion companion10 = Result.Companion;
                                                                                                Result.constructor-impl(ResultKt.createFailure(th));
                                                                                                strRemovePrefix = str17;
                                                                                                Result.constructor-impl(Unit.INSTANCE);
                                                                                                break;
                                                                                            } catch (Throwable th7) {
                                                                                                th = th7;
                                                                                                strRemovePrefix = str17;
                                                                                            }
                                                                                            if (StringsKt.isBlank((CharSequence) name)) {
                                                                                                base = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null);
                                                                                                if (base.length() > 0) {
                                                                                                    z = true;
                                                                                                } else {
                                                                                                    z = false;
                                                                                                }
                                                                                                if (z) {
                                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                                    String strValueOf2 = String.valueOf(base.charAt(0));
                                                                                                    Intrinsics.checkNotNull(strValueOf2, "null cannot be cast to non-null type java.lang.String");
                                                                                                    String upperCase2 = strValueOf2.toUpperCase(Locale.ROOT);
                                                                                                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                                                                                                    StringBuilder sbAppend2 = sb2.append((Object) upperCase2);
                                                                                                    String strSubstring2 = base.substring(1);
                                                                                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                                                                                    string = sbAppend2.append(strSubstring2).toString();
                                                                                                } else {
                                                                                                    string = base;
                                                                                                }
                                                                                                str = string;
                                                                                                if (StringsKt.isBlank(str)) {
                                                                                                    str = "App";
                                                                                                }
                                                                                                name = str;
                                                                                            }
                                                                                            if (StringsKt.isBlank((CharSequence) themeColor)) {
                                                                                                int idx2 = (strRemovePrefix.hashCode() & Integer.MAX_VALUE) % WebAppManifestExtractor.palette.size();
                                                                                                themeColor = WebAppManifestExtractor.palette.get(idx2);
                                                                                            }
                                                                                            charSequenceFallbackIconUrl = (CharSequence) bestIconUrl2.element;
                                                                                            if (StringsKt.isBlank(charSequenceFallbackIconUrl)) {
                                                                                                charSequenceFallbackIconUrl = WebAppManifestExtractor.INSTANCE.fallbackIconUrl(strRemovePrefix);
                                                                                            }
                                                                                            String iconUrl2 = (String) charSequenceFallbackIconUrl;
                                                                                            String strTake3 = StringsKt.take((String) name, 48);
                                                                                            String string9 = parsed.toString();
                                                                                            Intrinsics.checkNotNullExpressionValue(string9, "toString(...)");
                                                                                            return new ExtractedWebAppMetadata(strTake3, string9, iconUrl2, (String) themeColor);
                                                                                        }
                                                                                    }
                                                                                    Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                                                                                    string2 = StringsKt.trim(strOptString).toString();
                                                                                    if (!StringsKt.isBlank((CharSequence) string2) && !hasExplicitFallback) {
                                                                                        name3 = string2;
                                                                                    }
                                                                                    WebAppManifestExtractor webAppManifestExtractor2 = WebAppManifestExtractor.INSTANCE;
                                                                                    String strOptString2 = jSONObject.optString("theme_color");
                                                                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                                                                    strNormalizeHexColor = webAppManifestExtractor2.normalizeHexColor(strOptString2);
                                                                                    if (strNormalizeHexColor == null) {
                                                                                        WebAppManifestExtractor webAppManifestExtractor3 = WebAppManifestExtractor.INSTANCE;
                                                                                        String strOptString3 = jSONObject.optString("background_color");
                                                                                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                                                                        strNormalizeHexColor = webAppManifestExtractor3.normalizeHexColor(strOptString3);
                                                                                    }
                                                                                    str7 = strNormalizeHexColor;
                                                                                    if (str7 != null) {
                                                                                        themeColor = str7;
                                                                                    }
                                                                                    jSONArrayOptJSONArray = jSONObject.optJSONArray("icons");
                                                                                    if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray.length() > 0) {
                                                                                        try {
                                                                                            Result.Companion companion11 = Result.Companion;
                                                                                            bestIconScore = bestIconScore5;
                                                                                            try {
                                                                                                obj3 = Result.constructor-impl(new URL(fetchResultFetchWithRedirects.getFinalUrl()));
                                                                                                break;
                                                                                            } catch (Throwable th8) {
                                                                                                th = th8;
                                                                                                try {
                                                                                                    Result.Companion companion12 = Result.Companion;
                                                                                                    obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                                                                                                } catch (Throwable th9) {
                                                                                                    th = th9;
                                                                                                    name = name3;
                                                                                                    Result.Companion companion13 = Result.Companion;
                                                                                                    Result.constructor-impl(ResultKt.createFailure(th));
                                                                                                    strRemovePrefix = str17;
                                                                                                    Result.constructor-impl(Unit.INSTANCE);
                                                                                                    if (StringsKt.isBlank((CharSequence) name)) {
                                                                                                        base = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null);
                                                                                                        if (base.length() > 0) {
                                                                                                            z = true;
                                                                                                        } else {
                                                                                                            z = false;
                                                                                                        }
                                                                                                        if (z) {
                                                                                                            StringBuilder sb3 = new StringBuilder();
                                                                                                            String strValueOf3 = String.valueOf(base.charAt(0));
                                                                                                            Intrinsics.checkNotNull(strValueOf3, "null cannot be cast to non-null type java.lang.String");
                                                                                                            String upperCase3 = strValueOf3.toUpperCase(Locale.ROOT);
                                                                                                            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                                                                                                            StringBuilder sbAppend3 = sb3.append((Object) upperCase3);
                                                                                                            String strSubstring3 = base.substring(1);
                                                                                                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                                                                                            string = sbAppend3.append(strSubstring3).toString();
                                                                                                        } else {
                                                                                                            string = base;
                                                                                                        }
                                                                                                        str = string;
                                                                                                        if (StringsKt.isBlank(str)) {
                                                                                                            str = "App";
                                                                                                        }
                                                                                                        name = str;
                                                                                                    }
                                                                                                    if (StringsKt.isBlank((CharSequence) themeColor)) {
                                                                                                        int idx3 = (strRemovePrefix.hashCode() & Integer.MAX_VALUE) % WebAppManifestExtractor.palette.size();
                                                                                                        themeColor = WebAppManifestExtractor.palette.get(idx3);
                                                                                                    }
                                                                                                    charSequenceFallbackIconUrl = (CharSequence) bestIconUrl2.element;
                                                                                                    if (StringsKt.isBlank(charSequenceFallbackIconUrl)) {
                                                                                                        charSequenceFallbackIconUrl = WebAppManifestExtractor.INSTANCE.fallbackIconUrl(strRemovePrefix);
                                                                                                    }
                                                                                                    String iconUrl3 = (String) charSequenceFallbackIconUrl;
                                                                                                    String strTake4 = StringsKt.take((String) name, 48);
                                                                                                    String string10 = parsed.toString();
                                                                                                    Intrinsics.checkNotNullExpressionValue(string10, "toString(...)");
                                                                                                    return new ExtractedWebAppMetadata(strTake4, string10, iconUrl3, (String) themeColor);
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th10) {
                                                                                            th = th10;
                                                                                            bestIconScore = bestIconScore5;
                                                                                        }
                                                                                        URL url10 = new URL(str6);
                                                                                        if (Result.isFailure-impl(obj3)) {
                                                                                            obj3 = url10;
                                                                                        }
                                                                                        int i2 = 0;
                                                                                        URL url11 = (URL) obj3;
                                                                                        int length = jSONArrayOptJSONArray.length();
                                                                                        while (i2 < length) {
                                                                                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                                                                            if (jSONObjectOptJSONObject == null) {
                                                                                                i = length;
                                                                                                obj4 = string2;
                                                                                                $this$withContext2 = $this$withContext6;
                                                                                                url4 = url11;
                                                                                                bestIconScore2 = bestIconScore;
                                                                                                str8 = str22;
                                                                                            } else {
                                                                                                i = length;
                                                                                                obj4 = string2;
                                                                                                String strOptString4 = jSONObjectOptJSONObject.optString("src");
                                                                                                Intrinsics.checkNotNull(strOptString4);
                                                                                                if (StringsKt.isBlank(strOptString4)) {
                                                                                                    $this$withContext2 = $this$withContext6;
                                                                                                    url4 = url11;
                                                                                                    bestIconScore2 = bestIconScore;
                                                                                                    str8 = str22;
                                                                                                } else {
                                                                                                    String strOptString5 = jSONObjectOptJSONObject.optString("purpose");
                                                                                                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                                                                                    String lowerCase4 = strOptString5.toLowerCase(Locale.ROOT);
                                                                                                    Intrinsics.checkNotNullExpressionValue(lowerCase4, str20);
                                                                                                    try {
                                                                                                        int i3 = StringsKt.contains$default(lowerCase4, "monochrome", false, 2, (Object) null) ? 80 : 180;
                                                                                                        String strOptString6 = jSONObjectOptJSONObject.optString(str22);
                                                                                                        Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                                                                                        String str23 = str22;
                                                                                                        Ref.ObjectRef bestIconUrl3 = bestIconUrl2;
                                                                                                        try {
                                                                                                            String strOptString7 = jSONObjectOptJSONObject.optString(str21);
                                                                                                            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                                                                                                            url4 = url11;
                                                                                                            bestIconScore2 = bestIconScore;
                                                                                                            str8 = str23;
                                                                                                            $this$withContext2 = $this$withContext6;
                                                                                                            try {
                                                                                                                invokeSuspend$considerIcon($this$withContext2, bestIconScore2, bestIconUrl3, strOptString4, url4, strOptString6, i3, strOptString7);
                                                                                                                bestIconUrl2 = bestIconUrl3;
                                                                                                            } catch (Throwable th11) {
                                                                                                                th = th11;
                                                                                                                bestIconUrl2 = bestIconUrl3;
                                                                                                                name = name3;
                                                                                                                Result.Companion companion14 = Result.Companion;
                                                                                                                Result.constructor-impl(ResultKt.createFailure(th));
                                                                                                                strRemovePrefix = str17;
                                                                                                                Result.constructor-impl(Unit.INSTANCE);
                                                                                                                if (StringsKt.isBlank((CharSequence) name)) {
                                                                                                                    base = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null);
                                                                                                                    if (base.length() > 0) {
                                                                                                                        z = true;
                                                                                                                    } else {
                                                                                                                        z = false;
                                                                                                                    }
                                                                                                                    if (z) {
                                                                                                                        StringBuilder sb4 = new StringBuilder();
                                                                                                                        String strValueOf4 = String.valueOf(base.charAt(0));
                                                                                                                        Intrinsics.checkNotNull(strValueOf4, "null cannot be cast to non-null type java.lang.String");
                                                                                                                        String upperCase4 = strValueOf4.toUpperCase(Locale.ROOT);
                                                                                                                        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                                                                                                                        StringBuilder sbAppend4 = sb4.append((Object) upperCase4);
                                                                                                                        String strSubstring4 = base.substring(1);
                                                                                                                        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                                                                                                                        string = sbAppend4.append(strSubstring4).toString();
                                                                                                                    } else {
                                                                                                                        string = base;
                                                                                                                    }
                                                                                                                    str = string;
                                                                                                                    if (StringsKt.isBlank(str)) {
                                                                                                                        str = "App";
                                                                                                                    }
                                                                                                                    name = str;
                                                                                                                }
                                                                                                                if (StringsKt.isBlank((CharSequence) themeColor)) {
                                                                                                                    int idx4 = (strRemovePrefix.hashCode() & Integer.MAX_VALUE) % WebAppManifestExtractor.palette.size();
                                                                                                                    themeColor = WebAppManifestExtractor.palette.get(idx4);
                                                                                                                }
                                                                                                                charSequenceFallbackIconUrl = (CharSequence) bestIconUrl2.element;
                                                                                                                if (StringsKt.isBlank(charSequenceFallbackIconUrl)) {
                                                                                                                    charSequenceFallbackIconUrl = WebAppManifestExtractor.INSTANCE.fallbackIconUrl(strRemovePrefix);
                                                                                                                }
                                                                                                                String iconUrl4 = (String) charSequenceFallbackIconUrl;
                                                                                                                String strTake5 = StringsKt.take((String) name, 48);
                                                                                                                String string11 = parsed.toString();
                                                                                                                Intrinsics.checkNotNullExpressionValue(string11, "toString(...)");
                                                                                                                return new ExtractedWebAppMetadata(strTake5, string11, iconUrl4, (String) themeColor);
                                                                                                            }
                                                                                                        } catch (Throwable th12) {
                                                                                                            th = th12;
                                                                                                            bestIconUrl2 = bestIconUrl3;
                                                                                                            name = name3;
                                                                                                        }
                                                                                                    } catch (Throwable th13) {
                                                                                                        th = th13;
                                                                                                        name = name3;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            i2++;
                                                                                            str6 = str6;
                                                                                            jSONObject = jSONObject;
                                                                                            length = i;
                                                                                            str22 = str8;
                                                                                            string2 = obj4;
                                                                                            str20 = str20;
                                                                                            $this$withContext6 = $this$withContext2;
                                                                                            bestIconScore = bestIconScore2;
                                                                                            str21 = str21;
                                                                                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                                                                            url11 = url4;
                                                                                            url3 = url3;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th14) {
                                                                                    th = th14;
                                                                                    name = name3;
                                                                                    Result.Companion companion15 = Result.Companion;
                                                                                    Result.constructor-impl(ResultKt.createFailure(th));
                                                                                    strRemovePrefix = str17;
                                                                                    Result.constructor-impl(Unit.INSTANCE);
                                                                                    if (StringsKt.isBlank((CharSequence) name)) {
                                                                                        base = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null);
                                                                                        if (base.length() > 0) {
                                                                                            z = true;
                                                                                        } else {
                                                                                            z = false;
                                                                                        }
                                                                                        if (z) {
                                                                                            StringBuilder sb5 = new StringBuilder();
                                                                                            String strValueOf5 = String.valueOf(base.charAt(0));
                                                                                            Intrinsics.checkNotNull(strValueOf5, "null cannot be cast to non-null type java.lang.String");
                                                                                            String upperCase5 = strValueOf5.toUpperCase(Locale.ROOT);
                                                                                            Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
                                                                                            StringBuilder sbAppend5 = sb5.append((Object) upperCase5);
                                                                                            String strSubstring5 = base.substring(1);
                                                                                            Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                                                                                            string = sbAppend5.append(strSubstring5).toString();
                                                                                        } else {
                                                                                            string = base;
                                                                                        }
                                                                                        str = string;
                                                                                        if (StringsKt.isBlank(str)) {
                                                                                            str = "App";
                                                                                        }
                                                                                        name = str;
                                                                                    }
                                                                                    if (StringsKt.isBlank((CharSequence) themeColor)) {
                                                                                        int idx5 = (strRemovePrefix.hashCode() & Integer.MAX_VALUE) % WebAppManifestExtractor.palette.size();
                                                                                        themeColor = WebAppManifestExtractor.palette.get(idx5);
                                                                                    }
                                                                                    charSequenceFallbackIconUrl = (CharSequence) bestIconUrl2.element;
                                                                                    if (StringsKt.isBlank(charSequenceFallbackIconUrl)) {
                                                                                        charSequenceFallbackIconUrl = WebAppManifestExtractor.INSTANCE.fallbackIconUrl(strRemovePrefix);
                                                                                    }
                                                                                    String iconUrl5 = (String) charSequenceFallbackIconUrl;
                                                                                    String strTake6 = StringsKt.take((String) name, 48);
                                                                                    String string12 = parsed.toString();
                                                                                    Intrinsics.checkNotNullExpressionValue(string12, "toString(...)");
                                                                                    return new ExtractedWebAppMetadata(strTake6, string12, iconUrl5, (String) themeColor);
                                                                                }
                                                                                break;
                                                                            }
                                                                            try {
                                                                                Result.constructor-impl(Unit.INSTANCE);
                                                                                name = name3;
                                                                            } catch (Throwable th15) {
                                                                                th = th15;
                                                                                name = name3;
                                                                                Result.Companion companion16 = Result.Companion;
                                                                                Result.constructor-impl(ResultKt.createFailure(th));
                                                                            }
                                                                        } catch (Throwable th16) {
                                                                            th = th16;
                                                                            name = name3;
                                                                        }
                                                                    } catch (Throwable th17) {
                                                                        th = th17;
                                                                        name = name3;
                                                                    }
                                                                    strRemovePrefix = str17;
                                                                }
                                                            } catch (Throwable th18) {
                                                                th = th18;
                                                                name = name3;
                                                                strRemovePrefix = str17;
                                                            }
                                                            break;
                                                        } else {
                                                            try {
                                                                matchResult = (MatchResult) it2.next();
                                                                lowerCase = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "rel").toLowerCase(Locale.ROOT);
                                                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                                                strAttr = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), str19);
                                                                if (!StringsKt.isBlank(lowerCase)) {
                                                                    str9 = str2;
                                                                    $this$withContext3 = $this$withContext5;
                                                                    url5 = url2;
                                                                    normalized2 = normalized4;
                                                                    normalized3 = str4;
                                                                    str10 = str19;
                                                                    bestIconScore3 = bestIconScore4;
                                                                    str11 = str3;
                                                                    url6 = url8;
                                                                } else if (StringsKt.isBlank(strAttr)) {
                                                                    str9 = str2;
                                                                    $this$withContext3 = $this$withContext5;
                                                                    url5 = url2;
                                                                    normalized2 = normalized4;
                                                                    normalized3 = str4;
                                                                    str10 = str19;
                                                                    bestIconScore3 = bestIconScore4;
                                                                    str11 = str3;
                                                                    url6 = url8;
                                                                } else {
                                                                    listSplit = new Regex(str2).split(lowerCase, 0);
                                                                    if (listSplit.contains("manifest") || !StringsKt.isBlank(str3)) {
                                                                        str12 = str19;
                                                                        try {
                                                                            if (StringsKt.contains$default(lowerCase, "apple-touch-icon", false, 2, (Object) null)) {
                                                                                String strAttr3 = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "sizes");
                                                                                String strAttr4 = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "type");
                                                                                bestIconUrl = bestIconUrl2;
                                                                                url5 = url2;
                                                                                Ref.IntRef bestIconScore6 = bestIconScore4;
                                                                                str11 = str3;
                                                                                url6 = url8;
                                                                                $this$withContext3 = $this$withContext5;
                                                                                normalized2 = normalized4;
                                                                                normalized3 = str4;
                                                                                str10 = str12;
                                                                                str9 = str2;
                                                                                try {
                                                                                    invokeSuspend$considerIcon($this$withContext3, bestIconScore6, bestIconUrl, strAttr, url5, strAttr3, 120, strAttr4);
                                                                                    bestIconUrl2 = bestIconUrl;
                                                                                    bestIconScore3 = bestIconScore6;
                                                                                } catch (Throwable th19) {
                                                                                    th = th19;
                                                                                    bestIconUrl2 = bestIconUrl;
                                                                                    name = name3;
                                                                                    strRemovePrefix = str17;
                                                                                }
                                                                            } else {
                                                                                bestIconScore3 = bestIconScore4;
                                                                                str11 = str3;
                                                                                url5 = url2;
                                                                                url6 = url8;
                                                                                $this$withContext3 = $this$withContext5;
                                                                                normalized2 = normalized4;
                                                                                normalized3 = str4;
                                                                                str10 = str12;
                                                                                str9 = str2;
                                                                                try {
                                                                                    if (listSplit.contains("icon")) {
                                                                                        Ref.ObjectRef bestIconUrl4 = bestIconUrl2;
                                                                                        invokeSuspend$considerIcon($this$withContext3, bestIconScore3, bestIconUrl4, strAttr, url5, WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "sizes"), 60, WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "type"));
                                                                                        bestIconUrl2 = bestIconUrl4;
                                                                                        bestIconScore3 = bestIconScore3;
                                                                                    }
                                                                                } catch (Throwable th20) {
                                                                                    th = th20;
                                                                                    name = name3;
                                                                                    strRemovePrefix = str17;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th21) {
                                                                            th = th21;
                                                                            name = name3;
                                                                            strRemovePrefix = str17;
                                                                        }
                                                                    } else {
                                                                        str3 = strAttr;
                                                                    }
                                                                }
                                                                url2 = url5;
                                                                str2 = str9;
                                                                url8 = url6;
                                                                str3 = str11;
                                                                bestIconScore4 = bestIconScore3;
                                                                str19 = str10;
                                                                str4 = normalized3;
                                                                normalized4 = normalized2;
                                                                $this$withContext5 = $this$withContext3;
                                                            } catch (Throwable th22) {
                                                                th = th22;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    MatchResult matchResult2 = (MatchResult) it.next();
                                                    str13 = str13;
                                                    lowerCase2 = WebAppManifestExtractor.INSTANCE.attr(matchResult2.getValue(), "name").toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                                    str18 = str18;
                                                    lowerCase3 = WebAppManifestExtractor.INSTANCE.attr(matchResult2.getValue(), "property").toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                                    url = url;
                                                    string3 = StringsKt.trim(new Regex("\\s+").replace(WebAppManifestExtractor.INSTANCE.decodeHtmlEntities(WebAppManifestExtractor.INSTANCE.attr(matchResult2.getValue(), "content")), " ")).toString();
                                                    if (StringsKt.isBlank(string3)) {
                                                        if (!Intrinsics.areEqual(lowerCase2, "theme-color") && StringsKt.isBlank((CharSequence) themeColor)) {
                                                            String strNormalizeHexColor2 = WebAppManifestExtractor.INSTANCE.normalizeHexColor(string3);
                                                            if (strNormalizeHexColor2 != null) {
                                                                themeColor = strNormalizeHexColor2;
                                                                Unit unit = Unit.INSTANCE;
                                                            }
                                                        } else if (!Intrinsics.areEqual(lowerCase2, "application-name") && StringsKt.isBlank((CharSequence) obj2)) {
                                                            obj2 = string3;
                                                        } else if (!Intrinsics.areEqual(lowerCase3, "og:site_name") && StringsKt.isBlank((CharSequence) name2)) {
                                                            name2 = string3;
                                                        }
                                                    }
                                                }
                                                Result.Companion companion17 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                        } else {
                                            url = url9;
                                            obj2 = "";
                                            name2 = "";
                                            sequenceFindAll$default = Regex.findAll$default(new Regex("<meta\\b[^>]*>", RegexOption.IGNORE_CASE), body, 0, 2, (Object) null);
                                            it = sequenceFindAll$default.iterator();
                                            while (true) {
                                                zHasNext = it.hasNext();
                                                it = it;
                                                str2 = "\\s+";
                                                sequenceFindAll$default = sequenceFindAll$default;
                                                String str24 = "toLowerCase(...)";
                                                if (!zHasNext) {
                                                    MatchResult matchResult3 = (MatchResult) it.next();
                                                    str13 = str13;
                                                    lowerCase2 = WebAppManifestExtractor.INSTANCE.attr(matchResult3.getValue(), "name").toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                                    str18 = str18;
                                                    lowerCase3 = WebAppManifestExtractor.INSTANCE.attr(matchResult3.getValue(), "property").toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                                    url = url;
                                                    string3 = StringsKt.trim(new Regex("\\s+").replace(WebAppManifestExtractor.INSTANCE.decodeHtmlEntities(WebAppManifestExtractor.INSTANCE.attr(matchResult3.getValue(), "content")), " ")).toString();
                                                    if (StringsKt.isBlank(string3)) {
                                                        if (!Intrinsics.areEqual(lowerCase2, "theme-color")) {
                                                        }
                                                        if (!Intrinsics.areEqual(lowerCase2, "application-name")) {
                                                        }
                                                        if (!Intrinsics.areEqual(lowerCase3, "og:site_name")) {
                                                        }
                                                    }
                                                } else {
                                                    str3 = str13;
                                                    url2 = url;
                                                    if (!hasExplicitFallback) {
                                                        str4 = "name";
                                                    } else if (!StringsKt.isBlank((CharSequence) obj2)) {
                                                        name3 = obj2;
                                                        str4 = "name";
                                                    } else if (!StringsKt.isBlank((CharSequence) name2)) {
                                                        name3 = name2;
                                                        str4 = "name";
                                                    } else if (StringsKt.isBlank((CharSequence) name3)) {
                                                        str4 = "name";
                                                        matchResultFind$default = Regex.find$default(new Regex("<title[^>]*>([\\s\\S]{1,200}?)</title>", RegexOption.IGNORE_CASE), body, 0, 2, (Object) null);
                                                        if (matchResultFind$default != null) {
                                                            name3 = StringsKt.trim(new Regex("\\s+").replace(WebAppManifestExtractor.INSTANCE.decodeHtmlEntities((String) matchResultFind$default.getGroupValues().get(1)), " ")).toString();
                                                        }
                                                    } else {
                                                        str4 = "name";
                                                    }
                                                    it2 = Regex.findAll$default(new Regex("<link\\b[^>]*>", RegexOption.IGNORE_CASE), body, 0, 2, (Object) null).iterator();
                                                    while (true) {
                                                        String str25 = "type";
                                                        String str26 = "sizes";
                                                        if (!it2.hasNext()) {
                                                            matchResult = (MatchResult) it2.next();
                                                            lowerCase = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "rel").toLowerCase(Locale.ROOT);
                                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                                            strAttr = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), str19);
                                                            if (!StringsKt.isBlank(lowerCase)) {
                                                                str9 = str2;
                                                                $this$withContext3 = $this$withContext5;
                                                                url5 = url2;
                                                                normalized2 = normalized4;
                                                                normalized3 = str4;
                                                                str10 = str19;
                                                                bestIconScore3 = bestIconScore4;
                                                                str11 = str3;
                                                                url6 = url8;
                                                            } else if (StringsKt.isBlank(strAttr)) {
                                                                str9 = str2;
                                                                $this$withContext3 = $this$withContext5;
                                                                url5 = url2;
                                                                normalized2 = normalized4;
                                                                normalized3 = str4;
                                                                str10 = str19;
                                                                bestIconScore3 = bestIconScore4;
                                                                str11 = str3;
                                                                url6 = url8;
                                                            } else {
                                                                listSplit = new Regex(str2).split(lowerCase, 0);
                                                                if (listSplit.contains("manifest")) {
                                                                }
                                                                str12 = str19;
                                                                if (StringsKt.contains$default(lowerCase, "apple-touch-icon", false, 2, (Object) null)) {
                                                                    String strAttr5 = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "sizes");
                                                                    String strAttr6 = WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "type");
                                                                    bestIconUrl = bestIconUrl2;
                                                                    url5 = url2;
                                                                    Ref.IntRef bestIconScore7 = bestIconScore4;
                                                                    str11 = str3;
                                                                    url6 = url8;
                                                                    $this$withContext3 = $this$withContext5;
                                                                    normalized2 = normalized4;
                                                                    normalized3 = str4;
                                                                    str10 = str12;
                                                                    str9 = str2;
                                                                    invokeSuspend$considerIcon($this$withContext3, bestIconScore7, bestIconUrl, strAttr, url5, strAttr5, 120, strAttr6);
                                                                    bestIconUrl2 = bestIconUrl;
                                                                    bestIconScore3 = bestIconScore7;
                                                                } else {
                                                                    bestIconScore3 = bestIconScore4;
                                                                    str11 = str3;
                                                                    url5 = url2;
                                                                    url6 = url8;
                                                                    $this$withContext3 = $this$withContext5;
                                                                    normalized2 = normalized4;
                                                                    normalized3 = str4;
                                                                    str10 = str12;
                                                                    str9 = str2;
                                                                    if (listSplit.contains("icon")) {
                                                                        Ref.ObjectRef bestIconUrl5 = bestIconUrl2;
                                                                        invokeSuspend$considerIcon($this$withContext3, bestIconScore3, bestIconUrl5, strAttr, url5, WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "sizes"), 60, WebAppManifestExtractor.INSTANCE.attr(matchResult.getValue(), "type"));
                                                                        bestIconUrl2 = bestIconUrl5;
                                                                        bestIconScore3 = bestIconScore3;
                                                                    }
                                                                }
                                                            }
                                                            url2 = url5;
                                                            str2 = str9;
                                                            url8 = url6;
                                                            str3 = str11;
                                                            bestIconScore4 = bestIconScore3;
                                                            str19 = str10;
                                                            str4 = normalized3;
                                                            normalized4 = normalized2;
                                                            $this$withContext5 = $this$withContext3;
                                                        } else {
                                                            Ref.IntRef bestIconScore8 = bestIconScore4;
                                                            $this$withContext = $this$withContext5;
                                                            str5 = str3;
                                                            url3 = url2;
                                                            normalized = str4;
                                                            if (StringsKt.isBlank(str5)) {
                                                                Result.Companion companion18 = Result.Companion;
                                                                String string13 = new URL(url3, str5).toString();
                                                                Intrinsics.checkNotNullExpressionValue(string13, "toString(...)");
                                                                str6 = string13;
                                                                CoroutineScope $this$withContext7 = $this$withContext;
                                                                fetchResultFetchWithRedirects = WebAppManifestExtractor.INSTANCE.fetchWithRedirects(str6, "application/manifest+json,application/json,*/*;q=0.8", 4000, WebAppManifestExtractor.MAX_MANIFEST_BYTES);
                                                                if (fetchResultFetchWithRedirects != null) {
                                                                    jSONObject = new JSONObject(StringsKt.trim(StringsKt.trimStart(fetchResultFetchWithRedirects.getBody(), new char[]{65279})).toString());
                                                                    strOptString = jSONObject.optString("short_name");
                                                                    if (StringsKt.isBlank(strOptString)) {
                                                                        strOptString = jSONObject.optString(normalized);
                                                                    }
                                                                    Intrinsics.checkNotNullExpressionValue(strOptString, "ifBlank(...)");
                                                                    string2 = StringsKt.trim(strOptString).toString();
                                                                    if (!StringsKt.isBlank((CharSequence) string2)) {
                                                                        name3 = string2;
                                                                    }
                                                                    WebAppManifestExtractor webAppManifestExtractor4 = WebAppManifestExtractor.INSTANCE;
                                                                    String strOptString8 = jSONObject.optString("theme_color");
                                                                    Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                                                                    strNormalizeHexColor = webAppManifestExtractor4.normalizeHexColor(strOptString8);
                                                                    if (strNormalizeHexColor == null) {
                                                                        WebAppManifestExtractor webAppManifestExtractor5 = WebAppManifestExtractor.INSTANCE;
                                                                        String strOptString9 = jSONObject.optString("background_color");
                                                                        Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
                                                                        strNormalizeHexColor = webAppManifestExtractor5.normalizeHexColor(strOptString9);
                                                                    }
                                                                    str7 = strNormalizeHexColor;
                                                                    if (str7 != null) {
                                                                        themeColor = str7;
                                                                    }
                                                                    jSONArrayOptJSONArray = jSONObject.optJSONArray("icons");
                                                                    if (jSONArrayOptJSONArray == null) {
                                                                    }
                                                                    break;
                                                                }
                                                                Result.constructor-impl(Unit.INSTANCE);
                                                                name = name3;
                                                                strRemovePrefix = str17;
                                                            } else {
                                                                name = name3;
                                                                strRemovePrefix = str17;
                                                            }
                                                        }
                                                    }
                                                }
                                                Result.Companion companion19 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th));
                                            }
                                        }
                                        break;
                                    } catch (Throwable th23) {
                                        th = th23;
                                        name = name3;
                                        strRemovePrefix = str17;
                                    }
                                    if (StringsKt.isBlank((CharSequence) name)) {
                                        base = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null);
                                        if (base.length() > 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            StringBuilder sb6 = new StringBuilder();
                                            String strValueOf6 = String.valueOf(base.charAt(0));
                                            Intrinsics.checkNotNull(strValueOf6, "null cannot be cast to non-null type java.lang.String");
                                            String upperCase6 = strValueOf6.toUpperCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(upperCase6, "toUpperCase(...)");
                                            StringBuilder sbAppend6 = sb6.append((Object) upperCase6);
                                            String strSubstring6 = base.substring(1);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                                            string = sbAppend6.append(strSubstring6).toString();
                                        } else {
                                            string = base;
                                        }
                                        str = string;
                                        if (StringsKt.isBlank(str)) {
                                            str = "App";
                                        }
                                        name = str;
                                    }
                                    if (StringsKt.isBlank((CharSequence) themeColor)) {
                                        int idx6 = (strRemovePrefix.hashCode() & Integer.MAX_VALUE) % WebAppManifestExtractor.palette.size();
                                        themeColor = WebAppManifestExtractor.palette.get(idx6);
                                    }
                                    charSequenceFallbackIconUrl = (CharSequence) bestIconUrl2.element;
                                    if (StringsKt.isBlank(charSequenceFallbackIconUrl)) {
                                        charSequenceFallbackIconUrl = WebAppManifestExtractor.INSTANCE.fallbackIconUrl(strRemovePrefix);
                                    }
                                    String iconUrl6 = (String) charSequenceFallbackIconUrl;
                                    String strTake7 = StringsKt.take((String) name, 48);
                                    String string14 = parsed.toString();
                                    Intrinsics.checkNotNullExpressionValue(string14, "toString(...)");
                                    return new ExtractedWebAppMetadata(strTake7, string14, iconUrl6, (String) themeColor);
                                }
                                name = name3;
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th24) {
                                th = th24;
                                Result.Companion companion110 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th25) {
                            th = th25;
                            name = name3;
                        }
                        break;
                    } catch (Throwable th26) {
                        th = th26;
                        name = name3;
                    }
                    if (StringsKt.isBlank((CharSequence) name)) {
                        base = StringsKt.substringBefore$default(strRemovePrefix, ".", (String) null, 2, (Object) null);
                        if (base.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            StringBuilder sb7 = new StringBuilder();
                            String strValueOf7 = String.valueOf(base.charAt(0));
                            Intrinsics.checkNotNull(strValueOf7, "null cannot be cast to non-null type java.lang.String");
                            String upperCase7 = strValueOf7.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase7, "toUpperCase(...)");
                            StringBuilder sbAppend7 = sb7.append((Object) upperCase7);
                            String strSubstring7 = base.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                            string = sbAppend7.append(strSubstring7).toString();
                        } else {
                            string = base;
                        }
                        str = string;
                        if (StringsKt.isBlank(str)) {
                            str = "App";
                        }
                        name = str;
                    }
                    if (StringsKt.isBlank((CharSequence) themeColor)) {
                        int idx7 = (strRemovePrefix.hashCode() & Integer.MAX_VALUE) % WebAppManifestExtractor.palette.size();
                        themeColor = WebAppManifestExtractor.palette.get(idx7);
                    }
                    charSequenceFallbackIconUrl = (CharSequence) bestIconUrl2.element;
                    if (StringsKt.isBlank(charSequenceFallbackIconUrl)) {
                        charSequenceFallbackIconUrl = WebAppManifestExtractor.INSTANCE.fallbackIconUrl(strRemovePrefix);
                    }
                    String iconUrl7 = (String) charSequenceFallbackIconUrl;
                    String strTake8 = StringsKt.take((String) name, 48);
                    String string15 = parsed.toString();
                    Intrinsics.checkNotNullExpressionValue(string15, "toString(...)");
                    return new ExtractedWebAppMetadata(strTake8, string15, iconUrl7, (String) themeColor);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$considerIcon(CoroutineScope $this$withContext, Ref.IntRef bestIconScore, Ref.ObjectRef<String> objectRef, String rawHref, URL baseUrl, String sizes, int sourceBonus, String type) {
            Object obj;
            int score;
            if (StringsKt.isBlank(rawHref) || StringsKt.startsWith(rawHref, "data:", true)) {
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(new URL(baseUrl, rawHref).toString());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String resolved = (String) obj;
            if (resolved == null) {
                return;
            }
            if ((StringsKt.startsWith(resolved, "http://", true) || StringsKt.startsWith(resolved, "https://", true)) && (score = WebAppManifestExtractor.INSTANCE.scoreIcon(resolved, WebAppManifestExtractor.INSTANCE.parseIconSize(sizes), sourceBonus, type)) > bestIconScore.element) {
                bestIconScore.element = score;
                objectRef.element = resolved;
            }
        }
    }

    public static /* synthetic */ Object extract$default(WebAppManifestExtractor webAppManifestExtractor, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return webAppManifestExtractor.extract(str, str2, continuation);
    }

    public final Object extract(String targetUrl, String fallbackTitle, Continuation<? super ExtractedWebAppMetadata> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(targetUrl, fallbackTitle, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int parseIconSize(String sizes) {
        String raw = StringsKt.trim(sizes).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(raw, "toLowerCase(...)");
        if (StringsKt.isBlank(raw)) {
            return 0;
        }
        if (Intrinsics.areEqual(raw, "any")) {
            return 512;
        }
        int best = 0;
        for (String part : new Regex("\\s+").split(raw, 0)) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.substringBefore$default(part, "x", (String) null, 2, (Object) null));
            int w = intOrNull != null ? intOrNull.intValue() : 0;
            if (w > best) {
                best = w;
            }
        }
        return best;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int scoreIcon(String url, int size, int sourceBonus, String type) {
        int i;
        int i2 = 0;
        if (128 <= size && size < 513) {
            i = (size / 4) + 200;
        } else if (size > 512) {
            i = 180;
        } else if (size >= 64) {
            i = size + 120;
        } else {
            i = size > 0 ? size : 0;
        }
        int score = sourceBonus + i;
        String lower = (url + " " + type).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        if (StringsKt.contains$default(lower, ".png", false, 2, (Object) null) || StringsKt.contains$default(lower, "image/png", false, 2, (Object) null)) {
            i2 = 40;
        } else if (StringsKt.contains$default(lower, ".webp", false, 2, (Object) null) || StringsKt.contains$default(lower, "image/webp", false, 2, (Object) null)) {
            i2 = 35;
        } else if (StringsKt.contains$default(lower, ".svg", false, 2, (Object) null) || StringsKt.contains$default(lower, "image/svg", false, 2, (Object) null)) {
            i2 = 30;
        } else if (StringsKt.contains$default(lower, ".ico", false, 2, (Object) null) || StringsKt.contains$default(lower, "x-icon", false, 2, (Object) null)) {
            i2 = -20;
        }
        return score + i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String normalizeHexColor(String value) {
        String raw = StringsKt.trim(value).toString();
        if (raw.length() == 0) {
            return null;
        }
        if (new Regex("^#[0-9a-fA-F]{6}$").matches(raw)) {
            return raw;
        }
        if (new Regex("^#[0-9a-fA-F]{3}$").matches(raw)) {
            return "#" + raw.charAt(1) + raw.charAt(1) + raw.charAt(2) + raw.charAt(2) + raw.charAt(3) + raw.charAt(3);
        }
        if (new Regex("^#[0-9a-fA-F]{8}$").matches(raw)) {
            return StringsKt.take(raw, 7);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String decodeHtmlEntities(String input) {
        return !StringsKt.contains$default(input, '&', false, 2, (Object) null) ? input : StringsKt.replace(StringsKt.replace(StringsKt.replace(StringsKt.replace(StringsKt.replace(StringsKt.replace(StringsKt.replace(StringsKt.replace(StringsKt.replace(input, "&amp;", "&", true), "&lt;", "<", true), "&gt;", ">", true), "&quot;", "\"", true), "&#39;", "'", true), "&apos;", "'", true), "&nbsp;", " ", true), "&mdash;", "—", true), "&ndash;", "–", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    public final String attr(String tag, String name) {
        String str;
        List groupValues;
        Iterable iterableDrop;
        Object obj = null;
        MatchResult m = Regex.find$default(new Regex("(?:^|\\s)" + name + "\\s*=\\s*(?:\"([^\"]*)\"|'([^']*)'|([^\\s>]+))", RegexOption.IGNORE_CASE), tag, 0, 2, (Object) null);
        if (m == null || (groupValues = m.getGroupValues()) == null || (iterableDrop = CollectionsKt.drop(groupValues, 1)) == null) {
            str = "";
        } else {
            for (Object obj2 : iterableDrop) {
                if (((String) obj2).length() > 0) {
                    obj = obj2;
                    break;
                }
            }
            str = (String) obj;
            if (str == null) {
                str = "";
            }
        }
        return StringsKt.trim(str).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FetchResult fetchWithRedirects(String urlStr, String accept, int timeoutMs, int maxBytes) throws IOException {
        String currentUrl = urlStr;
        for (int hop = 0; hop < 6; hop++) {
            URLConnection uRLConnectionOpenConnection = new URL(currentUrl).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(timeoutMs);
            httpURLConnection.setReadTimeout(timeoutMs);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("User-Agent", CHROME_MOBILE_UA);
            httpURLConnection.setRequestProperty("Accept", accept);
            try {
                int code = httpURLConnection.getResponseCode();
                if (!(300 <= code && code < 400)) {
                    if (!(200 <= code && code < 300)) {
                        httpURLConnection.disconnect();
                        return null;
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStream2 = inputStream;
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[8192];
                        int i = 0;
                        while (i < maxBytes) {
                            int i2 = inputStream2.read(bArr, 0, Math.min(bArr.length, maxBytes - i));
                            if (i2 <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i2);
                            i += i2;
                        }
                        String body = byteArrayOutputStream.toString(Charsets.UTF_8.name());
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        Intrinsics.checkNotNull(body);
                        FetchResult fetchResult = new FetchResult(currentUrl, body);
                        httpURLConnection.disconnect();
                        return fetchResult;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th2;
                        }
                    }
                }
                String headerField = httpURLConnection.getHeaderField("Location");
                String location = headerField != null ? StringsKt.trim(headerField).toString() : null;
                String str = location;
                if (str == null || StringsKt.isBlank(str)) {
                    httpURLConnection.disconnect();
                    return null;
                }
                String string = new URL(new URL(currentUrl), location).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                currentUrl = string;
                httpURLConnection.disconnect();
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        }
        return null;
    }
}
