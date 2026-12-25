package com.universalbrowser.app.browser;

import com.universalbrowser.app.util.ExtractedWebAppMetadata;
import com.universalbrowser.app.util.WebAppManifestExtractor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/universalbrowser/app/util/ExtractedWebAppMetadata;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$convertAndLaunchApp$1$extracted$1", f = "BrowserViewModel.kt", i = {0, 0, 0}, l = {1577}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-BrowserViewModel$convertAndLaunchApp$1$extracted$1$1\\1\\1577\\0"}, nl = {1577}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class BrowserViewModel$convertAndLaunchApp$1$extracted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ExtractedWebAppMetadata>, Object> {
    final /* synthetic */ String $cleanUrl;
    final /* synthetic */ String $name;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserViewModel$convertAndLaunchApp$1$extracted$1(String str, String str2, Continuation<? super BrowserViewModel$convertAndLaunchApp$1$extracted$1> continuation) {
        super(2, continuation);
        this.$cleanUrl = str;
        this.$name = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> browserViewModel$convertAndLaunchApp$1$extracted$1 = new BrowserViewModel$convertAndLaunchApp$1$extracted$1(this.$cleanUrl, this.$name, continuation);
        browserViewModel$convertAndLaunchApp$1$extracted$1.L$0 = obj;
        return browserViewModel$convertAndLaunchApp$1$extracted$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ExtractedWebAppMetadata> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        Object objExtract;
        CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String str = this.$cleanUrl;
                    String str2 = this.$name;
                    Result.Companion companion = Result.Companion;
                    WebAppManifestExtractor webAppManifestExtractor = WebAppManifestExtractor.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$withContext);
                    this.L$1 = SpillingKt.nullOutSpilledVariable($this$withContext);
                    this.I$0 = 0;
                    this.label = 1;
                    objExtract = webAppManifestExtractor.extract(str, str2, this);
                    if (objExtract == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    int i = this.I$0;
                    ResultKt.throwOnFailure($result);
                    objExtract = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = Result.constructor-impl((ExtractedWebAppMetadata) objExtract);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return obj;
    }
}
