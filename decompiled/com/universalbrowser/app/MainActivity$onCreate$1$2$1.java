package com.universalbrowser.app;

import android.graphics.Color;
import androidx.compose.runtime.State;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.universalbrowser.app.browser.ActiveWorkspace;
import com.universalbrowser.app.browser.BrowserUiState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.universalbrowser.app.MainActivity$onCreate$1$2$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class MainActivity$onCreate$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<BrowserUiState> $uiState$delegate;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$1$2$1(MainActivity mainActivity, State<BrowserUiState> state, Continuation<? super MainActivity$onCreate$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
        this.$uiState$delegate = state;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> mainActivity$onCreate$1$2$1 = new MainActivity$onCreate$1$2$1(this.this$0, this.$uiState$delegate, continuation);
        mainActivity$onCreate$1$2$1.L$0 = obj;
        return mainActivity$onCreate$1$2$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Object obj;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                boolean inAppMode = MainActivity.onCreate$lambda$0$0(this.$uiState$delegate).getWorkspace() == ActiveWorkspace.STANDALONE_PWA || (MainActivity.onCreate$lambda$0$0(this.$uiState$delegate).getAppearanceConfig().getAutoAppMode() && StringsKt.startsWith$default(MainActivity.onCreate$lambda$0$0(this.$uiState$delegate).getCurrentUrl(), "http", false, 2, (Object) null));
                State<BrowserUiState> state = this.$uiState$delegate;
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(Boxing.boxInt(Color.parseColor(MainActivity.onCreate$lambda$0$0(state).getAppThemeColor())));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Integer numBoxInt = Boxing.boxInt(-13058568);
                if (Result.isFailure-impl(obj)) {
                    obj = numBoxInt;
                }
                int tint = ((Number) obj).intValue();
                int barColor = inAppMode ? tint : 0;
                MainActivity mainActivity = this.this$0;
                mainActivity.getWindow().setStatusBarColor(barColor);
                mainActivity.getWindow().setNavigationBarColor(barColor);
                WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(this.this$0.getWindow(), this.this$0.getWindow().getDecorView());
                Intrinsics.checkNotNullExpressionValue(controller, "getInsetsController(...)");
                boolean lightBars = inAppMode && Color.luminance(tint) > 0.55f;
                controller.setAppearanceLightStatusBars(lightBars);
                controller.setAppearanceLightNavigationBars(lightBars);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
