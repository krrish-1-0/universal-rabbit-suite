package com.universalbrowser.app.ui.tour;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.AccountCircleKt;
import androidx.compose.material.icons.filled.AppsKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.ShieldKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureTourOverlay.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\u001a;\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"DefaultTourSteps", "", "Lcom/universalbrowser/app/ui/tour/TourStep;", "FeatureTourOverlay", "", "visible", "", "onDismiss", "Lkotlin/Function0;", "onFinish", "modifier", "Landroidx/compose/ui/Modifier;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug", "currentStep", "", "animatedProgress", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FeatureTourOverlayKt {
    private static final List<TourStep> DefaultTourSteps = CollectionsKt.listOf(new TourStep[]{new TourStep("Distraction-Free Browser & Omnibox", "Clean, focused browsing", "Search the web or jump straight to any site from a calm, uncluttered address bar. Switch search engines, toggle Reader Mode, and manage tabs with a single tap.", "Tap the search engine label inside the home search bar to switch providers anytime.", SearchKt.getSearch(Icons.INSTANCE.getDefault())), new TourStep("Privacy Shields & Live VPN", "On-device protection", "Trackers, ads, and fingerprinting are blocked automatically. Route traffic through verified proxy nodes with one tap while keeping all privacy stats strictly on your device.", "Tap the shield badge on the top bar to review blocked trackers or connect the proxy.", ShieldKt.getShield(Icons.INSTANCE.getDefault())), new TourStep("Multi-Account App Cloner", "Isolated web containers", "Convert any website into a standalone app or run multiple accounts side-by-side with permanently isolated cookies and sessions.", "Open Apps from the bottom switcher to clone installed web services or pin shortcuts.", AppsKt.getApps(Icons.INSTANCE.getDefault())), new TourStep("Music & Video Hub", "Offline media built in", "Play local audio tracks with a 5-band hardware equalizer and sleep timer, or watch device videos and network streams in the gesture-controlled VLC player.", "Swipe left or right sides of the video player to adjust brightness and volume.", MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault())), new TourStep("Profiles & Quick Shortcuts", "Tailored to your workflow", "Keep work and personal browsing cleanly separated with profiles, customize your accent and toolbar layout, and pin favorite sites right to your home screen.", "You can replay this tour anytime from the browser menu.", AccountCircleKt.getAccountCircle(Icons.INSTANCE.getDefault()))});

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$6(boolean z, Function0 function0, Function0 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FeatureTourOverlay(z, function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void FeatureTourOverlay(final boolean visible, final Function0<Unit> function0, final Function0<Unit> function1, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onFinish");
        Composer $composer2 = $composer.startRestartGroup(-484399724);
        ComposerKt.sourceInformation($composer2, "C(FeatureTourOverlay)N(visible,onDismiss,onFinish,modifier)145@6455L33,149@6583L68,149@6559L92,155@6681L214,166@7068L10746,161@6901L10913:FeatureTourOverlay.kt#699vr5");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(visible) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if ($composer2.shouldExecute(($dirty & 1171) != 1170, $dirty & 1)) {
            if (i2 != 0) {
                modifier2 = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-484399724, $dirty, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay (FeatureTourOverlay.kt:144)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, -1651661643, "CC(remember):FeatureTourOverlay.kt#9igjgp");
            Object objRememberedValue = $composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object objMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(objMutableIntStateOf);
                objRememberedValue = objMutableIntStateOf;
            }
            final MutableIntState currentStep$delegate = (MutableIntState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final List<TourStep> list = DefaultTourSteps;
            final int totalSteps = list.size();
            Boolean boolValueOf = Boolean.valueOf(visible);
            ComposerKt.sourceInformationMarkerStart($composer2, -1651657512, "CC(remember):FeatureTourOverlay.kt#9igjgp");
            boolean z = ($dirty & 14) == 4;
            Object objRememberedValue2 = $composer2.rememberedValue();
            if (z || objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object obj = (Function2) new FeatureTourOverlayKt$FeatureTourOverlay$1$1(visible, currentStep$delegate, null);
                $composer2.updateRememberedValue(obj);
                objRememberedValue2 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) objRememberedValue2, $composer2, $dirty & 14);
            final State animatedProgress$delegate = AnimateAsStateKt.animateFloatAsState((FeatureTourOverlay$lambda$1(currentStep$delegate) + 1) / totalSteps, AnimationSpecKt.tween$default(280, 0, EasingKt.getFastOutSlowInEasing(), 2, (Object) null), 0.0f, "tourProgress", (Function1) null, $composer2, 3072, 20);
            Modifier modifier4 = modifier2;
            AnimatedVisibilityKt.AnimatedVisibility(visible, SizeKt.fillMaxSize$default(modifier2, 0.0f, 1, (Object) null), EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), (String) null, ComposableLambdaKt.rememberComposableLambda(41911740, true, new Function3() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5(visible, animatedProgress$delegate, totalSteps, function0, currentStep$delegate, list, function1, (AnimatedVisibilityScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer2, 54), $composer2, ($dirty & 14) | 200064, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj2, Object obj3) {
                    return FeatureTourOverlayKt.FeatureTourOverlay$lambda$6(visible, function0, function1, modifier3, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final int FeatureTourOverlay$lambda$1(MutableIntState $currentStep$delegate) {
        return ((IntState) $currentStep$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FeatureTourOverlay$lambda$4(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$5(boolean $visible, final State $animatedProgress$delegate, final int $totalSteps, final Function0 $onDismiss, final MutableIntState $currentStep$delegate, final List $steps, final Function0 $onFinish, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C172@7275L39,174@7385L2,167@7078L10730:FeatureTourOverlay.kt#699vr5");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(41911740, $changed, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay.<anonymous> (FeatureTourOverlay.kt:167)");
        }
        Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.62f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
        ComposerKt.sourceInformationMarkerStart($composer, 1622483139, "CC(remember):FeatureTourOverlay.kt#9igjgp");
        Object objRememberedValue = $composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            Object objMutableInteractionSource = InteractionSourceKt.MutableInteractionSource();
            $composer.updateRememberedValue(objMutableInteractionSource);
            objRememberedValue = objMutableInteractionSource;
        }
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, 1622486622, "CC(remember):FeatureTourOverlay.kt#9igjgp");
        Object objRememberedValue2 = $composer.rememberedValue();
        if (objRememberedValue2 == Composer.Companion.getEmpty()) {
            Object obj = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda14
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
            $composer.updateRememberedValue(obj);
            objRememberedValue2 = obj;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        Modifier modifier2 = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(ClickableKt.clickable-O2vRcR0$default(modifier, mutableInteractionSource, (Indication) null, false, (String) null, (Role) null, (Function0) objRememberedValue2, 28, (Object) null))), Dp.constructor-impl(20), Dp.constructor-impl(24));
        Alignment center = Alignment.Companion.getCenter();
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier2);
        Function0 constructor = ComposeUiNode.Companion.getConstructor();
        int i = ((((48 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor;
            $composer.createNode(function0);
        } else {
            function0 = constructor;
            $composer.useNode();
        }
        Composer composer = Updater.constructor-impl($composer);
        Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
        }
        Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
        int i2 = (i >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScope boxScope = BoxScopeInstance.INSTANCE;
        int i3 = ((48 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 163734539, "C185@7896L9902,181@7620L10178:FeatureTourOverlay.kt#699vr5");
        AnimatedVisibilityKt.AnimatedVisibility($visible, (Modifier) null, EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null).plus(EnterExitTransitionKt.scaleIn-L8ZKh-E$default(AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(160, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null).plus(EnterExitTransitionKt.scaleOut-L8ZKh-E$default(AnimationSpecKt.tween$default(160, 0, (Easing) null, 6, (Object) null), 0.96f, 0L, 4, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(538465566, true, new Function3() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda15
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0($animatedProgress$delegate, $totalSteps, $onDismiss, $currentStep$delegate, $steps, $onFinish, (AnimatedVisibilityScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }, $composer, 54), $composer, 196608, 18);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$5$2$0(final State $animatedProgress$delegate, final int $totalSteps, final Function0 $onDismiss, final MutableIntState $currentStep$delegate, final List $steps, final Function0 $onFinish, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C188@8020L11,190@8146L11,194@8320L9464,186@7914L9870:FeatureTourOverlay.kt#699vr5");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(538465566, $changed, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay.<anonymous>.<anonymous>.<anonymous> (FeatureTourOverlay.kt:186)");
        }
        SurfaceKt.Surface-T9BRK9s(SizeKt.widthIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(420), 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, Dp.constructor-impl(6), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1768236003, true, new Function2() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0($animatedProgress$delegate, $totalSteps, $onDismiss, $currentStep$delegate, $steps, $onFinish, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, $composer, 54), $composer, 12607494, 40);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:108:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:109:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:112:0x081e  */
    /* JADX WARN: Code duplicated, block: B:116:0x085a  */
    /* JADX WARN: Code duplicated, block: B:117:0x085c  */
    /* JADX WARN: Code duplicated, block: B:124:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:127:0x091b  */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0(final State $animatedProgress$delegate, int $totalSteps, Function0 $onDismiss, final MutableIntState $currentStep$delegate, final List $steps, final Function0 $onFinish, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Function0 function2;
        Function0 function3;
        Composer composer;
        boolean z;
        Object objRememberedValue;
        final boolean z2;
        boolean zChanged;
        Object objRememberedValue2;
        long j;
        int i = $totalSteps;
        ComposerKt.sourceInformation($composer, "C195@8342L9424:FeatureTourOverlay.kt#699vr5");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1768236003, $changed, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeatureTourOverlay.kt:195)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(22));
            Composer composer2 = $composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function0 = constructor;
                composer2.createNode(function0);
            } else {
                function0 = constructor;
                composer2.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 263087940, "C201@8586L1010,222@9622L40,226@9804L20,231@10081L11,232@10157L11,225@9740L526,236@10292L41,241@10545L456,249@11083L3090,239@10428L3745,305@14199L41,308@14316L1163,330@15505L41,333@15639L2105:FeatureTourOverlay.kt#699vr5");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function1 = constructor2;
                composer2.createNode(function1);
            } else {
                function1 = constructor2;
                composer2.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i6 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i7 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1344600164, "C208@9005L10,209@9082L11,206@8864L267,211@9160L410:FeatureTourOverlay.kt#699vr5");
            TextKt.Text--4IGK_g("Step " + (FeatureTourOverlay$lambda$1($currentStep$delegate) + 1) + " of " + i, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelLarge(), composer2, 0, 0, 65530);
            ButtonKt.TextButton($onDismiss, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$FeatureTourOverlayKt.INSTANCE.m466getLambda$905211910$app_debug(), composer2, 805306416, 508);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -684220115, "CC(remember):FeatureTourOverlay.kt#9igjgp");
            boolean zChanged2 = composer2.changed($animatedProgress$delegate);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return Float.valueOf(FeatureTourOverlayKt.FeatureTourOverlay$lambda$4($animatedProgress$delegate));
                    }
                };
                composer2.updateRememberedValue(obj);
                objRememberedValue3 = obj;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U((Function0) objRememberedValue3, ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4)), RoundedCornerShapeKt.RoundedCornerShape(50)), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), StrokeCap.Companion.getRound-KaPHkGw(), 0.0f, (Function1) null, composer2, 0, 96);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), composer2, 6);
            Integer numValueOf = Integer.valueOf(FeatureTourOverlay$lambda$1($currentStep$delegate));
            ComposerKt.sourceInformationMarkerStart(composer2, -684195967, "CC(remember):FeatureTourOverlay.kt#9igjgp");
            Object objRememberedValue4 = composer2.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object obj2 = new Function1() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj3) {
                        return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$2$0((AnimatedContentTransitionScope) obj3);
                    }
                };
                composer2.updateRememberedValue(obj2);
                objRememberedValue4 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            AnimatedContentKt.AnimatedContent(numValueOf, (Modifier) null, (Function1) objRememberedValue4, (Alignment) null, "tourStepContent", (Function1) null, ComposableLambdaKt.rememberComposableLambda(16161571, true, new Function4() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                    return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$3($steps, (AnimatedContentScope) obj3, ((Integer) obj4).intValue(), (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, composer2, 54), composer2, 1597824, 42);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), composer2, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal center = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(center, centerVertically2, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i8 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function2 = constructor3;
                composer2.createNode(function2);
            } else {
                function2 = constructor3;
                composer2.useNode();
            }
            Composer composer5 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer5, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
                composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer5, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            int i9 = (i8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((438 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 723950926, "C:FeatureTourOverlay.kt#699vr5");
            composer2.startReplaceGroup(1547373909);
            ComposerKt.sourceInformation(composer2, "*325@15366L23,315@14718L705");
            int i11 = 0;
            while (i11 < i) {
                final int i12 = i11;
                boolean z3 = i12 == FeatureTourOverlay$lambda$1($currentStep$delegate);
                int i13 = i11;
                Modifier modifier2 = modifierMaterializeModifier3;
                RowScope rowScope3 = rowScope2;
                Composer composer6 = composer2;
                Modifier modifierClip = ClipKt.clip(SizeKt.width-3ABfNKs(SizeKt.height-3ABfNKs(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 2, (Object) null), Dp.constructor-impl(7)), z3 ? Dp.constructor-impl(22) : Dp.constructor-impl(7)), RoundedCornerShapeKt.getCircleShape());
                if (z3) {
                    composer2.startReplaceGroup(-1014911253);
                    ComposerKt.sourceInformation(composer2, "322@15163L11");
                    long j2 = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    composer2.endReplaceGroup();
                    j = j2;
                } else {
                    composer2.startReplaceGroup(-1014908590);
                    ComposerKt.sourceInformation(composer2, "323@15246L11");
                    long j3 = MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU();
                    composer2.endReplaceGroup();
                    j = j3;
                }
                Modifier modifier3 = BackgroundKt.background-bw27NRU$default(modifierClip, j, (Shape) null, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, -1014905125, "CC(remember):FeatureTourOverlay.kt#9igjgp");
                boolean zChanged3 = composer2.changed(i12);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (zChanged3 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                    Object obj3 = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$4$0$0$0(i12, $currentStep$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                    objRememberedValue5 = obj3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                BoxKt.Box(ClickableKt.clickable-oSLSa3U$default(modifier3, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) objRememberedValue5, 15, (Object) null), composer2, 0);
                i11 = i13 + 1;
                i = $totalSteps;
                rowScope2 = rowScope3;
                modifierMaterializeModifier3 = modifier2;
                composer2 = composer6;
            }
            Composer composer7 = composer2;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), composer2, 6);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
            Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
            int i14 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function3 = constructor4;
                composer2.createNode(function3);
            } else {
                function3 = constructor4;
                composer2.useNode();
            }
            Composer composer8 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer8, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer8.getInserting()) {
                composer = composer2;
            } else {
                composer = composer2;
                if (!Intrinsics.areEqual(composer8.rememberedValue(), Integer.valueOf(iHashCode4))) {
                }
                Updater.set-impl(composer8, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                int i15 = (i14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                int i16 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 2084450181, "C339@15971L38,338@15917L695,354@16763L273,363@17209L509,353@16713L1005:FeatureTourOverlay.kt#699vr5");
                if (FeatureTourOverlay$lambda$1($currentStep$delegate) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Modifier modifier4 = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1868355611, "CC(remember):FeatureTourOverlay.kt#9igjgp");
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj4 = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$5$0$0($currentStep$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj4);
                    objRememberedValue = obj4;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.TextButton((Function0) objRememberedValue, modifier4, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$FeatureTourOverlayKt.INSTANCE.getLambda$234434354$app_debug(), composer2, 805306422, 504);
                if (FeatureTourOverlay$lambda$1($currentStep$delegate) == $totalSteps - 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14));
                Modifier modifier5 = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1868381190, "CC(remember):FeatureTourOverlay.kt#9igjgp");
                zChanged = composer2.changed(z2) | composer2.changed($onFinish);
                objRememberedValue2 = composer2.rememberedValue();
                if (!zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object obj5 = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$5$1$0(z2, $onFinish, $currentStep$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj5);
                    objRememberedValue2 = obj5;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.Button((Function0) objRememberedValue2, modifier5, false, shape, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1607736667, true, new Function3() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                        return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$5$2(z2, (RowScope) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }, composer2, 54), composer2, 805306416, 500);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer8.updateRememberedValue(Integer.valueOf(iHashCode4));
            composer8.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash4);
            Updater.set-impl(composer8, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            int i17 = (i14 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope5 = RowScopeInstance.INSTANCE;
            int i18 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 2084450181, "C339@15971L38,338@15917L695,354@16763L273,363@17209L509,353@16713L1005:FeatureTourOverlay.kt#699vr5");
            if (FeatureTourOverlay$lambda$1($currentStep$delegate) > 0) {
                z = true;
            } else {
                z = false;
            }
            Modifier modifier6 = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1868355611, "CC(remember):FeatureTourOverlay.kt#9igjgp");
            objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj6 = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$5$0$0($currentStep$delegate);
                    }
                };
                composer2.updateRememberedValue(obj6);
                objRememberedValue = obj6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.TextButton((Function0) objRememberedValue, modifier6, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$FeatureTourOverlayKt.INSTANCE.getLambda$234434354$app_debug(), composer2, 805306422, 504);
            if (FeatureTourOverlay$lambda$1($currentStep$delegate) == $totalSteps - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14));
            Modifier modifier7 = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1868381190, "CC(remember):FeatureTourOverlay.kt#9igjgp");
            zChanged = composer2.changed(z2) | composer2.changed($onFinish);
            objRememberedValue2 = composer2.rememberedValue();
            if (!zChanged) {
                Object obj7 = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$5$1$0(z2, $onFinish, $currentStep$delegate);
                    }
                };
                composer2.updateRememberedValue(obj7);
                objRememberedValue2 = obj7;
            } else {
                Object obj8 = new Function0() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$5$1$0(z2, $onFinish, $currentStep$delegate);
                    }
                };
                composer2.updateRememberedValue(obj8);
                objRememberedValue2 = obj8;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.Button((Function0) objRememberedValue2, modifier7, false, shape2, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1607736667, true, new Function3() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj9, Object obj10, Object obj11) {
                    return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$5$2(z2, (RowScope) obj9, (Composer) obj10, ((Integer) obj11).intValue());
                }
            }, composer2, 54), composer2, 805306416, 500);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform FeatureTourOverlay$lambda$5$2$0$0$0$2$0(AnimatedContentTransitionScope $this$AnimatedContent) {
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        final boolean forward = ((Number) $this$AnimatedContent.getTargetState()).intValue() >= ((Number) $this$AnimatedContent.getInitialState()).intValue();
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(240, 0, (Easing) null, 6, (Object) null), new Function1() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return Integer.valueOf(FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$2$0$0(forward, ((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)), EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(200, 0, (Easing) null, 6, (Object) null), new Function1() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return Integer.valueOf(FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$2$0$1(forward, ((Integer) obj).intValue()));
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(160, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FeatureTourOverlay$lambda$5$2$0$0$0$2$0$0(boolean $forward, int w) {
        return $forward ? w / 4 : (-w) / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FeatureTourOverlay$lambda$5$2$0$0$0$2$0$1(boolean $forward, int w) {
        return $forward ? (-w) / 4 : w / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0411  */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0$0$3(List $steps, AnimatedContentScope $this$AnimatedContent, int stepIndex, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        ComposerKt.sourceInformation($composer, "CN(stepIndex)251@11182L2965:FeatureTourOverlay.kt#699vr5");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(16161571, $changed, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeatureTourOverlay.kt:250)");
        }
        final TourStep step = (TourStep) $steps.get(stepIndex);
        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
        Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
        Function0 constructor = ComposeUiNode.Companion.getConstructor();
        int i = ((((54 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor;
            $composer.createNode(function0);
        } else {
            function0 = constructor;
            $composer.useNode();
        }
        Composer composer2 = Updater.constructor-impl($composer);
        Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
            composer2.updateRememberedValue(Integer.valueOf(iHashCode));
            composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
        }
        Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
        int i2 = (i >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
        int i3 = ((54 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 1695450941, "C257@11542L11,259@11674L542,255@11404L812,270@12250L793,286@13202L10,287@13283L11,284@13077L268,292@13517L11,294@13670L447,290@13379L738:FeatureTourOverlay.kt#699vr5");
        SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(918330482, true, new Function2() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2) {
                return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$3$0$0(step, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, $composer, 54), $composer, 12582918, 120);
        Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Modifier modifier = Modifier.Companion;
        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical2, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier);
        Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
        int i4 = ((((48 << 3) & 112) << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function1 = constructor2;
            $composer.createNode(function1);
        } else {
            function1 = constructor2;
            $composer.useNode();
        }
        Composer composer3 = Updater.constructor-impl($composer);
        Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (!composer3.getInserting()) {
            composer = $composer;
            if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
            }
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            Composer composer4 = composer;
            ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, -1629258604, "C273@12475L10,274@12561L11,271@12345L282,278@12791L10,280@12950L11,276@12664L345:FeatureTourOverlay.kt#699vr5");
            TextKt.Text--4IGK_g(step.getSubtitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelMedium(), composer4, 0, 0, 65530);
            TextKt.Text--4IGK_g(step.getTitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getTitleLarge(), composer4, 196608, 0, 65498);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.Text--4IGK_g(step.getDescription(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-136701285, true, new Function2() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$3$0$2(step, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12582918, 120);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
        composer = $composer;
        composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
        composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
        Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
        int i7 = (i4 >> 6) & 14;
        Composer composer5 = composer;
        ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
        int i8 = ((48 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart(composer5, -1629258604, "C273@12475L10,274@12561L11,271@12345L282,278@12791L10,280@12950L11,276@12664L345:FeatureTourOverlay.kt#699vr5");
        TextKt.Text--4IGK_g(step.getSubtitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getLabelMedium(), composer5, 0, 0, 65530);
        TextKt.Text--4IGK_g(step.getTitle(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleLarge(), composer5, 196608, 0, 65498);
        ComposerKt.sourceInformationMarkerEnd(composer5);
        ComposerKt.sourceInformationMarkerEnd(composer5);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        TextKt.Text--4IGK_g(step.getDescription(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65530);
        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-136701285, true, new Function2() { // from class: com.universalbrowser.app.ui.tour.FeatureTourOverlayKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2) {
                return FeatureTourOverlayKt.FeatureTourOverlay$lambda$5$2$0$0$0$3$0$2(step, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, $composer, 54), $composer, 12582918, 120);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0175  */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0$0$3$0$0(TourStep $step, Composer $composer, int $changed) {
        int i;
        ComposerKt.sourceInformation($composer, "C260@11712L470:FeatureTourOverlay.kt#699vr5");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(918330482, $changed, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeatureTourOverlay.kt:260)");
            }
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor);
            } else {
                $composer.useNode();
            }
            Composer composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                i = 48;
            } else {
                i = 48;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -190262130, "C264@12006L11,261@11795L349:FeatureTourOverlay.kt#699vr5");
                IconKt.Icon-ww6aTOc($step.getIcon(), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i5 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i6 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -190262130, "C264@12006L11,261@11795L349:FeatureTourOverlay.kt#699vr5");
            IconKt.Icon-ww6aTOc($step.getIcon(), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(26)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0$0$3$0$2(TourStep $step, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C297@13833L10,298@13917L11,295@13708L375:FeatureTourOverlay.kt#699vr5");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-136701285, $changed, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeatureTourOverlay.kt:295)");
            }
            TextKt.Text--4IGK_g($step.getTip(), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(12)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0$0$4$0$0$0(int $index, MutableIntState $currentStep$delegate) {
        $currentStep$delegate.setIntValue($index);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0$0$5$0$0(MutableIntState $currentStep$delegate) {
        if (FeatureTourOverlay$lambda$1($currentStep$delegate) > 0) {
            $currentStep$delegate.setIntValue(FeatureTourOverlay$lambda$1($currentStep$delegate) - 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0$0$5$1$0(boolean $isLast, Function0 $onFinish, MutableIntState $currentStep$delegate) {
        if ($isLast) {
            $onFinish.invoke();
        } else {
            $currentStep$delegate.setIntValue(FeatureTourOverlay$lambda$1($currentStep$delegate) + 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FeatureTourOverlay$lambda$5$2$0$0$0$5$2(boolean $isLast, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C364@17243L43,365@17319L39,366@17391L297:FeatureTourOverlay.kt#699vr5");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1607736667, $changed, -1, "com.universalbrowser.app.ui.tour.FeatureTourOverlay.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FeatureTourOverlay.kt:364)");
            }
            TextKt.Text--4IGK_g($isLast ? "Get Started" : "Next", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            IconKt.Icon-ww6aTOc($isLast ? CheckKt.getCheck(Icons.INSTANCE.getDefault()) : ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
