package com.universalbrowser.app.ui.cloner;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.OverscrollEffect;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AppsKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipColors;
import androidx.compose.material3.ChipElevation;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.core.graphics.drawable.DrawableKt;
import coil.compose.AsyncImagePainter;
import coil.compose.EqualityDelegate;
import coil.compose.SingletonSubcomposeAsyncImageKt;
import coil.compose.SubcomposeAsyncImageScope;
import com.universalbrowser.app.browser.BrowserUiState;
import com.universalbrowser.app.browser.CloneTabSummary;
import com.universalbrowser.app.cloner.InstalledPhoneApp;
import com.universalbrowser.app.cloner.IsolatedWebCloneEngine;
import com.universalbrowser.app.data.BrowserProfile;
import com.universalbrowser.app.data.ClonedApp;
import com.universalbrowser.app.ui.theme.RabbitShapes;
import com.universalbrowser.app.util.ShortcutHelper;
import com.universalbrowser.app.util.UrlUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RabbitClonerScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aÆ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032K\u0010\u0004\u001aG\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a[\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u001d¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\u0010\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010\u000b\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"RabbitClonerScreen", "", "uiState", "Lcom/universalbrowser/app/browser/BrowserUiState;", "onCreateClone", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "url", "", "separateAccount", "onLaunchClone", "Lkotlin/Function1;", "Lcom/universalbrowser/app/data/ClonedApp;", "onRemoveClone", "onRenameClone", "Lkotlin/Function2;", "onSwitchRunningTab", "onOpenSuiteSwitcher", "Lkotlin/Function0;", "(Lcom/universalbrowser/app/browser/BrowserUiState;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CloneAppCard", "clone", "onLaunch", "onCloneSecondAccount", "onRename", "onPin", "onDelete", "(Lcom/universalbrowser/app/data/ClonedApp;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "showPickerDialog", "renameTarget", "renameValue", "deleteTarget", "phoneApps", "", "Lcom/universalbrowser/app/cloner/InstalledPhoneApp;", "pickerTab", "", "pickerSearch", "customName", "customUrl"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitClonerScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloneAppCard$lambda$3(ClonedApp clonedApp, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        CloneAppCard(clonedApp, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$47(BrowserUiState browserUiState, Function3 function3, Function1 function1, Function1 function2, Function2 function4, Function1 function5, Function0 function0, int i, Composer composer, int i2) {
        RabbitClonerScreen(browserUiState, function3, function1, function2, function4, function5, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RabbitClonerScreen(final BrowserUiState uiState, final Function3<? super String, ? super String, ? super Boolean, Unit> function3, final Function1<? super ClonedApp, Unit> function1, final Function1<? super String, Unit> function2, final Function2<? super String, ? super String, Unit> function4, final Function1<? super String, Unit> function5, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        boolean z;
        final MutableState showPickerDialog$delegate;
        String str;
        final MutableState deleteTarget$delegate;
        Object next;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(function3, "onCreateClone");
        Intrinsics.checkNotNullParameter(function1, "onLaunchClone");
        Intrinsics.checkNotNullParameter(function2, "onRemoveClone");
        Intrinsics.checkNotNullParameter(function4, "onRenameClone");
        Intrinsics.checkNotNullParameter(function5, "onSwitchRunningTab");
        Intrinsics.checkNotNullParameter(function0, "onOpenSuiteSwitcher");
        Composer $composer3 = $composer.startRestartGroup(-43541131);
        ComposerKt.sourceInformation($composer3, "C(RabbitClonerScreen)N(uiState,onCreateClone,onLaunchClone,onRemoveClone,onRenameClone,onSwitchRunningTab,onOpenSuiteSwitcher)88@4010L7,89@4046L34,90@4105L45,91@4174L31,92@4230L45,93@4297L65,94@4384L33,95@4442L31,96@4496L31,97@4549L31,98@4608L34,100@4681L148,100@4648L181,294@14480L1034,316@15547L271,324@15825L3906,293@14453L5278:RabbitClonerScreen.kt#w5atb6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(uiState) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function5) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 1048576 : 524288;
        }
        if (!$composer3.shouldExecute((599187 & $dirty) != 599186, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-43541131, $dirty, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen (RabbitClonerScreen.kt:87)");
            }
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 1106659095, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue = objMutableStateOf$default;
            }
            final MutableState showPickerDialog$delegate2 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106660994, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue2 = objMutableStateOf$default2;
            }
            final MutableState renameTarget$delegate = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106663188, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue3 = $composer3.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue3 = objMutableStateOf$default3;
            }
            final MutableState renameValue$delegate = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106664994, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue4 = $composer3.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue4 = mutableStateMutableStateOf$default;
            }
            MutableState deleteTarget$delegate2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106667158, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue5 = $composer3.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objRememberedValue5);
            }
            final MutableState phoneApps$delegate = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106669910, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue6 = $composer3.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object objMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(objMutableIntStateOf);
                objRememberedValue6 = objMutableIntStateOf;
            }
            final MutableIntState pickerTab$delegate = (MutableIntState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106671764, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue7 = $composer3.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objRememberedValue7);
            }
            final MutableState pickerSearch$delegate = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106673492, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue8 = $composer3.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                objRememberedValue8 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objRememberedValue8);
            }
            final MutableState customName$delegate = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106675188, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue9 = $composer3.rememberedValue();
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default4);
                objRememberedValue9 = objMutableStateOf$default4;
            }
            final MutableState customUrl$delegate = (MutableState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1106677079, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue10 = $composer3.rememberedValue();
            if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objRememberedValue10);
            }
            final MutableState separateAccount$delegate = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Boolean boolValueOf = Boolean.valueOf(RabbitClonerScreen$lambda$1(showPickerDialog$delegate2));
            ComposerKt.sourceInformationMarkerStart($composer3, 1106679529, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(context);
            RabbitClonerScreenKt$RabbitClonerScreen$1$1 rabbitClonerScreenKt$RabbitClonerScreen$1$1RememberedValue = $composer3.rememberedValue();
            if (zChangedInstance || rabbitClonerScreenKt$RabbitClonerScreen$1$1RememberedValue == Composer.Companion.getEmpty()) {
                rabbitClonerScreenKt$RabbitClonerScreen$1$1RememberedValue = new RabbitClonerScreenKt$RabbitClonerScreen$1$1(context, showPickerDialog$delegate2, phoneApps$delegate, null);
                $composer3.updateRememberedValue(rabbitClonerScreenKt$RabbitClonerScreen$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2) rabbitClonerScreenKt$RabbitClonerScreen$1$1RememberedValue, $composer3, 0);
            if (RabbitClonerScreen$lambda$1(showPickerDialog$delegate2)) {
                $composer3.startReplaceGroup(-52271207);
                ComposerKt.sourceInformation($composer3, "108@4911L28,231@12217L100,110@5041L7146,107@4867L7460");
                ComposerKt.sourceInformationMarkerStart($composer3, 1106686769, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                Object objRememberedValue11 = $composer3.rememberedValue();
                if (objRememberedValue11 == Composer.Companion.getEmpty()) {
                    Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$31$0(showPickerDialog$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(obj);
                    objRememberedValue11 = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                z = true;
                $composer2 = $composer3;
                showPickerDialog$delegate = showPickerDialog$delegate2;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1161828478, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj2, Object obj3) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$32(showPickerDialog$delegate2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer3, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m380getLambda$316545658$app_debug(), ComposableLambdaKt.rememberComposableLambda(968516871, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj2, Object obj3) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33(function3, separateAccount$delegate, pickerTab$delegate, pickerSearch$delegate, phoneApps$delegate, showPickerDialog$delegate, customName$delegate, customUrl$delegate, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1769526, 0, 16284);
                $composer2.endReplaceGroup();
            } else {
                $composer2 = $composer3;
                z = true;
                showPickerDialog$delegate = showPickerDialog$delegate2;
                $composer2.startReplaceGroup(-45086771);
                $composer2.endReplaceGroup();
            }
            if (RabbitClonerScreen$lambda$4(renameTarget$delegate) != null) {
                $composer2.startReplaceGroup(-45024027);
                ComposerKt.sourceInformation($composer2, "239@12419L23,250@12886L337,259@13253L96,241@12543L313,238@12375L984");
                str = "CC(remember):RabbitClonerScreen.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer2, 1106927020, str);
                Composer composer = $composer2;
                Object objRememberedValue12 = composer.rememberedValue();
                if (objRememberedValue12 == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$34$0(renameTarget$delegate);
                        }
                    };
                    composer.updateRememberedValue(obj2);
                    objRememberedValue12 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) objRememberedValue12, ComposableLambdaKt.rememberComposableLambda(-2053317973, z, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$35(function4, renameTarget$delegate, renameValue$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1769332435, z, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$36(renameTarget$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m376getLambda$1485346897$app_debug(), ComposableLambdaKt.rememberComposableLambda(804129520, z, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$37(renameValue$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                $composer2.endReplaceGroup();
            } else {
                str = r8;
                $composer2.startReplaceGroup(-44063027);
                $composer2.endReplaceGroup();
            }
            if (RabbitClonerScreen$lambda$10(r22) != null) {
                $composer2.startReplaceGroup(-44001554);
                ComposerKt.sourceInformation($composer2, "268@13487L23,279@13996L218,285@14244L96,269@13532L68,270@13621L345,267@13443L907");
                final ClonedApp target = RabbitClonerScreen$lambda$10(r22);
                Intrinsics.checkNotNull(target);
                ComposerKt.sourceInformationMarkerStart($composer2, 1106961196, str);
                Composer composer2 = $composer2;
                Object objRememberedValue13 = composer2.rememberedValue();
                if (objRememberedValue13 == Composer.Companion.getEmpty()) {
                    deleteTarget$delegate = deleteTarget$delegate2;
                    Object obj3 = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$38$0(deleteTarget$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                    objRememberedValue13 = obj3;
                } else {
                    deleteTarget$delegate = r22;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) objRememberedValue13, ComposableLambdaKt.rememberComposableLambda(1490100170, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda17
                    public final Object invoke(Object obj4, Object obj5) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$39(function2, target, deleteTarget$delegate, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1774085708, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda18
                    public final Object invoke(Object obj4, Object obj5) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$40(deleteTarget$delegate, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(2058071246, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj4, Object obj5) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$41(target, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(52580367, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj4, Object obj5) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$42(target, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                $composer2.endReplaceGroup();
            } else {
                deleteTarget$delegate = r22;
                $composer2.startReplaceGroup(-43079955);
                $composer2.endReplaceGroup();
            }
            Iterator it = uiState.getProfiles().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((BrowserProfile) next).getId(), uiState.getActiveProfileId()));
            final BrowserProfile activeProfile = (BrowserProfile) next;
            final MutableState deleteTarget$delegate3 = deleteTarget$delegate;
            final MutableState showPickerDialog$delegate3 = showPickerDialog$delegate;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(687027249, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitClonerScreenKt.RabbitClonerScreen$lambda$44(function0, activeProfile, uiState, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1322296114, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitClonerScreenKt.RabbitClonerScreen$lambda$45(showPickerDialog$delegate, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-2000120058, true, new Function3() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46(uiState, function5, function1, function3, context, showPickerDialog$delegate3, renameTarget$delegate, renameValue$delegate, deleteTarget$delegate3, (PaddingValues) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), $composer2, 805330992, 493);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitClonerScreenKt.RabbitClonerScreen$lambda$47(uiState, function3, function1, function2, function4, function5, function0, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RabbitClonerScreen$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RabbitClonerScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final ClonedApp RabbitClonerScreen$lambda$4(MutableState<ClonedApp> mutableState) {
        return (ClonedApp) ((State) mutableState).getValue();
    }

    private static final String RabbitClonerScreen$lambda$7(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final ClonedApp RabbitClonerScreen$lambda$10(MutableState<ClonedApp> mutableState) {
        return (ClonedApp) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<InstalledPhoneApp> RabbitClonerScreen$lambda$13(MutableState<List<InstalledPhoneApp>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    private static final int RabbitClonerScreen$lambda$16(MutableIntState $pickerTab$delegate) {
        return ((IntState) $pickerTab$delegate).getIntValue();
    }

    private static final String RabbitClonerScreen$lambda$19(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String RabbitClonerScreen$lambda$22(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String RabbitClonerScreen$lambda$25(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RabbitClonerScreen$lambda$28(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RabbitClonerScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$31$0(MutableState $showPickerDialog$delegate) {
        RabbitClonerScreen$lambda$2($showPickerDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e6 A[SYNTHETIC] */
    public static final Unit RabbitClonerScreen$lambda$33(final Function3 $onCreateClone, final MutableState $separateAccount$delegate, final MutableIntState $pickerTab$delegate, MutableState $pickerSearch$delegate, MutableState $phoneApps$delegate, final MutableState $showPickerDialog$delegate, final MutableState $customName$delegate, final MutableState $customUrl$delegate, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        final MutableState mutableState;
        int i;
        Modifier modifier;
        int i2;
        ComposerKt.sourceInformation($composer, "C111@5059L7114:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(968516871, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:111)");
            }
            Modifier modifier2 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(420));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier2);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i3 = ((((54 << 3) & 112) << 6) & 896) | 6;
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
            int i4 = (i3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i5 = ((54 >> 6) & 112) | 6;
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -342904731, "C118@5452L11,120@5561L994,116@5338L1217,137@6614L253,137@6577L290:RabbitClonerScreen.kt#w5atb6");
            Composer composer3 = $composer;
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(365793112, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$0($separateAccount$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12582918, 120);
            TabRowKt.TabRow-pAZo6Ak(RabbitClonerScreen$lambda$16($pickerTab$delegate), (Modifier) null, 0L, 0L, (Function3) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(672799125, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda26
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$1($pickerTab$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 1572864, 62);
            if (RabbitClonerScreen$lambda$16($pickerTab$delegate) == 0) {
                $composer.startReplaceGroup(-341451979);
                ComposerKt.sourceInformation($composer, "145@7048L21,143@6935L342,158@7792L2503,155@7617L2678");
                String strRabbitClonerScreen$lambda$19 = RabbitClonerScreen$lambda$19($pickerSearch$delegate);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1097365138, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                Object objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    mutableState = $pickerSearch$delegate;
                    Object obj = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda27
                        public final Object invoke(Object obj2) {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$2$0(mutableState, (String) obj2);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                } else {
                    mutableState = $pickerSearch$delegate;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                OutlinedTextFieldKt.OutlinedTextField(strRabbitClonerScreen$lambda$19, (Function1) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$1773824562$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                Iterable iterableRabbitClonerScreen$lambda$13 = RabbitClonerScreen$lambda$13($phoneApps$delegate);
                int i6 = 0;
                Collection arrayList = new ArrayList();
                for (Object obj2 : iterableRabbitClonerScreen$lambda$13) {
                    Iterable iterable = iterableRabbitClonerScreen$lambda$13;
                    InstalledPhoneApp installedPhoneApp = (InstalledPhoneApp) obj2;
                    if (StringsKt.isBlank(RabbitClonerScreen$lambda$19(mutableState))) {
                        i = i6;
                        modifier = modifierMaterializeModifier;
                    } else {
                        i = i6;
                        modifier = modifierMaterializeModifier;
                        if (!StringsKt.contains(installedPhoneApp.getAppName(), RabbitClonerScreen$lambda$19(mutableState), true) && !StringsKt.contains(installedPhoneApp.getPackageName(), RabbitClonerScreen$lambda$19($pickerSearch$delegate), true)) {
                            i2 = 0;
                        }
                        if (i2 != 0) {
                            arrayList.add(obj2);
                        }
                        mutableState = $pickerSearch$delegate;
                        iterableRabbitClonerScreen$lambda$13 = iterable;
                        i6 = i;
                        modifierMaterializeModifier = modifier;
                    }
                    i2 = 1;
                    if (i2 != 0) {
                        arrayList.add(obj2);
                    }
                    mutableState = $pickerSearch$delegate;
                    iterableRabbitClonerScreen$lambda$13 = iterable;
                    i6 = i;
                    modifierMaterializeModifier = modifier;
                }
                final List list = (List) arrayList;
                Modifier modifierWeight$default = ColumnScope.weight$default(columnScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 1097391428, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                boolean zChangedInstance = $composer.changedInstance(list) | $composer.changed($onCreateClone);
                Object objRememberedValue2 = $composer.rememberedValue();
                if (!zChangedInstance) {
                    composer = $composer;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LazyDslKt.LazyColumn(modifierWeight$default, (LazyListState) null, (PaddingValues) null, false, vertical2, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, composer, 24576, 494);
                    composer.endReplaceGroup();
                    composer3 = composer3;
                } else {
                    composer = $composer;
                }
                Object obj3 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda28
                    public final Object invoke(Object obj4) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$4$0(list, $onCreateClone, $separateAccount$delegate, $showPickerDialog$delegate, (LazyListScope) obj4);
                    }
                };
                $composer.updateRememberedValue(obj3);
                objRememberedValue2 = obj3;
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(modifierWeight$default, (LazyListState) null, (PaddingValues) null, false, vertical2, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, composer, 24576, 494);
                composer.endReplaceGroup();
                composer3 = composer3;
            } else {
                $composer.startReplaceGroup(-338114147);
                ComposerKt.sourceInformation($composer, "198@10460L19,196@10349L336,205@10820L18,203@10710L350,210@11085L40,212@11196L654,225@12003L130,211@11150L983");
                String strRabbitClonerScreen$lambda$22 = RabbitClonerScreen$lambda$22($customName$delegate);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1097474320, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                Object objRememberedValue3 = $composer.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object obj4 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda29
                        public final Object invoke(Object obj5) {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$5$0($customName$delegate, (String) obj5);
                        }
                    };
                    $composer.updateRememberedValue(obj4);
                    objRememberedValue3 = obj4;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                OutlinedTextFieldKt.OutlinedTextField(strRabbitClonerScreen$lambda$22, (Function1) objRememberedValue3, modifierFillMaxWidth$default2, false, false, (TextStyle) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$1404749627$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                String strRabbitClonerScreen$lambda$25 = RabbitClonerScreen$lambda$25($customUrl$delegate);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1097485839, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                Object objRememberedValue4 = $composer.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Object obj5 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda30
                        public final Object invoke(Object obj6) {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$6$0($customUrl$delegate, (String) obj6);
                        }
                    };
                    $composer.updateRememberedValue(obj5);
                    objRememberedValue4 = obj5;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                OutlinedTextFieldKt.OutlinedTextField(strRabbitClonerScreen$lambda$25, (Function1) objRememberedValue4, modifierFillMaxWidth$default3, false, false, (TextStyle) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m382getLambda$653795406$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
                boolean z = !StringsKt.isBlank(RabbitClonerScreen$lambda$25($customUrl$delegate));
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1097498507, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                boolean zChanged = $composer.changed($onCreateClone);
                Object objRememberedValue5 = $composer.rememberedValue();
                if (zChanged || objRememberedValue5 == Composer.Companion.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda31
                        public final Object invoke() {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$7$0($onCreateClone, $customUrl$delegate, $customName$delegate, $separateAccount$delegate, $showPickerDialog$delegate);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                composer = $composer;
                ButtonKt.Button((Function0) objRememberedValue5, modifierFillMaxWidth$default4, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1953110127, true, new Function3() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda32
                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$8($separateAccount$delegate, (RowScope) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }, $composer, 54), composer, 805306416, 504);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer3);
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
    /* JADX WARN: Code duplicated, block: B:28:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:31:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:32:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:35:0x022f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0242  */
    /* JADX WARN: Code duplicated, block: B:39:0x0245  */
    /* JADX WARN: Code duplicated, block: B:43:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:44:0x02da  */
    /* JADX WARN: Code duplicated, block: B:47:0x0354  */
    /* JADX WARN: Code duplicated, block: B:48:0x0366  */
    /* JADX WARN: Code duplicated, block: B:51:0x03a6  */
    public static final Unit RabbitClonerScreen$lambda$33$0$0(final MutableState $separateAccount$delegate, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        Composer composer2;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer3;
        Composer composer4;
        String str;
        Object objRememberedValue;
        ComposerKt.sourceInformation($composer, "C121@5587L946:RabbitClonerScreen.kt#w5atb6");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(365793112, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:121)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Composer composer5 = Updater.constructor-impl($composer);
            Updater.set-impl(composer5, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer5.getInserting()) {
                composer = $composer;
                if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i3 = ((390 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -514190068, "C125@5832L569,133@6482L24,133@6430L77:RabbitClonerScreen.kt#w5atb6");
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function1 = constructor;
                    composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    composer2.useNode();
                }
                composer3 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer3.getInserting()) {
                    composer4 = composer2;
                } else {
                    composer4 = composer2;
                    if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                    int i5 = (i4 >> 6) & 14;
                    Composer composer6 = composer4;
                    ComposerKt.sourceInformationMarkerStart(composer6, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i6 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer6, -647004749, "C126@5952L10,126@5905L101,129@6228L10,130@6309L11,127@6039L332:RabbitClonerScreen.kt#w5atb6");
                    TextKt.Text--4IGK_g("Separate account", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodyMedium(), composer6, 196614, 0, 65502);
                    if (RabbitClonerScreen$lambda$28($separateAccount$delegate)) {
                        str = "Fresh isolated cookies & login";
                    } else {
                        str = "Reuse active profile login";
                    }
                    TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelSmall(), composer6, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    boolean zRabbitClonerScreen$lambda$28 = RabbitClonerScreen$lambda$28($separateAccount$delegate);
                    ComposerKt.sourceInformationMarkerStart(composer2, -570755956, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    objRememberedValue = composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object obj = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda41
                            public final Object invoke(Object obj2) {
                                return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$0$0$1$0($separateAccount$delegate, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(obj);
                        objRememberedValue = obj;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SwitchKt.Switch(zRabbitClonerScreen$lambda$28, (Function1) objRememberedValue, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer2, 48, 124);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i7 = (i4 >> 6) & 14;
                Composer composer7 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer7, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer7, -647004749, "C126@5952L10,126@5905L101,129@6228L10,130@6309L11,127@6039L332:RabbitClonerScreen.kt#w5atb6");
                TextKt.Text--4IGK_g("Separate account", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getBodyMedium(), composer7, 196614, 0, 65502);
                if (RabbitClonerScreen$lambda$28($separateAccount$delegate)) {
                    str = "Fresh isolated cookies & login";
                } else {
                    str = "Reuse active profile login";
                }
                TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer7, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer7, MaterialTheme.$stable).getLabelSmall(), composer7, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                boolean zRabbitClonerScreen$lambda$29 = RabbitClonerScreen$lambda$28($separateAccount$delegate);
                ComposerKt.sourceInformationMarkerStart(composer2, -570755956, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda41
                        public final Object invoke(Object obj3) {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$0$0$1$0($separateAccount$delegate, ((Boolean) obj3).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(obj2);
                    objRememberedValue = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SwitchKt.Switch(zRabbitClonerScreen$lambda$29, (Function1) objRememberedValue, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer2, 48, 124);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = $composer;
            }
            composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
            Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i9 = (i >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i10 = ((390 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -514190068, "C125@5832L569,133@6482L24,133@6430L77:RabbitClonerScreen.kt#w5atb6");
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default2);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i11 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function1 = constructor;
                composer2.createNode(function1);
            } else {
                function1 = constructor;
                composer2.useNode();
            }
            composer3 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting()) {
                composer4 = composer2;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                Composer composer8 = composer4;
                ComposerKt.sourceInformationMarkerStart(composer8, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i13 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer8, -647004749, "C126@5952L10,126@5905L101,129@6228L10,130@6309L11,127@6039L332:RabbitClonerScreen.kt#w5atb6");
                TextKt.Text--4IGK_g("Separate account", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getBodyMedium(), composer8, 196614, 0, 65502);
                if (RabbitClonerScreen$lambda$28($separateAccount$delegate)) {
                    str = "Fresh isolated cookies & login";
                } else {
                    str = "Reuse active profile login";
                }
                TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer8, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer8, MaterialTheme.$stable).getLabelSmall(), composer8, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ComposerKt.sourceInformationMarkerEnd(composer8);
                composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                boolean zRabbitClonerScreen$lambda$210 = RabbitClonerScreen$lambda$28($separateAccount$delegate);
                ComposerKt.sourceInformationMarkerStart(composer2, -570755956, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj3 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda41
                        public final Object invoke(Object obj4) {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$0$0$1$0($separateAccount$delegate, ((Boolean) obj4).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(obj3);
                    objRememberedValue = obj3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SwitchKt.Switch(zRabbitClonerScreen$lambda$210, (Function1) objRememberedValue, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer2, 48, 124);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer4 = composer2;
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode));
            composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
            Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            int i14 = (i11 >> 6) & 14;
            Composer composer9 = composer4;
            ComposerKt.sourceInformationMarkerStart(composer9, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i15 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer9, -647004749, "C126@5952L10,126@5905L101,129@6228L10,130@6309L11,127@6039L332:RabbitClonerScreen.kt#w5atb6");
            TextKt.Text--4IGK_g("Separate account", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getBodyMedium(), composer9, 196614, 0, 65502);
            if (RabbitClonerScreen$lambda$28($separateAccount$delegate)) {
                str = "Fresh isolated cookies & login";
            } else {
                str = "Reuse active profile login";
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getLabelSmall(), composer9, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            boolean zRabbitClonerScreen$lambda$211 = RabbitClonerScreen$lambda$28($separateAccount$delegate);
            ComposerKt.sourceInformationMarkerStart(composer2, -570755956, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj4 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda41
                    public final Object invoke(Object obj5) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$0$0$1$0($separateAccount$delegate, ((Boolean) obj5).booleanValue());
                    }
                };
                composer2.updateRememberedValue(obj4);
                objRememberedValue = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SwitchKt.Switch(zRabbitClonerScreen$lambda$211, (Function1) objRememberedValue, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, composer2, 48, 124);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
    public static final Unit RabbitClonerScreen$lambda$33$0$0$0$1$0(MutableState $separateAccount$delegate, boolean it) {
        RabbitClonerScreen$lambda$29($separateAccount$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$1(final MutableIntState $pickerTab$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C138@6681L17,138@6640L90,139@6796L17,139@6755L90:RabbitClonerScreen.kt#w5atb6");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(672799125, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:138)");
            }
            boolean z = RabbitClonerScreen$lambda$16($pickerTab$delegate) == 0;
            ComposerKt.sourceInformationMarkerStart($composer, -1980100410, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda47
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$1$0$0($pickerTab$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabKt.Tab-wqdebIU(z, (Function0) objRememberedValue, (Modifier) null, false, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m378getLambda$2033418373$app_debug(), (Function2) null, 0L, 0L, (MutableInteractionSource) null, $composer, 24624, 492);
            boolean z2 = RabbitClonerScreen$lambda$16($pickerTab$delegate) == 1;
            ComposerKt.sourceInformationMarkerStart($composer, -1980096730, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda48
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$1$1$0($pickerTab$delegate);
                    }
                };
                $composer.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabKt.Tab-wqdebIU(z2, (Function0) objRememberedValue2, (Modifier) null, false, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m383getLambda$807233294$app_debug(), (Function2) null, 0L, 0L, (MutableInteractionSource) null, $composer, 24624, 492);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$1$0$0(MutableIntState $pickerTab$delegate) {
        $pickerTab$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$1$1$0(MutableIntState $pickerTab$delegate) {
        $pickerTab$delegate.setIntValue(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$2$0(MutableState $pickerSearch$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $pickerSearch$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$4$0(final List $filtered, final Function3 $onCreateClone, final MutableState $separateAccount$delegate, final MutableState $showPickerDialog$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return RabbitClonerScreenKt.RabbitClonerScreen$lambda$33$0$4$0$0((InstalledPhoneApp) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$33$0$4$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m411invoke((InstalledPhoneApp) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m411invoke(InstalledPhoneApp installedPhoneApp) {
                return null;
            }
        };
        $this$LazyColumn.items($filtered.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$33$0$4$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($filtered.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$33$0$4$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke($filtered.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$33$0$4$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:54:0x024d  */
            /* JADX WARN: Code duplicated, block: B:57:0x025b A[Catch: all -> 0x0277, TryCatch #0 {all -> 0x0277, blocks: (B:55:0x024f, B:57:0x025b, B:59:0x026b, B:61:0x0272), top: B:97:0x024f }] */
            /* JADX WARN: Code duplicated, block: B:60:0x0270  */
            /* JADX WARN: Code duplicated, block: B:67:0x0288  */
            /* JADX WARN: Code duplicated, block: B:71:0x029a  */
            /* JADX WARN: Code duplicated, block: B:72:0x02d4  */
            /* JADX WARN: Code duplicated, block: B:75:0x03ae  */
            /* JADX WARN: Code duplicated, block: B:78:0x03ba  */
            /* JADX WARN: Code duplicated, block: B:79:0x03c0  */
            /* JADX WARN: Code duplicated, block: B:90:0x0493  */
            /* JADX WARN: Code duplicated, block: B:91:0x0496  */
            /* JADX WARN: Code duplicated, block: B:94:0x051d  */
            /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Function0 function0;
                Composer composer;
                Composer composer2;
                boolean zChanged;
                Object objRememberedValue;
                Object obj;
                Drawable icon;
                ImageBitmap imageBitmapAsImageBitmap;
                Bitmap bitmap$default;
                ImageBitmap imageBitmap;
                Composer composer3;
                int iHashCode;
                Function0 constructor;
                Composer composer4;
                String packageName;
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                int $dirty2 = $dirty;
                if ($composer.shouldExecute(($dirty2 & 147) != 146, $dirty2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(802480018, $dirty2, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                    }
                    int i = $dirty2 & 14;
                    final InstalledPhoneApp installedPhoneApp = (InstalledPhoneApp) $filtered.get(it);
                    $composer.startReplaceGroup(1785716177);
                    ComposerKt.sourceInformation($composer, "CN(app)*164@8161L11,165@8240L342,160@7905L2334:RabbitClonerScreen.kt#w5atb6");
                    Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), (Shape) null, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, -1604955510, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    boolean zChangedInstance = $composer.changedInstance(installedPhoneApp) | $composer.changed($onCreateClone);
                    Object objRememberedValue2 = $composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        final Function3 function3 = $onCreateClone;
                        final MutableState mutableState = $separateAccount$delegate;
                        final MutableState mutableState2 = $showPickerDialog$delegate;
                        Object obj2 = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$4$1$4$1$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m410invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m410invoke() {
                                String resolvedUrl = IsolatedWebCloneEngine.INSTANCE.resolveWebUrl(installedPhoneApp.getPackageName(), installedPhoneApp.getAppName());
                                function3.invoke(installedPhoneApp.getAppName(), resolvedUrl, Boolean.valueOf(RabbitClonerScreenKt.RabbitClonerScreen$lambda$28(mutableState)));
                                RabbitClonerScreenKt.RabbitClonerScreen$lambda$2(mutableState2, false);
                            }
                        };
                        $composer.updateRememberedValue(obj2);
                        objRememberedValue2 = obj2;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Modifier modifier2 = PaddingKt.padding-3ABfNKs(ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) objRememberedValue2, 15, (Object) null), Dp.constructor-impl(10));
                    Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier2);
                    Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i2 = ((((384 << 3) & 112) << 6) & 896) | 6;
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
                    Composer composer5 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer5, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer5.getInserting()) {
                        composer = $composer;
                        if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        }
                        Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                        int i3 = (i2 >> 6) & 14;
                        composer2 = composer;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i4 = ((384 >> 6) & 112) | 6;
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 412057961, "C173@8805L177,181@9402L40,182@9479L726:RabbitClonerScreen.kt#w5atb6");
                        String packageName2 = installedPhoneApp.getPackageName();
                        ComposerKt.sourceInformationMarkerStart(composer2, 1952953929, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                        zChanged = composer2.changed(packageName2);
                        objRememberedValue = composer2.rememberedValue();
                        if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                            try {
                                Result.Companion companion = Result.Companion;
                                icon = installedPhoneApp.getIcon();
                                if (icon != null || (bitmap$default = DrawableKt.toBitmap$default(icon, 64, 64, (Bitmap.Config) null, 4, (Object) null)) == null) {
                                    imageBitmapAsImageBitmap = null;
                                } else {
                                    imageBitmapAsImageBitmap = AndroidImageBitmap_androidKt.asImageBitmap(bitmap$default);
                                }
                                obj = Result.constructor-impl(imageBitmapAsImageBitmap);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                obj = Result.constructor-impl(ResultKt.createFailure(th));
                            }
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            Object obj3 = (ImageBitmap) obj;
                            composer2.updateRememberedValue(obj3);
                            objRememberedValue = obj3;
                        }
                        imageBitmap = (ImageBitmap) objRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (imageBitmap != null) {
                            composer2.startReplaceGroup(412258251);
                            ComposerKt.sourceInformation(composer2, "177@9078L79");
                            ImageKt.Image-5h-nEew(imageBitmap, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, composer2, 432, 248);
                            composer2 = composer2;
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(412422086);
                            ComposerKt.sourceInformation(composer2, "179@9243L84");
                            IconKt.Icon-ww6aTOc(AppsKt.getApps(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), 0L, composer2, 432, 8);
                            composer2.endReplaceGroup();
                        }
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), composer2, 6);
                        Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        composer3 = composer2;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Composer composer6 = composer2;
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default);
                        constructor = ComposeUiNode.Companion.getConstructor();
                        int i5 = ((((0 << 3) & 112) << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor);
                        } else {
                            composer3.useNode();
                        }
                        composer4 = Updater.constructor-impl(composer3);
                        Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode))) {
                            composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                            composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                        }
                        Updater.set-impl(composer4, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                        int i6 = (i5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i7 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1053627382, "C183@9560L97,186@9872L10,187@9961L11,184@9698L469:RabbitClonerScreen.kt#w5atb6");
                        TextKt.Text--4IGK_g(installedPhoneApp.getAppName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, composer3, 196608, 3120, 120798);
                        if (installedPhoneApp.getHasWebApp()) {
                            packageName = "Direct web app";
                        } else {
                            packageName = installedPhoneApp.getPackageName();
                        }
                        TextKt.Text--4IGK_g(packageName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 0, 3120, 55290);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer = $composer;
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer5.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
                    Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                    int i8 = (i2 >> 6) & 14;
                    composer2 = composer;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i9 = ((384 >> 6) & 112) | 6;
                    RowScope rowScope2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 412057961, "C173@8805L177,181@9402L40,182@9479L726:RabbitClonerScreen.kt#w5atb6");
                    String packageName3 = installedPhoneApp.getPackageName();
                    ComposerKt.sourceInformationMarkerStart(composer2, 1952953929, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    zChanged = composer2.changed(packageName3);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChanged) {
                        Result.Companion companion3 = Result.Companion;
                        icon = installedPhoneApp.getIcon();
                        if (icon != null) {
                            imageBitmapAsImageBitmap = null;
                        } else {
                            imageBitmapAsImageBitmap = null;
                        }
                        obj = Result.constructor-impl(imageBitmapAsImageBitmap);
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        Object obj4 = (ImageBitmap) obj;
                        composer2.updateRememberedValue(obj4);
                        objRememberedValue = obj4;
                    } else {
                        Result.Companion companion4 = Result.Companion;
                        icon = installedPhoneApp.getIcon();
                        if (icon != null) {
                            imageBitmapAsImageBitmap = null;
                        } else {
                            imageBitmapAsImageBitmap = null;
                        }
                        obj = Result.constructor-impl(imageBitmapAsImageBitmap);
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        Object obj5 = (ImageBitmap) obj;
                        composer2.updateRememberedValue(obj5);
                        objRememberedValue = obj5;
                    }
                    imageBitmap = (ImageBitmap) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (imageBitmap != null) {
                        composer2.startReplaceGroup(412258251);
                        ComposerKt.sourceInformation(composer2, "177@9078L79");
                        ImageKt.Image-5h-nEew(imageBitmap, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, 0, composer2, 432, 248);
                        composer2 = composer2;
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(412422086);
                        ComposerKt.sourceInformation(composer2, "179@9243L84");
                        IconKt.Icon-ww6aTOc(AppsKt.getApps(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), 0L, composer2, 432, 8);
                        composer2.endReplaceGroup();
                    }
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), composer2, 6);
                    Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    composer3 = composer2;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Composer composer7 = composer2;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default2);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i10 = ((((0 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer3.startReusableNode();
                    if (composer3.getInserting()) {
                        composer3.createNode(constructor);
                    } else {
                        composer3.useNode();
                    }
                    composer4 = Updater.constructor-impl(composer3);
                    Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer4.getInserting()) {
                    }
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                    Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i11 = (i10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i12 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer3, 1053627382, "C183@9560L97,186@9872L10,187@9961L11,184@9698L469:RabbitClonerScreen.kt#w5atb6");
                    TextKt.Text--4IGK_g(installedPhoneApp.getAppName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, composer3, 196608, 3120, 120798);
                    if (installedPhoneApp.getHasWebApp()) {
                        packageName = "Direct web app";
                    } else {
                        packageName = installedPhoneApp.getPackageName();
                    }
                    TextKt.Text--4IGK_g(packageName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer3, 0, 3120, 55290);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer7);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitClonerScreen$lambda$33$0$4$0$0(InstalledPhoneApp it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$5$0(MutableState $customName$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $customName$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$6$0(MutableState $customUrl$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $customUrl$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$7$0(Function3 $onCreateClone, MutableState $customUrl$delegate, MutableState $customName$delegate, MutableState $separateAccount$delegate, MutableState $showPickerDialog$delegate) {
        String trimmedUrl = StringsKt.trim(RabbitClonerScreen$lambda$25($customUrl$delegate)).toString();
        if (!StringsKt.isBlank(trimmedUrl)) {
            String normalized = UrlUtils.toNavigableUrl$default(UrlUtils.INSTANCE, trimmedUrl, null, 2, null);
            String string = StringsKt.trim(RabbitClonerScreen$lambda$22($customName$delegate)).toString();
            if (StringsKt.isBlank(string)) {
                string = UrlUtils.INSTANCE.displayHost(normalized);
            }
            String chosenName = string;
            $onCreateClone.invoke(chosenName, normalized, Boolean.valueOf(RabbitClonerScreen$lambda$28($separateAccount$delegate)));
            $customName$delegate.setValue("");
            $customUrl$delegate.setValue("");
            RabbitClonerScreen$lambda$2($showPickerDialog$delegate, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$33$0$8(MutableState $separateAccount$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C226@12033L74:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1953110127, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:226)");
            }
            TextKt.Text--4IGK_g(RabbitClonerScreen$lambda$28($separateAccount$delegate) ? "Create Separate Clone" : "Create App Clone", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$32(final MutableState $showPickerDialog$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C232@12256L28,232@12235L68:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1161828478, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:232)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 174330878, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda20
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$32$0$0($showPickerDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m374getLambda$1324008321$app_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$32$0$0(MutableState $showPickerDialog$delegate) {
        RabbitClonerScreen$lambda$2($showPickerDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$34$0(MutableState $renameTarget$delegate) {
        $renameTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$37(final MutableState $renameValue$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C244@12657L20,242@12561L281:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(804129520, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:242)");
            }
            String strRabbitClonerScreen$lambda$7 = RabbitClonerScreen$lambda$7($renameValue$delegate);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, -325640892, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda38
                    public final Object invoke(Object obj2) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$37$0$0($renameValue$delegate, (String) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strRabbitClonerScreen$lambda$7, (Function1) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$653781770$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1573296, 12582912, 0, 8257464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$37$0$0(MutableState $renameValue$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $renameValue$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$35(final Function2 $onRenameClone, final MutableState $renameTarget$delegate, final MutableState $renameValue$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C251@12925L266,251@12904L305:RabbitClonerScreen.kt#w5atb6");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2053317973, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:251)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -1848581675, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            boolean zChanged = $composer.changed($onRenameClone);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$35$0$0($onRenameClone, $renameTarget$delegate, $renameValue$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$1005642856$app_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$35$0$0(Function2 $onRenameClone, MutableState $renameTarget$delegate, MutableState $renameValue$delegate) {
        ClonedApp target = RabbitClonerScreen$lambda$4($renameTarget$delegate);
        if (target != null && !StringsKt.isBlank(RabbitClonerScreen$lambda$7($renameValue$delegate))) {
            $onRenameClone.invoke(target.getId(), StringsKt.trim(RabbitClonerScreen$lambda$7($renameValue$delegate)).toString());
        }
        $renameTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$36(final MutableState $renameTarget$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C260@13292L23,260@13271L64:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1769332435, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:260)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 478580452, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda42
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$36$0$0($renameTarget$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$1289628394$app_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$36$0$0(MutableState $renameTarget$delegate) {
        $renameTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$38$0(MutableState $deleteTarget$delegate) {
        $deleteTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$41(ClonedApp $target, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C269@13534L64:RabbitClonerScreen.kt#w5atb6");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2058071246, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:269)");
            }
            TextKt.Text--4IGK_g("Delete " + $target.getName() + "?", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$42(ClonedApp $target, Composer $composer, int $changed) {
        String str;
        ComposerKt.sourceInformation($composer, "C271@13639L313:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(52580367, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:271)");
            }
            if ($target.getUsesProfileLogin()) {
                str = "Removes this app shortcut from Rabbit Cloner. Your main profile login stays intact.";
            } else {
                str = "Deletes this clone and closes its isolated session.";
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$39(final Function1 $onRemoveClone, final ClonedApp $target, final MutableState $deleteTarget$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C280@14035L104,280@14014L186:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1490100170, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:280)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1762155154, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            boolean zChanged = $composer.changed($onRemoveClone) | $composer.changed($target);
            Object objRememberedValue = $composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda19
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$39$0$0($onRemoveClone, $target, $deleteTarget$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$254093703$app_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$39$0$0(Function1 $onRemoveClone, ClonedApp $target, MutableState $deleteTarget$delegate) {
        $onRemoveClone.invoke($target.getId());
        $deleteTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$40(final MutableState $deleteTarget$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C286@14283L23,286@14262L64:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1774085708, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:286)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -205649853, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda33
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$40$0$0($deleteTarget$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$538079241$app_debug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$40$0$0(MutableState $deleteTarget$delegate) {
        $deleteTarget$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x02da  */
    /* JADX WARN: Code duplicated, block: B:48:0x03a1  */
    public static final Unit RabbitClonerScreen$lambda$44(Function0 $onOpenSuiteSwitcher, BrowserProfile $activeProfile, BrowserUiState $uiState, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        String name;
        ComposerKt.sourceInformation($composer, "C295@14494L1010:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(687027249, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:295)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(16), Dp.constructor-impl(12));
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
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
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((432 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1362280685, "C303@14841L569,313@15427L63:RabbitClonerScreen.kt#w5atb6");
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i4 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                Composer composer4 = composer;
                ComposerKt.sourceInformationMarkerStart(composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -545737950, "C304@14946L10,304@14902L96,307@15177L10,308@15246L11,305@15019L373:RabbitClonerScreen.kt#w5atb6");
                TextKt.Text--4IGK_g("Rabbit Cloner", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getTitleLarge(), composer4, 196614, 0, 65502);
                if ($activeProfile != null || (name = $activeProfile.getName()) == null) {
                    name = "Main";
                }
                TextKt.Text--4IGK_g(name + " · " + $uiState.getClonedApps().size() + " cloned apps", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getLabelSmall(), composer4, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.OutlinedButton($onOpenSuiteSwitcher, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m381getLambda$445693797$app_debug(), $composer, 805306368, 510);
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
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i7 = (i4 >> 6) & 14;
            Composer composer5 = composer;
            ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, -545737950, "C304@14946L10,304@14902L96,307@15177L10,308@15246L11,305@15019L373:RabbitClonerScreen.kt#w5atb6");
            TextKt.Text--4IGK_g("Rabbit Cloner", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getTitleLarge(), composer5, 196614, 0, 65502);
            if ($activeProfile != null) {
                name = "Main";
            } else {
                name = "Main";
            }
            TextKt.Text--4IGK_g(name + " · " + $uiState.getClonedApps().size() + " cloned apps", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer5, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getLabelSmall(), composer5, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton($onOpenSuiteSwitcher, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m381getLambda$445693797$app_debug(), $composer, 805306368, 510);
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
    public static final Unit RabbitClonerScreen$lambda$45(final MutableState $showPickerDialog$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C318@15609L27,317@15561L247:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1322296114, $changed, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:317)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 583756073, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda34
                    public final Object invoke() {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$45$0$0($showPickerDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) objRememberedValue, WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.Companion), (Shape) null, 0L, 0L, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$1212964492$app_debug(), $composer, 12582918, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$45$0$0(MutableState $showPickerDialog$delegate) {
        RabbitClonerScreen$lambda$2($showPickerDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:87:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:88:0x05d3  */
    public static final Unit RabbitClonerScreen$lambda$46(final BrowserUiState $uiState, final Function1 $onSwitchRunningTab, final Function1 $onLaunchClone, final Function3 $onCreateClone, final Context $context, final MutableState $showPickerDialog$delegate, final MutableState $renameTarget$delegate, final MutableState $renameValue$delegate, final MutableState $deleteTarget$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Function0 function2;
        Composer composer;
        Composer composer2;
        Object objRememberedValue;
        Composer composer3;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation($composer, "CN(padding)325@15846L3879:RabbitClonerScreen.kt#w5atb6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if ($composer.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2000120058, $dirty2, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous> (RabbitClonerScreen.kt:325)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding)), Dp.constructor-impl(14), 0.0f, 2, (Object) null);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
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
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((48 >> 6) & 112) | 6;
            Composer composer5 = $composer;
            Composer composer6 = $composer;
            ComposerKt.sourceInformationMarkerStart(composer6, -1334261856, "C:RabbitClonerScreen.kt#w5atb6");
            if ($uiState.getCloneTabs().isEmpty()) {
                composer6.startReplaceGroup(-1333761114);
                composer6.endReplaceGroup();
            } else {
                composer6.startReplaceGroup(-1334319455);
                ComposerKt.sourceInformation(composer6, "334@16223L10,334@16268L11,334@16178L119,335@16374L353,335@16314L413");
                TextKt.Text--4IGK_g("Running Clones", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer6, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelLarge(), composer6, 6, 0, 65530);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart(composer6, 95511389, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                boolean zChangedInstance = composer6.changedInstance($uiState) | composer6.changed($onSwitchRunningTab);
                Object objRememberedValue2 = composer6.rememberedValue();
                if (zChangedInstance) {
                    composer3 = composer6;
                } else {
                    composer3 = composer6;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    Composer composer7 = composer3;
                    LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, composer7, 24576, 495);
                    composer6 = composer7;
                    composer6.endReplaceGroup();
                }
                objRememberedValue2 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda43
                    public final Object invoke(Object obj) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$0$0($uiState, $onSwitchRunningTab, (LazyListScope) obj);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue2);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer8 = composer3;
                LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, composer8, 24576, 495);
                composer6 = composer8;
                composer6.endReplaceGroup();
            }
            if ($uiState.getClonedApps().isEmpty()) {
                composer6.startReplaceGroup(-1333665820);
                ComposerKt.sourceInformation(composer6, "346@16807L1506");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment center = Alignment.Companion.getCenter();
                Composer composer9 = composer6;
                ComposerKt.sourceInformationMarkerStart(composer9, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer9, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer9, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer9.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer9, modifierFillMaxSize$default);
                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                int i4 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer9, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer9.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer9.startReusableNode();
                if (composer9.getInserting()) {
                    function1 = constructor2;
                    composer9.createNode(function1);
                } else {
                    function1 = constructor2;
                    composer9.useNode();
                }
                Composer composer10 = Updater.constructor-impl(composer9);
                Updater.set-impl(composer10, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer10.getInserting() || !Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer10.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer10.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer10, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer9, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i6 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer9, -2093417919, "C347@16905L1390:RabbitClonerScreen.kt#w5atb6");
                Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer9, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical2, centerHorizontally, composer9, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer9, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer9, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer9.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer9, modifier2);
                Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
                int i7 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer9, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer9.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer9.startReusableNode();
                if (composer9.getInserting()) {
                    function2 = constructor3;
                    composer9.createNode(function2);
                } else {
                    function2 = constructor3;
                    composer9.useNode();
                }
                Composer composer11 = Updater.constructor-impl(composer9);
                Updater.set-impl(composer11, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer11, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer11.getInserting() || !Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode3))) {
                    composer11.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer11.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
                }
                Updater.set-impl(composer11, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer9, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i9 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer9, -9076968, "C352@17233L10,352@17184L106,355@17484L10,356@17556L11,353@17315L295,358@17695L420,358@17635L480,366@18157L27,366@18140L133:RabbitClonerScreen.kt#w5atb6");
                TextKt.Text--4IGK_g("No cloned apps yet", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getTitleMedium(), composer9, 196614, 0, 65502);
                TextKt.Text--4IGK_g("Clone any phone app or website as a standalone app with shared or separate login.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer9, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getBodySmall(), composer9, 6, 0, 65530);
                Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart(composer9, 553912206, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                boolean zChanged = composer9.changed($onCreateClone);
                Object objRememberedValue3 = composer9.rememberedValue();
                if (zChanged) {
                    composer = composer9;
                } else {
                    composer = composer9;
                    if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer2 = composer;
                    LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal2, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue3, composer2, 24576, 495);
                    ComposerKt.sourceInformationMarkerStart(composer2, 553926597, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    objRememberedValue = composer2.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object obj = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda45
                            public final Object invoke() {
                                return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$1$0$1$0($showPickerDialog$delegate);
                            }
                        };
                        composer2.updateRememberedValue(obj);
                        objRememberedValue = obj;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ButtonKt.Button((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m377getLambda$1693596358$app_debug(), composer2, 805306374, 510);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    composer9.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    composer9.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    composer6.endReplaceGroup();
                    composer5 = composer5;
                }
                objRememberedValue3 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda44
                    public final Object invoke(Object obj2) {
                        return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$1$0$0$0($onCreateClone, (LazyListScope) obj2);
                    }
                };
                composer9.updateRememberedValue(objRememberedValue3);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal2, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue3, composer2, 24576, 495);
                ComposerKt.sourceInformationMarkerStart(composer2, 553926597, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda45
                        public final Object invoke() {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$1$0$1$0($showPickerDialog$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj2);
                    objRememberedValue = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ButtonKt.Button((Function0) objRememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m377getLambda$1693596358$app_debug(), composer2, 805306374, 510);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                composer9.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                composer9.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                composer6.endReplaceGroup();
                composer5 = composer5;
            } else {
                composer6.startReplaceGroup(-1332122144);
                ComposerKt.sourceInformation(composer6, "377@18648L1053,372@18351L1350");
                GridCells fixed = new GridCells.Fixed(2);
                Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(84), 7, (Object) null);
                GridCells gridCells = fixed;
                Arrangement.Vertical vertical4 = vertical3;
                Arrangement.Horizontal horizontal4 = horizontal3;
                ComposerKt.sourceInformationMarkerStart(composer6, 95584857, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                boolean zChangedInstance2 = composer6.changedInstance($uiState) | composer6.changed($onLaunchClone) | composer6.changed($onCreateClone) | composer6.changedInstance($context);
                Composer composer12 = composer6;
                Object objRememberedValue4 = composer12.rememberedValue();
                if (zChangedInstance2 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    objRememberedValue4 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda46
                        public final Object invoke(Object obj3) {
                            return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$2$0($uiState, $onLaunchClone, $onCreateClone, $context, $renameTarget$delegate, $renameValue$delegate, $deleteTarget$delegate, (LazyGridScope) obj3);
                        }
                    };
                    composer12.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                LazyGridDslKt.LazyVerticalGrid(gridCells, (Modifier) null, (LazyGridState) null, paddingValues, false, vertical4, horizontal4, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue4, composer6, 1772544, 0, 918);
                composer6.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer5);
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
    public static final Unit RabbitClonerScreen$lambda$46$0$0$0(BrowserUiState $uiState, final Function1 $onSwitchRunningTab, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final List<CloneTabSummary> cloneTabs = $uiState.getCloneTabs();
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda37
            public final Object invoke(Object obj) {
                return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$0$0$0((CloneTabSummary) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$0$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m412invoke((CloneTabSummary) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m412invoke(CloneTabSummary cloneTabSummary) {
                return null;
            }
        };
        $this$LazyRow.items(cloneTabs.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$0$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(cloneTabs.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke(cloneTabs.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$0$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                int i = $dirty & 14;
                final CloneTabSummary cloneTabSummary = (CloneTabSummary) cloneTabs.get(it);
                $composer.startReplaceGroup(-1653613758);
                ComposerKt.sourceInformation($composer, "CN(tab)*338@16524L33,339@16595L66,337@16474L213:RabbitClonerScreen.kt#w5atb6");
                ComposerKt.sourceInformationMarkerStart($composer, 362301037, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                boolean zChanged = $composer.changed($onSwitchRunningTab) | ((((i & 112) ^ 48) > 32 && $composer.changed(cloneTabSummary)) || (i & 48) == 32);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    final Function1 function3 = $onSwitchRunningTab;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$1$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m403invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m403invoke() {
                            function3.invoke(cloneTabSummary.getTabId());
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.AssistChip((Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1611891863, true, new Function2<Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$1$1$2$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C339@16597L62:RabbitClonerScreen.kt#w5atb6");
                        if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1611891863, $changed2, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:339)");
                        }
                        TextKt.Text--4IGK_g(cloneTabSummary.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 0, 3120, 120830);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (ChipColors) null, (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 48, 0, 2044);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitClonerScreen$lambda$46$0$0$0$0(CloneTabSummary it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTabId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$46$0$1$0$0$0(final Function3 $onCreateClone, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final List<Pair<String, String>> quickPresets = IsolatedWebCloneEngine.INSTANCE.getQuickPresets();
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$1$0$0$0$0((Pair) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$1$0$0$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m413invoke((Pair<? extends String, ? extends String>) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m413invoke(Pair<? extends String, ? extends String> pair) {
                return null;
            }
        };
        $this$LazyRow.items(quickPresets.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$1$0$0$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(quickPresets.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$1$0$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke(quickPresets.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$1$0$0$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                int i = $dirty & 14;
                Pair pair = (Pair) quickPresets.get(it);
                $composer.startReplaceGroup(-698738666);
                ComposerKt.sourceInformation($composer, "C*361@17907L47,362@18000L25,360@17849L210:RabbitClonerScreen.kt#w5atb6");
                final String str = (String) pair.component1();
                final String str2 = (String) pair.component2();
                ComposerKt.sourceInformationMarkerStart($composer, -2100748246, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                boolean zChanged = $composer.changed($onCreateClone) | $composer.changed(str) | $composer.changed(str2);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    final Function3 function3 = $onCreateClone;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$2$1$1$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m404invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m404invoke() {
                            function3.invoke(str, str2, false);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.AssistChip((Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(58713598, true, new Function2<Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$2$1$1$1$2$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C362@18002L21:RabbitClonerScreen.kt#w5atb6");
                        if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(58713598, $changed2, -1, "com.universalbrowser.app.ui.cloner.RabbitClonerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:362)");
                        }
                        TextKt.Text--4IGK_g("+ " + str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (ChipColors) null, (ChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 48, 0, 2044);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitClonerScreen$lambda$46$0$1$0$0$0$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFirst();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$46$0$1$0$1$0(MutableState $showPickerDialog$delegate) {
        RabbitClonerScreen$lambda$2($showPickerDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitClonerScreen$lambda$46$0$2$0(BrowserUiState $uiState, final Function1 $onLaunchClone, final Function3 $onCreateClone, final Context $context, final MutableState $renameTarget$delegate, final MutableState $renameValue$delegate, final MutableState $deleteTarget$delegate, LazyGridScope $this$LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter($this$LazyVerticalGrid, "$this$LazyVerticalGrid");
        final List<ClonedApp> clonedApps = $uiState.getClonedApps();
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RabbitClonerScreenKt.RabbitClonerScreen$lambda$46$0$2$0$0((ClonedApp) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$2$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m414invoke((ClonedApp) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m414invoke(ClonedApp clonedApp) {
                return null;
            }
        };
        $this$LazyVerticalGrid.items(clonedApps.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$2$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(clonedApps.get(index));
            }
        }, (Function2) null, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$2$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke(clonedApps.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-1117249557, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$lambda$46$0$2$0$$inlined$items$default$5
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyGridItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyGridItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "CN(it)539@23988L22:LazyGridDsl.kt#7791vq");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1117249557, $dirty, -1, "androidx.compose.foundation.lazy.grid.items.<anonymous> (LazyGridDsl.kt:539)");
                    }
                    int i = $dirty & 14;
                    final ClonedApp clonedApp = (ClonedApp) clonedApps.get(it);
                    $composer.startReplaceGroup(1836977057);
                    ComposerKt.sourceInformation($composer, "CN(clone)*381@18844L24,382@18921L281,389@19243L141,393@19422L148,396@19611L24,379@18748L913:RabbitClonerScreen.kt#w5atb6");
                    ComposerKt.sourceInformationMarkerStart($composer, 1860374825, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    boolean zChanged = $composer.changed($onLaunchClone) | ((((i & 112) ^ 48) > 32 && $composer.changed(clonedApp)) || (i & 48) == 32);
                    Object objRememberedValue = $composer.rememberedValue();
                    if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        final Function1 function3 = $onLaunchClone;
                        Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$3$1$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m405invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m405invoke() {
                                function3.invoke(clonedApp);
                            }
                        };
                        $composer.updateRememberedValue(obj);
                        objRememberedValue = obj;
                    }
                    Function0 function0 = (Function0) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerStart($composer, 1860377546, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    boolean zChanged2 = $composer.changed($onCreateClone) | ((((i & 112) ^ 48) > 32 && $composer.changed(clonedApp)) || (i & 48) == 32);
                    Object objRememberedValue2 = $composer.rememberedValue();
                    if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        final Function3 function4 = $onCreateClone;
                        Object obj2 = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$3$1$2$2$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m406invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m406invoke() {
                                function4.invoke(new Regex("\\s+#\\d+$").replace(clonedApp.getName(), ""), clonedApp.getUrl(), true);
                            }
                        };
                        $composer.updateRememberedValue(obj2);
                        objRememberedValue2 = obj2;
                    }
                    Function0 function5 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerStart($composer, 1860387710, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    boolean z = (((i & 112) ^ 48) > 32 && $composer.changed(clonedApp)) || (i & 48) == 32;
                    Object objRememberedValue3 = $composer.rememberedValue();
                    if (z || objRememberedValue3 == Composer.Companion.getEmpty()) {
                        final MutableState mutableState = $renameTarget$delegate;
                        final MutableState mutableState2 = $renameValue$delegate;
                        Object obj3 = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$3$1$2$3$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m407invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m407invoke() {
                                mutableState.setValue(clonedApp);
                                mutableState2.setValue(clonedApp.getName());
                            }
                        };
                        $composer.updateRememberedValue(obj3);
                        objRememberedValue3 = obj3;
                    }
                    Function0 function6 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerStart($composer, 1860393445, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    boolean zChangedInstance = $composer.changedInstance($context) | ((((i & 112) ^ 48) > 32 && $composer.changed(clonedApp)) || (i & 48) == 32);
                    Object objRememberedValue4 = $composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue4 == Composer.Companion.getEmpty()) {
                        final Context context = $context;
                        Object obj4 = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$3$1$2$4$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m408invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m408invoke() {
                                ShortcutHelper.INSTANCE.addToHomeScreen(context, clonedApp.getName(), clonedApp.getUrl(), true);
                            }
                        };
                        $composer.updateRememberedValue(obj4);
                        objRememberedValue4 = obj4;
                    }
                    Function0 function7 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerStart($composer, 1860399369, "CC(remember):RabbitClonerScreen.kt#9igjgp");
                    boolean z2 = (((i & 112) ^ 48) > 32 && $composer.changed(clonedApp)) || (i & 48) == 32;
                    Object objRememberedValue5 = $composer.rememberedValue();
                    if (z2 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        final MutableState mutableState3 = $deleteTarget$delegate;
                        Object obj5 = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$RabbitClonerScreen$16$1$3$1$2$5$1
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m409invoke();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m409invoke() {
                                mutableState3.setValue(clonedApp);
                            }
                        };
                        $composer.updateRememberedValue(obj5);
                        objRememberedValue5 = obj5;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    RabbitClonerScreenKt.CloneAppCard(clonedApp, function0, function5, function6, function7, (Function0) objRememberedValue5, $composer, (i >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitClonerScreen$lambda$46$0$2$0$0(ClonedApp it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CloneAppCard(final ClonedApp clone, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, Composer $composer, final int $changed) {
        ClonedApp clonedApp;
        Function0<Unit> function5;
        Function0<Unit> function6;
        int $dirty;
        Object obj;
        Composer $composer2 = $composer.startRestartGroup(-945662583);
        ComposerKt.sourceInformation($composer2, "C(CloneAppCard)N(clone,onLaunch,onCloneSecondAccount,onRename,onPin,onDelete)416@20066L11,421@20177L14,423@20300L11,423@20258L62,424@20372L11,425@20406L4484,418@20092L4798:RabbitClonerScreen.kt#w5atb6");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            clonedApp = clone;
            $dirty2 |= $composer2.changed(clonedApp) ? 4 : 2;
        } else {
            clonedApp = clone;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            function5 = function1;
            $dirty2 |= $composer2.changedInstance(function5) ? 256 : 128;
        } else {
            function5 = function1;
        }
        if (($changed & 3072) == 0) {
            function6 = function2;
            $dirty2 |= $composer2.changedInstance(function6) ? 2048 : 1024;
        } else {
            function6 = function2;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if (!$composer2.shouldExecute((74899 & $dirty2) != 74898, $dirty2 & 1)) {
            $dirty = $dirty2;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-945662583, $dirty2, -1, "com.universalbrowser.app.ui.cloner.CloneAppCard (RabbitClonerScreen.kt:413)");
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(Color.box-impl(ColorKt.Color(android.graphics.Color.parseColor(clonedApp.getThemeColor()))));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Color color = Color.box-impl(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU());
            if (Result.isFailure-impl(obj)) {
                obj = color;
            }
            final long tint = ((Color) obj).unbox-impl();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1751338007, "CC(remember):RabbitClonerScreen.kt#9igjgp");
            boolean z = ($dirty2 & 112) == 32;
            Object objRememberedValue = $composer2.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return RabbitClonerScreenKt.CloneAppCard$lambda$1$0(function0);
                    }
                };
                $composer2.updateRememberedValue(obj2);
                objRememberedValue = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier = ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) objRememberedValue, 15, (Object) null);
            Shape tile = RabbitShapes.INSTANCE.getTile();
            $dirty = $dirty2;
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer2, CardDefaults.$stable << 12, 14);
            $composer2 = $composer2;
            final ClonedApp clonedApp2 = clonedApp;
            final Function0<Unit> function7 = function5;
            final Function0<Unit> function8 = function6;
            CardKt.Card(modifier, tile, cardColors, (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(-1108470149, true, new Function3() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return RabbitClonerScreenKt.CloneAppCard$lambda$2(clonedApp2, tint, function8, function3, function4, function7, (ColumnScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), $composer2, 196656, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda24
                public final Object invoke(Object obj3, Object obj4) {
                    return RabbitClonerScreenKt.CloneAppCard$lambda$3(clone, function0, function1, function2, function3, function4, $changed, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloneAppCard$lambda$1$0(Function0 $onLaunch) {
        $onLaunch.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:31:0x0204  */
    /* JADX WARN: Code duplicated, block: B:32:0x020a  */
    /* JADX WARN: Code duplicated, block: B:43:0x037b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0387  */
    /* JADX WARN: Code duplicated, block: B:47:0x038d  */
    /* JADX WARN: Code duplicated, block: B:58:0x059e  */
    /* JADX WARN: Code duplicated, block: B:61:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x06f7  */
    public static final Unit CloneAppCard$lambda$2(final ClonedApp $clone, final long $tint, Function0 $onRename, Function0 $onPin, Function0 $onDelete, Function0 $onCloneSecondAccount, ColumnScope $this$Card, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer2;
        int iHashCode3;
        Function0 constructor3;
        Function0 function3;
        Composer composer3;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C426@20416L4468:RabbitClonerScreen.kt#w5atb6");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1108470149, $changed, -1, "com.universalbrowser.app.ui.cloner.CloneAppCard.<anonymous> (RabbitClonerScreen.kt:426)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor4;
                $composer.createNode(function0);
            } else {
                function0 = constructor4;
                $composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                i = iHashCode4;
            } else {
                i = iHashCode4;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(i))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 386071699, "C427@20523L2833,483@23370L98,486@23574L10,487@23635L11,484@23481L276,492@23771L1103:RabbitClonerScreen.kt#w5atb6");
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i5 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                Updater.set-impl(composer, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i7 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1743746373, "C436@20928L1704,432@20741L1891,470@22649L693:RabbitClonerScreen.kt#w5atb6");
                SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(34)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8)), Color.copy-wmQWz5c$default($tint, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(330663216, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda35
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitClonerScreenKt.CloneAppCard$lambda$2$0$0$0($clone, $tint, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, $composer, 54), $composer, 12582918, 120);
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier2 = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifier2);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i8 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor2;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer.useNode();
                }
                composer2 = Updater.constructor-impl($composer);
                Updater.set-impl(composer2, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer2, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                }
                Updater.set-impl(composer2, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i9 = (i8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 378881153, "C471@22675L200,474@22896L205,477@23122L202:RabbitClonerScreen.kt#w5atb6");
                IconButtonKt.IconButton($onRename, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m379getLambda$216409962$app_debug(), $composer, 196656, 28);
                IconButtonKt.IconButton($onPin, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m373getLambda$1171523187$app_debug(), $composer, 196656, 28);
                IconButtonKt.IconButton($onDelete, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m375getLambda$1400313138$app_debug(), $composer, 196656, 28);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                TextKt.Text--4IGK_g($clone.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 196608, 3120, 120798);
                TextKt.Text--4IGK_g(UrlUtils.INSTANCE.displayHost($clone.getUrl()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default2);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                int i11 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor3;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer.useNode();
                }
                composer3 = Updater.constructor-impl($composer);
                Updater.set-impl(composer3, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode3))) {
                    composer3.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer3.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash4);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                int i13 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1542522704, "C499@24094L11,500@24139L378,497@23989L528,508@24534L326:RabbitClonerScreen.kt#w5atb6");
                SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1586263591, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda36
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitClonerScreenKt.CloneAppCard$lambda$2$0$1$0($clone, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, $composer, 54), $composer, 12582912, 121);
                ButtonKt.OutlinedButton($onCloneSecondAccount, SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(8), Dp.constructor-impl(2)), (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$1156583038$app_debug(), $composer, 817889328, 380);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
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
            composer4.updateRememberedValue(Integer.valueOf(i));
            composer4.apply(Integer.valueOf(i), setCompositeKeyHash);
            Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i14 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i15 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 386071699, "C427@20523L2833,483@23370L98,486@23574L10,487@23635L11,484@23481L276,492@23771L1103:RabbitClonerScreen.kt#w5atb6");
            Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically3, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default3);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i16 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer.getInserting()) {
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash5);
            Updater.set-impl(composer, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
            int i17 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            int i18 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1743746373, "C436@20928L1704,432@20741L1891,470@22649L693:RabbitClonerScreen.kt#w5atb6");
            SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(34)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8)), Color.copy-wmQWz5c$default($tint, 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(330663216, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda35
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitClonerScreenKt.CloneAppCard$lambda$2$0$0$0($clone, $tint, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12582918, 120);
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifier3);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i19 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor2;
                $composer.createNode(function2);
            } else {
                function2 = constructor2;
                $composer.useNode();
            }
            composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer2.getInserting()) {
            }
            composer2.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer2.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash6);
            Updater.set-impl(composer2, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
            int i20 = (i19 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope5 = RowScopeInstance.INSTANCE;
            int i110 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 378881153, "C471@22675L200,474@22896L205,477@23122L202:RabbitClonerScreen.kt#w5atb6");
            IconButtonKt.IconButton($onRename, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m379getLambda$216409962$app_debug(), $composer, 196656, 28);
            IconButtonKt.IconButton($onPin, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m373getLambda$1171523187$app_debug(), $composer, 196656, 28);
            IconButtonKt.IconButton($onDelete, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.m375getLambda$1400313138$app_debug(), $composer, 196656, 28);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            TextKt.Text--4IGK_g($clone.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 196608, 3120, 120798);
            TextKt.Text--4IGK_g(UrlUtils.INSTANCE.displayHost($clone.getUrl()), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 3120, 55290);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween4 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(spaceBetween4, centerVertically4, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer, modifierFillMaxWidth$default4);
            constructor3 = ComposeUiNode.Companion.getConstructor();
            int i111 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor3;
                $composer.createNode(function3);
            } else {
                function3 = constructor3;
                $composer.useNode();
            }
            composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer3.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash7);
            Updater.set-impl(composer3, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
            int i112 = (i111 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            int i113 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1542522704, "C499@24094L11,500@24139L378,497@23989L528,508@24534L326:RabbitClonerScreen.kt#w5atb6");
            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1586263591, true, new Function2() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda36
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitClonerScreenKt.CloneAppCard$lambda$2$0$1$0($clone, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12582912, 121);
            ButtonKt.OutlinedButton($onCloneSecondAccount, SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(8), Dp.constructor-impl(2)), (MutableInteractionSource) null, ComposableSingletons$RabbitClonerScreenKt.INSTANCE.getLambda$1156583038$app_debug(), $composer, 817889328, 380);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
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
    /* JADX WARN: Code duplicated, block: B:34:0x0180  */
    public static final Unit CloneAppCard$lambda$2$0$0$0(final ClonedApp $clone, final long $tint, Composer $composer, int $changed) {
        Composer composer;
        String upperCase;
        ComposerKt.sourceInformation($composer, "C437@20950L1664:RabbitClonerScreen.kt#w5atb6");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(330663216, $changed, -1, "com.universalbrowser.app.ui.cloner.CloneAppCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:437)");
            }
            Alignment center = Alignment.Companion.getCenter();
            Composer composer2 = $composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            Composer composer4 = composer2;
            ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i3 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer4, -1348154926, "C:RabbitClonerScreen.kt#w5atb6");
            if (StringsKt.startsWith($clone.getIconUrl(), "http://", true) || StringsKt.startsWith($clone.getIconUrl(), "https://", true)) {
                r12.startReplaceGroup(-1347970353);
                ComposerKt.sourceInformation((Composer) r12, "446@21564L324,453@21930L324,441@21219L1065");
                composer = composer4;
                SingletonSubcomposeAsyncImageKt.SubcomposeAsyncImage-J-FEaFM($clone.getIconUrl(), $clone.getName(), ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(4))), (Function1) null, ComposableLambdaKt.rememberComposableLambda(799381192, true, new Function4() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda39
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return RabbitClonerScreenKt.CloneAppCard$lambda$2$0$0$0$0$0($clone, $tint, (SubcomposeAsyncImageScope) obj, (AsyncImagePainter.State.Loading) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, (Composer) r12, 54), (Function4) null, ComposableLambdaKt.rememberComposableLambda(10635730, true, new Function4() { // from class: com.universalbrowser.app.ui.cloner.RabbitClonerScreenKt$$ExternalSyntheticLambda40
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return RabbitClonerScreenKt.CloneAppCard$lambda$2$0$0$0$0$1($clone, $tint, (SubcomposeAsyncImageScope) obj, (AsyncImagePainter.State.Error) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, (Composer) r12, 54), (Function1) null, (Function1) null, (Function1) null, (Alignment) null, ContentScale.Companion.getFit(), 0.0f, (ColorFilter) null, 0, false, (EqualityDelegate) null, composer, 1597440, 48, 128936);
                composer.endReplaceGroup();
            } else {
                composer4.startReplaceGroup(-1346878564);
                ComposerKt.sourceInformation(composer4, "462@22346L220");
                Character chFirstOrNull = StringsKt.firstOrNull($clone.getName());
                if (chFirstOrNull != null) {
                    String strValueOf = String.valueOf(chFirstOrNull.charValue());
                    Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                    upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    if (upperCase == null) {
                        upperCase = "A";
                    }
                } else {
                    upperCase = "A";
                }
                composer4 = composer4;
                composer2 = composer2;
                TextKt.Text--4IGK_g(upperCase, (Modifier) null, $tint, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer4, 196608, 0, 131034);
                composer4.endReplaceGroup();
                composer = composer4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    public static final Unit CloneAppCard$lambda$2$0$0$0$0$0(ClonedApp $clone, long $tint, SubcomposeAsyncImageScope $this$SubcomposeAsyncImage, AsyncImagePainter.State.Loading it, Composer $composer, int $changed) {
        String upperCase;
        Intrinsics.checkNotNullParameter($this$SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "CN(it)447@21602L252:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 129) != 128, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(799381192, $changed, -1, "com.universalbrowser.app.ui.cloner.CloneAppCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:447)");
            }
            Character chFirstOrNull = StringsKt.firstOrNull($clone.getName());
            if (chFirstOrNull != null) {
                String strValueOf = String.valueOf(chFirstOrNull.charValue());
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase == null) {
                    upperCase = "A";
                }
            } else {
                upperCase = "A";
            }
            TextKt.Text--4IGK_g(upperCase, (Modifier) null, $tint, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    public static final Unit CloneAppCard$lambda$2$0$0$0$0$1(ClonedApp $clone, long $tint, SubcomposeAsyncImageScope $this$SubcomposeAsyncImage, AsyncImagePainter.State.Error it, Composer $composer, int $changed) {
        String upperCase;
        Intrinsics.checkNotNullParameter($this$SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "CN(it)454@21968L252:RabbitClonerScreen.kt#w5atb6");
        if (!$composer.shouldExecute(($changed & 129) != 128, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(10635730, $changed, -1, "com.universalbrowser.app.ui.cloner.CloneAppCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:454)");
            }
            Character chFirstOrNull = StringsKt.firstOrNull($clone.getName());
            if (chFirstOrNull != null) {
                String strValueOf = String.valueOf(chFirstOrNull.charValue());
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase == null) {
                    upperCase = "A";
                }
            } else {
                upperCase = "A";
            }
            TextKt.Text--4IGK_g(upperCase, (Modifier) null, $tint, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloneAppCard$lambda$2$0$1$0(ClonedApp $clone, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C503@24291L10,504@24360L11,501@24161L338:RabbitClonerScreen.kt#w5atb6");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1586263591, $changed, -1, "com.universalbrowser.app.ui.cloner.CloneAppCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitClonerScreen.kt:501)");
            }
            TextKt.Text--4IGK_g($clone.getUsesProfileLogin() ? "Shared" : "Separate", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(6), Dp.constructor-impl(2)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
