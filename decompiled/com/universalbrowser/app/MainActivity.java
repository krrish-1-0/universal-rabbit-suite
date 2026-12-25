package com.universalbrowser.app;

import android.app.PictureInPictureParams;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.Rational;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.universalbrowser.app.browser.BrowserUiState;
import com.universalbrowser.app.browser.BrowserViewModel;
import com.universalbrowser.app.ui.BrowserScreenKt;
import com.universalbrowser.app.ui.theme.ThemeKt;
import com.universalbrowser.app.util.ShortcutHelper;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u0017H\u0014J\u0018\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0017H\u0002J\u0014\u0010#\u001a\u0004\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010$\u001a\u00020\u0017H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002"}, d2 = {"Lcom/universalbrowser/app/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "viewModel", "Lcom/universalbrowser/app/browser/BrowserViewModel;", "getViewModel", "()Lcom/universalbrowser/app/browser/BrowserViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "<set-?>", "", "inPipMode", "getInPipMode", "()Z", "setInPipMode", "(Z)V", "inPipMode$delegate", "Landroidx/compose/runtime/MutableState;", "notificationPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onUserLeaveHint", "onPictureInPictureModeChanged", "isInPictureInPictureMode", "newConfig", "Landroid/content/res/Configuration;", "triggerPictureInPicture", "extractUrlFromIntent", "requestNotificationPermissionIfNeeded", "app_debug", "uiState", "Lcom/universalbrowser/app/browser/BrowserUiState;"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: inPipMode$delegate, reason: from kotlin metadata */
    private final MutableState inPipMode = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    private final ActivityResultLauncher<String> notificationPermissionLauncher = registerForActivityResult((ActivityResultContract) new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.universalbrowser.app.MainActivity$$ExternalSyntheticLambda2
        public final void onActivityResult(Object obj) {
            MainActivity.notificationPermissionLauncher$lambda$0(((Boolean) obj).booleanValue());
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public MainActivity() {
        final MainActivity mainActivity = this;
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(BrowserViewModel.class), new Function0<ViewModelStore>() { // from class: com.universalbrowser.app.MainActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelStore m2invoke() {
                return mainActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.universalbrowser.app.MainActivity$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory m1invoke() {
                return mainActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.universalbrowser.app.MainActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final CreationExtras m3invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? mainActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    private final BrowserViewModel getViewModel() {
        return (BrowserViewModel) this.viewModel.getValue();
    }

    private final boolean getInPipMode() {
        return ((Boolean) this.inPipMode.getValue()).booleanValue();
    }

    private final void setInPipMode(boolean z) {
        this.inPipMode.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void notificationPermissionLauncher$lambda$0(boolean it) {
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable$default(this, (SystemBarStyle) null, (SystemBarStyle) null, 3, (Object) null);
        requestNotificationPermissionIfNeeded();
        Intent intent = getIntent();
        boolean standalone = false;
        if (intent != null && intent.getBooleanExtra(ShortcutHelper.EXTRA_STANDALONE_PWA, false)) {
            standalone = true;
        }
        getViewModel().loadInitialUrlIfNeeded(extractUrlFromIntent(getIntent()), standalone);
        ComponentActivityKt.setContent$default(this, (CompositionContext) null, ComposableLambdaKt.composableLambdaInstance(1171108997, true, new Function2() { // from class: com.universalbrowser.app.MainActivity$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2) {
                return MainActivity.onCreate$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(final MainActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C50@2029L29,51@2109L257,51@2071L295,60@2667L975,60@2552L1090,77@3697L669,77@3655L711,91@4485L232,89@4379L338:MainActivity.kt#8c72pp");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1171108997, $changed, -1, "com.universalbrowser.app.MainActivity.onCreate.<anonymous> (MainActivity.kt:50)");
            }
            State uiState$delegate = FlowExtKt.collectAsStateWithLifecycle(this$0.getViewModel().getUiState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer, 0, 7);
            Boolean boolValueOf = Boolean.valueOf(onCreate$lambda$0$0(uiState$delegate).isPrivateMode());
            ComposerKt.sourceInformationMarkerStart($composer, 154318886, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChanged = $composer.changed(uiState$delegate) | $composer.changedInstance(this$0);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = (Function2) new MainActivity$onCreate$1$1$1(this$0, uiState$delegate, null);
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) objRememberedValue, $composer, 0);
            Object[] objArr = {onCreate$lambda$0$0(uiState$delegate).getAppThemeColor(), onCreate$lambda$0$0(uiState$delegate).getWorkspace(), Boolean.valueOf(onCreate$lambda$0$0(uiState$delegate).getAppearanceConfig().getAutoAppMode()), onCreate$lambda$0$0(uiState$delegate).getCurrentUrl()};
            ComposerKt.sourceInformationMarkerStart($composer, 154337460, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChanged2 = $composer.changed(uiState$delegate) | $composer.changedInstance(this$0);
            Object objRememberedValue2 = $composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object obj2 = (Function2) new MainActivity$onCreate$1$2$1(this$0, uiState$delegate, null);
                $composer.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            EffectsKt.LaunchedEffect(objArr, (Function2) objRememberedValue2, $composer, 0);
            Boolean boolValueOf2 = Boolean.valueOf(onCreate$lambda$0$0(uiState$delegate).isFullscreenVideo());
            ComposerKt.sourceInformationMarkerStart($composer, 154370114, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance(this$0) | $composer.changed(uiState$delegate);
            Object objRememberedValue3 = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj3 = (Function2) new MainActivity$onCreate$1$3$1(this$0, uiState$delegate, null);
                $composer.updateRememberedValue(obj3);
                objRememberedValue3 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2) objRememberedValue3, $composer, 0);
            ThemeKt.UniversalBrowserTheme(onCreate$lambda$0$0(uiState$delegate).getAppearanceConfig().getAccentPreset(), false, ComposableLambdaKt.rememberComposableLambda(1673358276, true, new Function2() { // from class: com.universalbrowser.app.MainActivity$$ExternalSyntheticLambda0
                public final Object invoke(Object obj4, Object obj5) {
                    return MainActivity.onCreate$lambda$0$4(this.f$0, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer, 54), $composer, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BrowserUiState onCreate$lambda$0$0(State<BrowserUiState> state) {
        return (BrowserUiState) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$4(final MainActivity this$0, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C95@4656L29,92@4503L200:MainActivity.kt#8c72pp");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1673358276, $changed, -1, "com.universalbrowser.app.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:92)");
            }
            BrowserViewModel viewModel = this$0.getViewModel();
            boolean inPipMode = this$0.getInPipMode();
            ComposerKt.sourceInformationMarkerStart($composer, 1779540033, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance = $composer.changedInstance(this$0);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.MainActivity$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return MainActivity.onCreate$lambda$0$4$0$0(this.f$0);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            BrowserScreenKt.BrowserScreen(viewModel, inPipMode, (Function0) objRememberedValue, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$4$0$0(MainActivity this$0) {
        this$0.triggerPictureInPicture();
        return Unit.INSTANCE;
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        boolean standalone = intent.getBooleanExtra(ShortcutHelper.EXTRA_STANDALONE_PWA, false);
        String strExtractUrlFromIntent = extractUrlFromIntent(intent);
        if (strExtractUrlFromIntent != null) {
            getViewModel().loadInitialUrlIfNeeded(strExtractUrlFromIntent, standalone);
        }
    }

    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (!getInPipMode() && !isChangingConfigurations() && ((BrowserUiState) getViewModel().getUiState().getValue()).isMediaPlaying()) {
            triggerPictureInPicture();
        }
    }

    public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig);
        setInPipMode(isInPictureInPictureMode);
    }

    private final void triggerPictureInPicture() {
        if (isFinishing() || isDestroyed() || !getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return;
        }
        PictureInPictureParams params = new PictureInPictureParams.Builder().setAspectRatio(new Rational(16, 9)).build();
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(enterPictureInPictureMode(params)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final String extractUrlFromIntent(Intent intent) {
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, "android.intent.action.VIEW")) {
            return intent.getDataString();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean granted = ContextCompat.checkSelfPermission((Context) this, "android.permission.POST_NOTIFICATIONS") == 0;
            if (!granted) {
                this.notificationPermissionLauncher.launch("android.permission.POST_NOTIFICATIONS");
            }
        }
    }
}
