package com.universalbrowser.app.data;

import com.universalbrowser.app.core.vpn.RabbitVpnManager;
import com.universalbrowser.app.core.vpn.VpnProbeResult;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: FreeProxyFetcher.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/universalbrowser/app/data/FreeProxyNode;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2$verified$1$1$1", f = "FreeProxyFetcher.kt", i = {0, 0}, l = {274}, m = "invokeSuspend", n = {"$this$withPermit\\1", "$i$f$withPermit\\1\\129"}, nl = {275}, s = {"L$0", "I$0"}, v = 2)
final class FreeProxyFetcher$fetchAndTestFastest$2$verified$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FreeProxyNode>, Object> {
    final /* synthetic */ FreeProxyFetcher.Candidate $c;
    final /* synthetic */ Semaphore $semaphore;
    final /* synthetic */ AtomicInteger $verifiedCount;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeProxyFetcher$fetchAndTestFastest$2$verified$1$1$1(AtomicInteger atomicInteger, Semaphore semaphore, FreeProxyFetcher.Candidate candidate, Continuation<? super FreeProxyFetcher$fetchAndTestFastest$2$verified$1$1$1> continuation) {
        super(2, continuation);
        this.$verifiedCount = atomicInteger;
        this.$semaphore = semaphore;
        this.$c = candidate;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FreeProxyFetcher$fetchAndTestFastest$2$verified$1$1$1(this.$verifiedCount, this.$semaphore, this.$c, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FreeProxyNode> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Semaphore semaphore;
        AtomicInteger atomicInteger;
        FreeProxyFetcher.Candidate candidate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        FreeProxyNode freeProxyNode = null;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$verifiedCount.get() >= 8) {
                    return null;
                }
                semaphore = this.$semaphore;
                atomicInteger = this.$verifiedCount;
                candidate = this.$c;
                this.L$0 = semaphore;
                this.L$1 = atomicInteger;
                this.L$2 = candidate;
                this.I$0 = 0;
                this.label = 1;
                if (semaphore.acquire((Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                int i = this.I$0;
                candidate = (FreeProxyFetcher.Candidate) this.L$2;
                atomicInteger = (AtomicInteger) this.L$1;
                semaphore = (Semaphore) this.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            if (atomicInteger.get() < 8) {
                VpnProbeResult vpnProbeResultProbeProxyDirect$default = RabbitVpnManager.Companion.probeProxyDirect$default(RabbitVpnManager.INSTANCE, candidate.getHost(), candidate.getPort(), candidate.getType(), null, null, 4000, 24, null);
                if (vpnProbeResultProbeProxyDirect$default.getOk()) {
                    atomicInteger.incrementAndGet();
                    String type = candidate.getType();
                    String host = candidate.getHost();
                    int port = candidate.getPort();
                    long latencyMs = vpnProbeResultProbeProxyDirect$default.getLatencyMs();
                    String source = candidate.getSource();
                    String ip = vpnProbeResultProbeProxyDirect$default.getIp();
                    String country = vpnProbeResultProbeProxyDirect$default.getCountry();
                    if (StringsKt.isBlank(country)) {
                        country = candidate.getHintCountry();
                    }
                    freeProxyNode = new FreeProxyNode(type, host, port, latencyMs, source, ip, country);
                }
            }
            return freeProxyNode;
        } finally {
            semaphore.release();
        }
    }
}
