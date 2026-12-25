package com.universalbrowser.app.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: FreeProxyFetcher.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/universalbrowser/app/data/FreeProxyFetcher$Candidate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.data.FreeProxyFetcher$fetchAndTestFastest$2$buckets$1", f = "FreeProxyFetcher.kt", i = {0}, l = {114}, m = "invokeSuspend", n = {"$this$coroutineScope"}, nl = {-1}, s = {"L$0"}, v = 2)
final class FreeProxyFetcher$fetchAndTestFastest$2$buckets$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends List<? extends FreeProxyFetcher.Candidate>>>, Object> {
    final /* synthetic */ int $perSourceLimit;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FreeProxyFetcher$fetchAndTestFastest$2$buckets$1(int i, Continuation<? super FreeProxyFetcher$fetchAndTestFastest$2$buckets$1> continuation) {
        super(2, continuation);
        this.$perSourceLimit = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> freeProxyFetcher$fetchAndTestFastest$2$buckets$1 = new FreeProxyFetcher$fetchAndTestFastest$2$buckets$1(this.$perSourceLimit, continuation);
        freeProxyFetcher$fetchAndTestFastest$2$buckets$1.L$0 = obj;
        return freeProxyFetcher$fetchAndTestFastest$2$buckets$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends List<FreeProxyFetcher.Candidate>>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Iterable iterable = FreeProxyFetcher.SOURCES;
                int i = this.$perSourceLimit;
                Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt.async$default($this$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new FreeProxyFetcher$fetchAndTestFastest$2$buckets$1$1$1((FreeProxyFetcher.ProxySource) it.next(), i, null), 3, (Object) null));
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable($this$coroutineScope);
                this.label = 1;
                Object objAwaitAll = AwaitKt.awaitAll((List) arrayList, (Continuation) this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objAwaitAll;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
