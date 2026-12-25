package com.universalbrowser.app.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FreeProxyFetcher.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/universalbrowser/app/data/FreeProxyFetcher$Candidate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2$buckets$1$1$1", f = "FreeProxyFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FreeProxyFetcher$fetchAndTestFastest$2$buckets$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FreeProxyFetcher.Candidate>>, Object> {
    final /* synthetic */ int $perSourceLimit;
    final /* synthetic */ FreeProxyFetcher.ProxySource $src;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeProxyFetcher$fetchAndTestFastest$2$buckets$1$1$1(FreeProxyFetcher.ProxySource proxySource, int i, Continuation<? super FreeProxyFetcher$fetchAndTestFastest$2$buckets$1$1$1> continuation) {
        super(2, continuation);
        this.$src = proxySource;
        this.$perSourceLimit = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FreeProxyFetcher$fetchAndTestFastest$2$buckets$1$1$1(this.$src, this.$perSourceLimit, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<FreeProxyFetcher.Candidate>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                return FreeProxyFetcher.INSTANCE.fetchSourceCandidates(this.$src, this.$perSourceLimit);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
