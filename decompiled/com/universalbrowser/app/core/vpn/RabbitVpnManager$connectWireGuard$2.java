package com.universalbrowser.app.core.vpn;

import com.wireguard.android.backend.GoBackend;
import com.wireguard.android.backend.Statistics;
import com.wireguard.android.backend.Tunnel;
import com.wireguard.config.Config;
import java.io.BufferedReader;
import java.io.StringReader;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: RabbitVpnManager.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/universalbrowser/app/core/vpn/VpnProbeResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.core.vpn.RabbitVpnManager$connectWireGuard$2", f = "RabbitVpnManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class RabbitVpnManager$connectWireGuard$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends VpnProbeResult>>, Object> {
    final /* synthetic */ String $confText;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RabbitVpnManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RabbitVpnManager$connectWireGuard$2(RabbitVpnManager rabbitVpnManager, String str, Continuation<? super RabbitVpnManager$connectWireGuard$2> continuation) {
        super(2, continuation);
        this.this$0 = rabbitVpnManager;
        this.$confText = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> rabbitVpnManager$connectWireGuard$2 = new RabbitVpnManager$connectWireGuard$2(this.this$0, this.$confText, continuation);
        rabbitVpnManager$connectWireGuard$2.L$0 = obj;
        return rabbitVpnManager$connectWireGuard$2;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<VpnProbeResult>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0123  */
    /* JADX WARN: Code duplicated, block: B:44:0x0139  */
    public final Object invokeSuspend(Object $result) {
        Object obj;
        RabbitVpnManager rabbitVpnManager;
        Throwable th;
        String message;
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                RabbitVpnManager rabbitVpnManager2 = this.this$0;
                String str = this.$confText;
                try {
                    Result.Companion companion = Result.Companion;
                    GoBackend goBackend = rabbitVpnManager2.goBackend;
                    if (goBackend == null) {
                        goBackend = new GoBackend(rabbitVpnManager2.context.getApplicationContext());
                        rabbitVpnManager2.goBackend = goBackend;
                    }
                    goBackend.setState(rabbitVpnManager2.tunnel, Tunnel.State.UP, Config.parse(new BufferedReader(new StringReader(str))));
                    VpnProbeResult vpnProbeResultProbeDirectConnection = rabbitVpnManager2.probeDirectConnection(5000);
                    Object obj3 = null;
                    if (!vpnProbeResultProbeDirectConnection.getOk()) {
                        try {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(goBackend.setState(rabbitVpnManager2.tunnel, Tunnel.State.DOWN, (Config) null));
                            break;
                        } catch (Throwable th2) {
                            Result.Companion companion3 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        String error = vpnProbeResultProbeDirectConnection.getError();
                        if (error == null) {
                            error = "Tunnel handshake failed to reach verification endpoint";
                        }
                        String str2 = error;
                        rabbitVpnManager2._status.setValue(new WireGuardStatus(false, 0L, 0L, null, null, 0L, str2, 62, null));
                        throw new IllegalStateException(str2.toString());
                    }
                    try {
                        Result.Companion companion4 = Result.Companion;
                        obj2 = Result.constructor-impl(goBackend.getStatistics(rabbitVpnManager2.tunnel));
                        break;
                    } catch (Throwable th3) {
                        Result.Companion companion5 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    if (!Result.isFailure-impl(obj2)) {
                        obj3 = obj2;
                    }
                    Statistics statistics = (Statistics) obj3;
                    rabbitVpnManager2._status.setValue(new WireGuardStatus(true, statistics != null ? statistics.totalRx() : 0L, statistics != null ? statistics.totalTx() : 0L, vpnProbeResultProbeDirectConnection.getIp(), vpnProbeResultProbeDirectConnection.getCountry(), vpnProbeResultProbeDirectConnection.getLatencyMs(), null));
                    obj = Result.constructor-impl(vpnProbeResultProbeDirectConnection);
                    rabbitVpnManager = this.this$0;
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        MutableStateFlow mutableStateFlow = rabbitVpnManager._status;
                        WireGuardStatus wireGuardStatus = (WireGuardStatus) rabbitVpnManager._status.getValue();
                        message = th.getMessage();
                        if (message == null) {
                            message = "WireGuard error";
                        }
                        mutableStateFlow.setValue(WireGuardStatus.copy$default(wireGuardStatus, false, 0L, 0L, null, null, 0L, message, 62, null));
                    }
                    return Result.box-impl(obj);
                } catch (Throwable th4) {
                    Result.Companion companion6 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th4));
                }
                Result.Companion companion7 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th4));
                rabbitVpnManager = this.this$0;
                th = Result.exceptionOrNull-impl(obj);
                if (th != null) {
                    MutableStateFlow mutableStateFlow2 = rabbitVpnManager._status;
                    WireGuardStatus wireGuardStatus2 = (WireGuardStatus) rabbitVpnManager._status.getValue();
                    message = th.getMessage();
                    if (message == null) {
                        message = "WireGuard error";
                    }
                    mutableStateFlow2.setValue(WireGuardStatus.copy$default(wireGuardStatus2, false, 0L, 0L, null, null, 0L, message, 62, null));
                }
                return Result.box-impl(obj);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
