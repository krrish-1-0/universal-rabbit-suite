package com.universalbrowser.app.browser;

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

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$4$onContentBlocked$2", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BrowserViewModel$createConfiguredSession$1$4$onContentBlocked$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BrowserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserViewModel$createConfiguredSession$1$4$onContentBlocked$2(BrowserViewModel browserViewModel, Continuation<? super BrowserViewModel$createConfiguredSession$1$4$onContentBlocked$2> continuation) {
        super(2, continuation);
        this.this$0 = browserViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> browserViewModel$createConfiguredSession$1$4$onContentBlocked$2 = new BrowserViewModel$createConfiguredSession$1$4$onContentBlocked$2(this.this$0, continuation);
        browserViewModel$createConfiguredSession$1$4$onContentBlocked$2.L$0 = obj;
        return browserViewModel$createConfiguredSession$1$4$onContentBlocked$2;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BrowserViewModel browserViewModel = this.this$0;
                try {
                    Result.Companion companion = Result.Companion;
                    Result.constructor-impl(browserViewModel.statsStore.incrementTrackersBlocked(1L));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
