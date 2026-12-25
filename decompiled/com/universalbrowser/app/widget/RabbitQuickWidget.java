package com.universalbrowser.app.widget;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.glance.BackgroundKt;
import androidx.glance.GlanceId;
import androidx.glance.GlanceModifier;
import androidx.glance.GlanceTheme;
import androidx.glance.GlanceThemeKt;
import androidx.glance.action.ActionKt;
import androidx.glance.action.ActionParameters;
import androidx.glance.appwidget.CornerRadiusKt;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.GlanceAppWidgetKt;
import androidx.glance.appwidget.action.StartActivityIntentActionKt;
import androidx.glance.color.ColorProviders;
import androidx.glance.layout.Alignment;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.RowScope;
import androidx.glance.layout.SizeModifiersKt;
import androidx.glance.layout.SpacerKt;
import androidx.glance.text.FontFamily;
import androidx.glance.text.FontStyle;
import androidx.glance.text.FontWeight;
import androidx.glance.text.TextAlign;
import androidx.glance.text.TextDecoration;
import androidx.glance.text.TextKt;
import androidx.glance.text.TextStyle;
import androidx.glance.unit.ColorProvider;
import com.universalbrowser.app.core.telemetry.RealTelemetryStore;
import com.universalbrowser.app.core.telemetry.TelemetrySnapshot;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitQuickWidget.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/universalbrowser/app/widget/RabbitQuickWidget;", "Landroidx/glance/appwidget/GlanceAppWidget;", "<init>", "()V", "provideGlance", "", "context", "Landroid/content/Context;", "id", "Landroidx/glance/GlanceId;", "(Landroid/content/Context;Landroidx/glance/GlanceId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitQuickWidget extends GlanceAppWidget {
    public static final int $stable = GlanceAppWidget.$stable;

    /* JADX INFO: renamed from: com.universalbrowser.app.widget.RabbitQuickWidget$provideGlance$1, reason: invalid class name */
    /* JADX INFO: compiled from: RabbitQuickWidget.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.widget.RabbitQuickWidget", f = "RabbitQuickWidget.kt", i = {0, 0, 0}, l = {42}, m = "provideGlance", n = {"context", "id", "stats"}, nl = {-1}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RabbitQuickWidget.this.provideGlance(null, null, (Continuation) this);
        }
    }

    public RabbitQuickWidget() {
        super(0, 1, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public Object provideGlance(final Context context, GlanceId id, Continuation<? super Unit> continuation) throws KotlinNothingValueException {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                final TelemetrySnapshot stats = RealTelemetryStore.INSTANCE.readSnapshot(context);
                Function2 function2ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1029078081, true, new Function2() { // from class: com.universalbrowser.app.widget.RabbitQuickWidget$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitQuickWidget.provideGlance$lambda$0(stats, context, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(id);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(stats);
                anonymousClass1.label = 1;
                if (GlanceAppWidgetKt.provideContent(this, function2ComposableLambdaInstance, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideGlance$lambda$0(final TelemetrySnapshot $stats, final Context $context, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C42@1768L2009,42@1756L2021:RabbitQuickWidget.kt#o11zqj");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1029078081, $changed, -1, "com.universalbrowser.app.widget.RabbitQuickWidget.provideGlance.<anonymous> (RabbitQuickWidget.kt:42)");
            }
            GlanceThemeKt.GlanceTheme((ColorProviders) null, ComposableLambdaKt.rememberComposableLambda(-1463782552, true, new Function2() { // from class: com.universalbrowser.app.widget.RabbitQuickWidget$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitQuickWidget.provideGlance$lambda$0$0($stats, $context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideGlance$lambda$0$0(final TelemetrySnapshot $stats, final Context $context, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C47@1965L6,50@2112L1651,43@1786L1977:RabbitQuickWidget.kt#o11zqj");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1463782552, $changed, -1, "com.universalbrowser.app.widget.RabbitQuickWidget.provideGlance.<anonymous>.<anonymous> (RabbitQuickWidget.kt:43)");
            }
            RowKt.Row-lMAjyxE(CornerRadiusKt.cornerRadius-3ABfNKs(BackgroundKt.background(PaddingKt.padding-3ABfNKs(SizeModifiersKt.fillMaxWidth(GlanceModifier.Companion), Dp.constructor-impl(12)), GlanceTheme.INSTANCE.getColors($composer, GlanceTheme.$stable).getSurface()), Dp.constructor-impl(20)), 0, Alignment.Companion.getCenterVertically-mnfRV0w(), ComposableLambdaKt.rememberComposableLambda(-1991657596, true, new Function3() { // from class: com.universalbrowser.app.widget.RabbitQuickWidget$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RabbitQuickWidget.provideGlance$lambda$0$0$0($stats, $context, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 3072, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideGlance$lambda$0$0$0(TelemetrySnapshot $stats, Context $context, RowScope $this$Row, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Row, "$this$Row");
        ComposerKt.sourceInformation($composer, "C51@2134L435,59@2590L45,60@2656L393,67@3070L232,72@3323L422:RabbitQuickWidget.kt#o11zqj");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1991657596, $changed, -1, "com.universalbrowser.app.widget.RabbitQuickWidget.provideGlance.<anonymous>.<anonymous>.<anonymous> (RabbitQuickWidget.kt:51)");
        }
        TextKt.Text("Search Rabbit (" + $stats.getActiveProfileName() + ")", ActionKt.clickable($this$Row.defaultWeight(GlanceModifier.Companion), StartActivityIntentActionKt.actionStartActivity$default(RabbitQuickWidgetKt.launchActionIntent$default($context, "focus_search", null, 4, null), (ActionParameters) null, 2, (Object) null)), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(14)), FontWeight.box-impl(FontWeight.Companion.getMedium-WjrlUT0()), (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 121, (DefaultConstructorMarker) null), 1, $composer, 3072, 0);
        SpacerKt.Spacer(SizeModifiersKt.width-3ABfNKs(GlanceModifier.Companion, Dp.constructor-impl(8)), $composer, 0, 0);
        TextKt.Text("Private", ActionKt.clickable(PaddingKt.padding-VpY3zN4(GlanceModifier.Companion, Dp.constructor-impl(8), Dp.constructor-impl(6)), StartActivityIntentActionKt.actionStartActivity$default(RabbitQuickWidgetKt.launchActionIntent$default($context, "new_private_tab", null, 4, null), (ActionParameters) null, 2, (Object) null)), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(12)), FontWeight.box-impl(FontWeight.Companion.getMedium-WjrlUT0()), (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 121, (DefaultConstructorMarker) null), 0, $composer, 6, 8);
        TextKt.Text("Shields " + $stats.getTrackersBlocked(), PaddingKt.padding-VpY3zN4$default(GlanceModifier.Companion, Dp.constructor-impl(6), 0.0f, 2, (Object) null), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(12)), (FontWeight) null, (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 125, (DefaultConstructorMarker) null), 0, $composer, 384, 8);
        TextKt.Text($stats.getVpnConnected() ? "VPN ON" : "VPN OFF", ActionKt.clickable(PaddingKt.padding-VpY3zN4(GlanceModifier.Companion, Dp.constructor-impl(6), Dp.constructor-impl(6)), StartActivityIntentActionKt.actionStartActivity$default(RabbitQuickWidgetKt.launchActionIntent$default($context, "open_vpn", null, 4, null), (ActionParameters) null, 2, (Object) null)), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(12)), FontWeight.box-impl(FontWeight.Companion.getBold-WjrlUT0()), (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 121, (DefaultConstructorMarker) null), 0, $composer, 0, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
