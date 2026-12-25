package com.universalbrowser.embedded;

import android.content.Context;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EmbeddedAppEntry.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b²\u0006\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u008a\u008e\u0002²\u0006\n\u0010\f\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"EmbeddedAppRoot", "", "onExitToBrowser", "Lkotlin/Function0;", "onOpenUrlInBrowser", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "embedded_app_debug", "notes", "", "Lcom/universalbrowser/embedded/EmbeddedNote;", "draftText"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class EmbeddedAppEntryKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmbeddedAppRoot$lambda$9(Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        EmbeddedAppRoot(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void EmbeddedAppRoot(final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(function0, "onExitToBrowser");
        Intrinsics.checkNotNullParameter(function1, "onOpenUrlInBrowser");
        Composer $composer3 = $composer.startRestartGroup(-708059753);
        ComposerKt.sourceInformation($composer3, "C(EmbeddedAppRoot)47@1934L7,48@1958L40,49@2016L46,50@2084L31,53@2148L354,63@2509L3265,52@2121L3653:EmbeddedAppEntry.kt#inc2we");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (!$composer3.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-708059753, $dirty, -1, "com.universalbrowser.embedded.EmbeddedAppRoot (EmbeddedAppEntry.kt:46)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, -1840584897, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new EmbeddedNotesStore(context);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final EmbeddedNotesStore store = (EmbeddedNotesStore) it$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1840583035, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(store.loadNotes(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState notes$delegate = (MutableState) it$iv2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1840580874, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState draftText$delegate = (MutableState) it$iv3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(994352987, true, new Function2() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$7(function0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1061755418, true, new Function3() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$8(function1, store, draftText$delegate, notes$delegate, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer2, 805306416, 509);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$9(function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<EmbeddedNote> EmbeddedAppRoot$lambda$2(MutableState<List<EmbeddedNote>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    private static final String EmbeddedAppRoot$lambda$5(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmbeddedAppRoot$lambda$7(final Function0 $onExitToBrowser, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C56@2271L207,54@2162L330:EmbeddedAppEntry.kt#inc2we");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(994352987, $changed, -1, "com.universalbrowser.embedded.EmbeddedAppRoot.<anonymous> (EmbeddedAppEntry.kt:54)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableSingletons$EmbeddedAppEntryKt.INSTANCE.m514getLambda$255721449$embedded_app_debug(), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(314550357, true, new Function2() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$7$0($onExitToBrowser, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Function3) null, 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer, 390, 250);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmbeddedAppRoot$lambda$7$0(Function0 $onExitToBrowser, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C57@2293L167:EmbeddedAppEntry.kt#inc2we");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(314550357, $changed, -1, "com.universalbrowser.embedded.EmbeddedAppRoot.<anonymous>.<anonymous> (EmbeddedAppEntry.kt:57)");
            }
            IconButtonKt.IconButton($onExitToBrowser, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$EmbeddedAppEntryKt.INSTANCE.m513getLambda$1531502120$embedded_app_debug(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:66:0x045b  */
    /* JADX WARN: Code duplicated, block: B:69:0x04a2  */
    public static final Unit EmbeddedAppRoot$lambda$8(final Function1 $onOpenUrlInBrowser, final EmbeddedNotesStore $store, final MutableState $draftText$delegate, final MutableState $notes$delegate, PaddingValues innerPadding, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2;
        boolean invalid$iv;
        Object it$iv;
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation($composer, "C64@2535L3233:EmbeddedAppEntry.kt#inc2we");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(innerPadding) ? 4 : 2;
        }
        if ($composer.shouldExecute(($dirty & 19) != 18, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1061755418, $dirty, -1, "com.universalbrowser.embedded.EmbeddedAppRoot.<anonymous> (EmbeddedAppEntry.kt:64)");
            }
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), innerPadding), Dp.constructor-impl(16));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1542048702, "C72@2904L10,73@2964L11,70@2701L305,75@3019L41,76@3073L936,100@4022L41,104@4218L1540,101@4076L1682:EmbeddedAppEntry.kt#inc2we");
            TextKt.Text--4IGK_g("Native module compiled into the same APK. Replace EmbeddedAppRoot with your App B source code, or use this Quick Notes & Link Saver.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 6, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv2 = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            int i4 = ((438 >> 6) & 112) | 6;
            RowScope $this$EmbeddedAppRoot_u24lambda_u248_u240_u240 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1889484551, "C83@3387L18,81@3293L278,89@3630L249,88@3588L407:EmbeddedAppEntry.kt#inc2we");
            String strEmbeddedAppRoot$lambda$5 = EmbeddedAppRoot$lambda$5($draftText$delegate);
            Modifier modifierWeight$default = RowScope.weight$default($this$EmbeddedAppRoot_u24lambda_u248_u240_u240, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 631787870, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
            Object value$iv = $composer.rememberedValue();
            if (value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function1() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$8$0$0$0$0($draftText$delegate, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            OutlinedTextFieldKt.OutlinedTextField(strEmbeddedAppRoot$lambda$5, (Function1) value$iv, modifierWeight$default, false, false, (TextStyle) null, ComposableSingletons$EmbeddedAppEntryKt.INSTANCE.getLambda$98124530$embedded_app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572912, 12582912, 0, 8257464);
            ComposerKt.sourceInformationMarkerStart($composer, 631795877, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance($store);
            Object value$iv2 = $composer.rememberedValue();
            if (!invalid$iv2) {
                $composer2 = $composer;
                if (value$iv2 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Composer $composer3 = $composer2;
                IconButtonKt.IconButton((Function0) value$iv2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$EmbeddedAppEntryKt.INSTANCE.getLambda$557846095$embedded_app_debug(), $composer3, 196608, 30);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer, -465338476, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
                invalid$iv = $composer.changed($onOpenUrlInBrowser) | $composer.changedInstance($store);
                it$iv = $composer.rememberedValue();
                if (!invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj) {
                            return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$8$0$1$0($notes$delegate, $onOpenUrlInBrowser, $store, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv = value$iv3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                LazyDslKt.LazyColumn(modifierFillMaxSize$default, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 24582, 494);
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
                $composer2 = $composer;
            }
            value$iv2 = new Function0() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$8$0$0$1$0($store, $draftText$delegate, $notes$delegate);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Composer $composer4 = $composer2;
            IconButtonKt.IconButton((Function0) value$iv2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$EmbeddedAppEntryKt.INSTANCE.getLambda$557846095$embedded_app_debug(), $composer4, 196608, 30);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, -465338476, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
            invalid$iv = $composer.changed($onOpenUrlInBrowser) | $composer.changedInstance($store);
            it$iv = $composer.rememberedValue();
            if (!invalid$iv) {
                Object value$iv4 = new Function1() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$8$0$1$0($notes$delegate, $onOpenUrlInBrowser, $store, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
            } else {
                Object value$iv5 = new Function1() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$8$0$1$0($notes$delegate, $onOpenUrlInBrowser, $store, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv = value$iv5;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            LazyDslKt.LazyColumn(modifierFillMaxSize$default2, (LazyListState) null, (PaddingValues) null, false, vertical2, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 24582, 494);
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
    public static final Unit EmbeddedAppRoot$lambda$8$0$0$0$0(MutableState $draftText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $draftText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmbeddedAppRoot$lambda$8$0$0$1$0(EmbeddedNotesStore $store, MutableState $draftText$delegate, MutableState $notes$delegate) {
        String text = StringsKt.trim(EmbeddedAppRoot$lambda$5($draftText$delegate)).toString();
        if (text.length() > 0) {
            $notes$delegate.setValue($store.addNote(text));
            $draftText$delegate.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmbeddedAppRoot$lambda$8$0$1$0(final MutableState $notes$delegate, final Function1 $onOpenUrlInBrowser, final EmbeddedNotesStore $store, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List<EmbeddedNote> listEmbeddedAppRoot$lambda$2 = EmbeddedAppRoot$lambda$2($notes$delegate);
        final Function1 key$iv = new Function1() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return EmbeddedAppEntryKt.EmbeddedAppRoot$lambda$8$0$1$0$0((EmbeddedNote) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$EmbeddedAppRoot$lambda$8$0$1$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m521invoke((EmbeddedNote) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m521invoke(EmbeddedNote embeddedNote) {
                return null;
            }
        };
        $this$LazyColumn.items(listEmbeddedAppRoot$lambda$2.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$EmbeddedAppRoot$lambda$8$0$1$0$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(listEmbeddedAppRoot$lambda$2.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$EmbeddedAppRoot$lambda$8$0$1$0$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(listEmbeddedAppRoot$lambda$2.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$EmbeddedAppRoot$lambda$8$0$1$0$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C178@8826L22:LazyDsl.kt#428nma");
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
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                int i = $dirty & 14;
                final EmbeddedNote note = (EmbeddedNote) listEmbeddedAppRoot$lambda$2.get(it);
                $composer.startReplaceGroup(445647936);
                ComposerKt.sourceInformation($composer, "C*106@4337L1389,106@4296L1430:EmbeddedAppEntry.kt#inc2we");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                final Function1 function1 = $onOpenUrlInBrowser;
                final EmbeddedNotesStore embeddedNotesStore = $store;
                final MutableState mutableState = $notes$delegate;
                CardKt.Card(modifierFillMaxWidth$default, (Shape) null, (CardColors) null, (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-268145537, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$EmbeddedAppRoot$2$1$2$1$2$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope $this$Card, Composer $composer2, int $changed2) {
                        Function0 factory$iv$iv$iv;
                        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
                        ComposerKt.sourceInformation($composer2, "C107@4363L1341:EmbeddedAppEntry.kt#inc2we");
                        if (!$composer2.shouldExecute(($changed2 & 17) != 16, $changed2 & 1)) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-268145537, $changed2, -1, "com.universalbrowser.embedded.EmbeddedAppRoot.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (EmbeddedAppEntry.kt:107)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10));
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        final EmbeddedNote embeddedNote = note;
                        final Function1<String, Unit> function2 = function1;
                        final EmbeddedNotesStore embeddedNotesStore2 = embeddedNotesStore;
                        final MutableState<List<EmbeddedNote>> mutableState2 = mutableState;
                        ComposerKt.sourceInformationMarkerStart($composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv = (390 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer2.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                        int i3 = ((390 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer2, 883619061, "C115@4785L10,113@4675L289,127@5513L37,127@5492L186:EmbeddedAppEntry.kt#inc2we");
                        TextKt.Text--4IGK_g(embeddedNote.getText(), RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 196608, 0, 65500);
                        if (StringsKt.startsWith(embeddedNote.getText(), "http://", true) || StringsKt.startsWith(embeddedNote.getText(), "https://", true) || StringsKt.contains$default(embeddedNote.getText(), ".", false, 2, (Object) null)) {
                            $composer2.startReplaceGroup(884114998);
                            ComposerKt.sourceInformation($composer2, "123@5253L33,123@5232L201");
                            ComposerKt.sourceInformationMarkerStart($composer2, 1552542020, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
                            boolean invalid$iv = $composer2.changed(function2) | $composer2.changed(embeddedNote);
                            Object it$iv = $composer2.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$EmbeddedAppRoot$2$1$2$1$2$1$1$1$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m519invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m519invoke() {
                                        function2.invoke(embeddedNote.getText());
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            IconButtonKt.IconButton((Function0) it$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$EmbeddedAppEntryKt.INSTANCE.getLambda$77512155$embedded_app_debug(), $composer2, 196608, 30);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(884369663);
                            $composer2.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerStart($composer2, 1552550344, "CC(remember):EmbeddedAppEntry.kt#9igjgp");
                        boolean invalid$iv2 = $composer2.changedInstance(embeddedNotesStore2) | $composer2.changed(embeddedNote);
                        Object it$iv2 = $composer2.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                            Object value$iv2 = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.embedded.EmbeddedAppEntryKt$EmbeddedAppRoot$2$1$2$1$2$1$1$2$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m520invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m520invoke() {
                                    mutableState2.setValue(embeddedNotesStore2.deleteNote(embeddedNote.getId()));
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        IconButtonKt.IconButton((Function0) it$iv2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$EmbeddedAppEntryKt.INSTANCE.getLambda$279050944$embedded_app_debug(), $composer2, 196608, 30);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), $composer, 196614, 30);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object EmbeddedAppRoot$lambda$8$0$1$0$0(EmbeddedNote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }
}
