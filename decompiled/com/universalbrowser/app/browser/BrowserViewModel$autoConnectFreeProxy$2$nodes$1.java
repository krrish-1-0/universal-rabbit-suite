package com.universalbrowser.app.browser;

import com.universalbrowser.app.data.FreeProxyFetcher;
import com.universalbrowser.app.data.FreeProxyNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/universalbrowser/app/data/FreeProxyNode;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$autoConnectFreeProxy$2$nodes$1", f = "BrowserViewModel.kt", i = {0, 0, 0}, l = {1097}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-BrowserViewModel$autoConnectFreeProxy$2$nodes$1$1\\1\\1097\\0"}, nl = {1097}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class BrowserViewModel$autoConnectFreeProxy$2$nodes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FreeProxyNode>>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    BrowserViewModel$autoConnectFreeProxy$2$nodes$1(Continuation<? super BrowserViewModel$autoConnectFreeProxy$2$nodes$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> browserViewModel$autoConnectFreeProxy$2$nodes$1 = new BrowserViewModel$autoConnectFreeProxy$2$nodes$1(continuation);
        browserViewModel$autoConnectFreeProxy$2$nodes$1.L$0 = obj;
        return browserViewModel$autoConnectFreeProxy$2$nodes$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<FreeProxyNode>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        Object objFetchAndTestFastest$default;
        CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    FreeProxyFetcher freeProxyFetcher = FreeProxyFetcher.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$withContext);
                    this.L$1 = SpillingKt.nullOutSpilledVariable($this$withContext);
                    this.I$0 = 0;
                    this.label = 1;
                    objFetchAndTestFastest$default = FreeProxyFetcher.fetchAndTestFastest$default(freeProxyFetcher, 0, this, 1, null);
                    if (objFetchAndTestFastest$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objFetchAndTestFastest$default = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = Result.constructor-impl((List) objFetchAndTestFastest$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Result.isFailure-impl(obj) ? CollectionsKt.emptyList() : obj;
    }
}
