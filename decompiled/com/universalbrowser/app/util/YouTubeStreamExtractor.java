package com.universalbrowser.app.util;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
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
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: YouTubeStreamExtractor.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/universalbrowser/app/util/YouTubeStreamExtractor;", "", "<init>", "()V", "isYouTubeVideoUrl", "", "url", "", "extractVideoId", "extractStreams", "Lcom/universalbrowser/app/util/ExtractedYouTubeStreams;", "pageUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class YouTubeStreamExtractor {
    public static final int $stable = 0;
    public static final YouTubeStreamExtractor INSTANCE = new YouTubeStreamExtractor();

    private YouTubeStreamExtractor() {
    }

    public final boolean isYouTubeVideoUrl(String url) {
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        String lower = url.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        return (StringsKt.contains$default(lower, "youtube.com/watch", false, 2, (Object) null) && StringsKt.contains$default(lower, "v=", false, 2, (Object) null)) || StringsKt.contains$default(lower, "youtu.be/", false, 2, (Object) null) || StringsKt.contains$default(lower, "youtube.com/shorts/", false, 2, (Object) null);
    }

    public final String extractVideoId(String url) {
        Object obj;
        String queryParameter;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Result.Companion companion = Result.Companion;
            YouTubeStreamExtractor youTubeStreamExtractor = this;
            Uri uri = Uri.parse(url);
            String host = uri.getHost();
            boolean z = false;
            if (host != null && StringsKt.contains(host, "youtu.be", true)) {
                queryParameter = uri.getLastPathSegment();
                if (queryParameter == null || StringsKt.isBlank(queryParameter)) {
                    queryParameter = null;
                }
            } else {
                String path = uri.getPath();
                if (path != null && StringsKt.contains(path, "/shorts/", true)) {
                    z = true;
                }
                if (z) {
                    List<String> pathSegments = uri.getPathSegments();
                    Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
                    queryParameter = (String) CollectionsKt.getOrNull(pathSegments, uri.getPathSegments().indexOf("shorts") + 1);
                } else {
                    queryParameter = uri.getQueryParameter("v");
                }
            }
            obj = Result.constructor-impl(queryParameter);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.util.YouTubeStreamExtractor$extractStreams$2, reason: invalid class name */
    /* JADX INFO: compiled from: YouTubeStreamExtractor.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/universalbrowser/app/util/ExtractedYouTubeStreams;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.util.YouTubeStreamExtractor$extractStreams$2", f = "YouTubeStreamExtractor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExtractedYouTubeStreams>, Object> {
        final /* synthetic */ String $pageUrl;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pageUrl = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$pageUrl, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExtractedYouTubeStreams> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:97:0x025f  */
        /* JADX WARN: Code duplicated, block: B:98:0x0261  */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            BufferedReader bufferedReader;
            int i;
            int i2;
            CoroutineScope $this$withContext;
            JSONArray jSONArray;
            String videoId;
            int i3;
            CoroutineScope $this$withContext2 = (CoroutineScope) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String strExtractVideoId = YouTubeStreamExtractor.INSTANCE.extractVideoId(this.$pageUrl);
                    if (strExtractVideoId == null) {
                        return null;
                    }
                    String videoId2 = strExtractVideoId;
                    try {
                        Result.Companion companion = Result.Companion;
                        URL url = new URL("https://www.youtube.com/youtubei/v1/player?prettyPrint=false");
                        JSONObject jSONObjectPut = new JSONObject().put("videoId", videoId2).put("context", new JSONObject().put("client", new JSONObject().put("clientName", "ANDROID").put("clientVersion", "19.09.37").put("androidSdkVersion", 30).put("hl", "en").put("gl", "US")));
                        URLConnection uRLConnectionOpenConnection = url.openConnection();
                        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setConnectTimeout(6000);
                        httpURLConnection.setReadTimeout(6000);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setRequestProperty("Content-Type", "application/json");
                        httpURLConnection.setRequestProperty("User-Agent", "com.google.android.youtube/19.09.37 (Linux; U; Android 11) gzip");
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        try {
                            try {
                                String string = jSONObjectPut.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                byte[] bytes = string.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                outputStream.write(bytes);
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(outputStream, (Throwable) null);
                                InputStream inputStream = httpURLConnection.getInputStream();
                                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                                if (inputStreamReader instanceof BufferedReader) {
                                    try {
                                        bufferedReader = (BufferedReader) inputStreamReader;
                                    } catch (Throwable th) {
                                        th = th;
                                        videoId2 = null;
                                    }
                                } else {
                                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                                }
                                BufferedReader bufferedReader2 = bufferedReader;
                                try {
                                    String text = TextStreamsKt.readText(bufferedReader2);
                                    CloseableKt.closeFinally(bufferedReader2, (Throwable) null);
                                    JSONObject jSONObject = new JSONObject(text);
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoDetails");
                                    String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("title") : null;
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                    String str = strOptString;
                                    if (StringsKt.isBlank(str)) {
                                        str = "YouTube_" + videoId2;
                                    }
                                    String str2 = str;
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("streamingData");
                                    if (jSONObjectOptJSONObject2 == null) {
                                        return null;
                                    }
                                    String str3 = null;
                                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("formats");
                                    if (jSONArrayOptJSONArray != null) {
                                        try {
                                            int length = jSONArrayOptJSONArray.length();
                                            int i4 = 0;
                                            while (i4 < length) {
                                                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i4);
                                                if (jSONObjectOptJSONObject3 == null) {
                                                    i3 = i4;
                                                } else {
                                                    i3 = i4;
                                                    String strOptString2 = jSONObjectOptJSONObject3.optString("url");
                                                    Intrinsics.checkNotNull(strOptString2);
                                                    if (!StringsKt.isBlank(strOptString2)) {
                                                        str3 = strOptString2;
                                                    }
                                                }
                                                i4 = i3 + 1;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            videoId2 = null;
                                        }
                                    }
                                    String str4 = null;
                                    try {
                                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("adaptiveFormats");
                                        if (jSONArrayOptJSONArray2 != null) {
                                            String str5 = null;
                                            int length2 = jSONArrayOptJSONArray2.length();
                                            int i5 = 0;
                                            while (i5 < length2) {
                                                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i5);
                                                if (jSONObjectOptJSONObject4 == null) {
                                                    i = length2;
                                                    i2 = i5;
                                                    $this$withContext = $this$withContext2;
                                                    jSONArray = jSONArrayOptJSONArray2;
                                                    videoId = videoId2;
                                                } else {
                                                    i = length2;
                                                    i2 = i5;
                                                    String strOptString3 = jSONObjectOptJSONObject4.optString("mimeType");
                                                    String strOptString4 = jSONObjectOptJSONObject4.optString("url");
                                                    Intrinsics.checkNotNull(strOptString3);
                                                    $this$withContext = $this$withContext2;
                                                    jSONArray = jSONArrayOptJSONArray2;
                                                    videoId = videoId2;
                                                    if (StringsKt.startsWith$default(strOptString3, "audio/", false, 2, (Object) null)) {
                                                        Intrinsics.checkNotNull(strOptString4);
                                                        if (!StringsKt.isBlank(strOptString4)) {
                                                            str5 = strOptString4;
                                                        }
                                                    }
                                                }
                                                i5 = i2 + 1;
                                                length2 = i;
                                                $this$withContext2 = $this$withContext;
                                                jSONArrayOptJSONArray2 = jSONArray;
                                                videoId2 = videoId;
                                            }
                                            videoId2 = null;
                                            str4 = str5;
                                        } else {
                                            videoId2 = null;
                                        }
                                        obj = Result.constructor-impl((str3 == null && str4 == null) ? videoId2 : new ExtractedYouTubeStreams(str2, str3, str4));
                                    } catch (Throwable th3) {
                                        th = th3;
                                        videoId2 = null;
                                        Result.Companion companion2 = Result.Companion;
                                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                                    }
                                    return Result.isFailure-impl(obj) ? videoId2 : obj;
                                    if (Result.isFailure-impl(obj)) {
                                    }
                                } catch (Throwable th4) {
                                    videoId2 = null;
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        CloseableKt.closeFinally(bufferedReader2, th4);
                                        throw th5;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (Throwable th7) {
                            videoId2 = null;
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                CloseableKt.closeFinally(outputStream, th7);
                                throw th8;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        videoId2 = null;
                    }
                    Result.Companion companion3 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object extractStreams(String pageUrl, Continuation<? super ExtractedYouTubeStreams> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(pageUrl, null), continuation);
    }
}
