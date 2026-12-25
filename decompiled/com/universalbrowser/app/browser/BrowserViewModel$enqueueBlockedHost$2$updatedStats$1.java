package com.universalbrowser.app.browser;

import com.universalbrowser.app.data.PrivacyStats;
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

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/universalbrowser/app/data/PrivacyStats;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$enqueueBlockedHost$2$updatedStats$1", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BrowserViewModel$enqueueBlockedHost$2$updatedStats$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PrivacyStats>, Object> {
    final /* synthetic */ List<String> $batch;
    int label;
    final /* synthetic */ BrowserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserViewModel$enqueueBlockedHost$2$updatedStats$1(BrowserViewModel browserViewModel, List<String> list, Continuation<? super BrowserViewModel$enqueueBlockedHost$2$updatedStats$1> continuation) {
        super(2, continuation);
        this.this$0 = browserViewModel;
        this.$batch = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserViewModel$enqueueBlockedHost$2$updatedStats$1(this.this$0, this.$batch, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PrivacyStats> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                return this.this$0.statsStore.incrementTrackersBlocked(this.$batch.size());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
