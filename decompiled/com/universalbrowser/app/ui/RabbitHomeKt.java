package com.universalbrowser.app.ui;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AppsKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.ExploreKt;
import androidx.compose.material.icons.filled.PaletteKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.SecurityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.universalbrowser.app.browser.BrowserUiState;
import com.universalbrowser.app.core.icons.RealSiteIconKt;
import com.universalbrowser.app.data.AppearanceConfig;
import com.universalbrowser.app.data.Bookmark;
import com.universalbrowser.app.ui.theme.RabbitShapes;
import com.universalbrowser.app.ui.theme.ThemeKt;
import com.universalbrowser.app.util.UrlUtils;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RabbitHome.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\u001a\u007f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0001¢\u0006\u0002\u0010\u000e\u001a9\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aW\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0004\b#\u0010$\u001aW\u0010%\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0004\b*\u0010+¨\u0006,²\u0006\n\u0010-\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002"}, d2 = {"RabbitHomeDashboard", "", "uiState", "Lcom/universalbrowser/app/browser/BrowserUiState;", "onSearchOrUrl", "Lkotlin/Function1;", "", "onOpenSearchEnginePicker", "Lkotlin/Function0;", "onOpenShields", "onNewPrivateTab", "onOpenAppearance", "onOpenDownloads", "onStartTour", "(Lcom/universalbrowser/app/browser/BrowserUiState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "HomeMetric", "value", "label", "valueColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "modifier", "Landroidx/compose/ui/Modifier;", "HomeMetric-t6yy7ic", "(Ljava/lang/String;Ljava/lang/String;JJLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "MetricDivider", "color", "MetricDivider-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "SpeedTile", "url", "tint", "tileColor", "tileBorder", "onClick", "SpeedTile-xBv1rpU", "(Ljava/lang/String;Ljava/lang/String;JJJJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "HomeAction", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "surfaceColor", "borderColor", "HomeAction-xBv1rpU", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JJJJLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_debug", "homeQuery", "hasQuery", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitHomeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeAction_xBv1rpU$lambda$1(String str, ImageVector imageVector, long j, long j2, long j3, long j4, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m356HomeActionxBv1rpU(str, imageVector, j, j2, j3, j4, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeMetric_t6yy7ic$lambda$1(String str, String str2, long j, long j2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m357HomeMetrict6yy7ic(str, str2, j, j2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MetricDivider_ek8zF_U$lambda$0(long j, int i, Composer composer, int i2) {
        m358MetricDividerek8zF_U(j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$12(BrowserUiState browserUiState, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, int i, int i2, Composer composer, int i3) {
        RabbitHomeDashboard(browserUiState, function1, function0, function2, function3, function4, function5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeedTile_xBv1rpU$lambda$1(String str, String str2, long j, long j2, long j3, long j4, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m359SpeedTilexBv1rpU(str, str2, j, j2, j3, j4, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:196:0x069d  */
    /* JADX WARN: Code duplicated, block: B:199:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:200:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:203:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:206:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:207:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:211:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:214:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:215:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:218:0x0808  */
    /* JADX WARN: Code duplicated, block: B:221:0x081b  */
    /* JADX WARN: Code duplicated, block: B:222:0x081e  */
    /* JADX WARN: Code duplicated, block: B:226:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:229:0x0908  */
    /* JADX WARN: Code duplicated, block: B:230:0x090e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0941  */
    /* JADX WARN: Code duplicated, block: B:237:0x0957 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:241:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:244:0x0aeb  */
    /* JADX WARN: Code duplicated, block: B:245:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:248:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:251:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:252:0x0b3a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0ea4  */
    /* JADX WARN: Code duplicated, block: B:259:0x0eb0  */
    /* JADX WARN: Code duplicated, block: B:260:0x0eb4  */
    /* JADX WARN: Code duplicated, block: B:263:0x0ee1  */
    /* JADX WARN: Code duplicated, block: B:267:0x0ef3  */
    /* JADX WARN: Code duplicated, block: B:270:0x0fb8  */
    /* JADX WARN: Code duplicated, block: B:271:0x0ff7  */
    /* JADX WARN: Code duplicated, block: B:274:0x1055  */
    /* JADX WARN: Code duplicated, block: B:276:0x10e2  */
    /* JADX WARN: Code duplicated, block: B:279:0x10ee  */
    /* JADX WARN: Code duplicated, block: B:280:0x10f2  */
    /* JADX WARN: Code duplicated, block: B:283:0x1121  */
    /* JADX WARN: Code duplicated, block: B:286:0x1134  */
    /* JADX WARN: Code duplicated, block: B:287:0x1137  */
    /* JADX WARN: Code duplicated, block: B:291:0x120b  */
    /* JADX WARN: Code duplicated, block: B:294:0x1217  */
    /* JADX WARN: Code duplicated, block: B:295:0x121d  */
    /* JADX WARN: Code duplicated, block: B:298:0x124e  */
    /* JADX WARN: Code duplicated, block: B:301:0x1261  */
    /* JADX WARN: Code duplicated, block: B:302:0x1264  */
    /* JADX WARN: Code duplicated, block: B:305:0x13c9  */
    /* JADX WARN: Code duplicated, block: B:308:0x1479  */
    public static final void RabbitHomeDashboard(final BrowserUiState uiState, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function0<Unit> function5, Function0<Unit> function6, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function7;
        Composer $composer2;
        final Function0<Unit> function8;
        Function0<Unit> function9;
        Object obj;
        boolean isPrivate;
        boolean z;
        String statusSubtitle;
        MeasurePolicy measurePolicyColumnMeasurePolicy;
        int iHashCode;
        Function0 constructor;
        Composer composer;
        Composer composer2;
        MeasurePolicy measurePolicy;
        Composer composer3;
        MeasurePolicy measurePolicyRowMeasurePolicy;
        int iHashCode2;
        CompositionLocalMap currentCompositionLocalMap;
        Function0 constructor2;
        Composer composer4;
        CompositionLocalMap compositionLocalMap;
        MeasurePolicy measurePolicy2;
        int iHashCode3;
        Function0 constructor3;
        Function0 function10;
        Composer composer5;
        int iHashCode4;
        Function0 constructor4;
        Function0 function11;
        Composer composer6;
        Composer composer7;
        Composer composer8;
        final boolean isPrivate2;
        int iHashCode5;
        Function0 constructor5;
        Composer composer9;
        Function2 setCompositeKeyHash;
        RowScope rowScope;
        long mutedText;
        MeasurePolicy measurePolicyColumnMeasurePolicy2;
        int iHashCode6;
        CompositionLocalMap currentCompositionLocalMap2;
        Function0 constructor6;
        Composer composer10;
        MeasurePolicy measurePolicy3;
        CompositionLocalMap compositionLocalMap2;
        int iHashCode7;
        Function0 constructor7;
        Function0 function12;
        Composer composer11;
        Composer composer12;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(function1, "onSearchOrUrl");
        Intrinsics.checkNotNullParameter(function0, "onOpenSearchEnginePicker");
        Intrinsics.checkNotNullParameter(function2, "onOpenShields");
        Intrinsics.checkNotNullParameter(function3, "onNewPrivateTab");
        Intrinsics.checkNotNullParameter(function4, "onOpenAppearance");
        Intrinsics.checkNotNullParameter(function5, "onOpenDownloads");
        Composer $composer3 = $composer.startRestartGroup(-960698753);
        ComposerKt.sourceInformation($composer3, "C(RabbitHomeDashboard)N(uiState,onSearchOrUrl,onOpenSearchEnginePicker,onOpenShields,onNewPrivateTab,onOpenAppearance,onOpenDownloads,onStartTour)86@3883L2,88@3911L31,89@3963L54,90@4040L21,94@4182L11,102@4670L331,114@5085L146,119@5329L402,128@5757L640,140@6425L69,144@6500L17177:RabbitHome.kt#pw7u79");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(uiState) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function5) ? 1048576 : 524288;
        }
        int i2 = i & 128;
        if (i2 != 0) {
            $dirty |= 12582912;
            function7 = function6;
        } else if ((12582912 & $changed) == 0) {
            function7 = function6;
            $dirty |= $composer3.changedInstance(function7) ? 8388608 : 4194304;
        } else {
            function7 = function6;
        }
        int $dirty2 = $dirty;
        if ($composer3.shouldExecute((4793491 & $dirty2) != 4793490, $dirty2 & 1)) {
            if (i2 != 0) {
                ComposerKt.sourceInformationMarkerStart($composer3, 186476417, "CC(remember):RabbitHome.kt#9igjgp");
                Object objRememberedValue = $composer3.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(obj2);
                    objRememberedValue = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                function9 = (Function0) objRememberedValue;
            } else {
                function9 = function7;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-960698753, $dirty2, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard (RabbitHome.kt:87)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 186477342, "CC(remember):RabbitHome.kt#9igjgp");
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue2 = objMutableStateOf$default;
            }
            final MutableState homeQuery$delegate = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 186479029, "CC(remember):RabbitHome.kt#9igjgp");
            Object objRememberedValue3 = $composer3.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object objDerivedStateOf = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda23
                    public final Object invoke() {
                        return Boolean.valueOf(RabbitHomeKt.RabbitHomeDashboard$lambda$4$0(homeQuery$delegate));
                    }
                });
                $composer3.updateRememberedValue(objDerivedStateOf);
                objRememberedValue3 = objDerivedStateOf;
            }
            final State hasQuery$delegate = (State) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            AppearanceConfig appearance = uiState.getAppearanceConfig();
            boolean isPrivate3 = uiState.isPrivateMode();
            final ColorScheme colors = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable);
            final long accent = isPrivate3 ? ThemeKt.getBravePurple() : colors.getPrimary-0d7_KjU();
            long pageBackground = isPrivate3 ? ThemeKt.getBravePrivateBar() : colors.getBackground-0d7_KjU();
            final long cardColor = isPrivate3 ? ColorKt.Color(4280820282L) : colors.getSurface-0d7_KjU();
            final long cardBorder = isPrivate3 ? ColorKt.Color(654311423) : colors.getOutlineVariant-0d7_KjU();
            final long primaryText = isPrivate3 ? ColorKt.Color(4294177018L) : colors.getOnSurface-0d7_KjU();
            final long mutedText2 = isPrivate3 ? ColorKt.Color(4290096841L) : colors.getOnSurfaceVariant-0d7_KjU();
            ComposerKt.sourceInformationMarkerStart($composer3, 186501930, "CC(remember):RabbitHome.kt#9igjgp");
            boolean zChanged = $composer3.changed(isPrivate3);
            Object objRememberedValue4 = $composer3.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.Companion.getEmpty()) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(Integer.valueOf(LocalTime.now().getHour()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = 9;
                }
                int iIntValue = ((Number) obj).intValue();
                if (isPrivate3) {
                    objRememberedValue4 = "Private session";
                } else if (iIntValue < 5) {
                    objRememberedValue4 = "Good night";
                } else if (iIntValue < 12) {
                    objRememberedValue4 = "Good morning";
                } else {
                    objRememberedValue4 = iIntValue < 18 ? "Good afternoon" : "Good evening";
                }
                $composer3.updateRememberedValue(objRememberedValue4);
            }
            String greeting = (String) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final long blocked = uiState.getPrivacyStats().getTotalTrackersBlocked();
            double estimatedDataSavedMb = uiState.getPrivacyStats().getEstimatedDataSavedMb();
            ComposerKt.sourceInformationMarkerStart($composer3, 186515025, "CC(remember):RabbitHome.kt#9igjgp");
            boolean zChanged2 = $composer3.changed(estimatedDataSavedMb);
            Object objRememberedValue5 = $composer3.rememberedValue();
            if (zChanged2 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                objRememberedValue5 = String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(uiState.getPrivacyStats().getEstimatedDataSavedMb())}, 1));
                Intrinsics.checkNotNullExpressionValue(objRememberedValue5, "format(...)");
                $composer3.updateRememberedValue(objRememberedValue5);
            }
            final String savedMbText = (String) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final long fasterSeconds = uiState.getPrivacyStats().getEstimatedTimeSavedSeconds();
            boolean shieldEnabled = uiState.getShieldEnabled();
            boolean enabled = uiState.getProxyConfig().getEnabled();
            ComposerKt.sourceInformationMarkerStart($composer3, 186523089, "CC(remember):RabbitHome.kt#9igjgp");
            boolean zChanged3 = $composer3.changed(shieldEnabled) | $composer3.changed(enabled) | $composer3.changed(isPrivate3) | $composer3.changed(blocked);
            Object objRememberedValue6 = $composer3.rememberedValue();
            if (zChanged3 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                StringBuilder sb = new StringBuilder();
                isPrivate = isPrivate3;
                sb.append(uiState.getShieldEnabled() ? "Shields on" : "Shields off");
                if (uiState.getProxyConfig().getEnabled()) {
                    sb.append(" · Proxy active");
                }
                if (isPrivate) {
                    sb.append(" · History not saved");
                }
                if (blocked > 0) {
                    sb.append(" · " + blocked + " blocked");
                }
                Object string = sb.toString();
                $composer3.updateRememberedValue(string);
                objRememberedValue6 = string;
            } else {
                isPrivate = isPrivate3;
            }
            String statusSubtitle2 = (String) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 186537023, "CC(remember):RabbitHome.kt#9igjgp");
            Object objRememberedValue7 = $composer3.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                Object objChunked = CollectionsKt.chunked(CollectionsKt.listOf(new SpeedDialItem[]{new SpeedDialItem("YouTube", "https://m.youtube.com", ColorKt.Color(4292423717L), null), new SpeedDialItem("Spotify", "https://open.spotify.com", ColorKt.Color(4280192574L), null), new SpeedDialItem("WhatsApp", "https://web.whatsapp.com", ColorKt.Color(4280192574L), null), new SpeedDialItem("GitHub", "https://github.com", ColorKt.Color(4284441448L), null), new SpeedDialItem("Reddit", "https://www.reddit.com", ColorKt.Color(4293087749L), null), new SpeedDialItem("Wikipedia", "https://en.m.wikipedia.org", ColorKt.Color(4279923688L), null), new SpeedDialItem("DuckDuckGo", "https://duckduckgo.com", ColorKt.Color(4292761651L), null)}), 4);
                $composer3.updateRememberedValue(objChunked);
                objRememberedValue7 = objChunked;
            }
            final List speedDialRows = (List) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            List<Bookmark> bookmarks = uiState.getBookmarks();
            ComposerKt.sourceInformationMarkerStart($composer3, 186557828, "CC(remember):RabbitHome.kt#9igjgp");
            boolean zChanged4 = $composer3.changed(bookmarks);
            Object objRememberedValue8 = $composer3.rememberedValue();
            if (zChanged4 || objRememberedValue8 == Composer.Companion.getEmpty()) {
                Object objTake = CollectionsKt.take(uiState.getBookmarks(), 5);
                $composer3.updateRememberedValue(objTake);
                objRememberedValue8 = objTake;
            }
            final List recentBookmarks = (List) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), pageBackground, (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifier);
            Function0 constructor8 = ComposeUiNode.Companion.getConstructor();
            int i3 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor8);
            } else {
                $composer3.useNode();
            }
            Composer composer13 = Updater.constructor-impl($composer3);
            Updater.set-impl(composer13, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer13, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer13.getInserting()) {
                z = false;
                statusSubtitle = statusSubtitle2;
            } else {
                z = false;
                statusSubtitle = statusSubtitle2;
                if (!Intrinsics.areEqual(composer13.rememberedValue(), Integer.valueOf(iHashCode8))) {
                }
                Updater.set-impl(composer13, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -538945621, "C149@6616L17055:RabbitHome.kt#pw7u79");
                Modifier modifier2 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), scrollState, false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(20));
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap currentCompositionLocalMap4 = $composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer3, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                composer = Updater.constructor-impl($composer3);
                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer.getInserting()) {
                    composer2 = $composer3;
                    measurePolicy = measurePolicyColumnMeasurePolicy;
                } else {
                    composer2 = $composer3;
                    measurePolicy = measurePolicyColumnMeasurePolicy;
                    if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    }
                    Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                    int i7 = (i6 >> 6) & 14;
                    composer3 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    int i8 = ((48 >> 6) & 112) | 6;
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 646750459, "C157@6952L2963,235@10281L3790,227@9968L4103,323@14325L1745,319@14127L1943,369@16308L1219,365@16113L1414,397@17581L1877,520@23498L10,518@23361L300:RabbitHome.kt#pw7u79");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i9 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor2);
                    } else {
                        composer3.useNode();
                    }
                    composer4 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer4.getInserting()) {
                        compositionLocalMap = currentCompositionLocalMap;
                        measurePolicy2 = measurePolicyRowMeasurePolicy;
                    } else {
                        compositionLocalMap = currentCompositionLocalMap;
                        measurePolicy2 = measurePolicyRowMeasurePolicy;
                        if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                        int i10 = (i9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i11 = ((438 >> 6) & 112) | 6;
                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
                        Modifier modifierWeight$default = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap5 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default);
                        constructor3 = ComposeUiNode.Companion.getConstructor();
                        int i12 = ((((0 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function10 = constructor3;
                            composer3.createNode(function10);
                        } else {
                            function10 = constructor3;
                            composer3.useNode();
                        }
                        composer5 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer5, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
                            composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                            composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash5);
                        }
                        Updater.set-impl(composer5, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                        int i13 = (i12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i14 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
                        TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                        Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier3 = Modifier.Companion;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal, centerVertically2, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer3, modifier3);
                        constructor4 = ComposeUiNode.Companion.getConstructor();
                        int i15 = ((((432 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function11 = constructor4;
                            composer3.createNode(function11);
                        } else {
                            function11 = constructor4;
                            composer3.useNode();
                        }
                        composer6 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer6, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer6, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer6.getInserting()) {
                            composer7 = composer3;
                            composer8 = composer3;
                        } else {
                            composer7 = composer3;
                            composer8 = composer3;
                            if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                            }
                            Updater.set-impl(composer6, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                            int i16 = (i15 >> 6) & 14;
                            Composer composer14 = composer8;
                            ComposerKt.sourceInformationMarkerStart(composer14, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope3 = RowScopeInstance.INSTANCE;
                            int i17 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer14, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                            Composer composer15 = composer2;
                            isPrivate2 = isPrivate;
                            $composer2 = $composer3;
                            SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer14, 54), composer14, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                            Function0<Unit> function13 = function9;
                            IconButtonKt.IconButton(function13, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer14, 54), composer14, (($dirty2 >> 21) & 14) | 196656, 28);
                            ComposerKt.sourceInformationMarkerEnd(composer14);
                            ComposerKt.sourceInformationMarkerEnd(composer14);
                            composer8.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer8);
                            ComposerKt.sourceInformationMarkerEnd(composer7);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12607542, 40);
                            AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                                }
                            }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                            AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                                }
                            }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontal2, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap7 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default2);
                            constructor5 = ComposeUiNode.Companion.getConstructor();
                            int i18 = ((((54 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor5);
                            } else {
                                composer3.useNode();
                            }
                            composer9 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer9, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer9, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer9.getInserting() || !Intrinsics.areEqual(composer9.rememberedValue(), Integer.valueOf(iHashCode5))) {
                                composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                                composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                            }
                            Updater.set-impl(composer9, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                            int i19 = (i18 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i20 = ((54 >> 6) & 112) | 6;
                            rowScope = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                            m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                            m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                            if (isPrivate2) {
                                composer3.startReplaceGroup(-587462310);
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(-587914941);
                                ComposerKt.sourceInformation(composer3, "422@18590L431");
                                m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                                composer3.endReplaceGroup();
                            }
                            m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            if (recentBookmarks.isEmpty()) {
                                mutedText = mutedText2;
                                composer3.startReplaceGroup(662496319);
                                composer3.endReplaceGroup();
                            } else {
                                composer3.startReplaceGroup(658884881);
                                ComposerKt.sourceInformation(composer3, "447@19607L3726");
                                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                                ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier modifier4 = Modifier.Companion;
                                measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical2, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer3, modifier4);
                                constructor6 = ComposeUiNode.Companion.getConstructor();
                                int i21 = ((((48 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    composer3.createNode(constructor6);
                                } else {
                                    composer3.useNode();
                                }
                                composer10 = Updater.constructor-impl(composer3);
                                Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer10.getInserting()) {
                                    measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                    compositionLocalMap2 = currentCompositionLocalMap2;
                                } else {
                                    measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                    compositionLocalMap2 = currentCompositionLocalMap2;
                                    if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                                    }
                                    Updater.set-impl(composer10, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                                    int i22 = (i21 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                                    int i23 = ((48 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                                    Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                    Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                                    Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                    CompositionLocalMap currentCompositionLocalMap8 = composer3.getCurrentCompositionLocalMap();
                                    Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default3);
                                    constructor7 = ComposeUiNode.Companion.getConstructor();
                                    int i24 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!(composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    composer3.startReusableNode();
                                    if (composer3.getInserting()) {
                                        function12 = constructor7;
                                        composer3.createNode(function12);
                                    } else {
                                        function12 = constructor7;
                                        composer3.useNode();
                                    }
                                    composer11 = Updater.constructor-impl(composer3);
                                    Updater.set-impl(composer11, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                                    Updater.set-impl(composer11, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                    Function2 setCompositeKeyHash8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                    if (composer11.getInserting()) {
                                        composer12 = composer3;
                                    } else {
                                        composer12 = composer3;
                                        if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                        }
                                        Updater.set-impl(composer11, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                                        int i25 = (i24 >> 6) & 14;
                                        Composer composer16 = composer12;
                                        ComposerKt.sourceInformationMarkerStart(composer16, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        RowScope rowScope4 = RowScopeInstance.INSTANCE;
                                        int i26 = ((438 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart(composer16, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer16, MaterialTheme.$stable).getTitleSmall(), composer16, 6, 0, 65530);
                                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer16, MaterialTheme.$stable).getLabelSmall(), composer16, 0, 0, 65530);
                                        ComposerKt.sourceInformationMarkerEnd(composer16);
                                        ComposerKt.sourceInformationMarkerEnd(composer16);
                                        composer12.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer12);
                                        ComposerKt.sourceInformationMarkerEnd(composer12);
                                        ComposerKt.sourceInformationMarkerEnd(composer12);
                                        mutedText = mutedText2;
                                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                            public final Object invoke(Object obj3, Object obj4) {
                                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                            }
                                        }, composer3, 54), composer3, 12582966, 56);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        composer3.endNode();
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        ComposerKt.sourceInformationMarkerEnd(composer3);
                                        composer3.endReplaceGroup();
                                    }
                                    composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                                    composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash8);
                                    Updater.set-impl(composer11, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
                                    int i27 = (i24 >> 6) & 14;
                                    Composer composer17 = composer12;
                                    ComposerKt.sourceInformationMarkerStart(composer17, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScope rowScope5 = RowScopeInstance.INSTANCE;
                                    int i28 = ((438 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer17, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer17, MaterialTheme.$stable).getTitleSmall(), composer17, 6, 0, 65530);
                                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer17, MaterialTheme.$stable).getLabelSmall(), composer17, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd(composer17);
                                    ComposerKt.sourceInformationMarkerEnd(composer17);
                                    composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    mutedText = mutedText2;
                                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                        public final Object invoke(Object obj3, Object obj4) {
                                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composer3, 54), composer3, 12582966, 56);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endReplaceGroup();
                                }
                                composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                                composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash7);
                                Updater.set-impl(composer10, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                                int i29 = (i21 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                                int i210 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                Arrangement.Horizontal spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically4, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap9 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default4);
                                constructor7 = ComposeUiNode.Companion.getConstructor();
                                int i211 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    function12 = constructor7;
                                    composer3.createNode(function12);
                                } else {
                                    function12 = constructor7;
                                    composer3.useNode();
                                }
                                composer11 = Updater.constructor-impl(composer3);
                                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer11, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer11.getInserting()) {
                                    composer12 = composer3;
                                    if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                    }
                                    Updater.set-impl(composer11, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                                    int i212 = (i211 >> 6) & 14;
                                    Composer composer18 = composer12;
                                    ComposerKt.sourceInformationMarkerStart(composer18, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScope rowScope6 = RowScopeInstance.INSTANCE;
                                    int i213 = ((438 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer18, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer18, MaterialTheme.$stable).getTitleSmall(), composer18, 6, 0, 65530);
                                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer18, MaterialTheme.$stable).getLabelSmall(), composer18, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd(composer18);
                                    ComposerKt.sourceInformationMarkerEnd(composer18);
                                    composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    mutedText = mutedText2;
                                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                        public final Object invoke(Object obj3, Object obj4) {
                                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composer3, 54), composer3, 12582966, 56);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endReplaceGroup();
                                } else {
                                    composer12 = composer3;
                                }
                                composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                                composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash9);
                                Updater.set-impl(composer11, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
                                int i214 = (i211 >> 6) & 14;
                                Composer composer19 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer19, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope7 = RowScopeInstance.INSTANCE;
                                int i215 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer19, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer19, MaterialTheme.$stable).getTitleSmall(), composer19, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer19, MaterialTheme.$stable).getLabelSmall(), composer19, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer19);
                                ComposerKt.sourceInformationMarkerEnd(composer19);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            }
                            TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer15.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer15);
                            ComposerKt.sourceInformationMarkerEnd(composer15);
                            ComposerKt.sourceInformationMarkerEnd(composer15);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function8 = function13;
                        }
                        composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                        composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash6);
                        Updater.set-impl(composer6, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                        int i110 = (i15 >> 6) & 14;
                        Composer composer110 = composer8;
                        ComposerKt.sourceInformationMarkerStart(composer110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope8 = RowScopeInstance.INSTANCE;
                        int i111 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer110, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                        Composer composer111 = composer2;
                        isPrivate2 = isPrivate;
                        $composer2 = $composer3;
                        SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer110, 54), composer110, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                        Function0<Unit> function14 = function9;
                        IconButtonKt.IconButton(function14, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer110, 54), composer110, (($dirty2 >> 21) & 14) | 196656, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer110);
                        ComposerKt.sourceInformationMarkerEnd(composer110);
                        composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12607542, 40);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                        Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontal3, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap10 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default5);
                        constructor5 = ComposeUiNode.Companion.getConstructor();
                        int i112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor5);
                        } else {
                            composer3.useNode();
                        }
                        composer9 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer9, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer9, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer9.getInserting()) {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        } else {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer9, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
                        int i113 = (i112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i216 = ((54 >> 6) & 112) | 6;
                        rowScope = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                        m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                        m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                        if (isPrivate2) {
                            composer3.startReplaceGroup(-587914941);
                            ComposerKt.sourceInformation(composer3, "422@18590L431");
                            m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-587462310);
                            composer3.endReplaceGroup();
                        }
                        m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (recentBookmarks.isEmpty()) {
                            composer3.startReplaceGroup(658884881);
                            ComposerKt.sourceInformation(composer3, "447@19607L3726");
                            Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier5 = Modifier.Companion;
                            measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical3, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer3, modifier5);
                            constructor6 = ComposeUiNode.Companion.getConstructor();
                            int i217 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor6);
                            } else {
                                composer3.useNode();
                            }
                            composer10 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer10.getInserting()) {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                                if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                                }
                                Updater.set-impl(composer10, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
                                int i218 = (i217 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                                int i219 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                                Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                Arrangement.Horizontal spaceBetween4 = Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical centerVertically5 = Alignment.Companion.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(spaceBetween4, centerVertically5, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap11 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default6);
                                constructor7 = ComposeUiNode.Companion.getConstructor();
                                int i2110 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    function12 = constructor7;
                                    composer3.createNode(function12);
                                } else {
                                    function12 = constructor7;
                                    composer3.useNode();
                                }
                                composer11 = Updater.constructor-impl(composer3);
                                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer11, currentCompositionLocalMap11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer11.getInserting()) {
                                    composer12 = composer3;
                                    if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                    }
                                    Updater.set-impl(composer11, modifierMaterializeModifier12, ComposeUiNode.Companion.getSetModifier());
                                    int i2111 = (i2110 >> 6) & 14;
                                    Composer composer112 = composer12;
                                    ComposerKt.sourceInformationMarkerStart(composer112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScope rowScope9 = RowScopeInstance.INSTANCE;
                                    int i2112 = ((438 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer112, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer112, MaterialTheme.$stable).getTitleSmall(), composer112, 6, 0, 65530);
                                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer112, MaterialTheme.$stable).getLabelSmall(), composer112, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd(composer112);
                                    ComposerKt.sourceInformationMarkerEnd(composer112);
                                    composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    mutedText = mutedText2;
                                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                        public final Object invoke(Object obj3, Object obj4) {
                                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composer3, 54), composer3, 12582966, 56);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endReplaceGroup();
                                } else {
                                    composer12 = composer3;
                                }
                                composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                                composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash11);
                                Updater.set-impl(composer11, modifierMaterializeModifier12, ComposeUiNode.Companion.getSetModifier());
                                int i2113 = (i2110 >> 6) & 14;
                                Composer composer113 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer113, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope10 = RowScopeInstance.INSTANCE;
                                int i2114 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer113, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer113, MaterialTheme.$stable).getTitleSmall(), composer113, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer113, MaterialTheme.$stable).getLabelSmall(), composer113, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer113);
                                ComposerKt.sourceInformationMarkerEnd(composer113);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                            }
                            composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                            composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash10);
                            Updater.set-impl(composer10, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
                            int i2115 = (i217 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                            int i2116 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween5 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically6 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(spaceBetween5, centerVertically6, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap12 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default7);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i2117 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
                                int i2118 = (i2117 >> 6) & 14;
                                Composer composer114 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope11 = RowScopeInstance.INSTANCE;
                                int i2119 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer114, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer114, MaterialTheme.$stable).getTitleSmall(), composer114, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer114, MaterialTheme.$stable).getLabelSmall(), composer114, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer114);
                                ComposerKt.sourceInformationMarkerEnd(composer114);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash12);
                            Updater.set-impl(composer11, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
                            int i21110 = (i2117 >> 6) & 14;
                            Composer composer115 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer115, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope12 = RowScopeInstance.INSTANCE;
                            int i21111 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer115, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer115, MaterialTheme.$stable).getTitleSmall(), composer115, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer115, MaterialTheme.$stable).getLabelSmall(), composer115, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer115);
                            ComposerKt.sourceInformationMarkerEnd(composer115);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            mutedText = mutedText2;
                            composer3.startReplaceGroup(662496319);
                            composer3.endReplaceGroup();
                        }
                        TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer111.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer111);
                        ComposerKt.sourceInformationMarkerEnd(composer111);
                        ComposerKt.sourceInformationMarkerEnd(composer111);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function8 = function14;
                    }
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash4);
                    Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i114 = (i9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i115 = ((438 >> 6) & 112) | 6;
                    RowScope rowScope13 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope13, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap13 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default2);
                    constructor3 = ComposeUiNode.Companion.getConstructor();
                    int i116 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function10 = constructor3;
                        composer3.createNode(function10);
                    } else {
                        function10 = constructor3;
                        composer3.useNode();
                    }
                    composer5 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer5.getInserting()) {
                    }
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash13);
                    Updater.set-impl(composer5, modifierMaterializeModifier14, ComposeUiNode.Companion.getSetModifier());
                    int i117 = (i116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                    int i118 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
                    TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                    Alignment.Vertical centerVertically7 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier6 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy9 = RowKt.rowMeasurePolicy(horizontal4, centerVertically7, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap14 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composer3, modifier6);
                    constructor4 = ComposeUiNode.Companion.getConstructor();
                    int i119 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function11 = constructor4;
                        composer3.createNode(function11);
                    } else {
                        function11 = constructor4;
                        composer3.useNode();
                    }
                    composer6 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer6, measurePolicyRowMeasurePolicy9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer6, currentCompositionLocalMap14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer6.getInserting()) {
                        composer7 = composer3;
                        composer8 = composer3;
                        if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                        }
                        Updater.set-impl(composer6, modifierMaterializeModifier15, ComposeUiNode.Companion.getSetModifier());
                        int i1110 = (i119 >> 6) & 14;
                        Composer composer116 = composer8;
                        ComposerKt.sourceInformationMarkerStart(composer116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope14 = RowScopeInstance.INSTANCE;
                        int i1111 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer116, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                        Composer composer117 = composer2;
                        isPrivate2 = isPrivate;
                        $composer2 = $composer3;
                        SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer116, 54), composer116, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                        Function0<Unit> function15 = function9;
                        IconButtonKt.IconButton(function15, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer116, 54), composer116, (($dirty2 >> 21) & 14) | 196656, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer116);
                        ComposerKt.sourceInformationMarkerEnd(composer116);
                        composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12607542, 40);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                        Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy10 = RowKt.rowMeasurePolicy(horizontal5, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap15 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default8);
                        constructor5 = ComposeUiNode.Companion.getConstructor();
                        int i1112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor5);
                        } else {
                            composer3.useNode();
                        }
                        composer9 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer9, measurePolicyRowMeasurePolicy10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer9, currentCompositionLocalMap15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer9.getInserting()) {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        } else {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer9, modifierMaterializeModifier16, ComposeUiNode.Companion.getSetModifier());
                        int i1113 = (i1112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i2120 = ((54 >> 6) & 112) | 6;
                        rowScope = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                        m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                        m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                        if (isPrivate2) {
                            composer3.startReplaceGroup(-587914941);
                            ComposerKt.sourceInformation(composer3, "422@18590L431");
                            m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-587462310);
                            composer3.endReplaceGroup();
                        }
                        m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (recentBookmarks.isEmpty()) {
                            composer3.startReplaceGroup(658884881);
                            ComposerKt.sourceInformation(composer3, "447@19607L3726");
                            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier7 = Modifier.Companion;
                            measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical4, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composer3, modifier7);
                            constructor6 = ComposeUiNode.Companion.getConstructor();
                            int i2121 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor6);
                            } else {
                                composer3.useNode();
                            }
                            composer10 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer10.getInserting()) {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                                if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                                }
                                Updater.set-impl(composer10, modifierMaterializeModifier17, ComposeUiNode.Companion.getSetModifier());
                                int i21112 = (i2121 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                                int i21113 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                                Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                Arrangement.Horizontal spaceBetween6 = Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical centerVertically8 = Alignment.Companion.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy11 = RowKt.rowMeasurePolicy(spaceBetween6, centerVertically8, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap16 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default9);
                                constructor7 = ComposeUiNode.Companion.getConstructor();
                                int i21114 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    function12 = constructor7;
                                    composer3.createNode(function12);
                                } else {
                                    function12 = constructor7;
                                    composer3.useNode();
                                }
                                composer11 = Updater.constructor-impl(composer3);
                                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy11, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer11, currentCompositionLocalMap16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer11.getInserting()) {
                                    composer12 = composer3;
                                    if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                    }
                                    Updater.set-impl(composer11, modifierMaterializeModifier18, ComposeUiNode.Companion.getSetModifier());
                                    int i21115 = (i21114 >> 6) & 14;
                                    Composer composer118 = composer12;
                                    ComposerKt.sourceInformationMarkerStart(composer118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScope rowScope15 = RowScopeInstance.INSTANCE;
                                    int i21116 = ((438 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer118, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer118, MaterialTheme.$stable).getTitleSmall(), composer118, 6, 0, 65530);
                                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer118, MaterialTheme.$stable).getLabelSmall(), composer118, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd(composer118);
                                    ComposerKt.sourceInformationMarkerEnd(composer118);
                                    composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    mutedText = mutedText2;
                                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                        public final Object invoke(Object obj3, Object obj4) {
                                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composer3, 54), composer3, 12582966, 56);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endReplaceGroup();
                                } else {
                                    composer12 = composer3;
                                }
                                composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                                composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash16);
                                Updater.set-impl(composer11, modifierMaterializeModifier18, ComposeUiNode.Companion.getSetModifier());
                                int i21117 = (i21114 >> 6) & 14;
                                Composer composer119 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer119, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope16 = RowScopeInstance.INSTANCE;
                                int i21118 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer119, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer119, MaterialTheme.$stable).getTitleSmall(), composer119, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer119, MaterialTheme.$stable).getLabelSmall(), composer119, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer119);
                                ComposerKt.sourceInformationMarkerEnd(composer119);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                            }
                            composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                            composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash15);
                            Updater.set-impl(composer10, modifierMaterializeModifier17, ComposeUiNode.Companion.getSetModifier());
                            int i21119 = (i2121 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                            int i211110 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween7 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically9 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy12 = RowKt.rowMeasurePolicy(spaceBetween7, centerVertically9, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap17 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default10);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i211111 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy12, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier19, ComposeUiNode.Companion.getSetModifier());
                                int i211112 = (i211111 >> 6) & 14;
                                Composer composer1110 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer1110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope17 = RowScopeInstance.INSTANCE;
                                int i211113 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer1110, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1110, MaterialTheme.$stable).getTitleSmall(), composer1110, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1110, MaterialTheme.$stable).getLabelSmall(), composer1110, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer1110);
                                ComposerKt.sourceInformationMarkerEnd(composer1110);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash17);
                            Updater.set-impl(composer11, modifierMaterializeModifier19, ComposeUiNode.Companion.getSetModifier());
                            int i211114 = (i211111 >> 6) & 14;
                            Composer composer1111 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer1111, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope18 = RowScopeInstance.INSTANCE;
                            int i211115 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer1111, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111, MaterialTheme.$stable).getTitleSmall(), composer1111, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111, MaterialTheme.$stable).getLabelSmall(), composer1111, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer1111);
                            ComposerKt.sourceInformationMarkerEnd(composer1111);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            mutedText = mutedText2;
                            composer3.startReplaceGroup(662496319);
                            composer3.endReplaceGroup();
                        }
                        TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer117.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer117);
                        ComposerKt.sourceInformationMarkerEnd(composer117);
                        ComposerKt.sourceInformationMarkerEnd(composer117);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function8 = function15;
                    } else {
                        composer7 = composer3;
                        composer8 = composer3;
                    }
                    composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                    composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash14);
                    Updater.set-impl(composer6, modifierMaterializeModifier15, ComposeUiNode.Companion.getSetModifier());
                    int i1114 = (i119 >> 6) & 14;
                    Composer composer1112 = composer8;
                    ComposerKt.sourceInformationMarkerStart(composer1112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope19 = RowScopeInstance.INSTANCE;
                    int i1115 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer1112, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                    Composer composer1113 = composer2;
                    isPrivate2 = isPrivate;
                    $composer2 = $composer3;
                    SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer1112, 54), composer1112, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                    Function0<Unit> function16 = function9;
                    IconButtonKt.IconButton(function16, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer1112, 54), composer1112, (($dirty2 >> 21) & 14) | 196656, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer1112);
                    ComposerKt.sourceInformationMarkerEnd(composer1112);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12607542, 40);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i8 & 14) | 1600512, 18);
                    Modifier modifierFillMaxWidth$default11 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontal6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy13 = RowKt.rowMeasurePolicy(horizontal6, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap18 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    int i1116 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor5);
                    } else {
                        composer3.useNode();
                    }
                    composer9 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer9, measurePolicyRowMeasurePolicy13, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer9, currentCompositionLocalMap18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer9.getInserting()) {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    } else {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer9, modifierMaterializeModifier110, ComposeUiNode.Companion.getSetModifier());
                    int i1117 = (i1116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2122 = ((54 >> 6) & 112) | 6;
                    rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                    m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                    m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                    if (isPrivate2) {
                        composer3.startReplaceGroup(-587914941);
                        ComposerKt.sourceInformation(composer3, "422@18590L431");
                        m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-587462310);
                        composer3.endReplaceGroup();
                    }
                    m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (recentBookmarks.isEmpty()) {
                        composer3.startReplaceGroup(658884881);
                        ComposerKt.sourceInformation(composer3, "447@19607L3726");
                        Arrangement.Vertical vertical5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier8 = Modifier.Companion;
                        measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical5, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composer3, modifier8);
                        constructor6 = ComposeUiNode.Companion.getConstructor();
                        int i2123 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor6);
                        } else {
                            composer3.useNode();
                        }
                        composer10 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer10.getInserting()) {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                            if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                            }
                            Updater.set-impl(composer10, modifierMaterializeModifier111, ComposeUiNode.Companion.getSetModifier());
                            int i211116 = (i2123 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                            int i211117 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default12 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween8 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically10 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy14 = RowKt.rowMeasurePolicy(spaceBetween8, centerVertically10, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap19 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default12);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i211118 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy14, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier112, ComposeUiNode.Companion.getSetModifier());
                                int i211119 = (i211118 >> 6) & 14;
                                Composer composer1114 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer1114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope110 = RowScopeInstance.INSTANCE;
                                int i2111110 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer1114, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1114, MaterialTheme.$stable).getTitleSmall(), composer1114, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1114, MaterialTheme.$stable).getLabelSmall(), composer1114, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer1114);
                                ComposerKt.sourceInformationMarkerEnd(composer1114);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash19);
                            Updater.set-impl(composer11, modifierMaterializeModifier112, ComposeUiNode.Companion.getSetModifier());
                            int i2111111 = (i211118 >> 6) & 14;
                            Composer composer1115 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer1115, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope111 = RowScopeInstance.INSTANCE;
                            int i2111112 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer1115, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1115, MaterialTheme.$stable).getTitleSmall(), composer1115, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1115, MaterialTheme.$stable).getLabelSmall(), composer1115, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer1115);
                            ComposerKt.sourceInformationMarkerEnd(composer1115);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                        }
                        composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                        composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash18);
                        Updater.set-impl(composer10, modifierMaterializeModifier111, ComposeUiNode.Companion.getSetModifier());
                        int i2111113 = (i2123 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                        int i2111114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default13 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween9 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically11 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy15 = RowKt.rowMeasurePolicy(spaceBetween9, centerVertically11, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap110 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default13);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i2111115 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy15, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier113, ComposeUiNode.Companion.getSetModifier());
                            int i2111116 = (i2111115 >> 6) & 14;
                            Composer composer1116 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer1116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope112 = RowScopeInstance.INSTANCE;
                            int i2111117 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer1116, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1116, MaterialTheme.$stable).getTitleSmall(), composer1116, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1116, MaterialTheme.$stable).getLabelSmall(), composer1116, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer1116);
                            ComposerKt.sourceInformationMarkerEnd(composer1116);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash110);
                        Updater.set-impl(composer11, modifierMaterializeModifier113, ComposeUiNode.Companion.getSetModifier());
                        int i2111118 = (i2111115 >> 6) & 14;
                        Composer composer1117 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer1117, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope113 = RowScopeInstance.INSTANCE;
                        int i2111119 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1117, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1117, MaterialTheme.$stable).getTitleSmall(), composer1117, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1117, MaterialTheme.$stable).getLabelSmall(), composer1117, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer1117);
                        ComposerKt.sourceInformationMarkerEnd(composer1117);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        mutedText = mutedText2;
                        composer3.startReplaceGroup(662496319);
                        composer3.endReplaceGroup();
                    }
                    TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer1113.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer1113);
                    ComposerKt.sourceInformationMarkerEnd(composer1113);
                    ComposerKt.sourceInformationMarkerEnd(composer1113);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function16;
                }
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i30 = (i6 >> 6) & 14;
                composer3 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i31 = ((48 >> 6) & 112) | 6;
                ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 646750459, "C157@6952L2963,235@10281L3790,227@9968L4103,323@14325L1745,319@14127L1943,369@16308L1219,365@16113L1414,397@17581L1877,520@23498L10,518@23361L300:RabbitHome.kt#pw7u79");
                Modifier modifierFillMaxWidth$default14 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal spaceBetween10 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically12 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween10, centerVertically12, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier20 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default14);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i32 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor2);
                } else {
                    composer3.useNode();
                }
                composer4 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash20 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer4.getInserting()) {
                    compositionLocalMap = currentCompositionLocalMap;
                    measurePolicy2 = measurePolicyRowMeasurePolicy;
                    if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer4, modifierMaterializeModifier20, ComposeUiNode.Companion.getSetModifier());
                    int i1118 = (i32 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1119 = ((438 >> 6) & 112) | 6;
                    RowScope rowScope114 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
                    Modifier modifierWeight$default3 = RowScope.weight$default(rowScope114, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap111 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default3);
                    constructor3 = ComposeUiNode.Companion.getConstructor();
                    int i1120 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function10 = constructor3;
                        composer3.createNode(function10);
                    } else {
                        function10 = constructor3;
                        composer3.useNode();
                    }
                    composer5 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer5.getInserting()) {
                    }
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash111);
                    Updater.set-impl(composer5, modifierMaterializeModifier114, ComposeUiNode.Companion.getSetModifier());
                    int i1121 = (i1120 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                    int i1122 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
                    TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                    Alignment.Vertical centerVertically13 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier9 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy16 = RowKt.rowMeasurePolicy(horizontal7, centerVertically13, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap112 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier115 = ComposedModifierKt.materializeModifier(composer3, modifier9);
                    constructor4 = ComposeUiNode.Companion.getConstructor();
                    int i1123 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function11 = constructor4;
                        composer3.createNode(function11);
                    } else {
                        function11 = constructor4;
                        composer3.useNode();
                    }
                    composer6 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer6, measurePolicyRowMeasurePolicy16, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer6, currentCompositionLocalMap112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer6.getInserting()) {
                        composer7 = composer3;
                        composer8 = composer3;
                        if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                        }
                        Updater.set-impl(composer6, modifierMaterializeModifier115, ComposeUiNode.Companion.getSetModifier());
                        int i11110 = (i1123 >> 6) & 14;
                        Composer composer1118 = composer8;
                        ComposerKt.sourceInformationMarkerStart(composer1118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope115 = RowScopeInstance.INSTANCE;
                        int i11111 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1118, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                        Composer composer1119 = composer2;
                        isPrivate2 = isPrivate;
                        $composer2 = $composer3;
                        SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer1118, 54), composer1118, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                        Function0<Unit> function17 = function9;
                        IconButtonKt.IconButton(function17, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer1118, 54), composer1118, (($dirty2 >> 21) & 14) | 196656, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer1118);
                        ComposerKt.sourceInformationMarkerEnd(composer1118);
                        composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12607542, 40);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                        Modifier modifierFillMaxWidth$default15 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontal8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy17 = RowKt.rowMeasurePolicy(horizontal8, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap113 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier116 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default15);
                        constructor5 = ComposeUiNode.Companion.getConstructor();
                        int i11112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor5);
                        } else {
                            composer3.useNode();
                        }
                        composer9 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer9, measurePolicyRowMeasurePolicy17, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer9, currentCompositionLocalMap113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer9.getInserting()) {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        } else {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer9, modifierMaterializeModifier116, ComposeUiNode.Companion.getSetModifier());
                        int i11113 = (i11112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i2124 = ((54 >> 6) & 112) | 6;
                        rowScope = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                        m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                        m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                        if (isPrivate2) {
                            composer3.startReplaceGroup(-587914941);
                            ComposerKt.sourceInformation(composer3, "422@18590L431");
                            m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-587462310);
                            composer3.endReplaceGroup();
                        }
                        m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (recentBookmarks.isEmpty()) {
                            composer3.startReplaceGroup(658884881);
                            ComposerKt.sourceInformation(composer3, "447@19607L3726");
                            Arrangement.Vertical vertical6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier10 = Modifier.Companion;
                            measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical6, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier117 = ComposedModifierKt.materializeModifier(composer3, modifier10);
                            constructor6 = ComposeUiNode.Companion.getConstructor();
                            int i2125 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor6);
                            } else {
                                composer3.useNode();
                            }
                            composer10 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer10.getInserting()) {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                                if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                                }
                                Updater.set-impl(composer10, modifierMaterializeModifier117, ComposeUiNode.Companion.getSetModifier());
                                int i21111110 = (i2125 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                                int i21111111 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                                Modifier modifierFillMaxWidth$default16 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                Arrangement.Horizontal spaceBetween11 = Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical centerVertically14 = Alignment.Companion.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy18 = RowKt.rowMeasurePolicy(spaceBetween11, centerVertically14, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap114 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier118 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default16);
                                constructor7 = ComposeUiNode.Companion.getConstructor();
                                int i21111112 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    function12 = constructor7;
                                    composer3.createNode(function12);
                                } else {
                                    function12 = constructor7;
                                    composer3.useNode();
                                }
                                composer11 = Updater.constructor-impl(composer3);
                                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy18, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer11, currentCompositionLocalMap114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer11.getInserting()) {
                                    composer12 = composer3;
                                    if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                    }
                                    Updater.set-impl(composer11, modifierMaterializeModifier118, ComposeUiNode.Companion.getSetModifier());
                                    int i21111113 = (i21111112 >> 6) & 14;
                                    Composer composer11110 = composer12;
                                    ComposerKt.sourceInformationMarkerStart(composer11110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScope rowScope116 = RowScopeInstance.INSTANCE;
                                    int i21111114 = ((438 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer11110, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11110, MaterialTheme.$stable).getTitleSmall(), composer11110, 6, 0, 65530);
                                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11110, MaterialTheme.$stable).getLabelSmall(), composer11110, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd(composer11110);
                                    ComposerKt.sourceInformationMarkerEnd(composer11110);
                                    composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    mutedText = mutedText2;
                                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                        public final Object invoke(Object obj3, Object obj4) {
                                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composer3, 54), composer3, 12582966, 56);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endReplaceGroup();
                                } else {
                                    composer12 = composer3;
                                }
                                composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                                composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash114);
                                Updater.set-impl(composer11, modifierMaterializeModifier118, ComposeUiNode.Companion.getSetModifier());
                                int i21111115 = (i21111112 >> 6) & 14;
                                Composer composer11111 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer11111, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope117 = RowScopeInstance.INSTANCE;
                                int i21111116 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer11111, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111, MaterialTheme.$stable).getTitleSmall(), composer11111, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111, MaterialTheme.$stable).getLabelSmall(), composer11111, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer11111);
                                ComposerKt.sourceInformationMarkerEnd(composer11111);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                            }
                            composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                            composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash113);
                            Updater.set-impl(composer10, modifierMaterializeModifier117, ComposeUiNode.Companion.getSetModifier());
                            int i21111117 = (i2125 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                            int i21111118 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default17 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween12 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically15 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy19 = RowKt.rowMeasurePolicy(spaceBetween12, centerVertically15, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap115 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier119 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default17);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i21111119 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy19, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier119, ComposeUiNode.Companion.getSetModifier());
                                int i211111110 = (i21111119 >> 6) & 14;
                                Composer composer11112 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer11112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope118 = RowScopeInstance.INSTANCE;
                                int i211111111 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer11112, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11112, MaterialTheme.$stable).getTitleSmall(), composer11112, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11112, MaterialTheme.$stable).getLabelSmall(), composer11112, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer11112);
                                ComposerKt.sourceInformationMarkerEnd(composer11112);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash115);
                            Updater.set-impl(composer11, modifierMaterializeModifier119, ComposeUiNode.Companion.getSetModifier());
                            int i211111112 = (i21111119 >> 6) & 14;
                            Composer composer11113 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11113, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope119 = RowScopeInstance.INSTANCE;
                            int i211111113 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11113, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11113, MaterialTheme.$stable).getTitleSmall(), composer11113, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11113, MaterialTheme.$stable).getLabelSmall(), composer11113, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11113);
                            ComposerKt.sourceInformationMarkerEnd(composer11113);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            mutedText = mutedText2;
                            composer3.startReplaceGroup(662496319);
                            composer3.endReplaceGroup();
                        }
                        TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer1119.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer1119);
                        ComposerKt.sourceInformationMarkerEnd(composer1119);
                        ComposerKt.sourceInformationMarkerEnd(composer1119);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function8 = function17;
                    } else {
                        composer7 = composer3;
                        composer8 = composer3;
                    }
                    composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                    composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash112);
                    Updater.set-impl(composer6, modifierMaterializeModifier115, ComposeUiNode.Companion.getSetModifier());
                    int i11114 = (i1123 >> 6) & 14;
                    Composer composer11114 = composer8;
                    ComposerKt.sourceInformationMarkerStart(composer11114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope1110 = RowScopeInstance.INSTANCE;
                    int i11115 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11114, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                    Composer composer11115 = composer2;
                    isPrivate2 = isPrivate;
                    $composer2 = $composer3;
                    SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer11114, 54), composer11114, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                    Function0<Unit> function18 = function9;
                    IconButtonKt.IconButton(function18, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer11114, 54), composer11114, (($dirty2 >> 21) & 14) | 196656, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer11114);
                    ComposerKt.sourceInformationMarkerEnd(composer11114);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12607542, 40);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                    Modifier modifierFillMaxWidth$default18 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontal9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy110 = RowKt.rowMeasurePolicy(horizontal9, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap116 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default18);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    int i11116 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor5);
                    } else {
                        composer3.useNode();
                    }
                    composer9 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer9, measurePolicyRowMeasurePolicy110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer9, currentCompositionLocalMap116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer9.getInserting()) {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    } else {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer9, modifierMaterializeModifier1110, ComposeUiNode.Companion.getSetModifier());
                    int i11117 = (i11116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2126 = ((54 >> 6) & 112) | 6;
                    rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                    m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                    m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                    if (isPrivate2) {
                        composer3.startReplaceGroup(-587914941);
                        ComposerKt.sourceInformation(composer3, "422@18590L431");
                        m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-587462310);
                        composer3.endReplaceGroup();
                    }
                    m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (recentBookmarks.isEmpty()) {
                        composer3.startReplaceGroup(658884881);
                        ComposerKt.sourceInformation(composer3, "447@19607L3726");
                        Arrangement.Vertical vertical7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier11 = Modifier.Companion;
                        measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical7, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111 = ComposedModifierKt.materializeModifier(composer3, modifier11);
                        constructor6 = ComposeUiNode.Companion.getConstructor();
                        int i2127 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor6);
                        } else {
                            composer3.useNode();
                        }
                        composer10 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer10.getInserting()) {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                            if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                            }
                            Updater.set-impl(composer10, modifierMaterializeModifier1111, ComposeUiNode.Companion.getSetModifier());
                            int i211111114 = (i2127 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
                            int i211111115 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default19 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween13 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically16 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy111 = RowKt.rowMeasurePolicy(spaceBetween13, centerVertically16, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap117 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default19);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i211111116 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy111, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier1112, ComposeUiNode.Companion.getSetModifier());
                                int i211111117 = (i211111116 >> 6) & 14;
                                Composer composer11116 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer11116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope1111 = RowScopeInstance.INSTANCE;
                                int i211111118 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer11116, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11116, MaterialTheme.$stable).getTitleSmall(), composer11116, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11116, MaterialTheme.$stable).getLabelSmall(), composer11116, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer11116);
                                ComposerKt.sourceInformationMarkerEnd(composer11116);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash117);
                            Updater.set-impl(composer11, modifierMaterializeModifier1112, ComposeUiNode.Companion.getSetModifier());
                            int i211111119 = (i211111116 >> 6) & 14;
                            Composer composer11117 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11117, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope1112 = RowScopeInstance.INSTANCE;
                            int i2111111110 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11117, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11117, MaterialTheme.$stable).getTitleSmall(), composer11117, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11117, MaterialTheme.$stable).getLabelSmall(), composer11117, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11117);
                            ComposerKt.sourceInformationMarkerEnd(composer11117);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                        }
                        composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                        composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash116);
                        Updater.set-impl(composer10, modifierMaterializeModifier1111, ComposeUiNode.Companion.getSetModifier());
                        int i2111111111 = (i2127 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope17 = ColumnScopeInstance.INSTANCE;
                        int i2111111112 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween14 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically17 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy112 = RowKt.rowMeasurePolicy(spaceBetween14, centerVertically17, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap118 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default110);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i2111111113 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy112, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier1113, ComposeUiNode.Companion.getSetModifier());
                            int i2111111114 = (i2111111113 >> 6) & 14;
                            Composer composer11118 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope1113 = RowScopeInstance.INSTANCE;
                            int i2111111115 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11118, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11118, MaterialTheme.$stable).getTitleSmall(), composer11118, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11118, MaterialTheme.$stable).getLabelSmall(), composer11118, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11118);
                            ComposerKt.sourceInformationMarkerEnd(composer11118);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash118);
                        Updater.set-impl(composer11, modifierMaterializeModifier1113, ComposeUiNode.Companion.getSetModifier());
                        int i2111111116 = (i2111111113 >> 6) & 14;
                        Composer composer11119 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer11119, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope1114 = RowScopeInstance.INSTANCE;
                        int i2111111117 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11119, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11119, MaterialTheme.$stable).getTitleSmall(), composer11119, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11119, MaterialTheme.$stable).getLabelSmall(), composer11119, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer11119);
                        ComposerKt.sourceInformationMarkerEnd(composer11119);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        mutedText = mutedText2;
                        composer3.startReplaceGroup(662496319);
                        composer3.endReplaceGroup();
                    }
                    TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer11115.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer11115);
                    ComposerKt.sourceInformationMarkerEnd(composer11115);
                    ComposerKt.sourceInformationMarkerEnd(composer11115);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function18;
                } else {
                    compositionLocalMap = currentCompositionLocalMap;
                    measurePolicy2 = measurePolicyRowMeasurePolicy;
                }
                composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash20);
                Updater.set-impl(composer4, modifierMaterializeModifier20, ComposeUiNode.Companion.getSetModifier());
                int i11118 = (i32 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11119 = ((438 >> 6) & 112) | 6;
                RowScope rowScope1115 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
                Modifier modifierWeight$default4 = RowScope.weight$default(rowScope1115, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap119 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1114 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default4);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                int i1124 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function10 = constructor3;
                    composer3.createNode(function10);
                } else {
                    function10 = constructor3;
                    composer3.useNode();
                }
                composer5 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer5.getInserting()) {
                }
                composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash119);
                Updater.set-impl(composer5, modifierMaterializeModifier1114, ComposeUiNode.Companion.getSetModifier());
                int i1125 = (i1124 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope18 = ColumnScopeInstance.INSTANCE;
                int i1126 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
                TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
                TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                Alignment.Vertical centerVertically18 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier12 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy113 = RowKt.rowMeasurePolicy(horizontal10, centerVertically18, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap1110 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1115 = ComposedModifierKt.materializeModifier(composer3, modifier12);
                constructor4 = ComposeUiNode.Companion.getConstructor();
                int i1127 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function11 = constructor4;
                    composer3.createNode(function11);
                } else {
                    function11 = constructor4;
                    composer3.useNode();
                }
                composer6 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer6, measurePolicyRowMeasurePolicy113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash1110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer6.getInserting()) {
                    composer7 = composer3;
                    composer8 = composer3;
                    if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                    }
                    Updater.set-impl(composer6, modifierMaterializeModifier1115, ComposeUiNode.Companion.getSetModifier());
                    int i111110 = (i1127 >> 6) & 14;
                    Composer composer111110 = composer8;
                    ComposerKt.sourceInformationMarkerStart(composer111110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope1116 = RowScopeInstance.INSTANCE;
                    int i111111 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer111110, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                    Composer composer111111 = composer2;
                    isPrivate2 = isPrivate;
                    $composer2 = $composer3;
                    SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer111110, 54), composer111110, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                    Function0<Unit> function19 = function9;
                    IconButtonKt.IconButton(function19, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer111110, 54), composer111110, (($dirty2 >> 21) & 14) | 196656, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer111110);
                    ComposerKt.sourceInformationMarkerEnd(composer111110);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12607542, 40);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                    Modifier modifierFillMaxWidth$default111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontal11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy114 = RowKt.rowMeasurePolicy(horizontal11, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1111 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1116 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default111);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    int i111112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor5);
                    } else {
                        composer3.useNode();
                    }
                    composer9 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer9, measurePolicyRowMeasurePolicy114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer9, currentCompositionLocalMap1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer9.getInserting()) {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    } else {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer9, modifierMaterializeModifier1116, ComposeUiNode.Companion.getSetModifier());
                    int i111113 = (i111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2128 = ((54 >> 6) & 112) | 6;
                    rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                    m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                    m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                    if (isPrivate2) {
                        composer3.startReplaceGroup(-587914941);
                        ComposerKt.sourceInformation(composer3, "422@18590L431");
                        m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-587462310);
                        composer3.endReplaceGroup();
                    }
                    m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (recentBookmarks.isEmpty()) {
                        composer3.startReplaceGroup(658884881);
                        ComposerKt.sourceInformation(composer3, "447@19607L3726");
                        Arrangement.Vertical vertical8 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier13 = Modifier.Companion;
                        measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical8, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1117 = ComposedModifierKt.materializeModifier(composer3, modifier13);
                        constructor6 = ComposeUiNode.Companion.getConstructor();
                        int i2129 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor6);
                        } else {
                            composer3.useNode();
                        }
                        composer10 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash1111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer10.getInserting()) {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                            if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                            }
                            Updater.set-impl(composer10, modifierMaterializeModifier1117, ComposeUiNode.Companion.getSetModifier());
                            int i2111111118 = (i2129 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope19 = ColumnScopeInstance.INSTANCE;
                            int i2111111119 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default112 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween15 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically19 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy115 = RowKt.rowMeasurePolicy(spaceBetween15, centerVertically19, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap1112 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1118 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default112);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i21111111110 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy115, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash1112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier1118, ComposeUiNode.Companion.getSetModifier());
                                int i21111111111 = (i21111111110 >> 6) & 14;
                                Composer composer111112 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer111112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope1117 = RowScopeInstance.INSTANCE;
                                int i21111111112 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer111112, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111112, MaterialTheme.$stable).getTitleSmall(), composer111112, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111112, MaterialTheme.$stable).getLabelSmall(), composer111112, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer111112);
                                ComposerKt.sourceInformationMarkerEnd(composer111112);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1112);
                            Updater.set-impl(composer11, modifierMaterializeModifier1118, ComposeUiNode.Companion.getSetModifier());
                            int i21111111113 = (i21111111110 >> 6) & 14;
                            Composer composer111113 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer111113, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope1118 = RowScopeInstance.INSTANCE;
                            int i21111111114 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer111113, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111113, MaterialTheme.$stable).getTitleSmall(), composer111113, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111113, MaterialTheme.$stable).getLabelSmall(), composer111113, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer111113);
                            ComposerKt.sourceInformationMarkerEnd(composer111113);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                        }
                        composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                        composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash1111);
                        Updater.set-impl(composer10, modifierMaterializeModifier1117, ComposeUiNode.Companion.getSetModifier());
                        int i21111111115 = (i2129 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope110 = ColumnScopeInstance.INSTANCE;
                        int i21111111116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween16 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically110 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy116 = RowKt.rowMeasurePolicy(spaceBetween16, centerVertically110, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1113 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1119 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default113);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i21111111117 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy116, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash1113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier1119, ComposeUiNode.Companion.getSetModifier());
                            int i21111111118 = (i21111111117 >> 6) & 14;
                            Composer composer111114 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer111114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope1119 = RowScopeInstance.INSTANCE;
                            int i21111111119 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer111114, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111114, MaterialTheme.$stable).getTitleSmall(), composer111114, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111114, MaterialTheme.$stable).getLabelSmall(), composer111114, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer111114);
                            ComposerKt.sourceInformationMarkerEnd(composer111114);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1113);
                        Updater.set-impl(composer11, modifierMaterializeModifier1119, ComposeUiNode.Companion.getSetModifier());
                        int i211111111110 = (i21111111117 >> 6) & 14;
                        Composer composer111115 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer111115, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope11110 = RowScopeInstance.INSTANCE;
                        int i211111111111 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer111115, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111115, MaterialTheme.$stable).getTitleSmall(), composer111115, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111115, MaterialTheme.$stable).getLabelSmall(), composer111115, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer111115);
                        ComposerKt.sourceInformationMarkerEnd(composer111115);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        mutedText = mutedText2;
                        composer3.startReplaceGroup(662496319);
                        composer3.endReplaceGroup();
                    }
                    TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer111111.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer111111);
                    ComposerKt.sourceInformationMarkerEnd(composer111111);
                    ComposerKt.sourceInformationMarkerEnd(composer111111);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function19;
                } else {
                    composer7 = composer3;
                    composer8 = composer3;
                }
                composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash1110);
                Updater.set-impl(composer6, modifierMaterializeModifier1115, ComposeUiNode.Companion.getSetModifier());
                int i111114 = (i1127 >> 6) & 14;
                Composer composer111116 = composer8;
                ComposerKt.sourceInformationMarkerStart(composer111116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope11111 = RowScopeInstance.INSTANCE;
                int i111115 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer111116, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                Composer composer111117 = composer2;
                isPrivate2 = isPrivate;
                $composer2 = $composer3;
                SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer111116, 54), composer111116, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                Function0<Unit> function110 = function9;
                IconButtonKt.IconButton(function110, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer111116, 54), composer111116, (($dirty2 >> 21) & 14) | 196656, 28);
                ComposerKt.sourceInformationMarkerEnd(composer111116);
                ComposerKt.sourceInformationMarkerEnd(composer111116);
                composer8.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer3, 54), composer3, 12607542, 40);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope12, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i31 & 14) | 1600512, 18);
                Modifier modifierFillMaxWidth$default114 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontal12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy117 = RowKt.rowMeasurePolicy(horizontal12, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap1114 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default114);
                constructor5 = ComposeUiNode.Companion.getConstructor();
                int i111116 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor5);
                } else {
                    composer3.useNode();
                }
                composer9 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer9, measurePolicyRowMeasurePolicy117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer9, currentCompositionLocalMap1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer9.getInserting()) {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                } else {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                }
                Updater.set-impl(composer9, modifierMaterializeModifier11110, ComposeUiNode.Companion.getSetModifier());
                int i111117 = (i111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i21210 = ((54 >> 6) & 112) | 6;
                rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                if (isPrivate2) {
                    composer3.startReplaceGroup(-587914941);
                    ComposerKt.sourceInformation(composer3, "422@18590L431");
                    m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-587462310);
                    composer3.endReplaceGroup();
                }
                m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (recentBookmarks.isEmpty()) {
                    composer3.startReplaceGroup(658884881);
                    ComposerKt.sourceInformation(composer3, "447@19607L3726");
                    Arrangement.Vertical vertical9 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier14 = Modifier.Companion;
                    measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical9, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111 = ComposedModifierKt.materializeModifier(composer3, modifier14);
                    constructor6 = ComposeUiNode.Companion.getConstructor();
                    int i21211 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor6);
                    } else {
                        composer3.useNode();
                    }
                    composer10 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer10.getInserting()) {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                        if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                        }
                        Updater.set-impl(composer10, modifierMaterializeModifier11111, ComposeUiNode.Companion.getSetModifier());
                        int i211111111112 = (i21211 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope111 = ColumnScopeInstance.INSTANCE;
                        int i211111111113 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default115 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween17 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically111 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy118 = RowKt.rowMeasurePolicy(spaceBetween17, centerVertically111, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1115 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default115);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i211111111114 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy118, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash1115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier11112, ComposeUiNode.Companion.getSetModifier());
                            int i211111111115 = (i211111111114 >> 6) & 14;
                            Composer composer111118 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer111118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope11112 = RowScopeInstance.INSTANCE;
                            int i211111111116 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer111118, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111118, MaterialTheme.$stable).getTitleSmall(), composer111118, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111118, MaterialTheme.$stable).getLabelSmall(), composer111118, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer111118);
                            ComposerKt.sourceInformationMarkerEnd(composer111118);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1115);
                        Updater.set-impl(composer11, modifierMaterializeModifier11112, ComposeUiNode.Companion.getSetModifier());
                        int i211111111117 = (i211111111114 >> 6) & 14;
                        Composer composer111119 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer111119, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope11113 = RowScopeInstance.INSTANCE;
                        int i211111111118 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer111119, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111119, MaterialTheme.$stable).getTitleSmall(), composer111119, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111119, MaterialTheme.$stable).getLabelSmall(), composer111119, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer111119);
                        ComposerKt.sourceInformationMarkerEnd(composer111119);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                    }
                    composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                    composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash1114);
                    Updater.set-impl(composer10, modifierMaterializeModifier11111, ComposeUiNode.Companion.getSetModifier());
                    int i211111111119 = (i21211 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope112 = ColumnScopeInstance.INSTANCE;
                    int i2111111111110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                    Modifier modifierFillMaxWidth$default116 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal spaceBetween18 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically112 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy119 = RowKt.rowMeasurePolicy(spaceBetween18, centerVertically112, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1116 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default116);
                    constructor7 = ComposeUiNode.Companion.getConstructor();
                    int i2111111111111 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function12 = constructor7;
                        composer3.createNode(function12);
                    } else {
                        function12 = constructor7;
                        composer3.useNode();
                    }
                    composer11 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer11, measurePolicyRowMeasurePolicy119, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer11, currentCompositionLocalMap1116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer11.getInserting()) {
                        composer12 = composer3;
                        if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                        }
                        Updater.set-impl(composer11, modifierMaterializeModifier11113, ComposeUiNode.Companion.getSetModifier());
                        int i2111111111112 = (i2111111111111 >> 6) & 14;
                        Composer composer1111110 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer1111110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope11114 = RowScopeInstance.INSTANCE;
                        int i2111111111113 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1111110, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111110, MaterialTheme.$stable).getTitleSmall(), composer1111110, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111110, MaterialTheme.$stable).getLabelSmall(), composer1111110, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer1111110);
                        ComposerKt.sourceInformationMarkerEnd(composer1111110);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        composer12 = composer3;
                    }
                    composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                    composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1116);
                    Updater.set-impl(composer11, modifierMaterializeModifier11113, ComposeUiNode.Companion.getSetModifier());
                    int i2111111111114 = (i2111111111111 >> 6) & 14;
                    Composer composer1111111 = composer12;
                    ComposerKt.sourceInformationMarkerStart(composer1111111, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope11115 = RowScopeInstance.INSTANCE;
                    int i2111111111115 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer1111111, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111, MaterialTheme.$stable).getTitleSmall(), composer1111111, 6, 0, 65530);
                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111, MaterialTheme.$stable).getLabelSmall(), composer1111111, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer1111111);
                    ComposerKt.sourceInformationMarkerEnd(composer1111111);
                    composer12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    mutedText = mutedText2;
                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12582966, 56);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    mutedText = mutedText2;
                    composer3.startReplaceGroup(662496319);
                    composer3.endReplaceGroup();
                }
                TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer111117.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer111117);
                ComposerKt.sourceInformationMarkerEnd(composer111117);
                ComposerKt.sourceInformationMarkerEnd(composer111117);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function110;
            }
            composer13.updateRememberedValue(Integer.valueOf(iHashCode8));
            composer13.apply(Integer.valueOf(iHashCode8), setCompositeKeyHash2);
            Updater.set-impl(composer13, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i33 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i34 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -538945621, "C149@6616L17055:RabbitHome.kt#pw7u79");
            Modifier modifier15 = PaddingKt.padding-VpY3zN4(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), scrollState, false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(20));
            Arrangement.Vertical vertical10 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical10, Alignment.Companion.getStart(), $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap20 = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier21 = ComposedModifierKt.materializeModifier($composer3, modifier15);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i35 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            composer = Updater.constructor-impl($composer3);
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap20, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash21 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                composer2 = $composer3;
                measurePolicy = measurePolicyColumnMeasurePolicy;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier21, ComposeUiNode.Companion.getSetModifier());
                int i36 = (i35 >> 6) & 14;
                composer3 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i37 = ((48 >> 6) & 112) | 6;
                ColumnScope columnScope113 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 646750459, "C157@6952L2963,235@10281L3790,227@9968L4103,323@14325L1745,319@14127L1943,369@16308L1219,365@16113L1414,397@17581L1877,520@23498L10,518@23361L300:RabbitHome.kt#pw7u79");
                Modifier modifierFillMaxWidth$default117 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal spaceBetween19 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically113 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween19, centerVertically113, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier22 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default117);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i38 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor2);
                } else {
                    composer3.useNode();
                }
                composer4 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash22 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer4.getInserting()) {
                    compositionLocalMap = currentCompositionLocalMap;
                    measurePolicy2 = measurePolicyRowMeasurePolicy;
                    if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    }
                    Updater.set-impl(composer4, modifierMaterializeModifier22, ComposeUiNode.Companion.getSetModifier());
                    int i111118 = (i38 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i111119 = ((438 >> 6) & 112) | 6;
                    RowScope rowScope11116 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
                    Modifier modifierWeight$default5 = RowScope.weight$default(rowScope11116, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1117 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11114 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default5);
                    constructor3 = ComposeUiNode.Companion.getConstructor();
                    int i1128 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function10 = constructor3;
                        composer3.createNode(function10);
                    } else {
                        function10 = constructor3;
                        composer3.useNode();
                    }
                    composer5 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap1117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer5.getInserting()) {
                    }
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash1117);
                    Updater.set-impl(composer5, modifierMaterializeModifier11114, ComposeUiNode.Companion.getSetModifier());
                    int i1129 = (i1128 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope114 = ColumnScopeInstance.INSTANCE;
                    int i11210 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
                    TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                    Alignment.Vertical centerVertically114 = Alignment.Companion.getCenterVertically();
                    Arrangement.Horizontal horizontal13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier16 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy1110 = RowKt.rowMeasurePolicy(horizontal13, centerVertically114, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1118 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11115 = ComposedModifierKt.materializeModifier(composer3, modifier16);
                    constructor4 = ComposeUiNode.Companion.getConstructor();
                    int i11211 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function11 = constructor4;
                        composer3.createNode(function11);
                    } else {
                        function11 = constructor4;
                        composer3.useNode();
                    }
                    composer6 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer6, measurePolicyRowMeasurePolicy1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer6, currentCompositionLocalMap1118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer6.getInserting()) {
                        composer7 = composer3;
                        composer8 = composer3;
                        if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                        }
                        Updater.set-impl(composer6, modifierMaterializeModifier11115, ComposeUiNode.Companion.getSetModifier());
                        int i1111110 = (i11211 >> 6) & 14;
                        Composer composer1111112 = composer8;
                        ComposerKt.sourceInformationMarkerStart(composer1111112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope11117 = RowScopeInstance.INSTANCE;
                        int i1111111 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1111112, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                        Composer composer1111113 = composer2;
                        isPrivate2 = isPrivate;
                        $composer2 = $composer3;
                        SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer1111112, 54), composer1111112, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                        Function0<Unit> function111 = function9;
                        IconButtonKt.IconButton(function111, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer1111112, 54), composer1111112, (($dirty2 >> 21) & 14) | 196656, 28);
                        ComposerKt.sourceInformationMarkerEnd(composer1111112);
                        ComposerKt.sourceInformationMarkerEnd(composer1111112);
                        composer8.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer8);
                        ComposerKt.sourceInformationMarkerEnd(composer7);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12607542, 40);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                        AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                            }
                        }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                        Modifier modifierFillMaxWidth$default118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal horizontal14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1111 = RowKt.rowMeasurePolicy(horizontal14, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1119 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11116 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default118);
                        constructor5 = ComposeUiNode.Companion.getConstructor();
                        int i1111112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor5);
                        } else {
                            composer3.useNode();
                        }
                        composer9 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer9, measurePolicyRowMeasurePolicy1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer9, currentCompositionLocalMap1119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer9.getInserting()) {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        } else {
                            composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                            composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                        }
                        Updater.set-impl(composer9, modifierMaterializeModifier11116, ComposeUiNode.Companion.getSetModifier());
                        int i1111113 = (i1111112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i21212 = ((54 >> 6) & 112) | 6;
                        rowScope = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                        m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                        m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                        if (isPrivate2) {
                            composer3.startReplaceGroup(-587914941);
                            ComposerKt.sourceInformation(composer3, "422@18590L431");
                            m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-587462310);
                            composer3.endReplaceGroup();
                        }
                        m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (recentBookmarks.isEmpty()) {
                            composer3.startReplaceGroup(658884881);
                            ComposerKt.sourceInformation(composer3, "447@19607L3726");
                            Arrangement.Vertical vertical11 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier modifier17 = Modifier.Companion;
                            measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical11, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11117 = ComposedModifierKt.materializeModifier(composer3, modifier17);
                            constructor6 = ComposeUiNode.Companion.getConstructor();
                            int i21213 = ((((48 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                composer3.createNode(constructor6);
                            } else {
                                composer3.useNode();
                            }
                            composer10 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash1119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer10.getInserting()) {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                                if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                                }
                                Updater.set-impl(composer10, modifierMaterializeModifier11117, ComposeUiNode.Companion.getSetModifier());
                                int i2111111111116 = (i21213 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScope columnScope115 = ColumnScopeInstance.INSTANCE;
                                int i2111111111117 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                                Modifier modifierFillMaxWidth$default119 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                                Arrangement.Horizontal spaceBetween110 = Arrangement.INSTANCE.getSpaceBetween();
                                Alignment.Vertical centerVertically115 = Alignment.Companion.getCenterVertically();
                                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicyRowMeasurePolicy1112 = RowKt.rowMeasurePolicy(spaceBetween110, centerVertically115, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                                CompositionLocalMap currentCompositionLocalMap11110 = composer3.getCurrentCompositionLocalMap();
                                Modifier modifierMaterializeModifier11118 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default119);
                                constructor7 = ComposeUiNode.Companion.getConstructor();
                                int i2111111111118 = ((((438 << 3) & 112) << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!(composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                composer3.startReusableNode();
                                if (composer3.getInserting()) {
                                    function12 = constructor7;
                                    composer3.createNode(function12);
                                } else {
                                    function12 = constructor7;
                                    composer3.useNode();
                                }
                                composer11 = Updater.constructor-impl(composer3);
                                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy1112, ComposeUiNode.Companion.getSetMeasurePolicy());
                                Updater.set-impl(composer11, currentCompositionLocalMap11110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                Function2 setCompositeKeyHash11110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                if (composer11.getInserting()) {
                                    composer12 = composer3;
                                    if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                    }
                                    Updater.set-impl(composer11, modifierMaterializeModifier11118, ComposeUiNode.Companion.getSetModifier());
                                    int i2111111111119 = (i2111111111118 >> 6) & 14;
                                    Composer composer1111114 = composer12;
                                    ComposerKt.sourceInformationMarkerStart(composer1111114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScope rowScope11118 = RowScopeInstance.INSTANCE;
                                    int i21111111111110 = ((438 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart(composer1111114, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111114, MaterialTheme.$stable).getTitleSmall(), composer1111114, 6, 0, 65530);
                                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111114, MaterialTheme.$stable).getLabelSmall(), composer1111114, 0, 0, 65530);
                                    ComposerKt.sourceInformationMarkerEnd(composer1111114);
                                    ComposerKt.sourceInformationMarkerEnd(composer1111114);
                                    composer12.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    ComposerKt.sourceInformationMarkerEnd(composer12);
                                    mutedText = mutedText2;
                                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                        public final Object invoke(Object obj3, Object obj4) {
                                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                        }
                                    }, composer3, 54), composer3, 12582966, 56);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    ComposerKt.sourceInformationMarkerEnd(composer3);
                                    composer3.endReplaceGroup();
                                } else {
                                    composer12 = composer3;
                                }
                                composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                                composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash11110);
                                Updater.set-impl(composer11, modifierMaterializeModifier11118, ComposeUiNode.Companion.getSetModifier());
                                int i21111111111111 = (i2111111111118 >> 6) & 14;
                                Composer composer1111115 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer1111115, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope11119 = RowScopeInstance.INSTANCE;
                                int i21111111111112 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer1111115, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111115, MaterialTheme.$stable).getTitleSmall(), composer1111115, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111115, MaterialTheme.$stable).getLabelSmall(), composer1111115, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer1111115);
                                ComposerKt.sourceInformationMarkerEnd(composer1111115);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                                compositionLocalMap2 = currentCompositionLocalMap2;
                            }
                            composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                            composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash1119);
                            Updater.set-impl(composer10, modifierMaterializeModifier11117, ComposeUiNode.Companion.getSetModifier());
                            int i21111111111113 = (i21213 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope116 = ColumnScopeInstance.INSTANCE;
                            int i21111111111114 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default1110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween111 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically116 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy1113 = RowKt.rowMeasurePolicy(spaceBetween111, centerVertically116, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap11111 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier11119 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1110);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i21111111111115 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy1113, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap11111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash11111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier11119, ComposeUiNode.Companion.getSetModifier());
                                int i21111111111116 = (i21111111111115 >> 6) & 14;
                                Composer composer1111116 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer1111116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope111110 = RowScopeInstance.INSTANCE;
                                int i21111111111117 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer1111116, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111116, MaterialTheme.$stable).getTitleSmall(), composer1111116, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111116, MaterialTheme.$stable).getLabelSmall(), composer1111116, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer1111116);
                                ComposerKt.sourceInformationMarkerEnd(composer1111116);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash11111);
                            Updater.set-impl(composer11, modifierMaterializeModifier11119, ComposeUiNode.Companion.getSetModifier());
                            int i21111111111118 = (i21111111111115 >> 6) & 14;
                            Composer composer1111117 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer1111117, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope111111 = RowScopeInstance.INSTANCE;
                            int i21111111111119 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer1111117, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111117, MaterialTheme.$stable).getTitleSmall(), composer1111117, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111117, MaterialTheme.$stable).getLabelSmall(), composer1111117, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer1111117);
                            ComposerKt.sourceInformationMarkerEnd(composer1111117);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            mutedText = mutedText2;
                            composer3.startReplaceGroup(662496319);
                            composer3.endReplaceGroup();
                        }
                        TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer1111113.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer1111113);
                        ComposerKt.sourceInformationMarkerEnd(composer1111113);
                        ComposerKt.sourceInformationMarkerEnd(composer1111113);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function8 = function111;
                    } else {
                        composer7 = composer3;
                        composer8 = composer3;
                    }
                    composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                    composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash1118);
                    Updater.set-impl(composer6, modifierMaterializeModifier11115, ComposeUiNode.Companion.getSetModifier());
                    int i1111114 = (i11211 >> 6) & 14;
                    Composer composer1111118 = composer8;
                    ComposerKt.sourceInformationMarkerStart(composer1111118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope111112 = RowScopeInstance.INSTANCE;
                    int i1111115 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer1111118, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                    Composer composer1111119 = composer2;
                    isPrivate2 = isPrivate;
                    $composer2 = $composer3;
                    SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer1111118, 54), composer1111118, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                    Function0<Unit> function112 = function9;
                    IconButtonKt.IconButton(function112, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer1111118, 54), composer1111118, (($dirty2 >> 21) & 14) | 196656, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer1111118);
                    ComposerKt.sourceInformationMarkerEnd(composer1111118);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12607542, 40);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                    Modifier modifierFillMaxWidth$default1111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontal15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1114 = RowKt.rowMeasurePolicy(horizontal15, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11112 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1111);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    int i1111116 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor5);
                    } else {
                        composer3.useNode();
                    }
                    composer9 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer9, measurePolicyRowMeasurePolicy1114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer9, currentCompositionLocalMap11112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer9.getInserting()) {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    } else {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer9, modifierMaterializeModifier111110, ComposeUiNode.Companion.getSetModifier());
                    int i1111117 = (i1111116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i21214 = ((54 >> 6) & 112) | 6;
                    rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                    m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                    m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                    if (isPrivate2) {
                        composer3.startReplaceGroup(-587914941);
                        ComposerKt.sourceInformation(composer3, "422@18590L431");
                        m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-587462310);
                        composer3.endReplaceGroup();
                    }
                    m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (recentBookmarks.isEmpty()) {
                        composer3.startReplaceGroup(658884881);
                        ComposerKt.sourceInformation(composer3, "447@19607L3726");
                        Arrangement.Vertical vertical12 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier18 = Modifier.Companion;
                        measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical12, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111111 = ComposedModifierKt.materializeModifier(composer3, modifier18);
                        constructor6 = ComposeUiNode.Companion.getConstructor();
                        int i21215 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor6);
                        } else {
                            composer3.useNode();
                        }
                        composer10 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash11112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer10.getInserting()) {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                            if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                            }
                            Updater.set-impl(composer10, modifierMaterializeModifier111111, ComposeUiNode.Companion.getSetModifier());
                            int i211111111111110 = (i21215 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope117 = ColumnScopeInstance.INSTANCE;
                            int i211111111111111 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default1112 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween112 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically117 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy1115 = RowKt.rowMeasurePolicy(spaceBetween112, centerVertically117, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap11113 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1112);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i211111111111112 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy1115, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap11113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash11113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier111112, ComposeUiNode.Companion.getSetModifier());
                                int i211111111111113 = (i211111111111112 >> 6) & 14;
                                Composer composer11111110 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer11111110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope111113 = RowScopeInstance.INSTANCE;
                                int i211111111111114 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer11111110, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111110, MaterialTheme.$stable).getTitleSmall(), composer11111110, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111110, MaterialTheme.$stable).getLabelSmall(), composer11111110, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer11111110);
                                ComposerKt.sourceInformationMarkerEnd(composer11111110);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash11113);
                            Updater.set-impl(composer11, modifierMaterializeModifier111112, ComposeUiNode.Companion.getSetModifier());
                            int i211111111111115 = (i211111111111112 >> 6) & 14;
                            Composer composer11111111 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11111111, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope111114 = RowScopeInstance.INSTANCE;
                            int i211111111111116 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11111111, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111, MaterialTheme.$stable).getTitleSmall(), composer11111111, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111, MaterialTheme.$stable).getLabelSmall(), composer11111111, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11111111);
                            ComposerKt.sourceInformationMarkerEnd(composer11111111);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                        }
                        composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                        composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash11112);
                        Updater.set-impl(composer10, modifierMaterializeModifier111111, ComposeUiNode.Companion.getSetModifier());
                        int i211111111111117 = (i21215 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope118 = ColumnScopeInstance.INSTANCE;
                        int i211111111111118 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default1113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween113 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically118 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy1116 = RowKt.rowMeasurePolicy(spaceBetween113, centerVertically118, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap11114 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1113);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i211111111111119 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy1116, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap11114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash11114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier111113, ComposeUiNode.Companion.getSetModifier());
                            int i2111111111111110 = (i211111111111119 >> 6) & 14;
                            Composer composer11111112 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11111112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope111115 = RowScopeInstance.INSTANCE;
                            int i2111111111111111 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11111112, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111112, MaterialTheme.$stable).getTitleSmall(), composer11111112, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111112, MaterialTheme.$stable).getLabelSmall(), composer11111112, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11111112);
                            ComposerKt.sourceInformationMarkerEnd(composer11111112);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash11114);
                        Updater.set-impl(composer11, modifierMaterializeModifier111113, ComposeUiNode.Companion.getSetModifier());
                        int i2111111111111112 = (i211111111111119 >> 6) & 14;
                        Composer composer11111113 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer11111113, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope111116 = RowScopeInstance.INSTANCE;
                        int i2111111111111113 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11111113, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111113, MaterialTheme.$stable).getTitleSmall(), composer11111113, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111113, MaterialTheme.$stable).getLabelSmall(), composer11111113, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer11111113);
                        ComposerKt.sourceInformationMarkerEnd(composer11111113);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        mutedText = mutedText2;
                        composer3.startReplaceGroup(662496319);
                        composer3.endReplaceGroup();
                    }
                    TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer1111119.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer1111119);
                    ComposerKt.sourceInformationMarkerEnd(composer1111119);
                    ComposerKt.sourceInformationMarkerEnd(composer1111119);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function112;
                } else {
                    compositionLocalMap = currentCompositionLocalMap;
                    measurePolicy2 = measurePolicyRowMeasurePolicy;
                }
                composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash22);
                Updater.set-impl(composer4, modifierMaterializeModifier22, ComposeUiNode.Companion.getSetModifier());
                int i1111118 = (i38 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i1111119 = ((438 >> 6) & 112) | 6;
                RowScope rowScope111117 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
                Modifier modifierWeight$default6 = RowScope.weight$default(rowScope111117, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11115 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111114 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default6);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                int i11212 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function10 = constructor3;
                    composer3.createNode(function10);
                } else {
                    function10 = constructor3;
                    composer3.useNode();
                }
                composer5 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap11115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash11115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer5.getInserting()) {
                }
                composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash11115);
                Updater.set-impl(composer5, modifierMaterializeModifier111114, ComposeUiNode.Companion.getSetModifier());
                int i11213 = (i11212 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope119 = ColumnScopeInstance.INSTANCE;
                int i11214 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
                TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
                TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                Alignment.Vertical centerVertically119 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal16 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier19 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy1117 = RowKt.rowMeasurePolicy(horizontal16, centerVertically119, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap11116 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111115 = ComposedModifierKt.materializeModifier(composer3, modifier19);
                constructor4 = ComposeUiNode.Companion.getConstructor();
                int i11215 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function11 = constructor4;
                    composer3.createNode(function11);
                } else {
                    function11 = constructor4;
                    composer3.useNode();
                }
                composer6 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer6, measurePolicyRowMeasurePolicy1117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap11116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash11116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer6.getInserting()) {
                    composer7 = composer3;
                    composer8 = composer3;
                    if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                    }
                    Updater.set-impl(composer6, modifierMaterializeModifier111115, ComposeUiNode.Companion.getSetModifier());
                    int i11111110 = (i11215 >> 6) & 14;
                    Composer composer11111114 = composer8;
                    ComposerKt.sourceInformationMarkerStart(composer11111114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope111118 = RowScopeInstance.INSTANCE;
                    int i11111111 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11111114, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                    Composer composer11111115 = composer2;
                    isPrivate2 = isPrivate;
                    $composer2 = $composer3;
                    SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer11111114, 54), composer11111114, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                    Function0<Unit> function113 = function9;
                    IconButtonKt.IconButton(function113, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer11111114, 54), composer11111114, (($dirty2 >> 21) & 14) | 196656, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer11111114);
                    ComposerKt.sourceInformationMarkerEnd(composer11111114);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12607542, 40);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                    Modifier modifierFillMaxWidth$default1114 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontal17 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy1118 = RowKt.rowMeasurePolicy(horizontal17, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap11117 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111116 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1114);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    int i11111112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor5);
                    } else {
                        composer3.useNode();
                    }
                    composer9 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer9, measurePolicyRowMeasurePolicy1118, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer9, currentCompositionLocalMap11117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer9.getInserting()) {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    } else {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer9, modifierMaterializeModifier111116, ComposeUiNode.Companion.getSetModifier());
                    int i11111113 = (i11111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i21216 = ((54 >> 6) & 112) | 6;
                    rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                    m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                    m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                    if (isPrivate2) {
                        composer3.startReplaceGroup(-587914941);
                        ComposerKt.sourceInformation(composer3, "422@18590L431");
                        m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-587462310);
                        composer3.endReplaceGroup();
                    }
                    m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (recentBookmarks.isEmpty()) {
                        composer3.startReplaceGroup(658884881);
                        ComposerKt.sourceInformation(composer3, "447@19607L3726");
                        Arrangement.Vertical vertical13 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier110 = Modifier.Companion;
                        measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical13, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111117 = ComposedModifierKt.materializeModifier(composer3, modifier110);
                        constructor6 = ComposeUiNode.Companion.getConstructor();
                        int i21217 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor6);
                        } else {
                            composer3.useNode();
                        }
                        composer10 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash11117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer10.getInserting()) {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                            if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                            }
                            Updater.set-impl(composer10, modifierMaterializeModifier111117, ComposeUiNode.Companion.getSetModifier());
                            int i2111111111111114 = (i21217 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope1110 = ColumnScopeInstance.INSTANCE;
                            int i2111111111111115 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default1115 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween114 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically1110 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy1119 = RowKt.rowMeasurePolicy(spaceBetween114, centerVertically1110, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap11118 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier111118 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1115);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i2111111111111116 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy1119, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap11118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash11118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier111118, ComposeUiNode.Companion.getSetModifier());
                                int i2111111111111117 = (i2111111111111116 >> 6) & 14;
                                Composer composer11111116 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer11111116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope111119 = RowScopeInstance.INSTANCE;
                                int i2111111111111118 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer11111116, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111116, MaterialTheme.$stable).getTitleSmall(), composer11111116, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111116, MaterialTheme.$stable).getLabelSmall(), composer11111116, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer11111116);
                                ComposerKt.sourceInformationMarkerEnd(composer11111116);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash11118);
                            Updater.set-impl(composer11, modifierMaterializeModifier111118, ComposeUiNode.Companion.getSetModifier());
                            int i2111111111111119 = (i2111111111111116 >> 6) & 14;
                            Composer composer11111117 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11111117, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope1111110 = RowScopeInstance.INSTANCE;
                            int i21111111111111110 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11111117, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111117, MaterialTheme.$stable).getTitleSmall(), composer11111117, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111117, MaterialTheme.$stable).getLabelSmall(), composer11111117, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11111117);
                            ComposerKt.sourceInformationMarkerEnd(composer11111117);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                        }
                        composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                        composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash11117);
                        Updater.set-impl(composer10, modifierMaterializeModifier111117, ComposeUiNode.Companion.getSetModifier());
                        int i21111111111111111 = (i21217 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope1111 = ColumnScopeInstance.INSTANCE;
                        int i21111111111111112 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default1116 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween115 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically1111 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy11110 = RowKt.rowMeasurePolicy(spaceBetween115, centerVertically1111, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap11119 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier111119 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1116);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i21111111111111113 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy11110, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap11119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash11119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier111119, ComposeUiNode.Companion.getSetModifier());
                            int i21111111111111114 = (i21111111111111113 >> 6) & 14;
                            Composer composer11111118 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11111118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope1111111 = RowScopeInstance.INSTANCE;
                            int i21111111111111115 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11111118, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111118, MaterialTheme.$stable).getTitleSmall(), composer11111118, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111118, MaterialTheme.$stable).getLabelSmall(), composer11111118, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11111118);
                            ComposerKt.sourceInformationMarkerEnd(composer11111118);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash11119);
                        Updater.set-impl(composer11, modifierMaterializeModifier111119, ComposeUiNode.Companion.getSetModifier());
                        int i21111111111111116 = (i21111111111111113 >> 6) & 14;
                        Composer composer11111119 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer11111119, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope1111112 = RowScopeInstance.INSTANCE;
                        int i21111111111111117 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11111119, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111119, MaterialTheme.$stable).getTitleSmall(), composer11111119, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111119, MaterialTheme.$stable).getLabelSmall(), composer11111119, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer11111119);
                        ComposerKt.sourceInformationMarkerEnd(composer11111119);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        mutedText = mutedText2;
                        composer3.startReplaceGroup(662496319);
                        composer3.endReplaceGroup();
                    }
                    TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer11111115.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer11111115);
                    ComposerKt.sourceInformationMarkerEnd(composer11111115);
                    ComposerKt.sourceInformationMarkerEnd(composer11111115);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function113;
                } else {
                    composer7 = composer3;
                    composer8 = composer3;
                }
                composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash11116);
                Updater.set-impl(composer6, modifierMaterializeModifier111115, ComposeUiNode.Companion.getSetModifier());
                int i11111114 = (i11215 >> 6) & 14;
                Composer composer111111110 = composer8;
                ComposerKt.sourceInformationMarkerStart(composer111111110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope1111113 = RowScopeInstance.INSTANCE;
                int i11111115 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer111111110, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                Composer composer111111111 = composer2;
                isPrivate2 = isPrivate;
                $composer2 = $composer3;
                SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer111111110, 54), composer111111110, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                Function0<Unit> function114 = function9;
                IconButtonKt.IconButton(function114, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer111111110, 54), composer111111110, (($dirty2 >> 21) & 14) | 196656, 28);
                ComposerKt.sourceInformationMarkerEnd(composer111111110);
                ComposerKt.sourceInformationMarkerEnd(composer111111110);
                composer8.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer3, 54), composer3, 12607542, 40);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope113, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i37 & 14) | 1600512, 18);
                Modifier modifierFillMaxWidth$default1117 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontal18 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11111 = RowKt.rowMeasurePolicy(horizontal18, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap111110 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1117);
                constructor5 = ComposeUiNode.Companion.getConstructor();
                int i11111116 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor5);
                } else {
                    composer3.useNode();
                }
                composer9 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer9, measurePolicyRowMeasurePolicy11111, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer9, currentCompositionLocalMap111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer9.getInserting()) {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                } else {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                }
                Updater.set-impl(composer9, modifierMaterializeModifier1111110, ComposeUiNode.Companion.getSetModifier());
                int i11111117 = (i11111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i21218 = ((54 >> 6) & 112) | 6;
                rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                if (isPrivate2) {
                    composer3.startReplaceGroup(-587914941);
                    ComposerKt.sourceInformation(composer3, "422@18590L431");
                    m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-587462310);
                    composer3.endReplaceGroup();
                }
                m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (recentBookmarks.isEmpty()) {
                    composer3.startReplaceGroup(658884881);
                    ComposerKt.sourceInformation(composer3, "447@19607L3726");
                    Arrangement.Vertical vertical14 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier111 = Modifier.Companion;
                    measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical14, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111111 = ComposedModifierKt.materializeModifier(composer3, modifier111);
                    constructor6 = ComposeUiNode.Companion.getConstructor();
                    int i21219 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor6);
                    } else {
                        composer3.useNode();
                    }
                    composer10 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash111110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer10.getInserting()) {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                        if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                        }
                        Updater.set-impl(composer10, modifierMaterializeModifier1111111, ComposeUiNode.Companion.getSetModifier());
                        int i21111111111111118 = (i21219 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope1112 = ColumnScopeInstance.INSTANCE;
                        int i21111111111111119 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default1118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween116 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically1112 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy11112 = RowKt.rowMeasurePolicy(spaceBetween116, centerVertically1112, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap111111 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1118);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i211111111111111110 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy11112, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash111111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier1111112, ComposeUiNode.Companion.getSetModifier());
                            int i211111111111111111 = (i211111111111111110 >> 6) & 14;
                            Composer composer111111112 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer111111112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope1111114 = RowScopeInstance.INSTANCE;
                            int i211111111111111112 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer111111112, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111112, MaterialTheme.$stable).getTitleSmall(), composer111111112, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111112, MaterialTheme.$stable).getLabelSmall(), composer111111112, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer111111112);
                            ComposerKt.sourceInformationMarkerEnd(composer111111112);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash111111);
                        Updater.set-impl(composer11, modifierMaterializeModifier1111112, ComposeUiNode.Companion.getSetModifier());
                        int i211111111111111113 = (i211111111111111110 >> 6) & 14;
                        Composer composer111111113 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer111111113, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope1111115 = RowScopeInstance.INSTANCE;
                        int i211111111111111114 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer111111113, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111113, MaterialTheme.$stable).getTitleSmall(), composer111111113, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111113, MaterialTheme.$stable).getLabelSmall(), composer111111113, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer111111113);
                        ComposerKt.sourceInformationMarkerEnd(composer111111113);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                    }
                    composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                    composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash111110);
                    Updater.set-impl(composer10, modifierMaterializeModifier1111111, ComposeUiNode.Companion.getSetModifier());
                    int i211111111111111115 = (i21219 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope1113 = ColumnScopeInstance.INSTANCE;
                    int i211111111111111116 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                    Modifier modifierFillMaxWidth$default1119 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal spaceBetween117 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically1113 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11113 = RowKt.rowMeasurePolicy(spaceBetween117, centerVertically1113, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap111112 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1119);
                    constructor7 = ComposeUiNode.Companion.getConstructor();
                    int i211111111111111117 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function12 = constructor7;
                        composer3.createNode(function12);
                    } else {
                        function12 = constructor7;
                        composer3.useNode();
                    }
                    composer11 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer11, measurePolicyRowMeasurePolicy11113, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer11, currentCompositionLocalMap111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash111112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer11.getInserting()) {
                        composer12 = composer3;
                        if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                        }
                        Updater.set-impl(composer11, modifierMaterializeModifier1111113, ComposeUiNode.Companion.getSetModifier());
                        int i211111111111111118 = (i211111111111111117 >> 6) & 14;
                        Composer composer111111114 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer111111114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope1111116 = RowScopeInstance.INSTANCE;
                        int i211111111111111119 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer111111114, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111114, MaterialTheme.$stable).getTitleSmall(), composer111111114, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111114, MaterialTheme.$stable).getLabelSmall(), composer111111114, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer111111114);
                        ComposerKt.sourceInformationMarkerEnd(composer111111114);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        composer12 = composer3;
                    }
                    composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                    composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash111112);
                    Updater.set-impl(composer11, modifierMaterializeModifier1111113, ComposeUiNode.Companion.getSetModifier());
                    int i2111111111111111110 = (i211111111111111117 >> 6) & 14;
                    Composer composer111111115 = composer12;
                    ComposerKt.sourceInformationMarkerStart(composer111111115, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope1111117 = RowScopeInstance.INSTANCE;
                    int i2111111111111111111 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer111111115, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111115, MaterialTheme.$stable).getTitleSmall(), composer111111115, 6, 0, 65530);
                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111115, MaterialTheme.$stable).getLabelSmall(), composer111111115, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer111111115);
                    ComposerKt.sourceInformationMarkerEnd(composer111111115);
                    composer12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    mutedText = mutedText2;
                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12582966, 56);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    mutedText = mutedText2;
                    composer3.startReplaceGroup(662496319);
                    composer3.endReplaceGroup();
                }
                TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer111111111.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer111111111);
                ComposerKt.sourceInformationMarkerEnd(composer111111111);
                ComposerKt.sourceInformationMarkerEnd(composer111111111);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function114;
            } else {
                composer2 = $composer3;
                measurePolicy = measurePolicyColumnMeasurePolicy;
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash21);
            Updater.set-impl(composer, modifierMaterializeModifier21, ComposeUiNode.Companion.getSetModifier());
            int i39 = (i35 >> 6) & 14;
            composer3 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i310 = ((48 >> 6) & 112) | 6;
            ColumnScope columnScope1114 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 646750459, "C157@6952L2963,235@10281L3790,227@9968L4103,323@14325L1745,319@14127L1943,369@16308L1219,365@16113L1414,397@17581L1877,520@23498L10,518@23361L300:RabbitHome.kt#pw7u79");
            Modifier modifierFillMaxWidth$default1120 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween118 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically1114 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween118, centerVertically1114, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier23 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default1120);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i311 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor2);
            } else {
                composer3.useNode();
            }
            composer4 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash23 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                compositionLocalMap = currentCompositionLocalMap;
                measurePolicy2 = measurePolicyRowMeasurePolicy;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier23, ComposeUiNode.Companion.getSetModifier());
                int i11111118 = (i311 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11111119 = ((438 >> 6) & 112) | 6;
                RowScope rowScope1111118 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
                Modifier modifierWeight$default7 = RowScope.weight$default(rowScope1111118, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy9 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap111113 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111114 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default7);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                int i11216 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function10 = constructor3;
                    composer3.createNode(function10);
                } else {
                    function10 = constructor3;
                    composer3.useNode();
                }
                composer5 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy9, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash111113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer5.getInserting()) {
                }
                composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash111113);
                Updater.set-impl(composer5, modifierMaterializeModifier1111114, ComposeUiNode.Companion.getSetModifier());
                int i11217 = (i11216 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope1115 = ColumnScopeInstance.INSTANCE;
                int i11218 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
                TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
                TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
                Alignment.Vertical centerVertically1115 = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal19 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier112 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy11114 = RowKt.rowMeasurePolicy(horizontal19, centerVertically1115, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap111114 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier1111115 = ComposedModifierKt.materializeModifier(composer3, modifier112);
                constructor4 = ComposeUiNode.Companion.getConstructor();
                int i11219 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function11 = constructor4;
                    composer3.createNode(function11);
                } else {
                    function11 = constructor4;
                    composer3.useNode();
                }
                composer6 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer6, measurePolicyRowMeasurePolicy11114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash111114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer6.getInserting()) {
                    composer7 = composer3;
                    composer8 = composer3;
                    if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                    }
                    Updater.set-impl(composer6, modifierMaterializeModifier1111115, ComposeUiNode.Companion.getSetModifier());
                    int i111111110 = (i11219 >> 6) & 14;
                    Composer composer111111116 = composer8;
                    ComposerKt.sourceInformationMarkerStart(composer111111116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope1111119 = RowScopeInstance.INSTANCE;
                    int i111111111 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer111111116, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                    Composer composer111111117 = composer2;
                    isPrivate2 = isPrivate;
                    $composer2 = $composer3;
                    SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer111111116, 54), composer111111116, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                    Function0<Unit> function115 = function9;
                    IconButtonKt.IconButton(function115, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer111111116, 54), composer111111116, (($dirty2 >> 21) & 14) | 196656, 28);
                    ComposerKt.sourceInformationMarkerEnd(composer111111116);
                    ComposerKt.sourceInformationMarkerEnd(composer111111116);
                    composer8.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer8);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12607542, 40);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
                    AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
                    Modifier modifierFillMaxWidth$default11110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal horizontal110 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy11115 = RowKt.rowMeasurePolicy(horizontal110, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap111115 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier1111116 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11110);
                    constructor5 = ComposeUiNode.Companion.getConstructor();
                    int i111111112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor5);
                    } else {
                        composer3.useNode();
                    }
                    composer9 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer9, measurePolicyRowMeasurePolicy11115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer9, currentCompositionLocalMap111115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer9.getInserting()) {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    } else {
                        composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                        composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                    }
                    Updater.set-impl(composer9, modifierMaterializeModifier1111116, ComposeUiNode.Companion.getSetModifier());
                    int i111111113 = (i111111112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i212110 = ((54 >> 6) & 112) | 6;
                    rowScope = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                    m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                    m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                    if (isPrivate2) {
                        composer3.startReplaceGroup(-587914941);
                        ComposerKt.sourceInformation(composer3, "422@18590L431");
                        m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                        composer3.endReplaceGroup();
                    } else {
                        composer3.startReplaceGroup(-587462310);
                        composer3.endReplaceGroup();
                    }
                    m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    if (recentBookmarks.isEmpty()) {
                        composer3.startReplaceGroup(658884881);
                        ComposerKt.sourceInformation(composer3, "447@19607L3726");
                        Arrangement.Vertical vertical15 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier113 = Modifier.Companion;
                        measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical15, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111117 = ComposedModifierKt.materializeModifier(composer3, modifier113);
                        constructor6 = ComposeUiNode.Companion.getConstructor();
                        int i212111 = ((((48 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor6);
                        } else {
                            composer3.useNode();
                        }
                        composer10 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash111115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer10.getInserting()) {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                            if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                            }
                            Updater.set-impl(composer10, modifierMaterializeModifier1111117, ComposeUiNode.Companion.getSetModifier());
                            int i2111111111111111112 = (i212111 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScope columnScope1116 = ColumnScopeInstance.INSTANCE;
                            int i2111111111111111113 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                            Modifier modifierFillMaxWidth$default11111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            Arrangement.Horizontal spaceBetween119 = Arrangement.INSTANCE.getSpaceBetween();
                            Alignment.Vertical centerVertically1116 = Alignment.Companion.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy11116 = RowKt.rowMeasurePolicy(spaceBetween119, centerVertically1116, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                            CompositionLocalMap currentCompositionLocalMap111116 = composer3.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier1111118 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11111);
                            constructor7 = ComposeUiNode.Companion.getConstructor();
                            int i2111111111111111114 = ((((438 << 3) & 112) << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer3.startReusableNode();
                            if (composer3.getInserting()) {
                                function12 = constructor7;
                                composer3.createNode(function12);
                            } else {
                                function12 = constructor7;
                                composer3.useNode();
                            }
                            composer11 = Updater.constructor-impl(composer3);
                            Updater.set-impl(composer11, measurePolicyRowMeasurePolicy11116, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl(composer11, currentCompositionLocalMap111116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 setCompositeKeyHash111116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (composer11.getInserting()) {
                                composer12 = composer3;
                                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                                }
                                Updater.set-impl(composer11, modifierMaterializeModifier1111118, ComposeUiNode.Companion.getSetModifier());
                                int i2111111111111111115 = (i2111111111111111114 >> 6) & 14;
                                Composer composer111111118 = composer12;
                                ComposerKt.sourceInformationMarkerStart(composer111111118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScope rowScope11111110 = RowScopeInstance.INSTANCE;
                                int i2111111111111111116 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart(composer111111118, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111118, MaterialTheme.$stable).getTitleSmall(), composer111111118, 6, 0, 65530);
                                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111118, MaterialTheme.$stable).getLabelSmall(), composer111111118, 0, 0, 65530);
                                ComposerKt.sourceInformationMarkerEnd(composer111111118);
                                ComposerKt.sourceInformationMarkerEnd(composer111111118);
                                composer12.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                ComposerKt.sourceInformationMarkerEnd(composer12);
                                mutedText = mutedText2;
                                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                    }
                                }, composer3, 54), composer3, 12582966, 56);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                ComposerKt.sourceInformationMarkerEnd(composer3);
                                composer3.endReplaceGroup();
                            } else {
                                composer12 = composer3;
                            }
                            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash111116);
                            Updater.set-impl(composer11, modifierMaterializeModifier1111118, ComposeUiNode.Companion.getSetModifier());
                            int i2111111111111111117 = (i2111111111111111114 >> 6) & 14;
                            Composer composer111111119 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer111111119, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope11111111 = RowScopeInstance.INSTANCE;
                            int i2111111111111111118 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer111111119, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111119, MaterialTheme.$stable).getTitleSmall(), composer111111119, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer111111119, MaterialTheme.$stable).getLabelSmall(), composer111111119, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer111111119);
                            ComposerKt.sourceInformationMarkerEnd(composer111111119);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                            compositionLocalMap2 = currentCompositionLocalMap2;
                        }
                        composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                        composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash111115);
                        Updater.set-impl(composer10, modifierMaterializeModifier1111117, ComposeUiNode.Companion.getSetModifier());
                        int i2111111111111111119 = (i212111 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope1117 = ColumnScopeInstance.INSTANCE;
                        int i21111111111111111110 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default11112 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween1110 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically1117 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy11117 = RowKt.rowMeasurePolicy(spaceBetween1110, centerVertically1117, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap111117 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier1111119 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11112);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i21111111111111111111 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy11117, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap111117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash111117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier1111119, ComposeUiNode.Companion.getSetModifier());
                            int i21111111111111111112 = (i21111111111111111111 >> 6) & 14;
                            Composer composer1111111110 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer1111111110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope11111112 = RowScopeInstance.INSTANCE;
                            int i21111111111111111113 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer1111111110, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111110, MaterialTheme.$stable).getTitleSmall(), composer1111111110, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111110, MaterialTheme.$stable).getLabelSmall(), composer1111111110, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer1111111110);
                            ComposerKt.sourceInformationMarkerEnd(composer1111111110);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash111117);
                        Updater.set-impl(composer11, modifierMaterializeModifier1111119, ComposeUiNode.Companion.getSetModifier());
                        int i21111111111111111114 = (i21111111111111111111 >> 6) & 14;
                        Composer composer1111111111 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer1111111111, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope11111113 = RowScopeInstance.INSTANCE;
                        int i21111111111111111115 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1111111111, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111111, MaterialTheme.$stable).getTitleSmall(), composer1111111111, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111111, MaterialTheme.$stable).getLabelSmall(), composer1111111111, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer1111111111);
                        ComposerKt.sourceInformationMarkerEnd(composer1111111111);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        mutedText = mutedText2;
                        composer3.startReplaceGroup(662496319);
                        composer3.endReplaceGroup();
                    }
                    TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer111111117.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer111111117);
                    ComposerKt.sourceInformationMarkerEnd(composer111111117);
                    ComposerKt.sourceInformationMarkerEnd(composer111111117);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function8 = function115;
                } else {
                    composer7 = composer3;
                    composer8 = composer3;
                }
                composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash111114);
                Updater.set-impl(composer6, modifierMaterializeModifier1111115, ComposeUiNode.Companion.getSetModifier());
                int i111111114 = (i11219 >> 6) & 14;
                Composer composer1111111112 = composer8;
                ComposerKt.sourceInformationMarkerStart(composer1111111112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope11111114 = RowScopeInstance.INSTANCE;
                int i111111115 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer1111111112, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                Composer composer1111111113 = composer2;
                isPrivate2 = isPrivate;
                $composer2 = $composer3;
                SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer1111111112, 54), composer1111111112, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                Function0<Unit> function116 = function9;
                IconButtonKt.IconButton(function116, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer1111111112, 54), composer1111111112, (($dirty2 >> 21) & 14) | 196656, 28);
                ComposerKt.sourceInformationMarkerEnd(composer1111111112);
                ComposerKt.sourceInformationMarkerEnd(composer1111111112);
                composer8.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer3, 54), composer3, 12607542, 40);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
                Modifier modifierFillMaxWidth$default11113 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontal111 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy11118 = RowKt.rowMeasurePolicy(horizontal111, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap111118 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11113);
                constructor5 = ComposeUiNode.Companion.getConstructor();
                int i111111116 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor5);
                } else {
                    composer3.useNode();
                }
                composer9 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer9, measurePolicyRowMeasurePolicy11118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer9, currentCompositionLocalMap111118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer9.getInserting()) {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                } else {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                }
                Updater.set-impl(composer9, modifierMaterializeModifier11111110, ComposeUiNode.Companion.getSetModifier());
                int i111111117 = (i111111116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i212112 = ((54 >> 6) & 112) | 6;
                rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                if (isPrivate2) {
                    composer3.startReplaceGroup(-587914941);
                    ComposerKt.sourceInformation(composer3, "422@18590L431");
                    m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-587462310);
                    composer3.endReplaceGroup();
                }
                m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (recentBookmarks.isEmpty()) {
                    composer3.startReplaceGroup(658884881);
                    ComposerKt.sourceInformation(composer3, "447@19607L3726");
                    Arrangement.Vertical vertical16 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier114 = Modifier.Companion;
                    measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical16, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111111 = ComposedModifierKt.materializeModifier(composer3, modifier114);
                    constructor6 = ComposeUiNode.Companion.getConstructor();
                    int i212113 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor6);
                    } else {
                        composer3.useNode();
                    }
                    composer10 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash111118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer10.getInserting()) {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                        if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                        }
                        Updater.set-impl(composer10, modifierMaterializeModifier11111111, ComposeUiNode.Companion.getSetModifier());
                        int i21111111111111111116 = (i212113 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope1118 = ColumnScopeInstance.INSTANCE;
                        int i21111111111111111117 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default11114 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween1111 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically1118 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy11119 = RowKt.rowMeasurePolicy(spaceBetween1111, centerVertically1118, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap111119 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11111112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11114);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i21111111111111111118 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy11119, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap111119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash111119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier11111112, ComposeUiNode.Companion.getSetModifier());
                            int i21111111111111111119 = (i21111111111111111118 >> 6) & 14;
                            Composer composer1111111114 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer1111111114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope11111115 = RowScopeInstance.INSTANCE;
                            int i211111111111111111110 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer1111111114, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111114, MaterialTheme.$stable).getTitleSmall(), composer1111111114, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111114, MaterialTheme.$stable).getLabelSmall(), composer1111111114, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer1111111114);
                            ComposerKt.sourceInformationMarkerEnd(composer1111111114);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash111119);
                        Updater.set-impl(composer11, modifierMaterializeModifier11111112, ComposeUiNode.Companion.getSetModifier());
                        int i211111111111111111111 = (i21111111111111111118 >> 6) & 14;
                        Composer composer1111111115 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer1111111115, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope11111116 = RowScopeInstance.INSTANCE;
                        int i211111111111111111112 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1111111115, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111115, MaterialTheme.$stable).getTitleSmall(), composer1111111115, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111115, MaterialTheme.$stable).getLabelSmall(), composer1111111115, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer1111111115);
                        ComposerKt.sourceInformationMarkerEnd(composer1111111115);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                    }
                    composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                    composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash111118);
                    Updater.set-impl(composer10, modifierMaterializeModifier11111111, ComposeUiNode.Companion.getSetModifier());
                    int i211111111111111111113 = (i212113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope1119 = ColumnScopeInstance.INSTANCE;
                    int i211111111111111111114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                    Modifier modifierFillMaxWidth$default11115 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal spaceBetween1112 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically1119 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111110 = RowKt.rowMeasurePolicy(spaceBetween1112, centerVertically1119, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1111110 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11115);
                    constructor7 = ComposeUiNode.Companion.getConstructor();
                    int i211111111111111111115 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function12 = constructor7;
                        composer3.createNode(function12);
                    } else {
                        function12 = constructor7;
                        composer3.useNode();
                    }
                    composer11 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer11, measurePolicyRowMeasurePolicy111110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer11, currentCompositionLocalMap1111110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1111110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer11.getInserting()) {
                        composer12 = composer3;
                        if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                        }
                        Updater.set-impl(composer11, modifierMaterializeModifier11111113, ComposeUiNode.Companion.getSetModifier());
                        int i211111111111111111116 = (i211111111111111111115 >> 6) & 14;
                        Composer composer1111111116 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer1111111116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope11111117 = RowScopeInstance.INSTANCE;
                        int i211111111111111111117 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer1111111116, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111116, MaterialTheme.$stable).getTitleSmall(), composer1111111116, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111116, MaterialTheme.$stable).getLabelSmall(), composer1111111116, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer1111111116);
                        ComposerKt.sourceInformationMarkerEnd(composer1111111116);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        composer12 = composer3;
                    }
                    composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                    composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1111110);
                    Updater.set-impl(composer11, modifierMaterializeModifier11111113, ComposeUiNode.Companion.getSetModifier());
                    int i211111111111111111118 = (i211111111111111111115 >> 6) & 14;
                    Composer composer1111111117 = composer12;
                    ComposerKt.sourceInformationMarkerStart(composer1111111117, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope11111118 = RowScopeInstance.INSTANCE;
                    int i211111111111111111119 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer1111111117, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111117, MaterialTheme.$stable).getTitleSmall(), composer1111111117, 6, 0, 65530);
                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer1111111117, MaterialTheme.$stable).getLabelSmall(), composer1111111117, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer1111111117);
                    ComposerKt.sourceInformationMarkerEnd(composer1111111117);
                    composer12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    mutedText = mutedText2;
                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12582966, 56);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    mutedText = mutedText2;
                    composer3.startReplaceGroup(662496319);
                    composer3.endReplaceGroup();
                }
                TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer1111111113.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer1111111113);
                ComposerKt.sourceInformationMarkerEnd(composer1111111113);
                ComposerKt.sourceInformationMarkerEnd(composer1111111113);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function116;
            } else {
                compositionLocalMap = currentCompositionLocalMap;
                measurePolicy2 = measurePolicyRowMeasurePolicy;
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash23);
            Updater.set-impl(composer4, modifierMaterializeModifier23, ComposeUiNode.Companion.getSetModifier());
            int i111111118 = (i311 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i111111119 = ((438 >> 6) & 112) | 6;
            RowScope rowScope11111119 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, 201651449, "C162@7170L625,178@7813L39,180@7870L2031:RabbitHome.kt#pw7u79");
            Modifier modifierWeight$default8 = RowScope.weight$default(rowScope11111119, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy10 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap1111111 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111114 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default8);
            constructor3 = ComposeUiNode.Companion.getConstructor();
            int i112110 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function10 = constructor3;
                composer3.createNode(function10);
            } else {
                function10 = constructor3;
                composer3.useNode();
            }
            composer5 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap1111111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash1111111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer5.getInserting()) {
            }
            composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash1111111);
            Updater.set-impl(composer5, modifierMaterializeModifier11111114, ComposeUiNode.Companion.getSetModifier());
            int i112111 = (i112110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope11110 = ColumnScopeInstance.INSTANCE;
            int i112112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, 1410335448, "C165@7324L10,163@7231L184,168@7436L40,171@7596L10,169@7497L280:RabbitHome.kt#pw7u79");
            TextKt.Text--4IGK_g(greeting, (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getHeadlineSmall(), composer3, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(3)), composer3, 6);
            TextKt.Text--4IGK_g(statusSubtitle, (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getBodySmall(), composer3, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer3, 6);
            Alignment.Vertical centerVertically11110 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal112 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier115 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy111111 = RowKt.rowMeasurePolicy(horizontal112, centerVertically11110, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap1111112 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11111115 = ComposedModifierKt.materializeModifier(composer3, modifier115);
            constructor4 = ComposeUiNode.Companion.getConstructor();
            int i112113 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function11 = constructor4;
                composer3.createNode(function11);
            } else {
                function11 = constructor4;
                composer3.useNode();
            }
            composer6 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer6, measurePolicyRowMeasurePolicy111111, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap1111112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash1111112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer6.getInserting()) {
                composer7 = composer3;
                composer8 = composer3;
                if (!Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                }
                Updater.set-impl(composer6, modifierMaterializeModifier11111115, ComposeUiNode.Companion.getSetModifier());
                int i1111111110 = (i112113 >> 6) & 14;
                Composer composer1111111118 = composer8;
                ComposerKt.sourceInformationMarkerStart(composer1111111118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope111111110 = RowScopeInstance.INSTANCE;
                int i1111111111 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer1111111118, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
                Composer composer1111111119 = composer2;
                isPrivate2 = isPrivate;
                $composer2 = $composer3;
                SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer1111111118, 54), composer1111111118, (($dirty2 >> 9) & 14) | 3120, 6, 740);
                Function0<Unit> function117 = function9;
                IconButtonKt.IconButton(function117, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer1111111118, 54), composer1111111118, (($dirty2 >> 21) & 14) | 196656, 28);
                ComposerKt.sourceInformationMarkerEnd(composer1111111118);
                ComposerKt.sourceInformationMarkerEnd(composer1111111118);
                composer8.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer3, 54), composer3, 12607542, 40);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
                AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
                Modifier modifierFillMaxWidth$default11116 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontal113 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy111112 = RowKt.rowMeasurePolicy(horizontal113, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap1111113 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11111116 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11116);
                constructor5 = ComposeUiNode.Companion.getConstructor();
                int i1111111112 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor5);
                } else {
                    composer3.useNode();
                }
                composer9 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer9, measurePolicyRowMeasurePolicy111112, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer9, currentCompositionLocalMap1111113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer9.getInserting()) {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                } else {
                    composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
                }
                Updater.set-impl(composer9, modifierMaterializeModifier11111116, ComposeUiNode.Companion.getSetModifier());
                int i1111111113 = (i1111111112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i212114 = ((54 >> 6) & 112) | 6;
                rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
                m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
                m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
                if (isPrivate2) {
                    composer3.startReplaceGroup(-587914941);
                    ComposerKt.sourceInformation(composer3, "422@18590L431");
                    m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(-587462310);
                    composer3.endReplaceGroup();
                }
                m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                if (recentBookmarks.isEmpty()) {
                    composer3.startReplaceGroup(658884881);
                    ComposerKt.sourceInformation(composer3, "447@19607L3726");
                    Arrangement.Vertical vertical17 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier116 = Modifier.Companion;
                    measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical17, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111117 = ComposedModifierKt.materializeModifier(composer3, modifier116);
                    constructor6 = ComposeUiNode.Companion.getConstructor();
                    int i212115 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor6);
                    } else {
                        composer3.useNode();
                    }
                    composer10 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1111113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer10.getInserting()) {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                        if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                        }
                        Updater.set-impl(composer10, modifierMaterializeModifier11111117, ComposeUiNode.Companion.getSetModifier());
                        int i2111111111111111111110 = (i212115 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope11111 = ColumnScopeInstance.INSTANCE;
                        int i2111111111111111111111 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                        Modifier modifierFillMaxWidth$default11117 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Arrangement.Horizontal spaceBetween1113 = Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical centerVertically11111 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy111113 = RowKt.rowMeasurePolicy(spaceBetween1113, centerVertically11111, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap1111114 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier11111118 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11117);
                        constructor7 = ComposeUiNode.Companion.getConstructor();
                        int i2111111111111111111112 = ((((438 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            function12 = constructor7;
                            composer3.createNode(function12);
                        } else {
                            function12 = constructor7;
                            composer3.useNode();
                        }
                        composer11 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer11, measurePolicyRowMeasurePolicy111113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer11, currentCompositionLocalMap1111114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash1111114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (composer11.getInserting()) {
                            composer12 = composer3;
                            if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                            }
                            Updater.set-impl(composer11, modifierMaterializeModifier11111118, ComposeUiNode.Companion.getSetModifier());
                            int i2111111111111111111113 = (i2111111111111111111112 >> 6) & 14;
                            Composer composer11111111110 = composer12;
                            ComposerKt.sourceInformationMarkerStart(composer11111111110, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope111111111 = RowScopeInstance.INSTANCE;
                            int i2111111111111111111114 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart(composer11111111110, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                            TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111110, MaterialTheme.$stable).getTitleSmall(), composer11111111110, 6, 0, 65530);
                            TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111110, MaterialTheme.$stable).getLabelSmall(), composer11111111110, 0, 0, 65530);
                            ComposerKt.sourceInformationMarkerEnd(composer11111111110);
                            ComposerKt.sourceInformationMarkerEnd(composer11111111110);
                            composer12.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            ComposerKt.sourceInformationMarkerEnd(composer12);
                            mutedText = mutedText2;
                            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj3, Object obj4) {
                                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                                }
                            }, composer3, 54), composer3, 12582966, 56);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        } else {
                            composer12 = composer3;
                        }
                        composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                        composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1111114);
                        Updater.set-impl(composer11, modifierMaterializeModifier11111118, ComposeUiNode.Companion.getSetModifier());
                        int i2111111111111111111115 = (i2111111111111111111112 >> 6) & 14;
                        Composer composer11111111111 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer11111111111, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope111111112 = RowScopeInstance.INSTANCE;
                        int i2111111111111111111116 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11111111111, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111111, MaterialTheme.$stable).getTitleSmall(), composer11111111111, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111111, MaterialTheme.$stable).getLabelSmall(), composer11111111111, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer11111111111);
                        ComposerKt.sourceInformationMarkerEnd(composer11111111111);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                        compositionLocalMap2 = currentCompositionLocalMap2;
                    }
                    composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                    composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash1111113);
                    Updater.set-impl(composer10, modifierMaterializeModifier11111117, ComposeUiNode.Companion.getSetModifier());
                    int i2111111111111111111117 = (i212115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope11112 = ColumnScopeInstance.INSTANCE;
                    int i2111111111111111111118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                    Modifier modifierFillMaxWidth$default11118 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal spaceBetween1114 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically11112 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111114 = RowKt.rowMeasurePolicy(spaceBetween1114, centerVertically11112, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1111115 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier11111119 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11118);
                    constructor7 = ComposeUiNode.Companion.getConstructor();
                    int i2111111111111111111119 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function12 = constructor7;
                        composer3.createNode(function12);
                    } else {
                        function12 = constructor7;
                        composer3.useNode();
                    }
                    composer11 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer11, measurePolicyRowMeasurePolicy111114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer11, currentCompositionLocalMap1111115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1111115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer11.getInserting()) {
                        composer12 = composer3;
                        if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                        }
                        Updater.set-impl(composer11, modifierMaterializeModifier11111119, ComposeUiNode.Companion.getSetModifier());
                        int i21111111111111111111110 = (i2111111111111111111119 >> 6) & 14;
                        Composer composer11111111112 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer11111111112, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope111111113 = RowScopeInstance.INSTANCE;
                        int i21111111111111111111111 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11111111112, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111112, MaterialTheme.$stable).getTitleSmall(), composer11111111112, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111112, MaterialTheme.$stable).getLabelSmall(), composer11111111112, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer11111111112);
                        ComposerKt.sourceInformationMarkerEnd(composer11111111112);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        composer12 = composer3;
                    }
                    composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                    composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1111115);
                    Updater.set-impl(composer11, modifierMaterializeModifier11111119, ComposeUiNode.Companion.getSetModifier());
                    int i21111111111111111111112 = (i2111111111111111111119 >> 6) & 14;
                    Composer composer11111111113 = composer12;
                    ComposerKt.sourceInformationMarkerStart(composer11111111113, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope111111114 = RowScopeInstance.INSTANCE;
                    int i21111111111111111111113 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11111111113, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111113, MaterialTheme.$stable).getTitleSmall(), composer11111111113, 6, 0, 65530);
                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111113, MaterialTheme.$stable).getLabelSmall(), composer11111111113, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer11111111113);
                    ComposerKt.sourceInformationMarkerEnd(composer11111111113);
                    composer12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    mutedText = mutedText2;
                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12582966, 56);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    mutedText = mutedText2;
                    composer3.startReplaceGroup(662496319);
                    composer3.endReplaceGroup();
                }
                TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer1111111119.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer1111111119);
                ComposerKt.sourceInformationMarkerEnd(composer1111111119);
                ComposerKt.sourceInformationMarkerEnd(composer1111111119);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function8 = function117;
            } else {
                composer7 = composer3;
                composer8 = composer3;
            }
            composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
            composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash1111112);
            Updater.set-impl(composer6, modifierMaterializeModifier11111115, ComposeUiNode.Companion.getSetModifier());
            int i1111111114 = (i112113 >> 6) & 14;
            Composer composer11111111114 = composer8;
            ComposerKt.sourceInformationMarkerStart(composer11111111114, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope111111115 = RowScopeInstance.INSTANCE;
            int i1111111115 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer11111111114, -1831372637, "C190@8359L1049,184@8054L1354,215@9567L316,212@9430L453:RabbitHome.kt#pw7u79");
            Composer composer11111111115 = composer2;
            isPrivate2 = isPrivate;
            $composer2 = $composer3;
            SurfaceKt.Surface-o_FOJdg(function2, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getPill(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1995157040, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj3, Object obj4) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$0(uiState, mutedText2, isPrivate2, primaryText, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer11111111114, 54), composer11111111114, (($dirty2 >> 9) & 14) | 3120, 6, 740);
            Function0<Unit> function118 = function9;
            IconButtonKt.IconButton(function118, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-382395522, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj3, Object obj4) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$0$1$1(mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer11111111114, 54), composer11111111114, (($dirty2 >> 21) & 14) | 196656, 28);
            ComposerKt.sourceInformationMarkerEnd(composer11111111114);
            ComposerKt.sourceInformationMarkerEnd(composer11111111114);
            composer8.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            SurfaceKt.Surface-T9BRK9s(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(54), 0.0f, 2, (Object) null), RabbitShapes.INSTANCE.getField(), cardColor, 0L, Dp.constructor-impl(2), 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(254984136, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj3, Object obj4) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1(accent, primaryText, function1, isPrivate2, colors, function0, homeQuery$delegate, mutedText2, hasQuery$delegate, uiState, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer3, 54), composer3, 12607542, 40);
            AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowPrivacyStats(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(2113071915, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2(cardBorder, function2, cardColor, blocked, primaryText, mutedText2, savedMbText, fasterSeconds, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
            AnimatedVisibilityKt.AnimatedVisibility(columnScope1114, appearance.getShowSpeedDial(), (Modifier) null, EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.expandVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null).plus(EnterExitTransitionKt.shrinkVertically$default((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1912922668, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3(speedDialRows, cardColor, cardBorder, primaryText, function1, (AnimatedVisibilityScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer3, 54), composer3, (i310 & 14) | 1600512, 18);
            Modifier modifierFillMaxWidth$default11119 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal114 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy111115 = RowKt.rowMeasurePolicy(horizontal114, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap1111116 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111111110 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default11119);
            constructor5 = ComposeUiNode.Companion.getConstructor();
            int i1111111116 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor5);
            } else {
                composer3.useNode();
            }
            composer9 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer9, measurePolicyRowMeasurePolicy111115, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer9, currentCompositionLocalMap1111116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer9.getInserting()) {
                composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
            } else {
                composer9.updateRememberedValue(Integer.valueOf(iHashCode5));
                composer9.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash);
            }
            Updater.set-impl(composer9, modifierMaterializeModifier111111110, ComposeUiNode.Companion.getSetModifier());
            int i1111111117 = (i1111111116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i212116 = ((54 >> 6) & 112) | 6;
            rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -588700015, "C401@17738L388,411@18143L392,433@19056L388:RabbitHome.kt#pw7u79");
            m356HomeActionxBv1rpU("Shields", SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function2, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 9) & 3670016) | 6, 0);
            m356HomeActionxBv1rpU("Downloads", DownloadKt.getDownload(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function5, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, ($dirty2 & 3670016) | 6, 0);
            if (isPrivate2) {
                composer3.startReplaceGroup(-587914941);
                ComposerKt.sourceInformation(composer3, "422@18590L431");
                m356HomeActionxBv1rpU("Private", VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function3, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 6) & 3670016) | 6, 0);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(-587462310);
                composer3.endReplaceGroup();
            }
            m356HomeActionxBv1rpU("Theme", PaletteKt.getPalette(Icons.INSTANCE.getDefault()), accent, cardColor, cardBorder, primaryText, function4, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, (($dirty2 << 3) & 3670016) | 6, 0);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (recentBookmarks.isEmpty()) {
                composer3.startReplaceGroup(658884881);
                ComposerKt.sourceInformation(composer3, "447@19607L3726");
                Arrangement.Vertical vertical18 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier117 = Modifier.Companion;
                measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical18, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111111111 = ComposedModifierKt.materializeModifier(composer3, modifier117);
                constructor6 = ComposeUiNode.Companion.getConstructor();
                int i212117 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor6);
                } else {
                    composer3.useNode();
                }
                composer10 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer10, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash1111116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer10.getInserting()) {
                    measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                    compositionLocalMap2 = currentCompositionLocalMap2;
                    if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode6))) {
                    }
                    Updater.set-impl(composer10, modifierMaterializeModifier111111111, ComposeUiNode.Companion.getSetModifier());
                    int i21111111111111111111114 = (i212117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope11113 = ColumnScopeInstance.INSTANCE;
                    int i21111111111111111111115 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                    Modifier modifierFillMaxWidth$default111110 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    Arrangement.Horizontal spaceBetween1115 = Arrangement.INSTANCE.getSpaceBetween();
                    Alignment.Vertical centerVertically11113 = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy111116 = RowKt.rowMeasurePolicy(spaceBetween1115, centerVertically11113, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap1111117 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier111111112 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default111110);
                    constructor7 = ComposeUiNode.Companion.getConstructor();
                    int i21111111111111111111116 = ((((438 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        function12 = constructor7;
                        composer3.createNode(function12);
                    } else {
                        function12 = constructor7;
                        composer3.useNode();
                    }
                    composer11 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer11, measurePolicyRowMeasurePolicy111116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer11, currentCompositionLocalMap1111117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash1111117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (composer11.getInserting()) {
                        composer12 = composer3;
                        if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                        }
                        Updater.set-impl(composer11, modifierMaterializeModifier111111112, ComposeUiNode.Companion.getSetModifier());
                        int i21111111111111111111117 = (i21111111111111111111116 >> 6) & 14;
                        Composer composer11111111116 = composer12;
                        ComposerKt.sourceInformationMarkerStart(composer11111111116, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope111111116 = RowScopeInstance.INSTANCE;
                        int i21111111111111111111118 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11111111116, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                        TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111116, MaterialTheme.$stable).getTitleSmall(), composer11111111116, 6, 0, 65530);
                        TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111116, MaterialTheme.$stable).getLabelSmall(), composer11111111116, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd(composer11111111116);
                        ComposerKt.sourceInformationMarkerEnd(composer11111111116);
                        composer12.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        ComposerKt.sourceInformationMarkerEnd(composer12);
                        mutedText = mutedText2;
                        SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj3, Object obj4) {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composer3, 54), composer3, 12582966, 56);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endReplaceGroup();
                    } else {
                        composer12 = composer3;
                    }
                    composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                    composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1111117);
                    Updater.set-impl(composer11, modifierMaterializeModifier111111112, ComposeUiNode.Companion.getSetModifier());
                    int i21111111111111111111119 = (i21111111111111111111116 >> 6) & 14;
                    Composer composer11111111117 = composer12;
                    ComposerKt.sourceInformationMarkerStart(composer11111111117, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope111111117 = RowScopeInstance.INSTANCE;
                    int i211111111111111111111110 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11111111117, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111117, MaterialTheme.$stable).getTitleSmall(), composer11111111117, 6, 0, 65530);
                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111117, MaterialTheme.$stable).getLabelSmall(), composer11111111117, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer11111111117);
                    ComposerKt.sourceInformationMarkerEnd(composer11111111117);
                    composer12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    mutedText = mutedText2;
                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12582966, 56);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    measurePolicy3 = measurePolicyColumnMeasurePolicy2;
                    compositionLocalMap2 = currentCompositionLocalMap2;
                }
                composer10.updateRememberedValue(Integer.valueOf(iHashCode6));
                composer10.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash1111116);
                Updater.set-impl(composer10, modifierMaterializeModifier111111111, ComposeUiNode.Companion.getSetModifier());
                int i211111111111111111111111 = (i212117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope11114 = ColumnScopeInstance.INSTANCE;
                int i211111111111111111111112 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, 710934405, "C448@19687L719,470@20677L2638,465@20428L2887:RabbitHome.kt#pw7u79");
                Modifier modifierFillMaxWidth$default111111 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal spaceBetween1116 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically11114 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy111117 = RowKt.rowMeasurePolicy(spaceBetween1116, centerVertically11114, composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap1111118 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier111111113 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default111111);
                constructor7 = ComposeUiNode.Companion.getConstructor();
                int i211111111111111111111113 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function12 = constructor7;
                    composer3.createNode(function12);
                } else {
                    function12 = constructor7;
                    composer3.useNode();
                }
                composer11 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer11, measurePolicyRowMeasurePolicy111117, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer11, currentCompositionLocalMap1111118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash1111118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer11.getInserting()) {
                    composer12 = composer3;
                    if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                    }
                    Updater.set-impl(composer11, modifierMaterializeModifier111111113, ComposeUiNode.Companion.getSetModifier());
                    int i211111111111111111111114 = (i211111111111111111111113 >> 6) & 14;
                    Composer composer11111111118 = composer12;
                    ComposerKt.sourceInformationMarkerStart(composer11111111118, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope111111118 = RowScopeInstance.INSTANCE;
                    int i211111111111111111111115 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer11111111118, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                    TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111118, MaterialTheme.$stable).getTitleSmall(), composer11111111118, 6, 0, 65530);
                    TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111118, MaterialTheme.$stable).getLabelSmall(), composer11111111118, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer11111111118);
                    ComposerKt.sourceInformationMarkerEnd(composer11111111118);
                    composer12.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    mutedText = mutedText2;
                    SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj3, Object obj4) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composer3, 54), composer3, 12582966, 56);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endReplaceGroup();
                } else {
                    composer12 = composer3;
                }
                composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
                composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash1111118);
                Updater.set-impl(composer11, modifierMaterializeModifier111111113, ComposeUiNode.Companion.getSetModifier());
                int i211111111111111111111116 = (i211111111111111111111113 >> 6) & 14;
                Composer composer11111111119 = composer12;
                ComposerKt.sourceInformationMarkerStart(composer11111111119, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope111111119 = RowScopeInstance.INSTANCE;
                int i211111111111111111111117 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer11111111119, -1683347906, "C455@20049L10,453@19945L200,460@20290L10,458@20170L214:RabbitHome.kt#pw7u79");
                TextKt.Text--4IGK_g("Bookmarks", (Modifier) null, primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111119, MaterialTheme.$stable).getTitleSmall(), composer11111111119, 6, 0, 65530);
                TextKt.Text--4IGK_g(String.valueOf(uiState.getBookmarks().size()), (Modifier) null, mutedText2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11111111119, MaterialTheme.$stable).getLabelSmall(), composer11111111119, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer11111111119);
                ComposerKt.sourceInformationMarkerEnd(composer11111111119);
                composer12.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer12);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                ComposerKt.sourceInformationMarkerEnd(composer12);
                mutedText = mutedText2;
                SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RabbitShapes.INSTANCE.getCard(), cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), cardBorder), ComposableLambdaKt.rememberComposableLambda(119955415, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1(recentBookmarks, function1, cardBorder, primaryText, mutedText2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer3, 54), composer3, 12582966, 56);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            } else {
                mutedText = mutedText2;
                composer3.startReplaceGroup(662496319);
                composer3.endReplaceGroup();
            }
            TextKt.Text--4IGK_g("Rabbit Browser · Shields, proxy and stats stay on this device", PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, Dp.constructor-impl(12), 5, (Object) null), Color.copy-wmQWz5c$default(mutedText, 0.75f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 54, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer11111111115.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer11111111115);
            ComposerKt.sourceInformationMarkerEnd(composer11111111115);
            ComposerKt.sourceInformationMarkerEnd(composer11111111115);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function8 = function118;
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
            function8 = function7;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj3, Object obj4) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$12(uiState, function1, function0, function2, function3, function4, function5, function8, $changed, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final String RabbitHomeDashboard$lambda$2(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RabbitHomeDashboard$lambda$4$0(MutableState $homeQuery$delegate) {
        return RabbitHomeDashboard$lambda$2($homeQuery$delegate).length() > 0;
    }

    private static final boolean RabbitHomeDashboard$lambda$5(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$0$1$0(BrowserUiState $uiState, long $mutedText, boolean $isPrivate, long $primaryText, Composer $composer, int $changed) {
        Function0 function0;
        ComposerKt.sourceInformation($composer, "C191@8385L1001:RabbitHome.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1995157040, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:191)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(12), Dp.constructor-impl(8));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(7));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i3 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 262026846, "C196@8695L389,206@9255L10,204@9113L247:RabbitHome.kt#pw7u79");
            BoxKt.Box(BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $uiState.getShieldEnabled() ? ThemeKt.getBraveShieldGreen() : $mutedText, RoundedCornerShapeKt.getCircleShape()), $composer, 0);
            TextKt.Text--4IGK_g($isPrivate ? "Private" : "Protected", (Modifier) null, $primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), $composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$0$1$1(long $mutedText, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C216@9593L268:RabbitHome.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-382395522, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:216)");
            }
            IconKt.Icon-ww6aTOc(ExploreKt.getExplore(Icons.INSTANCE.getDefault()), "Take App Tour", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), $mutedText, $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:37:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:40:0x031a  */
    /* JADX WARN: Code duplicated, block: B:42:0x033b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0349  */
    /* JADX WARN: Code duplicated, block: B:45:0x038d  */
    /* JADX WARN: Code duplicated, block: B:47:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:48:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x0429  */
    public static final Unit RabbitHomeDashboard$lambda$11$0$1(long $accent, long $primaryText, final Function1 $onSearchOrUrl, boolean $isPrivate, ColorScheme $colors, Function0 $onOpenSearchEnginePicker, final MutableState $homeQuery$delegate, final long $mutedText, final State $hasQuery$delegate, final BrowserUiState $uiState, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        boolean zChanged;
        Object objRememberedValue;
        Object objRememberedValue2;
        long jColor;
        Object objRememberedValue3;
        ComposerKt.sourceInformation($composer, "C236@10299L3758:RabbitHome.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(254984136, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:236)");
            }
            Modifier modifier = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(4), Dp.constructor-impl(6), Dp.constructor-impl(4));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                i = iHashCode;
            } else {
                i = iHashCode;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(i))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 2104791955, "C242@10579L233,248@10833L40,264@11661L295,251@10993L18,272@12024L397,249@10894L1549:RabbitHome.kt#pw7u79");
                IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $accent, $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                String strRabbitHomeDashboard$lambda$2 = RabbitHomeDashboard$lambda$2($homeQuery$delegate);
                Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null);
                TextStyle textStyle = new TextStyle($primaryText, TextUnitKt.getSp(15), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
                Brush solidColor = new SolidColor($accent, (DefaultConstructorMarker) null);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getGo-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1591948627, "CC(remember):RabbitHome.kt#9igjgp");
                zChanged = $composer.changed($onSearchOrUrl);
                objRememberedValue = $composer.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$0$0($onSearchOrUrl, $homeQuery$delegate, (KeyboardActionScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                KeyboardActions keyboardActions = new KeyboardActions((Function1) null, (Function1) objRememberedValue, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 61, (DefaultConstructorMarker) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1591926974, "CC(remember):RabbitHome.kt#9igjgp");
                objRememberedValue2 = $composer.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda9
                        public final Object invoke(Object obj) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$1$0($homeQuery$delegate, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                BasicTextFieldKt.BasicTextField(strRabbitHomeDashboard$lambda$2, (Function1) objRememberedValue2, modifier2, false, false, textStyle, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, ComposableLambdaKt.rememberComposableLambda(1791627305, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$2($mutedText, $hasQuery$delegate, (Function2) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer, 54), $composer, 102236208, 196608, 15896);
                if (RabbitHomeDashboard$lambda$5($hasQuery$delegate)) {
                    $composer.startReplaceGroup(2106585397);
                    ComposerKt.sourceInformation($composer, "285@12554L18,287@12660L341,284@12504L497");
                    ComposerKt.sourceInformationMarkerStart($composer, 1591976926, "CC(remember):RabbitHome.kt#9igjgp");
                    objRememberedValue3 = $composer.rememberedValue();
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Object obj = new Function0() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda12
                            public final Object invoke() {
                                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$3$0($homeQuery$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj);
                        objRememberedValue3 = obj;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    IconButtonKt.IconButton((Function0) objRememberedValue3, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1913902812, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda13
                        public final Object invoke(Object obj2, Object obj3) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$4($mutedText, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer, 54), $composer, 196662, 28);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(2107170708);
                    ComposerKt.sourceInformation($composer, "301@13395L622,296@13055L962");
                    Shape pill = RabbitShapes.INSTANCE.getPill();
                    if ($isPrivate) {
                        jColor = ColorKt.Color(4281543754L);
                    } else {
                        jColor = Color.copy-wmQWz5c$default($colors.getSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    }
                    SurfaceKt.Surface-o_FOJdg($onOpenSearchEnginePicker, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(36), 0.0f, 2, (Object) null), false, pill, jColor, 0L, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1890337765, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda14
                        public final Object invoke(Object obj2, Object obj3) {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$5($uiState, $mutedText, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer, 54), $composer, 3120, 6, 996);
                    $composer.endReplaceGroup();
                }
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
            composer.updateRememberedValue(Integer.valueOf(i));
            composer.apply(Integer.valueOf(i), setCompositeKeyHash);
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i5 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 2104791955, "C242@10579L233,248@10833L40,264@11661L295,251@10993L18,272@12024L397,249@10894L1549:RabbitHome.kt#pw7u79");
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $accent, $composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            String strRabbitHomeDashboard$lambda$3 = RabbitHomeDashboard$lambda$2($homeQuery$delegate);
            Modifier modifier3 = PaddingKt.padding-VpY3zN4$default(RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, Dp.constructor-impl(12), 1, (Object) null);
            TextStyle textStyle2 = new TextStyle($primaryText, TextUnitKt.getSp(15), FontWeight.Companion.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (DefaultConstructorMarker) null);
            Brush solidColor2 = new SolidColor($accent, (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getGo-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1591948627, "CC(remember):RabbitHome.kt#9igjgp");
            zChanged = $composer.changed($onSearchOrUrl);
            objRememberedValue = $composer.rememberedValue();
            if (!zChanged) {
            }
            objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj2) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$0$0($onSearchOrUrl, $homeQuery$delegate, (KeyboardActionScope) obj2);
                }
            };
            $composer.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd($composer);
            KeyboardActions keyboardActions2 = new KeyboardActions((Function1) null, (Function1) objRememberedValue, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 61, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1591926974, "CC(remember):RabbitHome.kt#9igjgp");
            objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj2) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$1$0($homeQuery$delegate, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            BasicTextFieldKt.BasicTextField(strRabbitHomeDashboard$lambda$3, (Function1) objRememberedValue2, modifier3, false, false, textStyle2, keyboardOptions2, keyboardActions2, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor2, ComposableLambdaKt.rememberComposableLambda(1791627305, true, new Function3() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$2($mutedText, $hasQuery$delegate, (Function2) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 102236208, 196608, 15896);
            if (RabbitHomeDashboard$lambda$5($hasQuery$delegate)) {
                $composer.startReplaceGroup(2106585397);
                ComposerKt.sourceInformation($composer, "285@12554L18,287@12660L341,284@12504L497");
                ComposerKt.sourceInformationMarkerStart($composer, 1591976926, "CC(remember):RabbitHome.kt#9igjgp");
                objRememberedValue3 = $composer.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$3$0($homeQuery$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                    objRememberedValue3 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                IconButtonKt.IconButton((Function0) objRememberedValue3, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1913902812, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$4($mutedText, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), $composer, 196662, 28);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(2107170708);
                ComposerKt.sourceInformation($composer, "301@13395L622,296@13055L962");
                Shape pill2 = RabbitShapes.INSTANCE.getPill();
                if ($isPrivate) {
                    jColor = ColorKt.Color(4281543754L);
                } else {
                    jColor = Color.copy-wmQWz5c$default($colors.getSurfaceVariant-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                }
                SurfaceKt.Surface-o_FOJdg($onOpenSearchEnginePicker, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(36), 0.0f, 2, (Object) null), false, pill2, jColor, 0L, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1890337765, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda14
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$1$0$5($uiState, $mutedText, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), $composer, 3120, 6, 996);
                $composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$1$0$1$0(MutableState $homeQuery$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $homeQuery$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$1$0$0$0(Function1 $onSearchOrUrl, MutableState $homeQuery$delegate, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        String target = StringsKt.trim(RabbitHomeDashboard$lambda$2($homeQuery$delegate)).toString();
        if (target.length() > 0) {
            $onSearchOrUrl.invoke(target);
            $homeQuery$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$1$0$2(long $mutedText, State $hasQuery$delegate, Function2 inner, Composer $composer, int $changed) {
        int $dirty;
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(inner, "inner");
        ComposerKt.sourceInformation(composer, "CN(inner)280@12388L7:RabbitHome.kt#pw7u79");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= composer.changedInstance(inner) ? 4 : 2;
        }
        if (composer.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1791627305, $dirty2, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:273)");
            }
            if (!RabbitHomeDashboard$lambda$5($hasQuery$delegate)) {
                composer.startReplaceGroup(810518144);
                ComposerKt.sourceInformation(composer, "274@12112L217");
                $dirty = $dirty2;
                TextKt.Text--4IGK_g("Search or enter address", (Modifier) null, $mutedText, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3078, 0, 131058);
                composer = $composer;
                composer.endReplaceGroup();
            } else {
                $dirty = $dirty2;
                composer.startReplaceGroup(810788185);
                composer.endReplaceGroup();
            }
            inner.invoke(composer, Integer.valueOf($dirty & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$1$0$3$0(MutableState $homeQuery$delegate) {
        $homeQuery$delegate.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$1$0$4(long $mutedText, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C288@12690L285:RabbitHome.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1913902812, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:288)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Clear search", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $mutedText, $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$1$0$5(BrowserUiState $uiState, long $mutedText, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C302@13425L566:RabbitHome.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1890337765, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:302)");
            }
            Alignment center = Alignment.Companion.getCenter();
            Modifier modifier = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(12), Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i3 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -631300107, "C308@13801L10,306@13660L301:RabbitHome.kt#pw7u79");
            TextKt.Text--4IGK_g($uiState.getSearchEngine().getDisplayName(), (Modifier) null, $mutedText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3072, 57338);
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
    public static final Unit RabbitHomeDashboard$lambda$11$0$2(final long $cardBorder, Function0 $onOpenShields, long $cardColor, final long $blocked, final long $primaryText, final long $mutedText, final String $savedMbText, final long $fasterSeconds, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C330@14617L1439,324@14343L1713:RabbitHome.kt#pw7u79");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2113071915, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:324)");
        }
        SurfaceKt.Surface-o_FOJdg($onOpenShields, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, RabbitShapes.INSTANCE.getCard(), $cardColor, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), $cardBorder), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-435291456, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda19
            public final Object invoke(Object obj, Object obj2) {
                return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$2$0($blocked, $primaryText, $mutedText, $cardBorder, $savedMbText, $fasterSeconds, (Composer) obj, ((Integer) obj2).intValue());
            }
        }, $composer, 54), $composer, 3120, 6, 740);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0209  */
    public static final Unit RabbitHomeDashboard$lambda$11$0$2$0(long $blocked, long $primaryText, long $mutedText, long $cardBorder, String $savedMbText, long $fasterSeconds, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        ComposerKt.sourceInformation($composer, "C331@14639L1399:RabbitHome.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-435291456, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:331)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(8), Dp.constructor-impl(16));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                Composer composer3 = composer;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i3 = ((384 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -263187611, "C337@14926L314,344@15265L33,345@15323L301,352@15649L33,353@15707L309:RabbitHome.kt#pw7u79");
                m357HomeMetrict6yy7ic(String.valueOf($blocked), "Trackers blocked", $primaryText, $mutedText, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, 48, 0);
                m358MetricDividerek8zF_U($cardBorder, composer3, 0);
                m357HomeMetrict6yy7ic($savedMbText, "Data saved", $primaryText, $mutedText, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, 48, 0);
                m358MetricDividerek8zF_U($cardBorder, composer3, 0);
                m357HomeMetrict6yy7ic($fasterSeconds + "s", "Time saved", $primaryText, $mutedText, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer3, 48, 0);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer2.updateRememberedValue(Integer.valueOf(iHashCode));
            composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i4 = (i >> 6) & 14;
            Composer composer4 = composer;
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i5 = ((384 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -263187611, "C337@14926L314,344@15265L33,345@15323L301,352@15649L33,353@15707L309:RabbitHome.kt#pw7u79");
            m357HomeMetrict6yy7ic(String.valueOf($blocked), "Trackers blocked", $primaryText, $mutedText, RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), composer4, 48, 0);
            m358MetricDividerek8zF_U($cardBorder, composer4, 0);
            m357HomeMetrict6yy7ic($savedMbText, "Data saved", $primaryText, $mutedText, RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), composer4, 48, 0);
            m358MetricDividerek8zF_U($cardBorder, composer4, 0);
            m357HomeMetrict6yy7ic($fasterSeconds + "s", "Time saved", $primaryText, $mutedText, RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null), composer4, 48, 0);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x015e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0200  */
    /* JADX WARN: Code duplicated, block: B:29:0x020c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0212  */
    /* JADX WARN: Code duplicated, block: B:42:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x030b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0374 A[LOOP:2: B:52:0x0372->B:53:0x0374, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:63:0x031a A[SYNTHETIC] */
    public static final Unit RabbitHomeDashboard$lambda$11$0$3(List $speedDialRows, long $cardColor, long $cardBorder, long $primaryText, final Function1 $onSearchOrUrl, AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        Composer composer2;
        int i;
        int i2;
        String str;
        List<List> list;
        Composer composer3;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer4;
        Composer composer5;
        int i3;
        RowScope rowScope;
        List<SpeedDialItem> list2;
        RowScope rowScope2;
        int size;
        int i4;
        boolean zChanged;
        Object objRememberedValue;
        Composer composer6;
        Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C370@16326L1187:RabbitHome.kt#pw7u79");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1912922668, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:370)");
        }
        Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14));
        int i5 = 0;
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Modifier modifier = Modifier.Companion;
        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
        Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
        int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
        String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor2;
            $composer.createNode(function0);
        } else {
            function0 = constructor2;
            $composer.useNode();
        }
        Composer composer7 = Updater.constructor-impl($composer);
        Updater.set-impl(composer7, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
        Updater.set-impl(composer7, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
        Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
        if (!composer7.getInserting()) {
            composer = $composer;
            if (!Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(iHashCode2))) {
            }
            Updater.set-impl(composer7, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i7 = (i6 >> 6) & 14;
            composer2 = composer;
            i = 0;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            i2 = ((48 >> 6) & 112) | 6;
            str = "C:RabbitHome.kt#pw7u79";
            ComposerKt.sourceInformationMarkerStart(composer2, -1921537596, "C:RabbitHome.kt#pw7u79");
            composer2.startReplaceGroup(-1308910639);
            ComposerKt.sourceInformation(composer2, "*372@16466L1007");
            list = $speedDialRows;
            for (List list3 : list) {
                Iterable iterable = list;
                composer3 = composer2;
                int i8 = i;
                int i9 = i2;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                int i10 = i5;
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i11 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str2);
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function1 = constructor;
                    composer3.createNode(function1);
                } else {
                    function1 = constructor;
                    composer3.useNode();
                }
                String str3 = str2;
                composer4 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                composer5 = composer3;
                i3 = 0;
                ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i13 = ((54 >> 6) & 112) | 6;
                rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer5, 246504214, str);
                composer5.startReplaceGroup(285046535);
                ComposerKt.sourceInformation(composer5, "*384@17131L27,377@16730L530");
                list2 = list3;
                for (final SpeedDialItem speedDialItem : list2) {
                    Iterable iterable2 = list2;
                    String label = speedDialItem.getLabel();
                    String url = speedDialItem.getUrl();
                    long jM363getTint0d7_KjU = speedDialItem.m363getTint0d7_KjU();
                    String str4 = str;
                    int i14 = i3;
                    ComposerKt.sourceInformationMarkerStart(composer5, 856105715, "CC(remember):RabbitHome.kt#9igjgp");
                    zChanged = composer5.changed($onSearchOrUrl) | composer5.changed(speedDialItem);
                    Composer composer8 = composer5;
                    objRememberedValue = composer8.rememberedValue();
                    if (!zChanged) {
                        composer6 = composer5;
                        if (objRememberedValue == Composer.Companion.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        m359SpeedTilexBv1rpU(label, url, jM363getTint0d7_KjU, $cardColor, $cardBorder, $primaryText, (Function0) objRememberedValue, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer6, 0, 0);
                        composer5 = composer6;
                        rowScope = rowScope;
                        list2 = iterable2;
                        str = str4;
                        i3 = i14;
                    } else {
                        composer6 = composer5;
                    }
                    objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3$0$0$0$0$0$0($onSearchOrUrl, speedDialItem);
                        }
                    };
                    composer8.updateRememberedValue(objRememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    m359SpeedTilexBv1rpU(label, url, jM363getTint0d7_KjU, $cardColor, $cardBorder, $primaryText, (Function0) objRememberedValue, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer6, 0, 0);
                    composer5 = composer6;
                    rowScope = rowScope;
                    list2 = iterable2;
                    str = str4;
                    i3 = i14;
                }
                String str5 = str;
                rowScope2 = rowScope;
                composer5.endReplaceGroup();
                composer5.startReplaceGroup(285066501);
                ComposerKt.sourceInformation(composer5, "*389@17379L38");
                size = 4 - list3.size();
                i4 = 0;
                while (i4 < size) {
                    RowScope rowScope3 = rowScope2;
                    SpacerKt.Spacer(RowScope.weight$default(rowScope3, Modifier.Companion, 1.0f, false, 2, (Object) null), composer5, 0);
                    i4++;
                    rowScope2 = rowScope3;
                }
                composer5.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer2 = composer3;
                list = iterable;
                i = i8;
                i2 = i9;
                i5 = i10;
                str2 = str3;
                str = str5;
            }
            Composer composer9 = composer2;
            composer9.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }
        composer = $composer;
        composer7.updateRememberedValue(Integer.valueOf(iHashCode2));
        composer7.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
        Updater.set-impl(composer7, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
        int i15 = (i6 >> 6) & 14;
        composer2 = composer;
        i = 0;
        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
        i2 = ((48 >> 6) & 112) | 6;
        str = "C:RabbitHome.kt#pw7u79";
        ComposerKt.sourceInformationMarkerStart(composer2, -1921537596, "C:RabbitHome.kt#pw7u79");
        composer2.startReplaceGroup(-1308910639);
        ComposerKt.sourceInformation(composer2, "*372@16466L1007");
        list = $speedDialRows;
        while (r30.hasNext()) {
            Iterable iterable3 = list;
            composer3 = composer2;
            int i16 = i;
            int i17 = i2;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal2, Alignment.Companion.getTop(), composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            int i18 = i5;
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default2);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i19 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str2);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function1 = constructor;
                composer3.createNode(function1);
            } else {
                function1 = constructor;
                composer3.useNode();
            }
            String str6 = str2;
            composer4 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer4, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer4.getInserting()) {
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode));
            composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
            Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            int i110 = (i19 >> 6) & 14;
            composer5 = composer3;
            i3 = 0;
            ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i111 = ((54 >> 6) & 112) | 6;
            rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer5, 246504214, str);
            composer5.startReplaceGroup(285046535);
            ComposerKt.sourceInformation(composer5, "*384@17131L27,377@16730L530");
            list2 = list3;
            while (r73.hasNext()) {
                Iterable iterable4 = list2;
                String label2 = speedDialItem.getLabel();
                String url2 = speedDialItem.getUrl();
                long jM363getTint0d7_KjU2 = speedDialItem.m363getTint0d7_KjU();
                String str7 = str;
                int i112 = i3;
                ComposerKt.sourceInformationMarkerStart(composer5, 856105715, "CC(remember):RabbitHome.kt#9igjgp");
                zChanged = composer5.changed($onSearchOrUrl) | composer5.changed(speedDialItem);
                Composer composer10 = composer5;
                objRememberedValue = composer10.rememberedValue();
                if (!zChanged) {
                    composer6 = composer5;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    m359SpeedTilexBv1rpU(label2, url2, jM363getTint0d7_KjU2, $cardColor, $cardBorder, $primaryText, (Function0) objRememberedValue, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer6, 0, 0);
                    composer5 = composer6;
                    rowScope = rowScope;
                    list2 = iterable4;
                    str = str7;
                    i3 = i112;
                } else {
                    composer6 = composer5;
                }
                objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$3$0$0$0$0$0$0($onSearchOrUrl, speedDialItem);
                    }
                };
                composer10.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                m359SpeedTilexBv1rpU(label2, url2, jM363getTint0d7_KjU2, $cardColor, $cardBorder, $primaryText, (Function0) objRememberedValue, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), composer6, 0, 0);
                composer5 = composer6;
                rowScope = rowScope;
                list2 = iterable4;
                str = str7;
                i3 = i112;
            }
            String str8 = str;
            rowScope2 = rowScope;
            composer5.endReplaceGroup();
            composer5.startReplaceGroup(285066501);
            ComposerKt.sourceInformation(composer5, "*389@17379L38");
            size = 4 - list3.size();
            i4 = 0;
            while (i4 < size) {
                RowScope rowScope4 = rowScope2;
                SpacerKt.Spacer(RowScope.weight$default(rowScope4, Modifier.Companion, 1.0f, false, 2, (Object) null), composer5, 0);
                i4++;
                rowScope2 = rowScope4;
            }
            composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer2 = composer3;
            list = iterable3;
            i = i16;
            i2 = i17;
            i5 = i18;
            str2 = str6;
            str = str8;
        }
        Composer composer11 = composer2;
        composer11.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd(composer11);
        ComposerKt.sourceInformationMarkerEnd(composer2);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$3$0$0$0$0$0$0(Function1 $onSearchOrUrl, SpeedDialItem $item) {
        $onSearchOrUrl.invoke($item.getUrl());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$5$1(List $recentBookmarks, final Function1 $onSearchOrUrl, long $cardBorder, long $primaryText, long $mutedText, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Function0 function2;
        ComposerKt.sourceInformation($composer, "C471@20703L2590:RabbitHome.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(119955415, $changed, -1, "com.universalbrowser.app.ui.RabbitHomeDashboard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitHome.kt:471)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            int i = 6;
            Composer composer = $composer;
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((6 << 3) & 112) << 6) & 896) | 6;
            int i3 = 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                function0 = constructor;
                composer.createNode(function0);
            } else {
                function0 = constructor;
                composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composer);
            Updater.set-impl(composer2, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i4 = (i2 >> 6) & 14;
            String str3 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i5 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer, -763391877, "C:RabbitHome.kt#pw7u79");
            composer.startReplaceGroup(529564280);
            ComposerKt.sourceInformation(composer, "*477@21091L31,473@20860L1974");
            List list = $recentBookmarks;
            int i6 = 0;
            int i7 = 0;
            for (Object obj : list) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable iterable = list;
                final Bookmark bookmark = (Bookmark) obj;
                int i9 = i7;
                int i10 = i6;
                Modifier modifier = modifierMaterializeModifier;
                int i11 = i2;
                int i12 = i;
                Composer composer3 = composer;
                Modifier modifier2 = SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(56), 0.0f, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer, -992982195, "CC(remember):RabbitHome.kt#9igjgp");
                boolean zChanged = composer.changed($onSearchOrUrl) | composer.changed(bookmark);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda21
                        public final Object invoke() {
                            return RabbitHomeKt.RabbitHomeDashboard$lambda$11$0$5$1$0$0$0$0($onSearchOrUrl, bookmark);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                    objRememberedValue = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifier3 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifier2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) objRememberedValue, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifier3);
                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                int i13 = ((((384 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str2);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function1 = constructor2;
                    composer.createNode(function1);
                } else {
                    function1 = constructor2;
                    composer.useNode();
                }
                Composer composer4 = Updater.constructor-impl(composer);
                Updater.set-impl(composer4, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i15 = ((384 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 869223959, "C481@21366L289,487@21692L40,488@21769L1031:RabbitHome.kt#pw7u79");
                RealSiteIconKt.m18RealSiteIconnSlTg7c(bookmark.getUrl(), null, bookmark.getTitle(), Dp.constructor-impl(32), Dp.constructor-impl(8), null, composer, 27648, 34);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), composer, i3);
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, str);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                String str4 = str;
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
                Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
                int i16 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str2);
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    function2 = constructor3;
                    composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    composer.useNode();
                }
                String str5 = str2;
                Composer composer5 = Updater.constructor-impl(composer);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
                }
                Updater.set-impl(composer5, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, str3);
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                i3 = 6;
                int i18 = ((0 >> 6) & 112) | 6;
                String str6 = str3;
                ComposerKt.sourceInformationMarkerStart(composer, -230313301, "C491@22036L10,489@21850L450,498@22500L10,496@22341L421:RabbitHome.kt#pw7u79");
                String title = bookmark.getTitle();
                if (StringsKt.isBlank(title)) {
                    title = UrlUtils.INSTANCE.displayHost(bookmark.getUrl());
                }
                TextKt.Text--4IGK_g(title, (Modifier) null, $primaryText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), composer, 0, 3120, 55290);
                TextKt.Text--4IGK_g(UrlUtils.INSTANCE.displayHost(bookmark.getUrl()), (Modifier) null, $mutedText, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (i9 < CollectionsKt.getLastIndex($recentBookmarks)) {
                    composer.startReplaceGroup(-715831727);
                    ComposerKt.sourceInformation(composer, "506@22944L259");
                    DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(58), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d), $cardBorder, composer, 54, 0);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-715549100);
                    composer.endReplaceGroup();
                }
                i2 = i11;
                composer = composer3;
                i = i12;
                i7 = i8;
                list = iterable;
                i6 = i10;
                modifierMaterializeModifier = modifier;
                str = str4;
                str2 = str5;
                str3 = str6;
            }
            Composer composer6 = composer;
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitHomeDashboard$lambda$11$0$5$1$0$0$0$0(Function1 $onSearchOrUrl, Bookmark $bookmark) {
        $onSearchOrUrl.invoke($bookmark.getUrl());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x02c3  */
    /* JADX INFO: renamed from: HomeMetric-t6yy7ic, reason: not valid java name */
    private static final void m357HomeMetrict6yy7ic(final String value, final String label, final long valueColor, final long labelColor, Modifier modifier, Composer $composer, final int $changed, final int i) {
        String str;
        long j;
        long j2;
        Modifier modifier2;
        final Modifier modifier3;
        Modifier modifier4;
        Function0 function0;
        int i2;
        Composer $composer2 = $composer.startRestartGroup(243035470);
        ComposerKt.sourceInformation($composer2, "C(HomeMetric)N(value,label,valueColor:c#ui.graphics.Color,labelColor:c#ui.graphics.Color,modifier)543@23955L567:RabbitHome.kt#pw7u79");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            str = value;
            $dirty |= $composer2.changed(str) ? 4 : 2;
        } else {
            str = value;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            j = valueColor;
            $dirty |= $composer2.changed(j) ? 256 : 128;
        } else {
            j = valueColor;
        }
        if (($changed & 3072) == 0) {
            j2 = labelColor;
            $dirty |= $composer2.changed(j2) ? 2048 : 1024;
        } else {
            j2 = labelColor;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        if (!$composer2.shouldExecute(($dirty & 9363) != 9362, $dirty & 1)) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i3 != 0) {
                modifier4 = (Modifier) Modifier.Companion;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(243035470, $dirty, -1, "com.universalbrowser.app.ui.HomeMetric (RabbitHome.kt:542)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            int i4 = (($dirty >> 12) & 14) | 384;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer2, ((i4 >> 3) & 14) | ((i4 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer2, modifier4);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            Modifier modifier5 = modifier4;
            int i5 = ((((i4 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer composer = Updater.constructor-impl($composer2);
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                i2 = i4;
            } else {
                i2 = i4;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i7 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1845957666, "C549@24133L10,547@24067L190,553@24266L40,556@24381L10,554@24315L201:RabbitHome.kt#pw7u79");
                TextKt.Text--4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (Object) null), $composer2, ($dirty & 14) | ($dirty & 896), 3072, 57338);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer2, 6);
                TextKt.Text--4IGK_g(label, (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, (($dirty >> 3) & 14) | (($dirty >> 3) & 896), 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i8 = (i5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i9 = ((i2 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1845957666, "C549@24133L10,547@24067L190,553@24266L40,556@24381L10,554@24315L201:RabbitHome.kt#pw7u79");
            TextKt.Text--4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getTitleLarge(), 0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (Object) null), $composer2, ($dirty & 14) | ($dirty & 896), 3072, 57338);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer2, 6);
            TextKt.Text--4IGK_g(label, (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, (($dirty >> 3) & 14) | (($dirty >> 3) & 896), 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda20
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitHomeKt.HomeMetric_t6yy7ic$lambda$1(value, label, valueColor, labelColor, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: MetricDivider-ek8zF_U, reason: not valid java name */
    private static final void m358MetricDividerek8zF_U(long color, Composer $composer, final int $changed) {
        final long color2;
        Composer $composer2 = $composer.startRestartGroup(-3206736);
        ComposerKt.sourceInformation($composer2, "C(MetricDivider)N(color:c#ui.graphics.Color)566@24584L121:RabbitHome.kt#pw7u79");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(color) ? 4 : 2;
        }
        if (!$composer2.shouldExecute(($dirty & 3) != 2, $dirty & 1)) {
            color2 = color;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-3206736, $dirty, -1, "com.universalbrowser.app.ui.MetricDivider (RabbitHome.kt:565)");
            }
            color2 = color;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(1)), Dp.constructor-impl(28)), color2, (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitHomeKt.MetricDivider_ek8zF_U$lambda$0(color2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0335  */
    /* JADX INFO: renamed from: SpeedTile-xBv1rpU, reason: not valid java name */
    private static final void m359SpeedTilexBv1rpU(final String label, final String url, final long tint, final long tileColor, final long tileBorder, final long labelColor, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        long j;
        Function0<Unit> function1;
        Composer $composer2;
        final Modifier modifier2;
        Modifier modifier3;
        Function0 function2;
        Function0 function3;
        Composer $composer3 = $composer.startRestartGroup(36814858);
        ComposerKt.sourceInformation($composer3, "C(SpeedTile)N(label,url,tint:c#ui.graphics.Color,tileColor:c#ui.graphics.Color,tileBorder:c#ui.graphics.Color,labelColor:c#ui.graphics.Color,onClick,modifier)585@24932L1676:RabbitHome.kt#pw7u79");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(url) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(tint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            j = tileColor;
            $dirty |= $composer3.changed(j) ? 2048 : 1024;
        } else {
            j = tileColor;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(tileBorder) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changed(labelColor) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 1048576 : 524288;
        } else {
            function1 = function0;
        }
        int i2 = i & 128;
        if (i2 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(modifier) ? 8388608 : 4194304;
        }
        if (!$composer3.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(36814858, $dirty, -1, "com.universalbrowser.app.ui.SpeedTile (RabbitHome.kt:584)");
            }
            Modifier modifier4 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), false, (String) null, (Role) null, (MutableInteractionSource) null, function1, 15, (Object) null), 0.0f, Dp.constructor-impl(4), 1, (Object) null);
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            Modifier modifier5 = modifier3;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer3, modifier4);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int $dirty2 = $dirty;
            int i3 = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
                $composer3.useNode();
            }
            Composer composer = Updater.constructor-impl($composer3);
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                function3 = function2;
            } else {
                function3 = function2;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i5 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -96470154, "C597@25363L960,592@25169L1154,623@26332L40,626@26447L10,624@26381L221:RabbitHome.kt#pw7u79");
                SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(54)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), j, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), tileBorder), ComposableLambdaKt.rememberComposableLambda(-461014119, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitHomeKt.SpeedTile_xBv1rpU$lambda$0$0(url, tint, label, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, $composer3, 54), $composer3, (($dirty2 >> 3) & 896) | 12582918, 56);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
                TextKt.Text--4IGK_g(label, (Modifier) null, Color.copy-wmQWz5c$default(labelColor, 0.88f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, $dirty2 & 14, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier5;
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i6 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i7 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -96470154, "C597@25363L960,592@25169L1154,623@26332L40,626@26447L10,624@26381L221:RabbitHome.kt#pw7u79");
            SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(54)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), j, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), tileBorder), ComposableLambdaKt.rememberComposableLambda(-461014119, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitHomeKt.SpeedTile_xBv1rpU$lambda$0$0(url, tint, label, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), $composer3, (($dirty2 >> 3) & 896) | 12582918, 56);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            TextKt.Text--4IGK_g(label, (Modifier) null, Color.copy-wmQWz5c$default(labelColor, 0.88f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelSmall(), $composer3, $dirty2 & 14, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitHomeKt.SpeedTile_xBv1rpU$lambda$1(label, url, tint, tileColor, tileBorder, labelColor, function0, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0139  */
    /* JADX WARN: Code duplicated, block: B:30:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:33:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x021b  */
    /* JADX WARN: Code duplicated, block: B:40:0x022e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0231  */
    /* JADX WARN: Code duplicated, block: B:44:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x0314  */
    public static final Unit SpeedTile_xBv1rpU$lambda$0$0(String $url, long $tint, String $label, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer;
        Composer composer2;
        int i2;
        ComposerKt.sourceInformation($composer, "C598@25377L936:RabbitHome.kt#pw7u79");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-461014119, $changed, -1, "com.universalbrowser.app.ui.SpeedTile.<anonymous>.<anonymous> (RabbitHome.kt:598)");
            }
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i3 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting()) {
                i = 48;
            } else {
                i = 48;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i4 = (i3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i5 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1857423675, "C:RabbitHome.kt#pw7u79");
                if (StringsKt.isBlank($url)) {
                    $composer.startReplaceGroup(-1857412795);
                    ComposerKt.sourceInformation($composer, "600@25477L566");
                    Modifier modifier2 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(34)), Color.copy-wmQWz5c$default($tint, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
                    Alignment center2 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i6 = ((((48 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor;
                        $composer.useNode();
                    }
                    composer = Updater.constructor-impl($composer);
                    Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer.getInserting()) {
                        composer2 = $composer;
                        i2 = 48;
                        if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                        }
                        Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                        int i7 = (i6 >> 6) & 14;
                        Composer composer4 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i8 = ((i2 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer4, 346113417, "C606@25771L250:RabbitHome.kt#pw7u79");
                        IconKt.Icon-ww6aTOc(AppsKt.getApps(Icons.INSTANCE.getDefault()), $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $tint, composer4, 384, 0);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        $composer.endReplaceGroup();
                    } else {
                        composer2 = $composer;
                        i2 = 48;
                    }
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                    Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                    int i9 = (i6 >> 6) & 14;
                    Composer composer5 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    int i10 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer5, 346113417, "C606@25771L250:RabbitHome.kt#pw7u79");
                    IconKt.Icon-ww6aTOc(AppsKt.getApps(Icons.INSTANCE.getDefault()), $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $tint, composer5, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1856817285);
                    ComposerKt.sourceInformation($composer, "614@26089L192");
                    RealSiteIconKt.m18RealSiteIconnSlTg7c($url, null, $label, Dp.constructor-impl(36), Dp.constructor-impl(10), null, $composer, 27648, 34);
                    $composer.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                r5.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r5);
                ComposerKt.sourceInformationMarkerEnd((Composer) r5);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i11 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i12 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1857423675, "C:RabbitHome.kt#pw7u79");
            if (StringsKt.isBlank($url)) {
                $composer.startReplaceGroup(-1857412795);
                ComposerKt.sourceInformation($composer, "600@25477L566");
                Modifier modifier3 = BackgroundKt.background-bw27NRU(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(34)), Color.copy-wmQWz5c$default($tint, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
                Alignment center3 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifier3);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i13 = ((((48 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer.useNode();
                }
                composer = Updater.constructor-impl($composer);
                Updater.set-impl(composer, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer.getInserting()) {
                    composer2 = $composer;
                    i2 = 48;
                    if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    }
                    Updater.set-impl(composer, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i14 = (i13 >> 6) & 14;
                    Composer composer6 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer6, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                    int i15 = ((i2 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer6, 346113417, "C606@25771L250:RabbitHome.kt#pw7u79");
                    IconKt.Icon-ww6aTOc(AppsKt.getApps(Icons.INSTANCE.getDefault()), $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $tint, composer6, 384, 0);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    $composer.endReplaceGroup();
                } else {
                    composer2 = $composer;
                    i2 = 48;
                }
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                Updater.set-impl(composer, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i16 = (i13 >> 6) & 14;
                Composer composer7 = composer2;
                ComposerKt.sourceInformationMarkerStart(composer7, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                int i17 = ((i2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, 346113417, "C606@25771L250:RabbitHome.kt#pw7u79");
                IconKt.Icon-ww6aTOc(AppsKt.getApps(Icons.INSTANCE.getDefault()), $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), $tint, composer7, 384, 0);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1856817285);
                ComposerKt.sourceInformation($composer, "614@26089L192");
                RealSiteIconKt.m18RealSiteIconnSlTg7c($url, null, $label, Dp.constructor-impl(36), Dp.constructor-impl(10), null, $composer, 27648, 34);
                $composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            r5.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r5);
            ComposerKt.sourceInformationMarkerEnd((Composer) r5);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: HomeAction-xBv1rpU, reason: not valid java name */
    private static final void m356HomeActionxBv1rpU(final String label, final ImageVector icon, final long tint, final long surfaceColor, final long borderColor, final long labelColor, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final ImageVector imageVector;
        long j;
        long j2;
        Composer $composer2;
        final Modifier modifier2;
        Modifier modifier3;
        Composer $composer3 = $composer.startRestartGroup(897449133);
        ComposerKt.sourceInformation($composer3, "C(HomeAction)N(label,icon,tint:c#ui.graphics.Color,surfaceColor:c#ui.graphics.Color,borderColor:c#ui.graphics.Color,labelColor:c#ui.graphics.Color,onClick,modifier)651@27052L769,645@26846L975:RabbitHome.kt#pw7u79");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            imageVector = icon;
            $dirty |= $composer3.changed(imageVector) ? 32 : 16;
        } else {
            imageVector = icon;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(tint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            j = surfaceColor;
            $dirty |= $composer3.changed(j) ? 2048 : 1024;
        } else {
            j = surfaceColor;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(borderColor) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            j2 = labelColor;
            $dirty |= $composer3.changed(j2) ? 131072 : 65536;
        } else {
            j2 = labelColor;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 1048576 : 524288;
        }
        int i2 = i & 128;
        if (i2 != 0) {
            $dirty |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(modifier) ? 8388608 : 4194304;
        }
        if (!$composer3.shouldExecute(($dirty & 4793491) != 4793490, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(897449133, $dirty, -1, "com.universalbrowser.app.ui.HomeAction (RabbitHome.kt:644)");
            }
            int $dirty2 = $dirty;
            final long j3 = j2;
            $composer2 = $composer3;
            SurfaceKt.Surface-o_FOJdg(function0, SizeKt.heightIn-VpY3zN4$default(modifier3, Dp.constructor-impl(64), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), j, 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), borderColor), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1304706306, true, new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitHomeKt.HomeAction_xBv1rpU$lambda$0(imageVector, label, tint, j3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), $composer2, (($dirty2 >> 18) & 14) | 3072 | (($dirty2 << 3) & 57344), 6, 740);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.RabbitHomeKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitHomeKt.HomeAction_xBv1rpU$lambda$1(label, icon, tint, surfaceColor, borderColor, labelColor, function0, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HomeAction_xBv1rpU$lambda$0(ImageVector $icon, String $label, long $tint, long $labelColor, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C652@27062L753:RabbitHome.kt#pw7u79");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1304706306, $changed, -1, "com.universalbrowser.app.ui.HomeAction.<anonymous> (RabbitHome.kt:652)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4), Dp.constructor-impl(12));
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((432 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer.updateRememberedValue(Integer.valueOf(iHashCode));
                composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 23548420, "C659@27338L176,665@27527L40,668@27654L10,666@27580L225:RabbitHome.kt#pw7u79");
            IconKt.Icon-ww6aTOc($icon, $label, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $tint, $composer, 384, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            TextKt.Text--4IGK_g($label, (Modifier) null, $labelColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
