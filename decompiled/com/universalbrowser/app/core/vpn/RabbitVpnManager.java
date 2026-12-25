package com.universalbrowser.app.core.vpn;

import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import android.util.Base64;
import com.universalbrowser.app.data.FreeProxyNode;
import com.universalbrowser.app.data.ProxyConfig;
import com.wireguard.android.backend.GoBackend;
import com.wireguard.android.backend.Statistics;
import com.wireguard.android.backend.Tunnel;
import com.wireguard.config.Config;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: RabbitVpnManager.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes8.dex */
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0010\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001e\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJL\u0010\u001f\u001a\u00020\u00162\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u00182\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010'J4\u0010(\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0016\u0018\u00010)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0,2\b\b\u0002\u0010&\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010-J\u0010\u0010.\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\"H\u0002J \u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u0002022\u0006\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u00064"}, d2 = {"Lcom/universalbrowser/app/core/vpn/RabbitVpnManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "goBackend", "Lcom/wireguard/android/backend/GoBackend;", "_status", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/universalbrowser/app/core/vpn/WireGuardStatus;", "status", "Lkotlinx/coroutines/flow/StateFlow;", "getStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "tunnel", "com/universalbrowser/app/core/vpn/RabbitVpnManager$tunnel$1", "Lcom/universalbrowser/app/core/vpn/RabbitVpnManager$tunnel$1;", "prepareVpnIntent", "Landroid/content/Intent;", "connectWireGuard", "Lkotlin/Result;", "Lcom/universalbrowser/app/core/vpn/VpnProbeResult;", "confText", "", "connectWireGuard-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnectWireGuard", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshStats", "probeConnection", "proxyHost", "proxyPort", "", "proxyType", "username", "password", "timeoutMs", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeFirstWorkingProxy", "Lkotlin/Pair;", "Lcom/universalbrowser/app/data/FreeProxyNode;", "nodes", "", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeDirectConnection", "fetchDirectUrl", "urlStr", "isTrace", "", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitVpnManager {
    private final MutableStateFlow<WireGuardStatus> _status;
    private final Context context;
    private GoBackend goBackend;
    private final StateFlow<WireGuardStatus> status;
    private final RabbitVpnManager$tunnel$1 tunnel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<Companion.ProbeTarget> PROBE_TARGETS = CollectionsKt.listOf(new Companion.ProbeTarget[]{new Companion.ProbeTarget("1.1.1.1", 443, "/cdn-cgi/trace", true), new Companion.ProbeTarget("api.ipify.org", 443, "/?format=json", false)});

    /* JADX WARN: Type inference failed for: r0v4, types: [com.universalbrowser.app.core.vpn.RabbitVpnManager$tunnel$1] */
    public RabbitVpnManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._status = StateFlowKt.MutableStateFlow(new WireGuardStatus(false, 0L, 0L, null, null, 0L, null, 127, null));
        this.status = FlowKt.asStateFlow(this._status);
        this.tunnel = new Tunnel() { // from class: com.universalbrowser.app.core.vpn.RabbitVpnManager$tunnel$1
            public String getName() {
                return "RabbitWireGuard";
            }

            public void onStateChange(Tunnel.State newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
                boolean isUp = newState == Tunnel.State.UP;
                this.this$0._status.setValue(WireGuardStatus.copy$default((WireGuardStatus) this.this$0._status.getValue(), isUp, 0L, 0L, null, null, 0L, null, 126, null));
            }
        };
    }

    public final StateFlow<WireGuardStatus> getStatus() {
        return this.status;
    }

    public final Intent prepareVpnIntent() {
        return VpnService.prepare(this.context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: connectWireGuard-gIAlu-s, reason: not valid java name */
    public final Object m19connectWireGuardgIAlus(String confText, Continuation<? super Result<VpnProbeResult>> continuation) {
        RabbitVpnManager$connectWireGuard$1 rabbitVpnManager$connectWireGuard$1;
        Object objWithContext;
        if (continuation instanceof RabbitVpnManager$connectWireGuard$1) {
            rabbitVpnManager$connectWireGuard$1 = (RabbitVpnManager$connectWireGuard$1) continuation;
            if ((rabbitVpnManager$connectWireGuard$1.label & Integer.MIN_VALUE) != 0) {
                rabbitVpnManager$connectWireGuard$1.label -= Integer.MIN_VALUE;
            } else {
                rabbitVpnManager$connectWireGuard$1 = new RabbitVpnManager$connectWireGuard$1(this, continuation);
            }
        } else {
            rabbitVpnManager$connectWireGuard$1 = new RabbitVpnManager$connectWireGuard$1(this, continuation);
        }
        Object $result = rabbitVpnManager$connectWireGuard$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (rabbitVpnManager$connectWireGuard$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineContext io = Dispatchers.getIO();
                RabbitVpnManager$connectWireGuard$2 rabbitVpnManager$connectWireGuard$2 = new RabbitVpnManager$connectWireGuard$2(this, confText, null);
                rabbitVpnManager$connectWireGuard$1.L$0 = SpillingKt.nullOutSpilledVariable(confText);
                rabbitVpnManager$connectWireGuard$1.label = 1;
                objWithContext = BuildersKt.withContext(io, rabbitVpnManager$connectWireGuard$2, rabbitVpnManager$connectWireGuard$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return ((Result) objWithContext).unbox-impl();
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.core.vpn.RabbitVpnManager$disconnectWireGuard$2, reason: invalid class name */
    /* JADX INFO: compiled from: RabbitVpnManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.core.vpn.RabbitVpnManager$disconnectWireGuard$2", f = "RabbitVpnManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = RabbitVpnManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    RabbitVpnManager rabbitVpnManager = RabbitVpnManager.this;
                    try {
                        Result.Companion companion = Result.Companion;
                        GoBackend goBackend = rabbitVpnManager.goBackend;
                        Result.constructor-impl(goBackend != null ? goBackend.setState(rabbitVpnManager.tunnel, Tunnel.State.DOWN, (Config) null) : null);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    RabbitVpnManager.this._status.setValue(new WireGuardStatus(false, 0L, 0L, null, null, 0L, null, 126, null));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object disconnectWireGuard(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.core.vpn.RabbitVpnManager$refreshStats$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RabbitVpnManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.core.vpn.RabbitVpnManager$refreshStats$2", f = "RabbitVpnManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C00202 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C00202(Continuation<? super C00202> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00202 = RabbitVpnManager.this.new C00202(continuation);
            c00202.L$0 = obj;
            return c00202;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object $result) {
            Object obj;
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GoBackend backend = RabbitVpnManager.this.goBackend;
                    if (backend == null) {
                        return Unit.INSTANCE;
                    }
                    RabbitVpnManager rabbitVpnManager = RabbitVpnManager.this;
                    try {
                        Result.Companion companion = Result.Companion;
                        obj = Result.constructor-impl(Boxing.boxBoolean(backend.getState(rabbitVpnManager.tunnel) == Tunnel.State.UP));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.isFailure-impl(obj)) {
                        obj = boolBoxBoolean;
                    }
                    boolean isUp = ((Boolean) obj).booleanValue();
                    Object obj3 = null;
                    if (isUp) {
                        RabbitVpnManager rabbitVpnManager2 = RabbitVpnManager.this;
                        try {
                            Result.Companion companion3 = Result.Companion;
                            obj2 = Result.constructor-impl(backend.getStatistics(rabbitVpnManager2.tunnel));
                        } catch (Throwable th2) {
                            Result.Companion companion4 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        obj3 = (Statistics) (Result.isFailure-impl(obj2) ? null : obj2);
                        break;
                    }
                    Statistics statistics = obj3;
                    RabbitVpnManager.this._status.setValue(WireGuardStatus.copy$default((WireGuardStatus) RabbitVpnManager.this._status.getValue(), isUp, statistics != 0 ? statistics.totalRx() : 0L, statistics != 0 ? statistics.totalTx() : 0L, null, null, 0L, null, 120, null));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object refreshStats(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C00202(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public static /* synthetic */ Object probeConnection$default(RabbitVpnManager rabbitVpnManager, String str, int i, String str2, String str3, String str4, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            str2 = "http";
        }
        if ((i3 & 8) != 0) {
            str3 = "";
        }
        if ((i3 & 16) != 0) {
            str4 = "";
        }
        String str5 = str4;
        return rabbitVpnManager.probeConnection(str, i, str2, str3, str5, (i3 & 32) != 0 ? 4500 : i2, continuation);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.core.vpn.RabbitVpnManager$probeConnection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RabbitVpnManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/universalbrowser/app/core/vpn/VpnProbeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.core.vpn.RabbitVpnManager$probeConnection$2", f = "RabbitVpnManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C00182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VpnProbeResult>, Object> {
        final /* synthetic */ String $password;
        final /* synthetic */ String $proxyHost;
        final /* synthetic */ int $proxyPort;
        final /* synthetic */ String $proxyType;
        final /* synthetic */ int $timeoutMs;
        final /* synthetic */ String $username;
        int label;
        final /* synthetic */ RabbitVpnManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00182(String str, int i, String str2, String str3, String str4, int i2, RabbitVpnManager rabbitVpnManager, Continuation<? super C00182> continuation) {
            super(2, continuation);
            this.$proxyHost = str;
            this.$proxyPort = i;
            this.$proxyType = str2;
            this.$username = str3;
            this.$password = str4;
            this.$timeoutMs = i2;
            this.this$0 = rabbitVpnManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00182(this.$proxyHost, this.$proxyPort, this.$proxyType, this.$username, this.$password, this.$timeoutMs, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VpnProbeResult> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String str = this.$proxyHost;
                    boolean z = false;
                    if (!(str == null || StringsKt.isBlank(str))) {
                        if (1 <= this.$proxyPort && this.$proxyPort < 65536) {
                            z = true;
                        }
                        if (z) {
                            return RabbitVpnManager.INSTANCE.probeProxyDirect(StringsKt.trim(this.$proxyHost).toString(), this.$proxyPort, this.$proxyType, this.$username, this.$password, this.$timeoutMs);
                        }
                    }
                    return this.this$0.probeDirectConnection(this.$timeoutMs);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object probeConnection(String proxyHost, int proxyPort, String proxyType, String username, String password, int timeoutMs, Continuation<? super VpnProbeResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00182(proxyHost, proxyPort, proxyType, username, password, timeoutMs, this, null), continuation);
    }

    public static /* synthetic */ Object probeFirstWorkingProxy$default(RabbitVpnManager rabbitVpnManager, List list, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4500;
        }
        return rabbitVpnManager.probeFirstWorkingProxy(list, i, continuation);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.core.vpn.RabbitVpnManager$probeFirstWorkingProxy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RabbitVpnManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/universalbrowser/app/data/FreeProxyNode;", "Lcom/universalbrowser/app/core/vpn/VpnProbeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.core.vpn.RabbitVpnManager$probeFirstWorkingProxy$2", f = "RabbitVpnManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C00192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends FreeProxyNode, ? extends VpnProbeResult>>, Object> {
        final /* synthetic */ List<FreeProxyNode> $nodes;
        final /* synthetic */ int $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00192(List<FreeProxyNode> list, int i, Continuation<? super C00192> continuation) {
            super(2, continuation);
            this.$nodes = list;
            this.$timeoutMs = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00192(this.$nodes, this.$timeoutMs, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<FreeProxyNode, VpnProbeResult>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    for (FreeProxyNode node : this.$nodes) {
                        VpnProbeResult probe = Companion.probeProxyDirect$default(RabbitVpnManager.INSTANCE, node.getHost(), node.getPort(), node.getType(), null, null, this.$timeoutMs, 24, null);
                        if (probe.getOk()) {
                            return TuplesKt.to(node, probe);
                        }
                    }
                    return null;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object probeFirstWorkingProxy(List<FreeProxyNode> list, int timeoutMs, Continuation<? super Pair<FreeProxyNode, VpnProbeResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C00192(list, timeoutMs, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VpnProbeResult probeDirectConnection(int timeoutMs) throws Throwable {
        VpnProbeResult cf = fetchDirectUrl("https://1.1.1.1/cdn-cgi/trace", true, timeoutMs);
        if (cf.getOk()) {
            return cf;
        }
        VpnProbeResult ipify = fetchDirectUrl("https://api.ipify.org?format=json", false, RangesKt.coerceAtMost(timeoutMs, 3500));
        return ipify.getOk() ? ipify : cf;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f5  */
    private final VpnProbeResult fetchDirectUrl(String urlStr, boolean isTrace, int timeoutMs) throws Throwable {
        String message;
        long start = System.currentTimeMillis();
        HttpURLConnection conn = null;
        try {
            try {
                try {
                    URLConnection uRLConnectionOpenConnection = new URL(urlStr).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setConnectTimeout(timeoutMs);
                    httpURLConnection.setReadTimeout(timeoutMs);
                    httpURLConnection.setRequestMethod("GET");
                    boolean z = false;
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.setRequestProperty("User-Agent", "UniversalRabbitBrowser/4.0");
                    conn = httpURLConnection;
                    int code = conn.getResponseCode();
                    if (200 <= code && code < 300) {
                        z = true;
                    }
                    if (!z) {
                        VpnProbeResult vpnProbeResult = new VpnProbeResult(false, null, null, 0L, "HTTP " + code + " from verification endpoint", 14, null);
                        conn.disconnect();
                        return vpnProbeResult;
                    }
                    InputStream inputStream = conn.getInputStream();
                    Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                    Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                    try {
                        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                        try {
                            String body = TextStreamsKt.readText(bufferedReader);
                            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                            long elapsed = RangesKt.coerceAtLeast(System.currentTimeMillis() - start, 1L);
                            VpnProbeResult endpointBody = INSTANCE.parseEndpointBody(body, isTrace, elapsed);
                            conn.disconnect();
                            return endpointBody;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Verification timed out";
                        }
                        VpnProbeResult vpnProbeResult2 = new VpnProbeResult(false, null, null, 0L, message, 14, null);
                        if (conn != null) {
                            conn.disconnect();
                        }
                        return vpnProbeResult2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Verification timed out";
                    }
                    VpnProbeResult vpnProbeResult3 = new VpnProbeResult(false, null, null, 0L, message, 14, null);
                    if (conn != null) {
                        conn.disconnect();
                    }
                    return vpnProbeResult3;
                } catch (Throwable th3) {
                    th = th3;
                    if (0 != 0) {
                        conn.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                if (0 != 0) {
                    conn.disconnect();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX INFO: compiled from: RabbitVpnManager.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\fJ@\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\fH\u0002J0\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002J0\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\fH\u0002J\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\fH\u0002J \u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/universalbrowser/app/core/vpn/RabbitVpnManager$Companion;", "", "<init>", "()V", "PROBE_TARGETS", "", "Lcom/universalbrowser/app/core/vpn/RabbitVpnManager$Companion$ProbeTarget;", "probeProxyDirect", "Lcom/universalbrowser/app/core/vpn/VpnProbeResult;", "proxyHost", "", "proxyPort", "", "proxyType", "username", "password", "timeoutMs", "probeSingleTarget", "target", "performHttpConnectHandshake", "", "sock", "Ljava/net/Socket;", "targetHost", "targetPort", "performSocks5Handshake", "readExactBytes", "", "input", "Ljava/io/InputStream;", "count", "readLimitedText", "maxBytes", "parseEndpointBody", "body", "isTrace", "", "latencyMs", "", "ProbeTarget", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: RabbitVpnManager.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/universalbrowser/app/core/vpn/RabbitVpnManager$Companion$ProbeTarget;", "", "host", "", "port", "", "path", "isTrace", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getHost", "()Ljava/lang/String;", "getPort", "()I", "getPath", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
        private static final /* data */ class ProbeTarget {
            private final String host;
            private final boolean isTrace;
            private final String path;
            private final int port;

            public static /* synthetic */ ProbeTarget copy$default(ProbeTarget probeTarget, String str, int i, String str2, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = probeTarget.host;
                }
                if ((i2 & 2) != 0) {
                    i = probeTarget.port;
                }
                if ((i2 & 4) != 0) {
                    str2 = probeTarget.path;
                }
                if ((i2 & 8) != 0) {
                    z = probeTarget.isTrace;
                }
                return probeTarget.copy(str, i, str2, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getHost() {
                return this.host;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getPort() {
                return this.port;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getPath() {
                return this.path;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getIsTrace() {
                return this.isTrace;
            }

            public final ProbeTarget copy(String host, int port, String path, boolean isTrace) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(path, "path");
                return new ProbeTarget(host, port, path, isTrace);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ProbeTarget)) {
                    return false;
                }
                ProbeTarget probeTarget = (ProbeTarget) other;
                return Intrinsics.areEqual(this.host, probeTarget.host) && this.port == probeTarget.port && Intrinsics.areEqual(this.path, probeTarget.path) && this.isTrace == probeTarget.isTrace;
            }

            public int hashCode() {
                return (((((this.host.hashCode() * 31) + Integer.hashCode(this.port)) * 31) + this.path.hashCode()) * 31) + Boolean.hashCode(this.isTrace);
            }

            public String toString() {
                return "ProbeTarget(host=" + this.host + ", port=" + this.port + ", path=" + this.path + ", isTrace=" + this.isTrace + ")";
            }

            public ProbeTarget(String host, int port, String path, boolean isTrace) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(path, "path");
                this.host = host;
                this.port = port;
                this.path = path;
                this.isTrace = isTrace;
            }

            public final String getHost() {
                return this.host;
            }

            public final int getPort() {
                return this.port;
            }

            public final String getPath() {
                return this.path;
            }

            public final boolean isTrace() {
                return this.isTrace;
            }
        }

        private Companion() {
        }

        public static /* synthetic */ VpnProbeResult probeProxyDirect$default(Companion companion, String str, int i, String str2, String str3, String str4, int i2, int i3, Object obj) {
            return companion.probeProxyDirect(str, i, (i3 & 4) != 0 ? "http" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? 4500 : i2);
        }

        public final VpnProbeResult probeProxyDirect(String proxyHost, int proxyPort, String proxyType, String username, String password, int timeoutMs) throws Throwable {
            String lastError;
            int i = proxyPort;
            Intrinsics.checkNotNullParameter(proxyHost, "proxyHost");
            Intrinsics.checkNotNullParameter(proxyType, "proxyType");
            String str = username;
            Intrinsics.checkNotNullParameter(str, "username");
            String str2 = password;
            Intrinsics.checkNotNullParameter(str2, "password");
            String host = StringsKt.trim(proxyHost).toString();
            int i2 = 0;
            if (!(host.length() == 0)) {
                if (1 <= i && i < 65536) {
                    String normalizedType = ProxyConfig.INSTANCE.normalizeType(proxyType);
                    String lastError2 = "Proxy verification failed";
                    for (ProbeTarget target : RabbitVpnManager.PROBE_TARGETS) {
                        int idx = i2;
                        int i3 = i2 + 1;
                        int attemptTimeout = idx == 0 ? timeoutMs : RangesKt.coerceAtMost(timeoutMs, 3500);
                        String normalizedType2 = normalizedType;
                        VpnProbeResult res = probeSingleTarget(host, i, normalizedType2, str, str2, target, attemptTimeout);
                        if (res.getOk()) {
                            return res;
                        }
                        String error = res.getError();
                        if (error == null) {
                            error = lastError2;
                        }
                        lastError2 = error;
                        if (StringsKt.contains(lastError2, "timed out", true) || StringsKt.contains(lastError2, "refused", true) || StringsKt.contains(lastError2, "auth", true) || StringsKt.contains(lastError2, "rejected", true) || StringsKt.contains(lastError2, "Not a SOCKS5", true)) {
                            lastError = lastError2;
                            return new VpnProbeResult(false, null, null, 0L, lastError, 14, null);
                        }
                        i = proxyPort;
                        str = username;
                        str2 = password;
                        normalizedType = normalizedType2;
                        i2 = i3;
                    }
                    lastError = lastError2;
                    return new VpnProbeResult(false, null, null, 0L, lastError, 14, null);
                }
            }
            return new VpnProbeResult(false, null, null, 0L, "Invalid proxy host or port", 14, null);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0353  */
        /* JADX WARN: Code duplicated, block: B:111:0x0375 A[Catch: all -> 0x0380, TryCatch #2 {all -> 0x0380, blocks: (B:109:0x036b, B:111:0x0375, B:113:0x037c), top: B:128:0x036b }] */
        /* JADX WARN: Code duplicated, block: B:112:0x037b  */
        /* JADX WARN: Code duplicated, block: B:119:0x0395 A[Catch: all -> 0x03a0, TryCatch #1 {all -> 0x03a0, blocks: (B:117:0x038a, B:119:0x0395, B:121:0x039c), top: B:126:0x038a }] */
        /* JADX WARN: Code duplicated, block: B:120:0x039b  */
        /* JADX WARN: Code duplicated, block: B:87:0x0311  */
        /* JADX WARN: Code duplicated, block: B:91:0x032e A[Catch: all -> 0x0339, TryCatch #16 {all -> 0x0339, blocks: (B:89:0x0324, B:91:0x032e, B:93:0x0335), top: B:146:0x0324 }] */
        /* JADX WARN: Code duplicated, block: B:92:0x0334  */
        /* JADX WARN: Code duplicated, block: B:99:0x034d A[Catch: all -> 0x0358, TryCatch #15 {all -> 0x0358, blocks: (B:97:0x0343, B:99:0x034d, B:101:0x0354), top: B:144:0x0343 }] */
        private final VpnProbeResult probeSingleTarget(String proxyHost, int proxyPort, String proxyType, String username, String password, ProbeTarget target, int timeoutMs) throws Throwable {
            Socket socket;
            Throwable th;
            Socket socket2;
            Unit unit;
            SSLSocket sSLSocket;
            Unit unit2;
            String message;
            Socket socket3;
            Unit unit3;
            SSLSocket sSLSocket2;
            Unit unit4;
            SSLSocket sock;
            String str;
            Companion companion;
            Socket sock2;
            long start = System.currentTimeMillis();
            Socket socket4 = null;
            try {
                if (Intrinsics.areEqual(proxyType, "https")) {
                    Socket base = new Socket();
                    base.connect(new InetSocketAddress(proxyHost, proxyPort), timeoutMs);
                    base.setSoTimeout(timeoutMs);
                    SocketFactory socketFactory = SSLSocketFactory.getDefault();
                    Intrinsics.checkNotNull(socketFactory, "null cannot be cast to non-null type javax.net.ssl.SSLSocketFactory");
                    Socket socketCreateSocket = ((SSLSocketFactory) socketFactory).createSocket(base, proxyHost, proxyPort, true);
                    Intrinsics.checkNotNull(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                    SSLSocket wrapped = (SSLSocket) socketCreateSocket;
                    wrapped.setSoTimeout(timeoutMs);
                    wrapped.startHandshake();
                    sock = wrapped;
                } else {
                    sock = new Socket();
                    sock.connect(new InetSocketAddress(proxyHost, proxyPort), timeoutMs);
                    sock.setSoTimeout(timeoutMs);
                }
                socket = sock;
                try {
                    if (Intrinsics.areEqual(proxyType, "socks5")) {
                        str = "null cannot be cast to non-null type javax.net.ssl.SSLSocketFactory";
                        performSocks5Handshake(sock, target.getHost(), target.getPort(), username, password);
                        sock2 = sock;
                        companion = this;
                    } else {
                        str = "null cannot be cast to non-null type javax.net.ssl.SSLSocketFactory";
                        try {
                            performHttpConnectHandshake(sock, target.getHost(), target.getPort(), username, password);
                            Socket socket5 = sock;
                            companion = this;
                            sock2 = socket5;
                        } catch (Exception e) {
                            e = e;
                            socket4 = socket;
                            try {
                                message = e.getMessage();
                                if (message == null) {
                                    message = "Proxy tunnel verification failed";
                                }
                                VpnProbeResult vpnProbeResult = new VpnProbeResult(false, null, null, 0L, message, 14, null);
                                try {
                                    Result.Companion companion2 = Result.Companion;
                                    sSLSocket2 = (SSLSocket) null;
                                    if (sSLSocket2 != null) {
                                        sSLSocket2.close();
                                        unit4 = Unit.INSTANCE;
                                    } else {
                                        unit4 = null;
                                    }
                                    Result.constructor-impl(unit4);
                                } catch (Throwable th2) {
                                    Result.Companion companion3 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th2));
                                }
                                try {
                                    Result.Companion companion4 = Result.Companion;
                                    socket3 = socket4;
                                    if (socket3 != null) {
                                        socket3.close();
                                        unit3 = Unit.INSTANCE;
                                    } else {
                                        unit3 = null;
                                    }
                                    Result.constructor-impl(unit3);
                                } catch (Throwable th3) {
                                    Result.Companion companion5 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th3));
                                }
                                return vpnProbeResult;
                            } catch (Throwable th4) {
                                socket = socket4;
                                th = th4;
                                try {
                                    Result.Companion companion6 = Result.Companion;
                                    sSLSocket = (SSLSocket) null;
                                    if (sSLSocket != null) {
                                        sSLSocket.close();
                                        unit2 = Unit.INSTANCE;
                                    } else {
                                        unit2 = null;
                                    }
                                    Result.constructor-impl(unit2);
                                } catch (Throwable th5) {
                                    Result.Companion companion7 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th5));
                                }
                                try {
                                    Result.Companion companion8 = Result.Companion;
                                    socket2 = socket;
                                    if (socket2 != null) {
                                        socket2.close();
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    Result.constructor-impl(unit);
                                    throw th;
                                } catch (Throwable th6) {
                                    Result.Companion companion9 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th6));
                                    throw th;
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            Result.Companion companion10 = Result.Companion;
                            sSLSocket = (SSLSocket) null;
                            if (sSLSocket != null) {
                                sSLSocket.close();
                                unit2 = Unit.INSTANCE;
                            } else {
                                unit2 = null;
                            }
                            Result.constructor-impl(unit2);
                            Result.Companion companion11 = Result.Companion;
                            socket2 = socket;
                            if (socket2 != null) {
                                socket2.close();
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.constructor-impl(unit);
                            throw th;
                        }
                    }
                    try {
                        int remaining = (int) RangesKt.coerceAtLeast(((long) timeoutMs) - (System.currentTimeMillis() - start), 1000L);
                        SocketFactory socketFactory2 = SSLSocketFactory.getDefault();
                        Intrinsics.checkNotNull(socketFactory2, str);
                        Socket socketCreateSocket2 = ((SSLSocketFactory) socketFactory2).createSocket(sock2, target.getHost(), target.getPort(), true);
                        Intrinsics.checkNotNull(socketCreateSocket2, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
                        SSLSocket tls = (SSLSocket) socketCreateSocket2;
                        tls.setSoTimeout(remaining);
                        tls.startHandshake();
                        if (!HttpsURLConnection.getDefaultHostnameVerifier().verify(target.getHost(), tls.getSession())) {
                            VpnProbeResult vpnProbeResult2 = new VpnProbeResult(false, null, null, 0L, "TLS hostname verification failed for " + target.getHost(), 14, null);
                            try {
                                Result.Companion companion12 = Result.Companion;
                                tls.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th8) {
                                Result.Companion companion13 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th8));
                            }
                            try {
                                Result.Companion companion14 = Result.Companion;
                                socket.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th9) {
                                Result.Companion companion15 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th9));
                            }
                            return vpnProbeResult2;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("GET ").append(target.getPath()).append(" HTTP/1.1\r\n");
                        sb.append("Host: ").append(target.getHost()).append("\r\n");
                        sb.append("User-Agent: UniversalRabbitBrowser/4.0\r\n");
                        sb.append("Accept: */*\r\n");
                        sb.append("Connection: close\r\n\r\n");
                        String req = sb.toString();
                        OutputStream outputStream = tls.getOutputStream();
                        Charset charset = StandardCharsets.US_ASCII;
                        Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
                        byte[] bytes = req.getBytes(charset);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        outputStream.write(bytes);
                        tls.getOutputStream().flush();
                        InputStream inputStream = tls.getInputStream();
                        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                        String rawResp = companion.readLimitedText(inputStream, 16384);
                        long elapsed = RangesKt.coerceAtLeast(System.currentTimeMillis() - start, 1L);
                        int sepIdx = StringsKt.indexOf$default(rawResp, "\r\n\r\n", 0, false, 6, (Object) null);
                        if (sepIdx == -1) {
                            VpnProbeResult vpnProbeResult3 = new VpnProbeResult(false, null, null, 0L, "Incomplete HTTP response over tunnel", 14, null);
                            try {
                                Result.Companion companion16 = Result.Companion;
                                tls.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th10) {
                                Result.Companion companion17 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th10));
                            }
                            try {
                                Result.Companion companion18 = Result.Companion;
                                socket.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th11) {
                                Result.Companion companion19 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th11));
                            }
                            return vpnProbeResult3;
                        }
                        String strSubstring = rawResp.substring(0, sepIdx);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String statusLine = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(strSubstring));
                        if (statusLine == null) {
                            statusLine = "";
                        }
                        if (!new Regex("^HTTP/\\d\\.\\d\\s+2\\d\\d").containsMatchIn(statusLine)) {
                            VpnProbeResult vpnProbeResult4 = new VpnProbeResult(false, null, null, 0L, "Endpoint returned " + StringsKt.trim(statusLine).toString(), 14, null);
                            try {
                                Result.Companion companion20 = Result.Companion;
                                tls.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th12) {
                                Result.Companion companion21 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th12));
                            }
                            try {
                                Result.Companion companion22 = Result.Companion;
                                socket.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th13) {
                                Result.Companion companion23 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th13));
                            }
                            return vpnProbeResult4;
                        }
                        String body = rawResp.substring(sepIdx + 4);
                        Intrinsics.checkNotNullExpressionValue(body, "substring(...)");
                        VpnProbeResult endpointBody = companion.parseEndpointBody(body, target.isTrace(), elapsed);
                        try {
                            Result.Companion companion24 = Result.Companion;
                            tls.close();
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th14) {
                            Result.Companion companion25 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th14));
                        }
                        try {
                            Result.Companion companion26 = Result.Companion;
                            socket.close();
                            Result.constructor-impl(Unit.INSTANCE);
                            return endpointBody;
                        } catch (Throwable th15) {
                            Result.Companion companion27 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th15));
                            return endpointBody;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        socket4 = socket;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Proxy tunnel verification failed";
                        }
                        VpnProbeResult vpnProbeResult5 = new VpnProbeResult(false, null, null, 0L, message, 14, null);
                        Result.Companion companion28 = Result.Companion;
                        sSLSocket2 = (SSLSocket) null;
                        if (sSLSocket2 != null) {
                            sSLSocket2.close();
                            unit4 = Unit.INSTANCE;
                        } else {
                            unit4 = null;
                        }
                        Result.constructor-impl(unit4);
                        Result.Companion companion29 = Result.Companion;
                        socket3 = socket4;
                        if (socket3 != null) {
                            socket3.close();
                            unit3 = Unit.INSTANCE;
                        } else {
                            unit3 = null;
                        }
                        Result.constructor-impl(unit3);
                        return vpnProbeResult5;
                    } catch (Throwable th16) {
                        th = th16;
                        Result.Companion companion110 = Result.Companion;
                        sSLSocket = (SSLSocket) null;
                        if (sSLSocket != null) {
                            sSLSocket.close();
                            unit2 = Unit.INSTANCE;
                        } else {
                            unit2 = null;
                        }
                        Result.constructor-impl(unit2);
                        Result.Companion companion111 = Result.Companion;
                        socket2 = socket;
                        if (socket2 != null) {
                            socket2.close();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.constructor-impl(unit);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                } catch (Throwable th17) {
                    th = th17;
                }
            } catch (Exception e4) {
                e = e4;
            } catch (Throwable th18) {
                socket = null;
                th = th18;
            }
        }

        private final void performHttpConnectHandshake(Socket sock, String targetHost, int targetPort, String username, String password) throws IOException {
            int i;
            OutputStream out = sock.getOutputStream();
            StringBuilder sb = new StringBuilder();
            sb.append("CONNECT ").append(targetHost).append(':').append(targetPort).append(" HTTP/1.1\r\n");
            sb.append("Host: ").append(targetHost).append(':').append(targetPort).append("\r\n");
            sb.append("Proxy-Connection: Keep-Alive\r\n");
            if (username.length() > 0) {
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                byte[] bytes = (username + ":" + password).getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                sb.append("Proxy-Authorization: Basic ").append(Base64.encodeToString(bytes, 2)).append("\r\n");
            }
            sb.append("\r\n");
            String req = sb.toString();
            Charset charset2 = StandardCharsets.US_ASCII;
            Intrinsics.checkNotNullExpressionValue(charset2, "US_ASCII");
            byte[] bytes2 = req.getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            out.write(bytes2);
            out.flush();
            InputStream input = sock.getInputStream();
            ByteArrayOutputStream headerBytes = new ByteArrayOutputStream();
            int state = 0;
            while (headerBytes.size() < 8192) {
                int b = input.read();
                if (b == -1) {
                    throw new IllegalStateException("Proxy closed connection during CONNECT");
                }
                headerBytes.write(b);
                if (state == 0 && b == 13) {
                    i = 1;
                } else if (state == 1 && b == 10) {
                    i = 2;
                } else {
                    i = 3;
                    if (state != 2 || b != 13) {
                        if (state == 3 && b == 10) {
                            i = 4;
                        } else {
                            i = b == 13 ? 1 : 0;
                        }
                    }
                }
                state = i;
                if (state == 4) {
                    break;
                }
            }
            if (state != 4) {
                throw new IllegalStateException("Invalid HTTP CONNECT header from proxy");
            }
            String headerStr = headerBytes.toString(StandardCharsets.US_ASCII.name());
            Intrinsics.checkNotNull(headerStr);
            String statusLine = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(headerStr));
            if (statusLine == null) {
                statusLine = "";
            }
            if (!new Regex("^HTTP/\\d\\.\\d\\s+2\\d\\d").containsMatchIn(statusLine)) {
                throw new IllegalStateException("Proxy rejected CONNECT (" + StringsKt.trim(statusLine).toString() + ")");
            }
        }

        /* JADX WARN: Code duplicated, block: B:55:0x014a  */
        /* JADX WARN: Code duplicated, block: B:56:0x018e  */
        /* JADX WARN: Failed to apply debug info
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: java.net.Socket
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
        	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 8 more
         */
        /* JADX WARN: Failed to calculate best type for var: r12v11 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v11 ??, new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r12v8 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v8 ??, new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r12v9 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v9 ??, new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r12v9 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v9 ??, new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r27v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: java.net.Socket
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to calculate best type for var: r4v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v0 ??, new type: java.io.OutputStream
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to calculate best type for var: r4v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v0 ??, new type: java.io.OutputStream
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to set immutable type for var: r12v11 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v11 ??, new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to set immutable type for var: r12v11 byte[]
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v11 byte[], new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToForceImmutableTypes(FixTypesVisitor.java:946)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to set immutable type for var: r12v8 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v8 ??, new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        /* JADX WARN: Failed to set immutable type for var: r12v8 byte[]
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v8 byte[], new type: byte[]
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToForceImmutableTypes(FixTypesVisitor.java:946)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to set immutable type for var: r27v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: java.net.Socket
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToForceImmutableTypes(FixTypesVisitor.java:946)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 7 more
         */
        /* JADX WARN: Failed to set immutable type for var: r27v0 ??
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r27v0 ??, new type: java.net.Socket
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 6 more
         */
        private final void performSocks5Handshake(Socket sock, String targetHost, int targetPort, String username, String password) throws IOException {
            int i;
            char c;
            boolean z;
            byte[] bArr;
            byte[] exactBytes;
            boolean z2;
            OutputStream outputStream = sock.getOutputStream();
            InputStream inputStream = sock.getInputStream();
            if (username.length() > 0) {
                outputStream.write(new byte[]{5, 2, 0, 2});
            } else {
                outputStream.write(new byte[]{5, 1, 0});
            }
            outputStream.flush();
            Intrinsics.checkNotNull(inputStream);
            char c2 = 2;
            byte[] exactBytes2 = readExactBytes(inputStream, 2);
            if (exactBytes2[0] != 5) {
                throw new IllegalStateException("Not a SOCKS5 server");
            }
            switch (exactBytes2[1] & 255) {
                case 0:
                    i = 1;
                    break;
                case 1:
                default:
                    throw new IllegalStateException("SOCKS5 auth method rejected");
                case 2:
                    if (username.length() == 0) {
                        throw new IllegalStateException("SOCKS5 requires authentication");
                    }
                    Charset charset = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                    byte[] bytes = username.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    Charset charset2 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset2, "UTF_8");
                    byte[] bytes2 = password.getBytes(charset2);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byte[] bArr2 = new byte[bytes.length + 3 + bytes2.length];
                    bArr2[0] = 1;
                    bArr2[1] = (byte) bytes.length;
                    System.arraycopy(bytes, 0, bArr2, 2, bytes.length);
                    i = 1;
                    bArr2[bytes.length + 2] = (byte) bytes2.length;
                    System.arraycopy(bytes2, 0, bArr2, bytes.length + 3, bytes2.length);
                    outputStream.write(bArr2);
                    outputStream.flush();
                    if (readExactBytes(inputStream, 2)[1] != 0) {
                        throw new IllegalStateException("SOCKS5 authentication failed");
                    }
                    break;
            }
            char[] cArr = new char[i];
            cArr[0] = '.';
            List listSplit$default = StringsKt.split$default(targetHost, cArr, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 4) {
                List list = listSplit$default;
                if ((list instanceof Collection) && list.isEmpty()) {
                    c = 2;
                    z2 = true;
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String str = (String) it.next();
                            c = c2;
                            IntRange intRange = new IntRange(0, 255);
                            Integer intOrNull = StringsKt.toIntOrNull(str);
                            if (intOrNull != null && intRange.contains(intOrNull.intValue())) {
                                c2 = c;
                            } else {
                                z2 = false;
                            }
                        } else {
                            c = c2;
                            z2 = true;
                        }
                    }
                }
                if (z2) {
                    z = true;
                }
                if (z) {
                    byte[] address = InetAddress.getByName(targetHost).getAddress();
                    bArr = new byte[10];
                    bArr[0] = r13;
                    bArr[1] = 1;
                    bArr[c] = 0;
                    bArr[r10] = 1;
                    bArr[4] = address[0];
                    bArr[r13] = address[1];
                    bArr[6] = address[c];
                    bArr[7] = address[3];
                    bArr[8] = (byte) ((targetPort >> 8) & 255);
                    bArr[9] = (byte) (targetPort & 255);
                } else {
                    Charset charset3 = StandardCharsets.US_ASCII;
                    Intrinsics.checkNotNullExpressionValue(charset3, "US_ASCII");
                    byte[] bytes3 = targetHost.getBytes(charset3);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                    bArr = new byte[bytes3.length + 5 + 2];
                    bArr[0] = r13;
                    bArr[1] = 1;
                    bArr[c] = 0;
                    bArr[r10] = r10;
                    bArr[4] = (byte) bytes3.length;
                    System.arraycopy(bytes3, 0, bArr, 5, bytes3.length);
                    bArr[bytes3.length + 5] = (byte) ((targetPort >> 8) & 255);
                    bArr[bytes3.length + 6] = (byte) (targetPort & 255);
                }
                outputStream.write(bArr);
                outputStream.flush();
                exactBytes = readExactBytes(inputStream, 4);
                if (exactBytes[r8] == 5 || exactBytes[1] != 0) {
                    throw new IllegalStateException("SOCKS5 CONNECT failed (code " + (exactBytes[1] & 255) + ")");
                }
                switch (exactBytes[r10] & 255) {
                    case 1:
                        readExactBytes(inputStream, 6);
                        return;
                    case 2:
                    default:
                        throw new IllegalStateException("SOCKS5 unsupported ATYP in reply");
                    case 3:
                        readExactBytes(inputStream, (readExactBytes(inputStream, 1)[0] & 255) + 2);
                        return;
                    case 4:
                        readExactBytes(inputStream, 18);
                        return;
                }
            }
            c = 2;
            z = false;
            if (z) {
                byte[] address2 = InetAddress.getByName(targetHost).getAddress();
                bArr = new byte[10];
                bArr[0] = r13;
                bArr[1] = 1;
                bArr[c] = 0;
                bArr[r10] = 1;
                bArr[4] = address2[0];
                bArr[r13] = address2[1];
                bArr[6] = address2[c];
                bArr[7] = address2[3];
                bArr[8] = (byte) ((targetPort >> 8) & 255);
                bArr[9] = (byte) (targetPort & 255);
            } else {
                Charset charset4 = StandardCharsets.US_ASCII;
                Intrinsics.checkNotNullExpressionValue(charset4, "US_ASCII");
                byte[] bytes4 = targetHost.getBytes(charset4);
                Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                bArr = new byte[bytes4.length + 5 + 2];
                bArr[0] = r13;
                bArr[1] = 1;
                bArr[c] = 0;
                bArr[r10] = r10;
                bArr[4] = (byte) bytes4.length;
                System.arraycopy(bytes4, 0, bArr, 5, bytes4.length);
                bArr[bytes4.length + 5] = (byte) ((targetPort >> 8) & 255);
                bArr[bytes4.length + 6] = (byte) (targetPort & 255);
            }
            outputStream.write(bArr);
            outputStream.flush();
            exactBytes = readExactBytes(inputStream, 4);
            if (exactBytes[r8] == 5) {
            }
            throw new IllegalStateException("SOCKS5 CONNECT failed (code " + (exactBytes[1] & 255) + ")");
        }

        private final byte[] readExactBytes(InputStream input, int count) throws IOException {
            byte[] buf = new byte[count];
            int offset = 0;
            while (offset < count) {
                int read = input.read(buf, offset, count - offset);
                if (read == -1) {
                    throw new IllegalStateException("Unexpected EOF during proxy handshake");
                }
                offset += read;
            }
            return buf;
        }

        private final String readLimitedText(InputStream input, int maxBytes) throws IOException {
            BufferedInputStream bis = new BufferedInputStream(input);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[2048];
            int total = 0;
            while (total < maxBytes) {
                int n = bis.read(buf, 0, Math.min(buf.length, maxBytes - total));
                if (n <= 0) {
                    break;
                }
                baos.write(buf, 0, n);
                total += n;
            }
            String string = baos.toString(StandardCharsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VpnProbeResult parseEndpointBody(String body, boolean isTrace, long latencyMs) {
            Object obj;
            String strOptString;
            String string = null;
            if (!isTrace) {
                int startIdx = StringsKt.indexOf$default(body, '{', 0, false, 6, (Object) null);
                int endIdx = StringsKt.lastIndexOf$default(body, '}', 0, false, 6, (Object) null);
                if (startIdx >= 0 && endIdx > startIdx) {
                    try {
                        Result.Companion companion = Result.Companion;
                        Companion companion2 = this;
                        String strSubstring = body.substring(startIdx, endIdx + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        obj = Result.constructor-impl(new JSONObject(strSubstring));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    JSONObject json = (JSONObject) obj;
                    if (json != null && (strOptString = json.optString("ip", "")) != null) {
                        string = StringsKt.trim(strOptString).toString();
                    }
                    String ip = string == null ? "" : string;
                    if (ip.length() > 0) {
                        return new VpnProbeResult(true, ip, "", latencyMs, null, 16, null);
                    }
                }
                return new VpnProbeResult(false, null, null, 0L, "Invalid JSON from api.ipify.org", 14, null);
            }
            String string2 = "";
            String string3 = "";
            for (String str : StringsKt.lineSequence(body)) {
                if (StringsKt.startsWith$default(str, "ip=", false, 2, (Object) null)) {
                    string2 = StringsKt.trim(StringsKt.removePrefix(str, "ip=")).toString();
                } else if (StringsKt.startsWith$default(str, "loc=", false, 2, (Object) null)) {
                    string3 = StringsKt.trim(StringsKt.removePrefix(str, "loc=")).toString();
                }
            }
            if (StringsKt.isBlank(string2)) {
                return new VpnProbeResult(false, null, null, 0L, "Empty IP from 1.1.1.1/cdn-cgi/trace", 14, null);
            }
            return new VpnProbeResult(true, string2, string3, latencyMs, null, 16, null);
        }
    }
}
