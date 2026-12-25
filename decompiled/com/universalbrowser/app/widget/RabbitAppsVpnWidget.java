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
import androidx.glance.layout.ColumnKt;
import androidx.glance.layout.ColumnScope;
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
import com.universalbrowser.app.data.InstalledWebApp;
import com.universalbrowser.app.data.WebAppStore;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RabbitQuickWidget.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/universalbrowser/app/widget/RabbitAppsVpnWidget;", "Landroidx/glance/appwidget/GlanceAppWidget;", "<init>", "()V", "provideGlance", "", "context", "Landroid/content/Context;", "id", "Landroidx/glance/GlanceId;", "(Landroid/content/Context;Landroidx/glance/GlanceId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitAppsVpnWidget extends GlanceAppWidget {
    public static final int $stable = GlanceAppWidget.$stable;

    /* JADX INFO: renamed from: com.universalbrowser.app.widget.RabbitAppsVpnWidget$provideGlance$1, reason: invalid class name */
    /* JADX INFO: compiled from: RabbitQuickWidget.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.widget.RabbitAppsVpnWidget", f = "RabbitQuickWidget.kt", i = {0, 0, 0, 0}, l = {90}, m = "provideGlance", n = {"context", "id", "stats", "apps"}, nl = {-1}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RabbitAppsVpnWidget.this.provideGlance(null, null, (Continuation) this);
        }
    }

    public RabbitAppsVpnWidget() {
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
                final List apps = CollectionsKt.take(new WebAppStore(context).getAll(stats.getActiveProfileId()), 4);
                Function2 function2ComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(2138740404, true, new Function2() { // from class: com.universalbrowser.app.widget.RabbitAppsVpnWidget$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitAppsVpnWidget.provideGlance$lambda$0(apps, context, stats, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(id);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(stats);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(apps);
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
    public static final Unit provideGlance$lambda$0(final List $apps, final Context $context, final TelemetrySnapshot $stats, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C90@4106L3166,90@4094L3178:RabbitQuickWidget.kt#o11zqj");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2138740404, $changed, -1, "com.universalbrowser.app.widget.RabbitAppsVpnWidget.provideGlance.<anonymous> (RabbitQuickWidget.kt:90)");
            }
            GlanceThemeKt.GlanceTheme((ColorProviders) null, ComposableLambdaKt.rememberComposableLambda(999571485, true, new Function2() { // from class: com.universalbrowser.app.widget.RabbitAppsVpnWidget$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitAppsVpnWidget.provideGlance$lambda$0$0($apps, $context, $stats, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideGlance$lambda$0$0(final List $apps, final Context $context, final TelemetrySnapshot $stats, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C95@4306L6,97@4385L2873,91@4124L3134:RabbitQuickWidget.kt#o11zqj");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(999571485, $changed, -1, "com.universalbrowser.app.widget.RabbitAppsVpnWidget.provideGlance.<anonymous>.<anonymous> (RabbitQuickWidget.kt:91)");
            }
            ColumnKt.Column-K4GKKTE(CornerRadiusKt.cornerRadius-3ABfNKs(BackgroundKt.background(PaddingKt.padding-3ABfNKs(SizeModifiersKt.fillMaxWidth(GlanceModifier.Companion), Dp.constructor-impl(12)), GlanceTheme.INSTANCE.getColors($composer, GlanceTheme.$stable).getSurface()), Dp.constructor-impl(20)), 0, 0, ComposableLambdaKt.rememberComposableLambda(-217244953, true, new Function3() { // from class: com.universalbrowser.app.widget.RabbitAppsVpnWidget$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RabbitAppsVpnWidget.provideGlance$lambda$0$0$0($apps, $context, $stats, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideGlance$lambda$0$0$0(final List $apps, final Context $context, final TelemetrySnapshot $stats, ColumnScope $this$Column, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Column, "$this$Column");
        ComposerKt.sourceInformation($composer, "C101@4571L1133,98@4407L1297,121@5725L46:RabbitQuickWidget.kt#o11zqj");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-217244953, $changed, -1, "com.universalbrowser.app.widget.RabbitAppsVpnWidget.provideGlance.<anonymous>.<anonymous>.<anonymous> (RabbitQuickWidget.kt:98)");
        }
        RowKt.Row-lMAjyxE(SizeModifiersKt.fillMaxWidth(GlanceModifier.Companion), 0, Alignment.Companion.getCenterVertically-mnfRV0w(), ComposableLambdaKt.rememberComposableLambda(1588900355, true, new Function3() { // from class: com.universalbrowser.app.widget.RabbitAppsVpnWidget$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RabbitAppsVpnWidget.provideGlance$lambda$0$0$0$0($stats, $context, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }, $composer, 54), $composer, 3072, 2);
        SpacerKt.Spacer(SizeModifiersKt.height-3ABfNKs(GlanceModifier.Companion, Dp.constructor-impl(8)), $composer, 0, 0);
        if ($apps.isEmpty()) {
            $composer.startReplaceGroup(572773066);
            ComposerKt.sourceInformation($composer, "123@5838L369");
            TextKt.Text("Convert any website to pin Quick Apps here", ActionKt.clickable(GlanceModifier.Companion, StartActivityIntentActionKt.actionStartActivity$default(RabbitQuickWidgetKt.launchActionIntent$default($context, "focus_search", null, 4, null), (ActionParameters) null, 2, (Object) null)), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(12)), (FontWeight) null, (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 125, (DefaultConstructorMarker) null), 0, $composer, 390, 8);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(573186606);
            ComposerKt.sourceInformation($composer, "134@6437L781,131@6261L957");
            RowKt.Row-lMAjyxE(SizeModifiersKt.fillMaxWidth(GlanceModifier.Companion), 0, Alignment.Companion.getCenterVertically-mnfRV0w(), ComposableLambdaKt.rememberComposableLambda(-2093720865, true, new Function3() { // from class: com.universalbrowser.app.widget.RabbitAppsVpnWidget$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RabbitAppsVpnWidget.provideGlance$lambda$0$0$0$1($apps, $context, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 3072, 2);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideGlance$lambda$0$0$0$0(TelemetrySnapshot $stats, Context $context, RowScope $this$Row, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter($this$Row, "$this$Row");
        ComposerKt.sourceInformation($composer, "C102@4597L610,113@5232L450:RabbitQuickWidget.kt#o11zqj");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1588900355, $changed, -1, "com.universalbrowser.app.widget.RabbitAppsVpnWidget.provideGlance.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitQuickWidget.kt:102)");
        }
        if ($stats.getVpnConnected()) {
            String vpnCountry = $stats.getVpnCountry();
            if (StringsKt.isBlank(vpnCountry)) {
                vpnCountry = $stats.getVpnIp();
            }
            str = "VPN Connected (" + ((Object) vpnCountry) + ")";
        } else {
            str = "VPN Disconnected";
        }
        TextKt.Text(str, ActionKt.clickable($this$Row.defaultWeight(GlanceModifier.Companion), StartActivityIntentActionKt.actionStartActivity$default(RabbitQuickWidgetKt.launchActionIntent$default($context, "toggle_vpn", null, 4, null), (ActionParameters) null, 2, (Object) null)), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(13)), FontWeight.box-impl(FontWeight.Companion.getBold-WjrlUT0()), (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 121, (DefaultConstructorMarker) null), 0, $composer, 0, 8);
        TextKt.Text("Downloads (" + $stats.getActiveDownloadsCount() + ")", ActionKt.clickable(PaddingKt.padding-VpY3zN4(GlanceModifier.Companion, Dp.constructor-impl(6), Dp.constructor-impl(4)), StartActivityIntentActionKt.actionStartActivity$default(RabbitQuickWidgetKt.launchActionIntent$default($context, "open_downloads", null, 4, null), (ActionParameters) null, 2, (Object) null)), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(12)), FontWeight.box-impl(FontWeight.Companion.getMedium-WjrlUT0()), (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 121, (DefaultConstructorMarker) null), 0, $composer, 0, 8);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit provideGlance$lambda$0$0$0$1(List $apps, Context $context, RowScope $this$Row, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Row, "$this$Row");
        Composer composer = $composer;
        ComposerKt.sourceInformation(composer, "C*136@6521L641:RabbitQuickWidget.kt#o11zqj");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2093720865, $changed, -1, "com.universalbrowser.app.widget.RabbitAppsVpnWidget.provideGlance.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitQuickWidget.kt:135)");
        }
        Iterator it = $apps.iterator();
        while (it.hasNext()) {
            InstalledWebApp installedWebApp = (InstalledWebApp) it.next();
            TextKt.Text(StringsKt.take(installedWebApp.getName(), 10), ActionKt.clickable(PaddingKt.padding-3ABfNKs($this$Row.defaultWeight(GlanceModifier.Companion), Dp.constructor-impl(4)), StartActivityIntentActionKt.actionStartActivity$default(RabbitQuickWidgetKt.launchActionIntent($context, "open_web_app", installedWebApp.getId()), (ActionParameters) null, 2, (Object) null)), new TextStyle((ColorProvider) null, TextUnit.box-impl(TextUnitKt.getSp(12)), FontWeight.box-impl(FontWeight.Companion.getMedium-WjrlUT0()), (FontStyle) null, (TextAlign) null, (TextDecoration) null, (FontFamily) null, 121, (DefaultConstructorMarker) null), 1, composer, 3072, 0);
            composer = $composer;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
