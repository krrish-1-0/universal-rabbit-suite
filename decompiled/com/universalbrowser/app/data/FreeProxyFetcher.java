package com.universalbrowser.app.data;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: FreeProxyFetcher.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002 !B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\b\b\u0002\u0010\u000f\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\bH\u0002J&\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\bH\u0002J.\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\bH\u0002J\"\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00052\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00050\u0005H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/universalbrowser/app/data/FreeProxyFetcher;", "", "<init>", "()V", "SOURCES", "", "Lcom/universalbrowser/app/data/FreeProxyFetcher$ProxySource;", "PROBE_CONCURRENCY", "", "MAX_CANDIDATES_TO_PROBE", "TARGET_VERIFIED_NODES", "SOURCE_FETCH_TIMEOUT_MS", "PROXY_PROBE_TIMEOUT_MS", "fetchAndTestFastest", "Lcom/universalbrowser/app/data/FreeProxyNode;", "maxCandidatesPerSource", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchSourceCandidates", "Lcom/universalbrowser/app/data/FreeProxyFetcher$Candidate;", "src", "limit", "parseGeoNodeJson", "body", "", "sourceName", "parseTextList", "defaultType", "interleaveAndDedupe", "buckets", "isDisallowedHost", "", "host", "ProxySource", "Candidate", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FreeProxyFetcher {
    private static final int MAX_CANDIDATES_TO_PROBE = 64;
    private static final int PROBE_CONCURRENCY = 16;
    private static final int PROXY_PROBE_TIMEOUT_MS = 4000;
    private static final int SOURCE_FETCH_TIMEOUT_MS = 4500;
    public static final FreeProxyFetcher INSTANCE = new FreeProxyFetcher();
    private static final List<ProxySource> SOURCES = CollectionsKt.listOf(new ProxySource[]{new ProxySource("socks5", "Monosans", "text", "https://raw.githubusercontent.com/monosans/proxy-list/main/proxies/socks5.txt"), new ProxySource("http", "Monosans", "text", "https://raw.githubusercontent.com/monosans/proxy-list/main/proxies/http.txt"), new ProxySource("socks5", "ProxyScrape", "text", "https://api.proxyscrape.com/v4/free-proxy-list/get?request=display_proxies&protocol=socks5&timeout=5000&country=all&anonymity=all&proxy_format=ipport&format=text"), new ProxySource("http", "ProxyScrape", "text", "https://api.proxyscrape.com/v4/free-proxy-list/get?request=display_proxies&protocol=http&timeout=5000&country=all&ssl=yes&anonymity=all&proxy_format=ipport&format=text"), new ProxySource("mixed", "GeoNode", "geonode", "https://proxylist.geonode.com/api/proxy-list?limit=50&page=1&sort_by=lastChecked&sort_type=desc&protocols=socks5%2Chttp"), new ProxySource("socks5", "Proxifly", "text", "https://cdn.jsdelivr.net/gh/proxifly/free-proxy-list@main/proxies/protocols/socks5/data.txt"), new ProxySource("http", "Proxifly", "text", "https://cdn.jsdelivr.net/gh/proxifly/free-proxy-list@main/proxies/protocols/http/data.txt"), new ProxySource("socks5", "TheSpeedX", "text", "https://raw.githubusercontent.com/TheSpeedX/PROXY-List/master/socks5.txt"), new ProxySource("http", "TheSpeedX", "text", "https://raw.githubusercontent.com/TheSpeedX/PROXY-List/master/http.txt")});
    private static final int TARGET_VERIFIED_NODES = 8;
    public static final int $stable = TARGET_VERIFIED_NODES;

    private FreeProxyFetcher() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FreeProxyFetcher.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/universalbrowser/app/data/FreeProxyFetcher$ProxySource;", "", "defaultType", "", "name", "format", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDefaultType", "()Ljava/lang/String;", "getName", "getFormat", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    static final /* data */ class ProxySource {
        private final String defaultType;
        private final String format;
        private final String name;
        private final String url;

        public static /* synthetic */ ProxySource copy$default(ProxySource proxySource, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = proxySource.defaultType;
            }
            if ((i & 2) != 0) {
                str2 = proxySource.name;
            }
            if ((i & 4) != 0) {
                str3 = proxySource.format;
            }
            if ((i & FreeProxyFetcher.TARGET_VERIFIED_NODES) != 0) {
                str4 = proxySource.url;
            }
            return proxySource.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDefaultType() {
            return this.defaultType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final ProxySource copy(String defaultType, String name, String format, String url) {
            Intrinsics.checkNotNullParameter(defaultType, "defaultType");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(url, "url");
            return new ProxySource(defaultType, name, format, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProxySource)) {
                return false;
            }
            ProxySource proxySource = (ProxySource) other;
            return Intrinsics.areEqual(this.defaultType, proxySource.defaultType) && Intrinsics.areEqual(this.name, proxySource.name) && Intrinsics.areEqual(this.format, proxySource.format) && Intrinsics.areEqual(this.url, proxySource.url);
        }

        public int hashCode() {
            return (((((this.defaultType.hashCode() * 31) + this.name.hashCode()) * 31) + this.format.hashCode()) * 31) + this.url.hashCode();
        }

        public String toString() {
            return "ProxySource(defaultType=" + this.defaultType + ", name=" + this.name + ", format=" + this.format + ", url=" + this.url + ")";
        }

        public ProxySource(String defaultType, String name, String format, String url) {
            Intrinsics.checkNotNullParameter(defaultType, "defaultType");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(url, "url");
            this.defaultType = defaultType;
            this.name = name;
            this.format = format;
            this.url = url;
        }

        public final String getDefaultType() {
            return this.defaultType;
        }

        public final String getName() {
            return this.name;
        }

        public final String getFormat() {
            return this.format;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FreeProxyFetcher.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lcom/universalbrowser/app/data/FreeProxyFetcher$Candidate;", "", "type", "", "source", "host", "port", "", "hintCountry", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "getSource", "getHost", "getPort", "()I", "getHintCountry", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    static final /* data */ class Candidate {
        private final String hintCountry;
        private final String host;
        private final int port;
        private final String source;
        private final String type;

        public static /* synthetic */ Candidate copy$default(Candidate candidate, String str, String str2, String str3, int i, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = candidate.type;
            }
            if ((i2 & 2) != 0) {
                str2 = candidate.source;
            }
            if ((i2 & 4) != 0) {
                str3 = candidate.host;
            }
            if ((i2 & FreeProxyFetcher.TARGET_VERIFIED_NODES) != 0) {
                i = candidate.port;
            }
            if ((i2 & FreeProxyFetcher.PROBE_CONCURRENCY) != 0) {
                str4 = candidate.hintCountry;
            }
            String str5 = str4;
            String str6 = str3;
            return candidate.copy(str, str2, str6, i, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getHintCountry() {
            return this.hintCountry;
        }

        public final Candidate copy(String type, String source, String host, int port, String hintCountry) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(hintCountry, "hintCountry");
            return new Candidate(type, source, host, port, hintCountry);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Candidate)) {
                return false;
            }
            Candidate candidate = (Candidate) other;
            return Intrinsics.areEqual(this.type, candidate.type) && Intrinsics.areEqual(this.source, candidate.source) && Intrinsics.areEqual(this.host, candidate.host) && this.port == candidate.port && Intrinsics.areEqual(this.hintCountry, candidate.hintCountry);
        }

        public int hashCode() {
            return (((((((this.type.hashCode() * 31) + this.source.hashCode()) * 31) + this.host.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.hintCountry.hashCode();
        }

        public String toString() {
            return "Candidate(type=" + this.type + ", source=" + this.source + ", host=" + this.host + ", port=" + this.port + ", hintCountry=" + this.hintCountry + ")";
        }

        public Candidate(String type, String source, String host, int port, String hintCountry) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(hintCountry, "hintCountry");
            this.type = type;
            this.source = source;
            this.host = host;
            this.port = port;
            this.hintCountry = hintCountry;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Candidate(String str, String str2, String str3, int i, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            String str5;
            if ((i2 & FreeProxyFetcher.PROBE_CONCURRENCY) == 0) {
                str5 = str4;
            } else {
                str5 = "";
            }
            this(str, str2, str3, i, str5);
        }

        public final String getType() {
            return this.type;
        }

        public final String getSource() {
            return this.source;
        }

        public final String getHost() {
            return this.host;
        }

        public final int getPort() {
            return this.port;
        }

        public final String getHintCountry() {
            return this.hintCountry;
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2, reason: invalid class name */
    /* JADX INFO: compiled from: FreeProxyFetcher.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/universalbrowser/app/data/FreeProxyNode;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2", f = "FreeProxyFetcher.kt", i = {0, 1, 1, 1, 1, 1}, l = {111, 125}, m = "invokeSuspend", n = {"perSourceLimit", "buckets", "uniqueCandidates", "semaphore", "verifiedCount", "perSourceLimit"}, nl = {118, 156}, s = {"I$0", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FreeProxyNode>>, Object> {
        final /* synthetic */ int $maxCandidatesPerSource;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$maxCandidatesPerSource = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$maxCandidatesPerSource, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<FreeProxyNode>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x006b  */
        /* JADX WARN: Code duplicated, block: B:15:0x0070  */
        /* JADX WARN: Code duplicated, block: B:17:0x00a9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x00aa  */
        public final Object invokeSuspend(Object $result) {
            int perSourceLimit;
            Object objCoroutineScope;
            List buckets;
            List uniqueCandidates;
            Object objCoroutineScope2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    perSourceLimit = RangesKt.coerceIn(this.$maxCandidatesPerSource, 6, 40);
                    this.I$0 = perSourceLimit;
                    this.label = 1;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(new FreeProxyFetcher$fetchAndTestFastest$2$buckets$1(perSourceLimit, null), (Continuation) this);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    buckets = (List) objCoroutineScope;
                    uniqueCandidates = CollectionsKt.take(FreeProxyFetcher.INSTANCE.interleaveAndDedupe(buckets), FreeProxyFetcher.MAX_CANDIDATES_TO_PROBE);
                    if (uniqueCandidates.isEmpty()) {
                        return CollectionsKt.emptyList();
                    }
                    Semaphore semaphore = SemaphoreKt.Semaphore$default(FreeProxyFetcher.PROBE_CONCURRENCY, 0, 2, (Object) null);
                    AtomicInteger verifiedCount = new AtomicInteger(0);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(buckets);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(uniqueCandidates);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(semaphore);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(verifiedCount);
                    this.I$0 = perSourceLimit;
                    this.label = 2;
                    objCoroutineScope2 = CoroutineScopeKt.coroutineScope(new FreeProxyFetcher$fetchAndTestFastest$2$verified$1(uniqueCandidates, verifiedCount, semaphore, null), (Continuation) this);
                    if (objCoroutineScope2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable verified = (List) objCoroutineScope2;
                    return CollectionsKt.take(CollectionsKt.sortedWith(verified, new Comparator() { // from class: com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((FreeProxyNode) t).getPingMs()), Long.valueOf(((FreeProxyNode) t2).getPingMs()));
                        }
                    }), FreeProxyFetcher.TARGET_VERIFIED_NODES);
                case 1:
                    perSourceLimit = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objCoroutineScope = $result;
                    buckets = (List) objCoroutineScope;
                    uniqueCandidates = CollectionsKt.take(FreeProxyFetcher.INSTANCE.interleaveAndDedupe(buckets), FreeProxyFetcher.MAX_CANDIDATES_TO_PROBE);
                    if (uniqueCandidates.isEmpty()) {
                        return CollectionsKt.emptyList();
                    }
                    Semaphore semaphore2 = SemaphoreKt.Semaphore$default(FreeProxyFetcher.PROBE_CONCURRENCY, 0, 2, (Object) null);
                    AtomicInteger verifiedCount2 = new AtomicInteger(0);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(buckets);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(uniqueCandidates);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(semaphore2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(verifiedCount2);
                    this.I$0 = perSourceLimit;
                    this.label = 2;
                    objCoroutineScope2 = CoroutineScopeKt.coroutineScope(new FreeProxyFetcher$fetchAndTestFastest$2$verified$1(uniqueCandidates, verifiedCount2, semaphore2, null), (Continuation) this);
                    if (objCoroutineScope2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable verified2 = (List) objCoroutineScope2;
                    return CollectionsKt.take(CollectionsKt.sortedWith(verified2, new Comparator() { // from class: com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((FreeProxyNode) t).getPingMs()), Long.valueOf(((FreeProxyNode) t2).getPingMs()));
                        }
                    }), FreeProxyFetcher.TARGET_VERIFIED_NODES);
                case 2:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objCoroutineScope2 = $result;
                    Iterable verified3 = (List) objCoroutineScope2;
                    return CollectionsKt.take(CollectionsKt.sortedWith(verified3, new Comparator() { // from class: com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2$invokeSuspend$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((FreeProxyNode) t).getPingMs()), Long.valueOf(((FreeProxyNode) t2).getPingMs()));
                        }
                    }), FreeProxyFetcher.TARGET_VERIFIED_NODES);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ Object fetchAndTestFastest$default(FreeProxyFetcher freeProxyFetcher, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 18;
        }
        return freeProxyFetcher.fetchAndTestFastest(i, continuation);
    }

    public final Object fetchAndTestFastest(int maxCandidatesPerSource, Continuation<? super List<FreeProxyNode>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(maxCandidatesPerSource, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Candidate> fetchSourceCandidates(ProxySource src, int limit) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            FreeProxyFetcher freeProxyFetcher = this;
            URLConnection uRLConnectionOpenConnection = new URL(src.getUrl()).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setConnectTimeout(SOURCE_FETCH_TIMEOUT_MS);
            httpURLConnection.setReadTimeout(SOURCE_FETCH_TIMEOUT_MS);
            httpURLConnection.setRequestMethod("GET");
            boolean z = false;
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("User-Agent", "UniversalRabbitBrowser/4.0");
            try {
                int responseCode = httpURLConnection.getResponseCode();
                if (200 <= responseCode && responseCode < 300) {
                    z = true;
                }
                if (!z) {
                    List<Candidate> listEmptyList = CollectionsKt.emptyList();
                    httpURLConnection.disconnect();
                    return listEmptyList;
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    List<Candidate> geoNodeJson = Intrinsics.areEqual(src.getFormat(), "geonode") ? freeProxyFetcher.parseGeoNodeJson(text, src.getName(), limit) : freeProxyFetcher.parseTextList(text, src.getDefaultType(), src.getName(), limit);
                    httpURLConnection.disconnect();
                    obj = Result.constructor-impl(geoNodeJson);
                    List listEmptyList2 = CollectionsKt.emptyList();
                    if (Result.isFailure-impl(obj)) {
                        obj = listEmptyList2;
                    }
                    return (List) obj;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th4));
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    private final List<Candidate> parseGeoNodeJson(String body, String sourceName, int limit) {
        Object obj;
        JSONArray data;
        JSONObject root;
        JSONArray data2;
        String proto;
        List out = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            FreeProxyFetcher freeProxyFetcher = this;
            try {
                obj = Result.constructor-impl(new JSONObject(body));
            } catch (Throwable th) {
                th = th;
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JSONObject root2 = (JSONObject) obj;
        if (root2 == null || (data = root2.optJSONArray("data")) == null) {
            return out;
        }
        int i = 0;
        int length = data.length();
        while (i < length) {
            JSONObject row = data.optJSONObject(i);
            if (row == null) {
                root = root2;
                data2 = data;
            } else {
                String strOptString = row.optString("ip", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String host = StringsKt.trim(strOptString).toString();
                int port = row.optInt("port", -1);
                JSONArray protos = row.optJSONArray("protocols");
                if (protos == null) {
                    root = root2;
                    data2 = data;
                } else {
                    String proto2 = "";
                    int p = 0;
                    int length2 = protos.length();
                    while (true) {
                        if (p >= length2) {
                            root = root2;
                            data2 = data;
                            proto = proto2;
                            break;
                        }
                        root = root2;
                        String strOptString2 = protos.optString(p, "");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        data2 = data;
                        String v = strOptString2.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(v, "toLowerCase(...)");
                        if (Intrinsics.areEqual(v, "socks5")) {
                            proto = "socks5";
                            break;
                        }
                        if (Intrinsics.areEqual(v, "http")) {
                            proto2 = "http";
                        }
                        p++;
                        root2 = root;
                        data = data2;
                    }
                    boolean z = false;
                    if (!(proto.length() == 0)) {
                        if (!(host.length() == 0)) {
                            if (1 <= port && port < 65536) {
                                z = true;
                            }
                            if (z) {
                                if (!isDisallowedHost(host)) {
                                    String strOptString3 = row.optString("country", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                    String upperCase = strOptString3.toUpperCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                    out.add(new Candidate(proto, sourceName, host, port, upperCase));
                                    if (out.size() >= limit) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            i++;
            root2 = root;
            data = data2;
        }
        return out;
    }

    private final List<Candidate> parseTextList(String body, String defaultType, String sourceName, int limit) {
        String proto;
        List out = new ArrayList();
        for (String rawLine : StringsKt.lineSequence(body)) {
            String line = StringsKt.trim(rawLine).toString();
            boolean z = false;
            if (!(line.length() == 0) && !StringsKt.startsWith$default(line, "#", false, 2, (Object) null)) {
                String proto2 = defaultType;
                String rest = line;
                if (StringsKt.startsWith(rest, "socks5h://", true)) {
                    String strSubstring = rest.substring(10);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    rest = strSubstring;
                    proto = "socks5";
                } else if (StringsKt.startsWith(rest, "socks5://", true)) {
                    String strSubstring2 = rest.substring(9);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    rest = strSubstring2;
                    proto = "socks5";
                } else if (!StringsKt.startsWith(rest, "socks4://", true)) {
                    if (StringsKt.startsWith(rest, "https://", true)) {
                        String strSubstring3 = rest.substring(TARGET_VERIFIED_NODES);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        rest = strSubstring3;
                        proto = "http";
                    } else {
                        if (StringsKt.startsWith(rest, "http://", true)) {
                            proto2 = "http";
                            String strSubstring4 = rest.substring(7);
                            Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                            rest = strSubstring4;
                        }
                        proto = proto2;
                    }
                }
                String proto3 = rest;
                if (!StringsKt.contains$default(proto3, "@", false, 2, (Object) null)) {
                    String hostPort = StringsKt.trim(StringsKt.substringBefore$default(rest, "/", (String) null, 2, (Object) null)).toString();
                    int colonIdx = StringsKt.lastIndexOf$default(hostPort, ':', 0, false, 6, (Object) null);
                    if (colonIdx > 0) {
                        String strSubstring5 = hostPort.substring(0, colonIdx);
                        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                        String host = StringsKt.trim(strSubstring5).toString();
                        String strSubstring6 = hostPort.substring(colonIdx + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim(strSubstring6).toString());
                        if (intOrNull != null) {
                            int port = intOrNull.intValue();
                            if (!(host.length() == 0)) {
                                if (1 <= port && port < 65536) {
                                    z = true;
                                }
                                if (z) {
                                    if (!isDisallowedHost(host)) {
                                        out.add(new Candidate(proto, sourceName, host, port, null, PROBE_CONCURRENCY, null));
                                        if (out.size() >= limit) {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Candidate> interleaveAndDedupe(List<? extends List<Candidate>> buckets) {
        Integer num;
        List out = new ArrayList();
        HashSet seen = new HashSet();
        Iterator<T> it = buckets.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((List) it.next()).size());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((List) it.next()).size());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        int maxLen = num2 != null ? num2.intValue() : 0;
        for (int i = 0; i < maxLen; i++) {
            for (List<Candidate> list : buckets) {
                if (i < list.size()) {
                    Candidate c = list.get(i);
                    String key = c.getType() + ":" + c.getHost() + ":" + c.getPort();
                    if (seen.add(key)) {
                        out.add(c);
                    }
                }
            }
        }
        return out;
    }

    private final boolean isDisallowedHost(String host) {
        String str;
        Integer intOrNull;
        String h = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(h, "toLowerCase(...)");
        if (Intrinsics.areEqual(h, "localhost") || Intrinsics.areEqual(h, "::1") || StringsKt.endsWith$default(h, ".local", false, 2, (Object) null) || StringsKt.startsWith$default(h, "127.", false, 2, (Object) null) || StringsKt.startsWith$default(h, "10.", false, 2, (Object) null) || StringsKt.startsWith$default(h, "0.", false, 2, (Object) null) || StringsKt.startsWith$default(h, "169.254.", false, 2, (Object) null) || StringsKt.startsWith$default(h, "192.168.", false, 2, (Object) null)) {
            return true;
        }
        if (!StringsKt.startsWith$default(h, "172.", false, 2, (Object) null) || (str = (String) CollectionsKt.getOrNull(StringsKt.split$default(h, new char[]{'.'}, false, 0, 6, (Object) null), 1)) == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
            return false;
        }
        int second = intOrNull.intValue();
        return PROBE_CONCURRENCY <= second && second < 32;
    }
}
