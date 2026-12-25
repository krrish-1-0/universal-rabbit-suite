package com.universalbrowser.app.browser;

import java.util.List;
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

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$3$onTitleChange$1", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class BrowserViewModel$createConfiguredSession$1$3$onTitleChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $title;
    final /* synthetic */ String $urlSnap;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BrowserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserViewModel$createConfiguredSession$1$3$onTitleChange$1(BrowserViewModel browserViewModel, String str, String str2, Continuation<? super BrowserViewModel$createConfiguredSession$1$3$onTitleChange$1> continuation) {
        super(2, continuation);
        this.this$0 = browserViewModel;
        this.$title = str;
        this.$urlSnap = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> browserViewModel$createConfiguredSession$1$3$onTitleChange$1 = new BrowserViewModel$createConfiguredSession$1$3$onTitleChange$1(this.this$0, this.$title, this.$urlSnap, continuation);
        browserViewModel$createConfiguredSession$1$3$onTitleChange$1.L$0 = obj;
        return browserViewModel$createConfiguredSession$1$3$onTitleChange$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        Object value;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                BrowserViewModel browserViewModel = this.this$0;
                String str = this.$title;
                String str2 = this.$urlSnap;
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(browserViewModel.historyStore.record(str, str2));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                List updatedHistory = (List) obj;
                if (updatedHistory != null) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, updatedHistory, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -8388609, -1, 8191, null)));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
