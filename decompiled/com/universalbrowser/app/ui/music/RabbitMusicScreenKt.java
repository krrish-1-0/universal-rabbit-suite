package com.universalbrowser.app.ui.music;

import android.media.audiofx.BassBoost;
import android.media.audiofx.Equalizer;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.FavoriteBorderKt;
import androidx.compose.material.icons.filled.FavoriteKt;
import androidx.compose.material.icons.filled.MusicNoteKt;
import androidx.compose.material.icons.filled.PauseKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.filled.RepeatKt;
import androidx.compose.material.icons.filled.ShuffleKt;
import androidx.compose.material.icons.filled.TimerKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.NavigationBarItemColors;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.FloatState;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.universalbrowser.app.browser.BrowserUiState;
import com.universalbrowser.app.data.LocalAudioTrack;
import com.universalbrowser.app.ui.theme.RabbitShapes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RabbitMusicScreen.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \u001a\u0083\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000e\u001aA\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0017¨\u0006\u0018²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020%X\u008a\u008e\u0002²\u0006\u0010\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110(X\u008a\u0084\u0002"}, d2 = {"RabbitMusicScreen", "", "uiState", "Lcom/universalbrowser/app/browser/BrowserUiState;", "onScanMusic", "Lkotlin/Function0;", "onPlayTrack", "Lkotlin/Function1;", "", "onTogglePlayPause", "onNextTrack", "onPrevTrack", "onStartSleepTimer", "onOpenSuiteSwitcher", "(Lcom/universalbrowser/app/browser/BrowserUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TrackListRow", "track", "Lcom/universalbrowser/app/data/LocalAudioTrack;", "isCurrent", "", "isFavorite", "onClick", "onToggleFavorite", "(Lcom/universalbrowser/app/data/LocalAudioTrack;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "navTab", "Lcom/universalbrowser/app/ui/music/MusicNavTab;", "libTab", "Lcom/universalbrowser/app/ui/music/LibrarySubTab;", "searchQuery", "", "nowPlayingExpanded", "showEqualizerSheet", "showTimerSpeedSheet", "shuffleOn", "repeatMode", "playbackSpeed", "", "bassStrength", "displayTracks", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class RabbitMusicScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$47(BrowserUiState browserUiState, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, int i, Composer composer, int i2) {
        RabbitMusicScreen(browserUiState, function0, function1, function2, function3, function4, function5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$51(BrowserUiState browserUiState, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, int i, Composer composer, int i2) {
        RabbitMusicScreen(browserUiState, function0, function1, function2, function3, function4, function5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrackListRow$lambda$2(LocalAudioTrack localAudioTrack, boolean z, boolean z2, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        TrackListRow(localAudioTrack, z, z2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x051c  */
    /* JADX WARN: Code duplicated, block: B:183:0x052c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0546  */
    /* JADX WARN: Code duplicated, block: B:187:0x0569  */
    /* JADX WARN: Code duplicated, block: B:190:0x058f  */
    /* JADX WARN: Code duplicated, block: B:191:0x05be  */
    /* JADX WARN: Code duplicated, block: B:194:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:195:0x0619  */
    /* JADX WARN: Code duplicated, block: B:202:0x0660  */
    /* JADX WARN: Code duplicated, block: B:232:0x094d  */
    public static final void RabbitMusicScreen(final BrowserUiState uiState, final Function0<Unit> function0, final Function1<? super Integer, Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function1<? super Integer, Unit> function5, final Function0<Unit> function6, Composer $composer, final int $changed) {
        Composer $composer2;
        float f;
        final BassBoost bassBoost;
        Integer currentAudioIndex;
        LocalAudioTrack currentTrack;
        Object objRememberedValue;
        Object objRememberedValue2;
        Object objRememberedValue3;
        boolean zChanged;
        Object objRememberedValue4;
        String str;
        int i;
        int i2;
        ColorScheme colors;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        Intrinsics.checkNotNullParameter(function0, "onScanMusic");
        Intrinsics.checkNotNullParameter(function1, "onPlayTrack");
        Intrinsics.checkNotNullParameter(function2, "onTogglePlayPause");
        Intrinsics.checkNotNullParameter(function3, "onNextTrack");
        Intrinsics.checkNotNullParameter(function4, "onPrevTrack");
        Intrinsics.checkNotNullParameter(function5, "onStartSleepTimer");
        Intrinsics.checkNotNullParameter(function6, "onOpenSuiteSwitcher");
        Composer $composer3 = $composer.startRestartGroup(-1321610671);
        ComposerKt.sourceInformation($composer3, "C(RabbitMusicScreen)N(uiState,onScanMusic,onPlayTrack,onTogglePlayPause,onNextTrack,onPrevTrack,onStartSleepTimer,onOpenSuiteSwitcher)97@4475L45,98@4539L48,99@4611L31,100@4673L34,101@4738L34,102@4804L34,103@4860L34,104@4917L33,105@4999L36,106@5058L39,109@5194L51,110@5270L36,111@5327L93,114@5441L93,117@5562L135,117@5539L158,125@5766L92,129@5961L60,130@6045L34,131@6103L51,133@6181L531,479@22223L11,483@22311L1122,513@23455L5276,612@28738L4038,481@22240L10536:RabbitMusicScreen.kt#j7kles");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(uiState) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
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
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function6) ? 8388608 : 4194304;
        }
        if ($composer3.shouldExecute((4793491 & $dirty) != 4793490, $dirty & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1321610671, $dirty, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen (RabbitMusicScreen.kt:96)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1242474494, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue5 = $composer3.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(MusicNavTab.HOME, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue5 = objMutableStateOf$default;
            }
            final MutableState navTab$delegate = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242476545, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue6 = $composer3.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(LibrarySubTab.SONGS, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue6 = objMutableStateOf$default2;
            }
            final MutableState libTab$delegate = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242478832, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue7 = $composer3.rememberedValue();
            if (objRememberedValue7 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue7 = objMutableStateOf$default3;
            }
            final MutableState searchQuery$delegate = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242480819, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue8 = $composer3.rememberedValue();
            if (objRememberedValue8 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default4);
                objRememberedValue8 = objMutableStateOf$default4;
            }
            final MutableState nowPlayingExpanded$delegate = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242482899, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue9 = $composer3.rememberedValue();
            if (objRememberedValue9 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default5);
                objRememberedValue9 = objMutableStateOf$default5;
            }
            final MutableState showEqualizerSheet$delegate = (MutableState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242485011, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue10 = $composer3.rememberedValue();
            if (objRememberedValue10 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default6);
                objRememberedValue10 = objMutableStateOf$default6;
            }
            final MutableState showTimerSpeedSheet$delegate = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242486803, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue11 = $composer3.rememberedValue();
            if (objRememberedValue11 == Composer.Companion.getEmpty()) {
                Object objMutableStateOf$default7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(objMutableStateOf$default7);
                objRememberedValue11 = objMutableStateOf$default7;
            }
            final MutableState shuffleOn$delegate = (MutableState) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242488626, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue12 = $composer3.rememberedValue();
            if (objRememberedValue12 == Composer.Companion.getEmpty()) {
                Object objMutableIntStateOf = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(objMutableIntStateOf);
                objRememberedValue12 = objMutableIntStateOf;
            }
            final MutableIntState repeatMode$delegate = (MutableIntState) objRememberedValue12;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242491253, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue13 = $composer3.rememberedValue();
            if (objRememberedValue13 == Composer.Companion.getEmpty()) {
                Object objMutableFloatStateOf = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                $composer3.updateRememberedValue(objMutableFloatStateOf);
                objRememberedValue13 = objMutableFloatStateOf;
            }
            final MutableFloatState playbackSpeed$delegate = (MutableFloatState) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242493144, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue14 = $composer3.rememberedValue();
            if (objRememberedValue14 == Composer.Companion.getEmpty()) {
                Object objMutableStateListOf = SnapshotStateKt.mutableStateListOf();
                $composer3.updateRememberedValue(objMutableStateListOf);
                objRememberedValue14 = objMutableStateListOf;
            }
            final SnapshotStateList favoriteIds = (SnapshotStateList) objRememberedValue14;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242497508, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue15 = $composer3.rememberedValue();
            if (objRememberedValue15 == Composer.Companion.getEmpty()) {
                f = 0.0f;
                objRememberedValue15 = SnapshotStateKt.mutableStateListOf(new Float[]{Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)});
                $composer3.updateRememberedValue(objRememberedValue15);
            } else {
                f = 0.0f;
            }
            final SnapshotStateList bandLevels = (SnapshotStateList) objRememberedValue15;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242499925, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue16 = $composer3.rememberedValue();
            if (objRememberedValue16 == Composer.Companion.getEmpty()) {
                Object objMutableFloatStateOf2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(f);
                $composer3.updateRememberedValue(objMutableFloatStateOf2);
                objRememberedValue16 = objMutableFloatStateOf2;
            }
            final MutableFloatState bassStrength$delegate = (MutableFloatState) objRememberedValue16;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242501806, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue17 = $composer3.rememberedValue();
            if (objRememberedValue17 == Composer.Companion.getEmpty()) {
                try {
                    Result.Companion companion = Result.Companion;
                    try {
                        Equalizer equalizer = new Equalizer(0, 0);
                        try {
                            equalizer.setEnabled(true);
                            obj2 = Result.constructor-impl(equalizer);
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                Object obj3 = (Equalizer) obj2;
                $composer3.updateRememberedValue(obj3);
                objRememberedValue17 = obj3;
            }
            final Equalizer equalizer2 = (Equalizer) objRememberedValue17;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242505454, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue18 = $composer3.rememberedValue();
            if (objRememberedValue18 == Composer.Companion.getEmpty()) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    try {
                        BassBoost bassBoost2 = new BassBoost(0, 0);
                        try {
                            bassBoost2.setEnabled(true);
                            obj = Result.constructor-impl(bassBoost2);
                        } catch (Throwable th4) {
                            th = th4;
                            Result.Companion companion4 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                Object obj4 = (BassBoost) obj;
                $composer3.updateRememberedValue(obj4);
                objRememberedValue18 = obj4;
            }
            final BassBoost bassBoost3 = (BassBoost) objRememberedValue18;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1242509368, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(equalizer2) | $composer3.changedInstance(bassBoost3);
            Object objRememberedValue19 = $composer3.rememberedValue();
            if (zChangedInstance || objRememberedValue19 == Composer.Companion.getEmpty()) {
                objRememberedValue19 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda20
                    public final Object invoke(Object obj5) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$34$0(equalizer2, bassBoost3, (DisposableEffectScope) obj5);
                    }
                };
                $composer3.updateRememberedValue(objRememberedValue19);
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            EffectsKt.DisposableEffect(unit, (Function1) objRememberedValue19, $composer3, 6);
            final List<LocalAudioTrack> localAudioTracks = uiState.getLocalAudioTracks();
            ComposerKt.sourceInformationMarkerStart($composer3, 1242515853, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            boolean zChanged2 = $composer3.changed(localAudioTracks);
            Object objRememberedValue20 = $composer3.rememberedValue();
            if (zChanged2) {
                bassBoost = bassBoost3;
            } else {
                bassBoost = bassBoost3;
                if (objRememberedValue20 == Composer.Companion.getEmpty()) {
                }
                final Map trackIndexById = (Map) objRememberedValue20;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                currentAudioIndex = uiState.getCurrentAudioIndex();
                if (currentAudioIndex != null) {
                    currentTrack = (LocalAudioTrack) CollectionsKt.getOrNull(localAudioTracks, currentAudioIndex.intValue());
                } else {
                    currentTrack = null;
                }
                ComposerKt.sourceInformationMarkerStart($composer3, 1242522061, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue = $composer3.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object objListOf = CollectionsKt.listOf(new String[]{"60Hz", "230Hz", "910Hz", "3.6k", "14k"});
                    $composer3.updateRememberedValue(objListOf);
                    objRememberedValue = objListOf;
                }
                final List eqFreqLabels = (List) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerStart($composer3, 1242524723, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue2 = $composer3.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object objListOf2 = CollectionsKt.listOf(new Integer[]{15, 30, 60, 0});
                    $composer3.updateRememberedValue(objListOf2);
                    objRememberedValue2 = objListOf2;
                }
                final List timerPresets = (List) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerStart($composer3, 1242526596, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue3 = $composer3.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object objListOf3 = CollectionsKt.listOf(new Float[]{Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f)});
                    $composer3.updateRememberedValue(objListOf3);
                    objRememberedValue3 = objListOf3;
                }
                final List speedPresets = (List) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                MusicNavTab musicNavTabRabbitMusicScreen$lambda$1 = RabbitMusicScreen$lambda$1(navTab$delegate);
                String strRabbitMusicScreen$lambda$7 = RabbitMusicScreen$lambda$7(searchQuery$delegate);
                ComposerKt.sourceInformationMarkerStart($composer3, 1242529572, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                zChanged = $composer3.changed(musicNavTabRabbitMusicScreen$lambda$1.ordinal()) | $composer3.changed(localAudioTracks) | $composer3.changed(strRabbitMusicScreen$lambda$7);
                objRememberedValue4 = $composer3.rememberedValue();
                if (zChanged || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Object objDerivedStateOf = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda24
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$40$0(localAudioTracks, navTab$delegate, favoriteIds, searchQuery$delegate);
                        }
                    });
                    $composer3.updateRememberedValue(objDerivedStateOf);
                    objRememberedValue4 = objDerivedStateOf;
                }
                final State displayTracks$delegate = (State) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (!RabbitMusicScreen$lambda$10(nowPlayingExpanded$delegate) && currentTrack != 0) {
                    $composer3.startReplaceGroup(-135246927);
                    ComposerKt.sourceInformation($composer3, "149@6861L11,157@7081L8980,151@6882L9179");
                    final boolean isFav = favoriteIds.contains(Long.valueOf(currentTrack.getId()));
                    final ColorScheme colors2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable);
                    final LocalAudioTrack currentTrack2 = currentTrack;
                    SurfaceKt.Surface-T9BRK9s(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.Companion, f, 1, (Object) null))), (Shape) null, colors2.getBackground-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(822902791, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda25
                        public final Object invoke(Object obj5, Object obj6) {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42(colors2, isFav, currentTrack2, nowPlayingExpanded$delegate, favoriteIds, function4, function2, function3, shuffleOn$delegate, uiState, repeatMode$delegate, showEqualizerSheet$delegate, showTimerSpeedSheet$delegate, playbackSpeed$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                        }
                    }, $composer3, 54), $composer3, 12582912, 122);
                    if (RabbitMusicScreen$lambda$13(showEqualizerSheet$delegate)) {
                        $composer3.startReplaceGroup(-126361955);
                        ComposerKt.sourceInformation($composer3, "353@16162L30,354@16223L59,355@16297L3296,352@16109L3484");
                        str = "CC(remember):RabbitMusicScreen.kt#9igjgp";
                        ComposerKt.sourceInformationMarkerStart($composer3, 1242848463, str);
                        Object objRememberedValue21 = $composer3.rememberedValue();
                        if (objRememberedValue21 == Composer.Companion.getEmpty()) {
                            Object obj5 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda26
                                public final Object invoke() {
                                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$43$0(showEqualizerSheet$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(obj5);
                            objRememberedValue21 = obj5;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        i = 6;
                        i2 = 2;
                        ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) objRememberedValue21, (Modifier) null, ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, $composer3, 6, 2), 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(706918884, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda27
                            public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$44(eqFreqLabels, colors2, bandLevels, equalizer2, bassBoost, bassStrength$delegate, (ColumnScope) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                            }
                        }, $composer3, 54), $composer3, 6, 384, 4090);
                        $composer3.endReplaceGroup();
                    } else {
                        str = "CC(remember):RabbitMusicScreen.kt#9igjgp";
                        i = 6;
                        i2 = 2;
                        $composer3.startReplaceGroup(-122990767);
                        $composer3.endReplaceGroup();
                    }
                    if (RabbitMusicScreen$lambda$16(showTimerSpeedSheet$delegate)) {
                        $composer3.startReplaceGroup(-122877586);
                        ComposerKt.sourceInformation($composer3, "426@19705L31,427@19767L59,428@19841L2318,425@19652L2507");
                        ComposerKt.sourceInformationMarkerStart($composer3, 1242961840, str);
                        Object objRememberedValue22 = $composer3.rememberedValue();
                        if (objRememberedValue22 == Composer.Companion.getEmpty()) {
                            Object obj6 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda28
                                public final Object invoke() {
                                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$45$0(showTimerSpeedSheet$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(obj6);
                            objRememberedValue22 = obj6;
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        colors = colors2;
                        ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) objRememberedValue22, (Modifier) null, ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, $composer3, i, i2), 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-1975936869, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda29
                            public final Object invoke(Object obj7, Object obj8, Object obj9) {
                                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$46(colors2, timerPresets, uiState, function5, speedPresets, playbackSpeed$delegate, (ColumnScope) obj7, (Composer) obj8, ((Integer) obj9).intValue());
                            }
                        }, $composer3, 54), $composer3, 6, 384, 4090);
                        $composer3.endReplaceGroup();
                    } else {
                        colors = colors2;
                        $composer3.startReplaceGroup(-120445295);
                        $composer3.endReplaceGroup();
                    }
                    $composer3.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda30
                            public final Object invoke(Object obj7, Object obj8) {
                                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$47(uiState, function0, function1, function2, function3, function4, function5, function6, $changed, (Composer) obj7, ((Integer) obj8).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                final LocalAudioTrack currentTrack3 = currentTrack;
                $composer3.startReplaceGroup(-120424463);
                $composer3.endReplaceGroup();
                final ColorScheme colors3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable);
                ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1124700139, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda31
                    public final Object invoke(Object obj7, Object obj8) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$48(colors3, function0, function6, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(130081878, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda32
                    public final Object invoke(Object obj7, Object obj8) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49(currentTrack3, colors3, nowPlayingExpanded$delegate, function2, function3, uiState, navTab$delegate, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }, $composer3, 54), (Function2) null, (Function2) null, 0, colors3.getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1963533216, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke(Object obj7, Object obj8, Object obj9) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50(localAudioTracks, function1, displayTracks$delegate, trackIndexById, uiState, navTab$delegate, libTab$delegate, searchQuery$delegate, colors3, function0, favoriteIds, (PaddingValues) obj7, (Composer) obj8, ((Integer) obj9).intValue());
                    }
                }, $composer3, 54), $composer3, 805306800, 441);
                $composer2 = $composer3;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            List<LocalAudioTrack> list = localAudioTracks;
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterable iterable = list;
            int i3 = 0;
            for (Object obj7 : iterable) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(TuplesKt.to(Long.valueOf(((LocalAudioTrack) obj7).getId()), Integer.valueOf(i3)));
                i3 = i4;
                iterable = iterable;
                list = list;
            }
            Object map = MapsKt.toMap((List) arrayList);
            $composer3.updateRememberedValue(map);
            objRememberedValue20 = map;
            final Map trackIndexById2 = (Map) objRememberedValue20;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            currentAudioIndex = uiState.getCurrentAudioIndex();
            if (currentAudioIndex != null) {
                currentTrack = (LocalAudioTrack) CollectionsKt.getOrNull(localAudioTracks, currentAudioIndex.intValue());
            } else {
                currentTrack = null;
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1242522061, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue = $composer3.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object objListOf4 = CollectionsKt.listOf(new String[]{"60Hz", "230Hz", "910Hz", "3.6k", "14k"});
                $composer3.updateRememberedValue(objListOf4);
                objRememberedValue = objListOf4;
            }
            final List eqFreqLabels2 = (List) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242524723, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue2 = $composer3.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object objListOf5 = CollectionsKt.listOf(new Integer[]{15, 30, 60, 0});
                $composer3.updateRememberedValue(objListOf5);
                objRememberedValue2 = objListOf5;
            }
            final List timerPresets2 = (List) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242526596, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue3 = $composer3.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object objListOf6 = CollectionsKt.listOf(new Float[]{Float.valueOf(0.75f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f)});
                $composer3.updateRememberedValue(objListOf6);
                objRememberedValue3 = objListOf6;
            }
            final List speedPresets2 = (List) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            MusicNavTab musicNavTabRabbitMusicScreen$lambda$2 = RabbitMusicScreen$lambda$1(navTab$delegate);
            String strRabbitMusicScreen$lambda$8 = RabbitMusicScreen$lambda$7(searchQuery$delegate);
            ComposerKt.sourceInformationMarkerStart($composer3, 1242529572, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            zChanged = $composer3.changed(musicNavTabRabbitMusicScreen$lambda$2.ordinal()) | $composer3.changed(localAudioTracks) | $composer3.changed(strRabbitMusicScreen$lambda$8);
            objRememberedValue4 = $composer3.rememberedValue();
            if (zChanged) {
                Object objDerivedStateOf2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$40$0(localAudioTracks, navTab$delegate, favoriteIds, searchQuery$delegate);
                    }
                });
                $composer3.updateRememberedValue(objDerivedStateOf2);
                objRememberedValue4 = objDerivedStateOf2;
            } else {
                Object objDerivedStateOf3 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$40$0(localAudioTracks, navTab$delegate, favoriteIds, searchQuery$delegate);
                    }
                });
                $composer3.updateRememberedValue(objDerivedStateOf3);
                objRememberedValue4 = objDerivedStateOf3;
            }
            final State displayTracks$delegate2 = (State) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (!RabbitMusicScreen$lambda$10(nowPlayingExpanded$delegate)) {
            }
            final LocalAudioTrack currentTrack4 = currentTrack;
            $composer3.startReplaceGroup(-120424463);
            $composer3.endReplaceGroup();
            final ColorScheme colors4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1124700139, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda31
                public final Object invoke(Object obj8, Object obj9) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$48(colors4, function0, function6, (Composer) obj8, ((Integer) obj9).intValue());
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(130081878, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda32
                public final Object invoke(Object obj8, Object obj9) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49(currentTrack4, colors4, nowPlayingExpanded$delegate, function2, function3, uiState, navTab$delegate, (Composer) obj8, ((Integer) obj9).intValue());
                }
            }, $composer3, 54), (Function2) null, (Function2) null, 0, colors4.getBackground-0d7_KjU(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1963533216, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj8, Object obj9, Object obj10) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50(localAudioTracks, function1, displayTracks$delegate2, trackIndexById2, uiState, navTab$delegate, libTab$delegate, searchQuery$delegate, colors4, function0, favoriteIds, (PaddingValues) obj8, (Composer) obj9, ((Integer) obj10).intValue());
                }
            }, $composer3, 54), $composer3, 805306800, 441);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj8, Object obj9) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$51(uiState, function0, function1, function2, function3, function4, function5, function6, $changed, (Composer) obj8, ((Integer) obj9).intValue());
                }
            });
        }
    }

    private static final MusicNavTab RabbitMusicScreen$lambda$1(MutableState<MusicNavTab> mutableState) {
        return (MusicNavTab) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LibrarySubTab RabbitMusicScreen$lambda$4(MutableState<LibrarySubTab> mutableState) {
        return (LibrarySubTab) ((State) mutableState).getValue();
    }

    private static final String RabbitMusicScreen$lambda$7(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean RabbitMusicScreen$lambda$10(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RabbitMusicScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean RabbitMusicScreen$lambda$13(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RabbitMusicScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean RabbitMusicScreen$lambda$16(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RabbitMusicScreen$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean RabbitMusicScreen$lambda$19(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RabbitMusicScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int RabbitMusicScreen$lambda$22(MutableIntState $repeatMode$delegate) {
        return ((IntState) $repeatMode$delegate).getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float RabbitMusicScreen$lambda$25(MutableFloatState $playbackSpeed$delegate) {
        return ((FloatState) $playbackSpeed$delegate).getFloatValue();
    }

    private static final float RabbitMusicScreen$lambda$30(MutableFloatState $bassStrength$delegate) {
        return ((FloatState) $bassStrength$delegate).getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RabbitMusicScreen$lambda$34$0(final Equalizer $equalizer, final BassBoost $bassBoost, final DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$34$0$$inlined$onDispose$1
            public void dispose() {
                Unit unit;
                DisposableEffectScope disposableEffectScope = $this$DisposableEffect;
                Unit unit2 = null;
                try {
                    Result.Companion companion = Result.Companion;
                    if ($equalizer != null) {
                        $equalizer.release();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                DisposableEffectScope disposableEffectScope2 = $this$DisposableEffect;
                try {
                    Result.Companion companion3 = Result.Companion;
                    if ($bassBoost != null) {
                        $bassBoost.release();
                        unit2 = Unit.INSTANCE;
                    }
                    Result.constructor-impl(unit2);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
        };
    }

    private static final List<LocalAudioTrack> RabbitMusicScreen$lambda$41(State<? extends List<LocalAudioTrack>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List RabbitMusicScreen$lambda$40$0(List $tracks, MutableState $navTab$delegate, SnapshotStateList $favoriteIds, MutableState $searchQuery$delegate) {
        if (RabbitMusicScreen$lambda$1($navTab$delegate) != MusicNavTab.PLAYLISTS) {
            if (RabbitMusicScreen$lambda$1($navTab$delegate) != MusicNavTab.SEARCH || StringsKt.isBlank(RabbitMusicScreen$lambda$7($searchQuery$delegate))) {
                return $tracks;
            }
            Collection arrayList = new ArrayList();
            for (Object obj : $tracks) {
                LocalAudioTrack localAudioTrack = (LocalAudioTrack) obj;
                boolean z = true;
                if (!StringsKt.contains(localAudioTrack.getTitle(), RabbitMusicScreen$lambda$7($searchQuery$delegate), true) && !StringsKt.contains(localAudioTrack.getArtist(), RabbitMusicScreen$lambda$7($searchQuery$delegate), true)) {
                    z = false;
                }
                if (z) {
                    arrayList.add(obj);
                }
            }
            return (List) arrayList;
        }
        Collection arrayList2 = new ArrayList();
        for (Object obj2 : $tracks) {
            if ($favoriteIds.contains(Long.valueOf(((LocalAudioTrack) obj2).getId()))) {
                arrayList2.add(obj2);
            }
        }
        return (List) arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:103:0x090b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0911  */
    /* JADX WARN: Code duplicated, block: B:115:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:116:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:119:0x0ac1  */
    /* JADX WARN: Code duplicated, block: B:123:0x0bac  */
    /* JADX WARN: Code duplicated, block: B:126:0x0bb8  */
    /* JADX WARN: Code duplicated, block: B:127:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:130:0x0bef  */
    /* JADX WARN: Code duplicated, block: B:133:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:134:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:138:0x0c6f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0c81  */
    /* JADX WARN: Code duplicated, block: B:142:0x0cef  */
    /* JADX WARN: Code duplicated, block: B:143:0x0d01  */
    /* JADX WARN: Code duplicated, block: B:146:0x0dae  */
    /* JADX WARN: Code duplicated, block: B:28:0x0201  */
    /* JADX WARN: Code duplicated, block: B:31:0x020d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0213  */
    /* JADX WARN: Code duplicated, block: B:43:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x02de  */
    /* JADX WARN: Code duplicated, block: B:55:0x046e  */
    /* JADX WARN: Code duplicated, block: B:58:0x047a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0480  */
    /* JADX WARN: Code duplicated, block: B:70:0x060c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0618  */
    /* JADX WARN: Code duplicated, block: B:74:0x061e  */
    /* JADX WARN: Code duplicated, block: B:85:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:88:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:89:0x07e3  */
    public static final Unit RabbitMusicScreen$lambda$42(final ColorScheme $colors, final boolean $isFav, final LocalAudioTrack $currentTrack, final MutableState $nowPlayingExpanded$delegate, final SnapshotStateList $favoriteIds, Function0 $onPrevTrack, Function0 $onTogglePlayPause, Function0 $onNextTrack, final MutableState $shuffleOn$delegate, final BrowserUiState $uiState, final MutableIntState $repeatMode$delegate, final MutableState $showEqualizerSheet$delegate, final MutableState $showTimerSpeedSheet$delegate, final MutableFloatState $playbackSpeed$delegate, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        Composer composer2;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer3;
        Object objRememberedValue;
        boolean zChanged;
        Object objRememberedValue2;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer4;
        int iHashCode3;
        Function0 constructor3;
        Function0 function3;
        Composer composer5;
        int iHashCode4;
        Function0 constructor4;
        Function0 function4;
        Composer composer6;
        int iHashCode5;
        Function0 constructor5;
        Function0 function5;
        Composer composer7;
        Object objRememberedValue3;
        Object objRememberedValue4;
        int iHashCode6;
        Function0 constructor6;
        Function0 function6;
        Composer composer8;
        Composer composer9;
        Composer composer10;
        Object objRememberedValue5;
        Object objRememberedValue6;
        ComposerKt.sourceInformation($composer, "C158@7095L8956:RabbitMusicScreen.kt#j7kles");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(822902791, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous> (RabbitMusicScreen.kt:158)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(12));
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spaceBetween, centerHorizontally, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor7 = ComposeUiNode.Companion.getConstructor();
            int i = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor7;
                $composer.createNode(function0);
            } else {
                function0 = constructor7;
                $composer.useNode();
            }
            Composer composer11 = Updater.constructor-impl($composer);
            Updater.set-impl(composer11, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer11, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer11.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer11.rememberedValue(), Integer.valueOf(iHashCode7))) {
                }
                Updater.set-impl(composer11, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i3 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1501242040, "C166@7435L1371,197@8872L1947,241@10915L5122:RabbitMusicScreen.kt#j7kles");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i4 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
                Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i6 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 594664379, "C172@7719L30,171@7673L274,179@8066L10,177@7968L192,183@8227L140,187@8447L341,182@8181L607:RabbitMusicScreen.kt#j7kles");
                ComposerKt.sourceInformationMarkerStart(composer2, -1920479541, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$0$0$0($nowPlayingExpanded$delegate);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$368411632$app_debug(), composer2, 196662, 28);
                TextKt.Text--4IGK_g("Now Playing", (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65530);
                ComposerKt.sourceInformationMarkerStart(composer2, -1920463175, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                zChanged = composer2.changed($isFav) | composer2.changedInstance($currentTrack);
                objRememberedValue2 = composer2.rememberedValue();
                if (!zChanged || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$0$1$0($isFav, $favoriteIds, $currentTrack);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1835489817, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$0$2($isFav, $colors, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 196656, 28);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Alignment.Horizontal centerHorizontally2 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16));
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally2, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i7 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor2;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    composer2.useNode();
                }
                composer4 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                }
                Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i9 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 2035347861, "C207@9396L415,202@9118L693,218@9833L968:RabbitMusicScreen.kt#j7kles");
                SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(210)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28)), $colors.getSurfaceVariant-0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), $colors.getOutlineVariant-0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1358588384, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$1$0($colors, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 12582918, 56);
                Alignment.Horizontal centerHorizontally3 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
                Modifier modifier2 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(12), 0.0f, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(vertical2, centerHorizontally3, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifier2);
                constructor3 = ComposeUiNode.Companion.getConstructor();
                int i10 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function3 = constructor3;
                    composer2.createNode(function3);
                } else {
                    function3 = constructor3;
                    composer2.useNode();
                }
                composer5 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
                    composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash4);
                }
                Updater.set-impl(composer5, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                int i11 = (i10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                int i12 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1704808610, "C225@10222L10,223@10111L319,232@10567L10,230@10455L324:RabbitMusicScreen.kt#j7kles");
                TextKt.Text--4IGK_g($currentTrack.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineSmall(), composer2, 0, 3120, 55290);
                TextKt.Text--4IGK_g($currentTrack.getArtist(), (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20));
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(vertical3, Alignment.Companion.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
                constructor4 = ComposeUiNode.Companion.getConstructor();
                int i13 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function4 = constructor4;
                    composer2.createNode(function4);
                } else {
                    function4 = constructor4;
                    composer2.useNode();
                }
                composer6 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode4))) {
                    composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
                    composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash5);
                }
                Updater.set-impl(composer6, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
                int i14 = (i13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                int i15 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 2050678269, "C245@11089L2976,307@14087L1932:RabbitMusicScreen.kt#j7kles");
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal spaceEvenly = Arrangement.INSTANCE.getSpaceEvenly();
                Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceEvenly, centerVertically2, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default4);
                constructor5 = ComposeUiNode.Companion.getConstructor();
                int i16 = ((((438 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function5 = constructor5;
                    composer2.createNode(function5);
                } else {
                    function5 = constructor5;
                    composer2.useNode();
                }
                composer7 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer7, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer7, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer7.getInserting() || !Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(iHashCode5))) {
                    composer7.updateRememberedValue(Integer.valueOf(iHashCode5));
                    composer7.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash6);
                }
                Updater.set-impl(composer7, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                int i17 = (i16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i18 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 1100469370, "C251@11396L26,253@11510L308,250@11346L472,260@11843L429,275@12550L536,270@12297L789,285@13111L421,296@13607L37,298@13732L311,295@13557L486:RabbitMusicScreen.kt#j7kles");
                ComposerKt.sourceInformationMarkerStart(composer2, 1282423930, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$0$0($shuffleOn$delegate);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue3, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1759682851, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$1($colors, $shuffleOn$delegate, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 196662, 28);
                IconButtonKt.IconButton($onPrevTrack, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1062837900$app_debug(), composer2, 196656, 28);
                SurfaceKt.Surface-o_FOJdg($onTogglePlayPause, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64)), false, RoundedCornerShapeKt.getCircleShape(), $colors.getPrimary-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1552383627, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$2($uiState, $colors, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 48, 6, 996);
                IconButtonKt.IconButton($onNextTrack, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1374228971$app_debug(), composer2, 196656, 28);
                ComposerKt.sourceInformationMarkerStart(composer2, 1282494693, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue4 = composer2.rememberedValue();
                if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Object obj = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$3$0($repeatMode$delegate);
                        }
                    };
                    composer2.updateRememberedValue(obj);
                    objRememberedValue4 = obj;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton((Function0) objRememberedValue4, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1685620042, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj2, Object obj3) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$4($colors, $repeatMode$delegate, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer2, 196662, 28);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default5);
                constructor6 = ComposeUiNode.Companion.getConstructor();
                int i19 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function6 = constructor6;
                    composer2.createNode(function6);
                } else {
                    function6 = constructor6;
                    composer2.useNode();
                }
                composer8 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer8, measurePolicyRowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer8, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer8.getInserting()) {
                    composer9 = composer2;
                } else {
                    composer9 = composer2;
                    if (!Intrinsics.areEqual(composer8.rememberedValue(), Integer.valueOf(iHashCode6))) {
                    }
                    Updater.set-impl(composer8, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                    int i20 = (i19 >> 6) & 14;
                    composer10 = composer9;
                    ComposerKt.sourceInformationMarkerStart(composer10, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i21 = ((54 >> 6) & 112) | 6;
                    RowScope rowScope3 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer10, -1545900351, "C312@14333L29,311@14276L700,327@15058L30,332@15317L680,326@15001L996:RabbitMusicScreen.kt#j7kles");
                    ComposerKt.sourceInformationMarkerStart(composer10, -742604282, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                    objRememberedValue5 = composer10.rememberedValue();
                    if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda16
                            public final Object invoke() {
                                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$0$0($showEqualizerSheet$delegate);
                            }
                        };
                        composer10.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ButtonKt.FilledTonalButton((Function0) objRememberedValue5, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope3, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1462406967$app_debug(), composer10, 805309446, 500);
                    ComposerKt.sourceInformationMarkerStart(composer10, -742581081, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                    objRememberedValue6 = composer10.rememberedValue();
                    if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                        Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$1$0($showTimerSpeedSheet$delegate);
                            }
                        };
                        composer10.updateRememberedValue(obj2);
                        objRememberedValue6 = obj2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ButtonKt.FilledTonalButton((Function0) objRememberedValue6, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope3, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1644267424, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$2($uiState, $playbackSpeed$delegate, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                        }
                    }, composer10, 54), composer10, 805309446, 500);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    ComposerKt.sourceInformationMarkerEnd(composer10);
                    composer9.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer9);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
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
                composer8.updateRememberedValue(Integer.valueOf(iHashCode6));
                composer8.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash7);
                Updater.set-impl(composer8, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
                int i22 = (i19 >> 6) & 14;
                composer10 = composer9;
                ComposerKt.sourceInformationMarkerStart(composer10, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i23 = ((54 >> 6) & 112) | 6;
                RowScope rowScope4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer10, -1545900351, "C312@14333L29,311@14276L700,327@15058L30,332@15317L680,326@15001L996:RabbitMusicScreen.kt#j7kles");
                ComposerKt.sourceInformationMarkerStart(composer10, -742604282, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue5 = composer10.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$0$0($showEqualizerSheet$delegate);
                        }
                    };
                    composer10.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ButtonKt.FilledTonalButton((Function0) objRememberedValue5, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope4, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1462406967$app_debug(), composer10, 805309446, 500);
                ComposerKt.sourceInformationMarkerStart(composer10, -742581081, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue6 = composer10.rememberedValue();
                if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                    Object obj3 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$1$0($showTimerSpeedSheet$delegate);
                        }
                    };
                    composer10.updateRememberedValue(obj3);
                    objRememberedValue6 = obj3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ButtonKt.FilledTonalButton((Function0) objRememberedValue6, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope4, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1644267424, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$2($uiState, $playbackSpeed$delegate, (RowScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, composer10, 54), composer10, 805309446, 500);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                composer9.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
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
            composer11.updateRememberedValue(Integer.valueOf(iHashCode7));
            composer11.apply(Integer.valueOf(iHashCode7), setCompositeKeyHash);
            Updater.set-impl(composer11, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i24 = (i >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
            int i25 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1501242040, "C166@7435L1371,197@8872L1947,241@10915L5122:RabbitMusicScreen.kt#j7kles");
            Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically3, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default6);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i26 = ((((438 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode));
            composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash8);
            Updater.set-impl(composer3, modifierMaterializeModifier8, ComposeUiNode.Companion.getSetModifier());
            int i27 = (i26 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope5 = RowScopeInstance.INSTANCE;
            int i28 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 594664379, "C172@7719L30,171@7673L274,179@8066L10,177@7968L192,183@8227L140,187@8447L341,182@8181L607:RabbitMusicScreen.kt#j7kles");
            ComposerKt.sourceInformationMarkerStart(composer2, -1920479541, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$0$0$0($nowPlayingExpanded$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$368411632$app_debug(), composer2, 196662, 28);
            TextKt.Text--4IGK_g("Now Playing", (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getTitleMedium(), composer2, 6, 0, 65530);
            ComposerKt.sourceInformationMarkerStart(composer2, -1920463175, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            zChanged = composer2.changed($isFav) | composer2.changedInstance($currentTrack);
            objRememberedValue2 = composer2.rememberedValue();
            if (!zChanged) {
            }
            objRememberedValue2 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda7
                public final Object invoke() {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$0$1$0($isFav, $favoriteIds, $currentTrack);
                }
            };
            composer2.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue2, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1835489817, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$0$2($isFav, $colors, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer2, 54), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Alignment.Horizontal centerHorizontally4 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(16));
            Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(vertical4, centerHorizontally4, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default7);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i29 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function2 = constructor2;
                composer2.createNode(function2);
            } else {
                function2 = constructor2;
                composer2.useNode();
            }
            composer4 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer4.getInserting()) {
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash9);
            Updater.set-impl(composer4, modifierMaterializeModifier9, ComposeUiNode.Companion.getSetModifier());
            int i30 = (i29 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
            int i31 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 2035347861, "C207@9396L415,202@9118L693,218@9833L968:RabbitMusicScreen.kt#j7kles");
            SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(210)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(28)), $colors.getSurfaceVariant-0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), $colors.getOutlineVariant-0d7_KjU()), ComposableLambdaKt.rememberComposableLambda(1358588384, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$1$0($colors, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer2, 54), composer2, 12582918, 56);
            Alignment.Horizontal centerHorizontally5 = Alignment.Companion.getCenterHorizontally();
            Arrangement.Vertical vertical5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            Modifier modifier3 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(12), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(vertical5, centerHorizontally5, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composer2, modifier3);
            constructor3 = ComposeUiNode.Companion.getConstructor();
            int i110 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function3 = constructor3;
                composer2.createNode(function3);
            } else {
                function3 = constructor3;
                composer2.useNode();
            }
            composer5 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer5.getInserting()) {
            }
            composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash10);
            Updater.set-impl(composer5, modifierMaterializeModifier10, ComposeUiNode.Companion.getSetModifier());
            int i111 = (i110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
            int i112 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1704808610, "C225@10222L10,223@10111L319,232@10567L10,230@10455L324:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g($currentTrack.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getHeadlineSmall(), composer2, 0, 3120, 55290);
            TextKt.Text--4IGK_g($currentTrack.getArtist(), (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Vertical vertical6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(vertical6, Alignment.Companion.getStart(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap11 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default8);
            constructor4 = ComposeUiNode.Companion.getConstructor();
            int i113 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function4 = constructor4;
                composer2.createNode(function4);
            } else {
                function4 = constructor4;
                composer2.useNode();
            }
            composer6 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer6, measurePolicyColumnMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer6.getInserting()) {
            }
            composer6.updateRememberedValue(Integer.valueOf(iHashCode4));
            composer6.apply(Integer.valueOf(iHashCode4), setCompositeKeyHash11);
            Updater.set-impl(composer6, modifierMaterializeModifier11, ComposeUiNode.Companion.getSetModifier());
            int i114 = (i113 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
            int i115 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 2050678269, "C245@11089L2976,307@14087L1932:RabbitMusicScreen.kt#j7kles");
            Modifier modifierFillMaxWidth$default9 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceEvenly2 = Arrangement.INSTANCE.getSpaceEvenly();
            Alignment.Vertical centerVertically4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceEvenly2, centerVertically4, composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default9);
            constructor5 = ComposeUiNode.Companion.getConstructor();
            int i116 = ((((438 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function5 = constructor5;
                composer2.createNode(function5);
            } else {
                function5 = constructor5;
                composer2.useNode();
            }
            composer7 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer7, measurePolicyRowMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer7.getInserting()) {
            }
            composer7.updateRememberedValue(Integer.valueOf(iHashCode5));
            composer7.apply(Integer.valueOf(iHashCode5), setCompositeKeyHash12);
            Updater.set-impl(composer7, modifierMaterializeModifier12, ComposeUiNode.Companion.getSetModifier());
            int i117 = (i116 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope6 = RowScopeInstance.INSTANCE;
            int i118 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 1100469370, "C251@11396L26,253@11510L308,250@11346L472,260@11843L429,275@12550L536,270@12297L789,285@13111L421,296@13607L37,298@13732L311,295@13557L486:RabbitMusicScreen.kt#j7kles");
            ComposerKt.sourceInformationMarkerStart(composer2, 1282423930, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue3 = composer2.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$0$0($shuffleOn$delegate);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue3, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1759682851, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$1($colors, $shuffleOn$delegate, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer2, 54), composer2, 196662, 28);
            IconButtonKt.IconButton($onPrevTrack, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1062837900$app_debug(), composer2, 196656, 28);
            SurfaceKt.Surface-o_FOJdg($onTogglePlayPause, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(64)), false, RoundedCornerShapeKt.getCircleShape(), $colors.getPrimary-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1552383627, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj4, Object obj5) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$2($uiState, $colors, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer2, 54), composer2, 48, 6, 996);
            IconButtonKt.IconButton($onNextTrack, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1374228971$app_debug(), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerStart(composer2, 1282494693, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue4 = composer2.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object obj4 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$3$0($repeatMode$delegate);
                    }
                };
                composer2.updateRememberedValue(obj4);
                objRememberedValue4 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton((Function0) objRememberedValue4, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1685620042, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj5, Object obj6) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$0$4($colors, $repeatMode$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, composer2, 54), composer2, 196662, 28);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierFillMaxWidth$default10 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontal2, Alignment.Companion.getTop(), composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap13 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default10);
            constructor6 = ComposeUiNode.Companion.getConstructor();
            int i119 = ((((54 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function6 = constructor6;
                composer2.createNode(function6);
            } else {
                function6 = constructor6;
                composer2.useNode();
            }
            composer8 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer8, measurePolicyRowMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer8.getInserting()) {
                composer9 = composer2;
                if (!Intrinsics.areEqual(composer8.rememberedValue(), Integer.valueOf(iHashCode6))) {
                }
                Updater.set-impl(composer8, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
                int i210 = (i119 >> 6) & 14;
                composer10 = composer9;
                ComposerKt.sourceInformationMarkerStart(composer10, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i211 = ((54 >> 6) & 112) | 6;
                RowScope rowScope7 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer10, -1545900351, "C312@14333L29,311@14276L700,327@15058L30,332@15317L680,326@15001L996:RabbitMusicScreen.kt#j7kles");
                ComposerKt.sourceInformationMarkerStart(composer10, -742604282, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue5 = composer10.rememberedValue();
                if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$0$0($showEqualizerSheet$delegate);
                        }
                    };
                    composer10.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ButtonKt.FilledTonalButton((Function0) objRememberedValue5, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope7, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1462406967$app_debug(), composer10, 805309446, 500);
                ComposerKt.sourceInformationMarkerStart(composer10, -742581081, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue6 = composer10.rememberedValue();
                if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                    Object obj5 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$1$0($showTimerSpeedSheet$delegate);
                        }
                    };
                    composer10.updateRememberedValue(obj5);
                    objRememberedValue6 = obj5;
                }
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ButtonKt.FilledTonalButton((Function0) objRememberedValue6, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope7, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1644267424, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$2($uiState, $playbackSpeed$delegate, (RowScope) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                    }
                }, composer10, 54), composer10, 805309446, 500);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                ComposerKt.sourceInformationMarkerEnd(composer10);
                composer9.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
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
                composer9 = composer2;
            }
            composer8.updateRememberedValue(Integer.valueOf(iHashCode6));
            composer8.apply(Integer.valueOf(iHashCode6), setCompositeKeyHash13);
            Updater.set-impl(composer8, modifierMaterializeModifier13, ComposeUiNode.Companion.getSetModifier());
            int i212 = (i119 >> 6) & 14;
            composer10 = composer9;
            ComposerKt.sourceInformationMarkerStart(composer10, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i213 = ((54 >> 6) & 112) | 6;
            RowScope rowScope8 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer10, -1545900351, "C312@14333L29,311@14276L700,327@15058L30,332@15317L680,326@15001L996:RabbitMusicScreen.kt#j7kles");
            ComposerKt.sourceInformationMarkerStart(composer10, -742604282, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue5 = composer10.rememberedValue();
            if (objRememberedValue5 == Composer.Companion.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$0$0($showEqualizerSheet$delegate);
                    }
                };
                composer10.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ButtonKt.FilledTonalButton((Function0) objRememberedValue5, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope8, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1462406967$app_debug(), composer10, 805309446, 500);
            ComposerKt.sourceInformationMarkerStart(composer10, -742581081, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            objRememberedValue6 = composer10.rememberedValue();
            if (objRememberedValue6 == Composer.Companion.getEmpty()) {
                Object obj6 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$1$0($showTimerSpeedSheet$delegate);
                    }
                };
                composer10.updateRememberedValue(obj6);
                objRememberedValue6 = obj6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ButtonKt.FilledTonalButton((Function0) objRememberedValue6, SizeKt.heightIn-VpY3zN4$default(RowScope.weight$default(rowScope8, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, RabbitShapes.INSTANCE.getRow(), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1644267424, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj7, Object obj8, Object obj9) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$42$0$2$1$2($uiState, $playbackSpeed$delegate, (RowScope) obj7, (Composer) obj8, ((Integer) obj9).intValue());
                }
            }, composer10, 54), composer10, 805309446, 500);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            composer9.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
    public static final Unit RabbitMusicScreen$lambda$42$0$0$0$0(MutableState $nowPlayingExpanded$delegate) {
        RabbitMusicScreen$lambda$11($nowPlayingExpanded$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$42$0$0$1$0(boolean $isFav, SnapshotStateList $favoriteIds, LocalAudioTrack $currentTrack) {
        Long lValueOf = Long.valueOf($currentTrack.getId());
        if ($isFav) {
            $favoriteIds.remove(lValueOf);
        } else {
            $favoriteIds.add(lValueOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$42$0$0$2(boolean $isFav, ColorScheme $colors, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C188@8473L293:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1835489817, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:188)");
            }
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            IconKt.Icon-ww6aTOc($isFav ? FavoriteKt.getFavorite(filled) : FavoriteBorderKt.getFavoriteBorder(filled), "Favorite", (Modifier) null, $isFav ? $colors.getPrimary-0d7_KjU() : $colors.getOnSurfaceVariant-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0173  */
    public static final Unit RabbitMusicScreen$lambda$42$0$1$0(ColorScheme $colors, Composer $composer, int $changed) {
        int i;
        ComposerKt.sourceInformation($composer, "C208@9422L367:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1358588384, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:208)");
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
                ComposerKt.sourceInformationMarkerStart($composer, -1852389425, "C209@9493L270:RabbitMusicScreen.kt#j7kles");
                IconKt.Icon-ww6aTOc(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(72)), $colors.getPrimary-0d7_KjU(), $composer, 432, 0);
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
            ComposerKt.sourceInformationMarkerStart($composer, -1852389425, "C209@9493L270:RabbitMusicScreen.kt#j7kles");
            IconKt.Icon-ww6aTOc(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(72)), $colors.getPrimary-0d7_KjU(), $composer, 432, 0);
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
    public static final Unit RabbitMusicScreen$lambda$42$0$2$0$0$0(MutableState $shuffleOn$delegate) {
        RabbitMusicScreen$lambda$20($shuffleOn$delegate, !RabbitMusicScreen$lambda$19($shuffleOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$42$0$2$0$1(ColorScheme $colors, MutableState $shuffleOn$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C254@11540L252:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1759682851, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:254)");
            }
            IconKt.Icon-ww6aTOc(ShuffleKt.getShuffle(Icons.INSTANCE.getDefault()), "Shuffle", (Modifier) null, RabbitMusicScreen$lambda$19($shuffleOn$delegate) ? $colors.getPrimary-0d7_KjU() : $colors.getOnSurfaceVariant-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x012f  */
    /* JADX WARN: Code duplicated, block: B:29:0x013a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0187  */
    public static final Unit RabbitMusicScreen$lambda$42$0$2$0$2(BrowserUiState $uiState, ColorScheme $colors, Composer $composer, int $changed) {
        int i;
        ImageVector playArrow;
        ComposerKt.sourceInformation($composer, "C276@12580L480:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1552383627, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:276)");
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
                ComposerKt.sourceInformationMarkerStart($composer, -934147555, "C277@12655L375:RabbitMusicScreen.kt#j7kles");
                if ($uiState.isLocalAudioPlaying()) {
                    playArrow = PauseKt.getPause(Icons.INSTANCE.getDefault());
                } else {
                    playArrow = PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault());
                }
                IconKt.Icon-ww6aTOc(playArrow, "Play or Pause", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), $colors.getOnPrimary-0d7_KjU(), $composer, 432, 0);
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
            ComposerKt.sourceInformationMarkerStart($composer, -934147555, "C277@12655L375:RabbitMusicScreen.kt#j7kles");
            if ($uiState.isLocalAudioPlaying()) {
                playArrow = PauseKt.getPause(Icons.INSTANCE.getDefault());
            } else {
                playArrow = PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault());
            }
            IconKt.Icon-ww6aTOc(playArrow, "Play or Pause", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32)), $colors.getOnPrimary-0d7_KjU(), $composer, 432, 0);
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
    public static final Unit RabbitMusicScreen$lambda$42$0$2$0$3$0(MutableIntState $repeatMode$delegate) {
        $repeatMode$delegate.setIntValue((RabbitMusicScreen$lambda$22($repeatMode$delegate) + 1) % 3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$42$0$2$0$4(ColorScheme $colors, MutableIntState $repeatMode$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C299@13762L255:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1685620042, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:299)");
            }
            IconKt.Icon-ww6aTOc(RepeatKt.getRepeat(Icons.INSTANCE.getDefault()), "Repeat", (Modifier) null, RabbitMusicScreen$lambda$22($repeatMode$delegate) > 0 ? $colors.getPrimary-0d7_KjU() : $colors.getOnSurfaceVariant-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$42$0$2$1$0$0(MutableState $showEqualizerSheet$delegate) {
        RabbitMusicScreen$lambda$14($showEqualizerSheet$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$42$0$2$1$1$0(MutableState $showTimerSpeedSheet$delegate) {
        RabbitMusicScreen$lambda$17($showTimerSpeedSheet$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0099  */
    public static final Unit RabbitMusicScreen$lambda$42$0$2$1$2(BrowserUiState $uiState, MutableFloatState $playbackSpeed$delegate, RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C333@15347L211,338@15587L39,339@15655L316:RabbitMusicScreen.kt#j7kles");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1644267424, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:333)");
            }
            IconKt.Icon-ww6aTOc(TimerKt.getTimer(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            Integer audioTimerTargetMinutes = $uiState.getAudioTimerTargetMinutes();
            if (audioTimerTargetMinutes != null) {
                str = audioTimerTargetMinutes.intValue() + "m · " + RabbitMusicScreen$lambda$25($playbackSpeed$delegate) + "x";
                if (str == null) {
                    str = "Timer & Speed";
                }
            } else {
                str = "Timer & Speed";
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 0, 3120, 120830);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$43$0(MutableState $showEqualizerSheet$delegate) {
        RabbitMusicScreen$lambda$14($showEqualizerSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:97:0x06a4  */
    public static final Unit RabbitMusicScreen$lambda$44(List $eqFreqLabels, ColorScheme $colors, final SnapshotStateList $bandLevels, final Equalizer $equalizer, final BassBoost $bassBoost, final MutableFloatState $bassStrength$delegate, ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        Function0 function2;
        Composer composer2;
        Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation($composer, "C356@16315L3264:RabbitMusicScreen.kt#j7kles");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(706918884, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous> (RabbitMusicScreen.kt:356)");
            }
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(8)));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            Composer composer3 = $composer;
            int i = 48;
            ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer3, modifierNavigationBarsPadding);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function0 = constructor;
                composer3.createNode(function0);
            } else {
                function0 = constructor;
                composer3.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer4.updateRememberedValue(Integer.valueOf(iHashCode));
                composer4.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i3 = (i2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, 1941984260, "C365@16741L10,363@16632L152,367@16805L40,399@18558L941,419@19520L41:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g("Equalizer & Bass Boost", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getTitleLarge(), composer3, 6, 0, 65534);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), composer3, 6);
            composer3.startReplaceGroup(1725219272);
            ComposerKt.sourceInformation(composer3, "*369@16934L1581");
            List list = $eqFreqLabels;
            int i5 = 0;
            int i6 = 0;
            Iterator it = list.iterator();
            while (true) {
                Iterable iterable = list;
                int i7 = i5;
                final int i8 = i6;
                int i9 = i4;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i10 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next;
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                CompositionLocalMap compositionLocalMap = currentCompositionLocalMap;
                Composer composer5 = composer3;
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                int i11 = i;
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier = Modifier.Companion;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, centerVertically, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer3, modifier);
                Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
                int i12 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    function2 = constructor2;
                    composer3.createNode(function2);
                } else {
                    function2 = constructor2;
                    composer3.useNode();
                }
                Composer composer6 = Updater.constructor-impl(composer3);
                Updater.set-impl(composer6, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer6, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer6.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer6.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
                }
                Updater.set-impl(composer6, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i13 = (i12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i14 = ((432 >> 6) & 112) | 6;
                final RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1450903333, "C375@17257L10,373@17151L289,381@17582L759,379@17469L1020:RabbitMusicScreen.kt#j7kles");
                TextKt.Text--4IGK_g(str, SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(46)), $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelMedium(), composer3, 48, 0, 65528);
                float fFloatValue = ((Number) $bandLevels.get(i8)).floatValue();
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt.rangeTo(-1.0f, 1.0f);
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer3, 878100539, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean zChanged = composer3.changed(i8) | ((((i14 & 14) ^ 6) > 4 && composer3.changed(rowScope)) || (i14 & 6) == 4) | composer3.changedInstance($equalizer);
                Object objRememberedValue = composer3.rememberedValue();
                if (!zChanged) {
                    composer2 = composer3;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    SliderKt.Slider(fFloatValue, (Function1) objRememberedValue, modifierWeight$default, false, closedFloatingPointRangeRangeTo, 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, composer2, 0, 488);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    list = iterable;
                    i5 = i7;
                    i4 = i9;
                    i6 = i10;
                    currentCompositionLocalMap = compositionLocalMap;
                    i = i11;
                    composer3 = composer5;
                } else {
                    composer2 = composer3;
                }
                objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda46
                    public final Object invoke(Object obj) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$44$0$0$0$0$0($bandLevels, i8, rowScope, $equalizer, ((Float) obj).floatValue());
                    }
                };
                composer3.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SliderKt.Slider(fFloatValue, (Function1) objRememberedValue, modifierWeight$default, false, closedFloatingPointRangeRangeTo, 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, composer2, 0, 488);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                list = iterable;
                i5 = i7;
                i4 = i9;
                i6 = i10;
                currentCompositionLocalMap = compositionLocalMap;
                i = i11;
                composer3 = composer5;
            }
            Composer composer7 = composer3;
            composer3.endReplaceGroup();
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal2, centerVertically2, composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifier2);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i15 = ((((432 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                function1 = constructor3;
                composer3.createNode(function1);
            } else {
                function1 = constructor3;
                composer3.useNode();
            }
            Composer composer8 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer8, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer8.getInserting() || !Intrinsics.areEqual(composer8.rememberedValue(), Integer.valueOf(iHashCode3))) {
                composer8.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer8.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer8, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            int i16 = (i15 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i17 = ((432 >> 6) & 112) | 6;
            final RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1856016341, "C405@18858L10,403@18759L270,411@19156L186,409@19054L423:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g("Bass", SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(46)), $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelMedium(), composer3, 54, 0, 65528);
            float fRabbitMusicScreen$lambda$30 = RabbitMusicScreen$lambda$30($bassStrength$delegate);
            ClosedFloatingPointRange closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(0.0f, 1.0f);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer3, -1168237980, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            boolean zChangedInstance = ((((i17 & 14) ^ 6) > 4 && composer3.changed(rowScope2)) || (i17 & 6) == 4) | composer3.changedInstance($bassBoost);
            Object objRememberedValue2 = composer3.rememberedValue();
            if (!zChangedInstance) {
                composer = composer3;
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                SliderKt.Slider(fRabbitMusicScreen$lambda$30, (Function1) objRememberedValue2, modifierWeight$default2, false, closedFloatingPointRangeRangeTo2, 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, composer, 0, 488);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), composer3, 6);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer7.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer = composer3;
            }
            objRememberedValue2 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda47
                public final Object invoke(Object obj) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$44$0$1$0$0(rowScope2, $bassStrength$delegate, $bassBoost, ((Float) obj).floatValue());
                }
            };
            composer3.updateRememberedValue(objRememberedValue2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SliderKt.Slider(fRabbitMusicScreen$lambda$30, (Function1) objRememberedValue2, modifierWeight$default2, false, closedFloatingPointRangeRangeTo2, 0, (Function0) null, (SliderColors) null, (MutableInteractionSource) null, composer, 0, 488);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), composer3, 6);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$44$0$0$0$0$0(SnapshotStateList $bandLevels, int $idx, RowScope $this_Row, Equalizer $equalizer, float v) {
        Unit unit;
        $bandLevels.set($idx, Float.valueOf(v));
        try {
            Result.Companion companion = Result.Companion;
            if ($equalizer != null) {
                short[] bandLevelRange = $equalizer.getBandLevelRange();
                short s = (short) $idx;
                if (s < $equalizer.getNumberOfBands()) {
                    $equalizer.setBandLevel(s, (short) ((((1.0f + v) / 2.0f) * (bandLevelRange[1] - bandLevelRange[0])) + bandLevelRange[0]));
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$44$0$1$0$0(RowScope $this_Row, MutableFloatState $bassStrength$delegate, BassBoost $bassBoost, float v) {
        Unit unit;
        $bassStrength$delegate.setFloatValue(v);
        try {
            Result.Companion companion = Result.Companion;
            if ($bassBoost != null) {
                $bassBoost.setStrength((short) (1000 * v));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$45$0(MutableState $showTimerSpeedSheet$delegate) {
        RabbitMusicScreen$lambda$17($showTimerSpeedSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0241  */
    /* JADX WARN: Code duplicated, block: B:31:0x024d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0253  */
    /* JADX WARN: Code duplicated, block: B:43:0x035c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0368  */
    /* JADX WARN: Code duplicated, block: B:51:0x0428  */
    /* JADX WARN: Code duplicated, block: B:54:0x0434  */
    /* JADX WARN: Code duplicated, block: B:55:0x043a  */
    /* JADX WARN: Code duplicated, block: B:58:0x046b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0481 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0531  */
    /* JADX WARN: Code duplicated, block: B:70:0x0541 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x05be  */
    public static final Unit RabbitMusicScreen$lambda$46(ColorScheme $colors, final List $timerPresets, final BrowserUiState $uiState, final Function1 $onStartSleepTimer, final List $speedPresets, final MutableFloatState $playbackSpeed$delegate, ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer;
        boolean zChangedInstance;
        Object objRememberedValue;
        Composer composer2;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer3;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation($composer, "C429@19859L2286:RabbitMusicScreen.kt#j7kles");
        if ($composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1975936869, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous> (RabbitMusicScreen.kt:429)");
            }
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(8)));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierNavigationBarsPadding);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((48 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor3;
                $composer.createNode(function0);
            } else {
                function0 = constructor3;
                $composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                i = iHashCode3;
            } else {
                i = iHashCode3;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(i))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -766170656, "C438@20283L10,436@20177L149,440@20347L880,456@21248L817,472@22086L41:RabbitMusicScreen.kt#j7kles");
                TextKt.Text--4IGK_g("Sleep Timer & Speed", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, 6, 0, 65534);
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier = Modifier.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical2, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i5 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                Updater.set-impl(composer, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i6 = (i5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i7 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1770502387, "C443@20536L10,441@20430L214,446@20729L476,446@20669L536:RabbitMusicScreen.kt#j7kles");
                TextKt.Text--4IGK_g("Sleep timer", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 65530);
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer, -1858219029, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                zChangedInstance = $composer.changedInstance($timerPresets) | $composer.changedInstance($uiState) | $composer.changed($onStartSleepTimer);
                objRememberedValue = $composer.rememberedValue();
                if (zChangedInstance) {
                    composer2 = $composer;
                } else {
                    composer2 = $composer;
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer5 = composer2;
                    LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue, composer5, 24576, 495);
                    ComposerKt.sourceInformationMarkerEnd(composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier2 = Modifier.Companion;
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(vertical3, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifier2);
                    constructor2 = ComposeUiNode.Companion.getConstructor();
                    int i8 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                    composer3 = Updater.constructor-impl($composer);
                    Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer3, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                        composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                    }
                    Updater.set-impl(composer3, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i9 = (i8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1209603299, "C459@21440L10,457@21331L217,462@21633L410,462@21573L470:RabbitMusicScreen.kt#j7kles");
                    TextKt.Text--4IGK_g("Playback speed", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 65530);
                    Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer, -1207897166, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                    zChangedInstance2 = $composer.changedInstance($speedPresets);
                    objRememberedValue2 = $composer.rememberedValue();
                    if (!zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                        Object obj = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda45
                            public final Object invoke(Object obj2) {
                                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$46$0$1$0$0($speedPresets, $playbackSpeed$delegate, (LazyListScope) obj2);
                            }
                        };
                        $composer.updateRememberedValue(obj);
                        objRememberedValue2 = obj;
                    }
                    ComposerKt.sourceInformationMarkerEnd((Composer) r2);
                    LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal2, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, (Composer) r2, 24576, 495);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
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
                objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda44
                    public final Object invoke(Object obj2) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$46$0$0$0$0($timerPresets, $uiState, $onStartSleepTimer, (LazyListScope) obj2);
                    }
                };
                $composer.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer6 = composer2;
                LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue, composer6, 24576, 495);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Arrangement.Vertical vertical4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier3 = Modifier.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(vertical4, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap4 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier($composer, modifier3);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i11 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                composer3 = Updater.constructor-impl($composer);
                Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                }
                composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash4);
                Updater.set-impl(composer3, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                int i12 = (i11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1209603299, "C459@21440L10,457@21331L217,462@21633L410,462@21573L470:RabbitMusicScreen.kt#j7kles");
                TextKt.Text--4IGK_g("Playback speed", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 65530);
                Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer, -1207897166, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                zChangedInstance2 = $composer.changedInstance($speedPresets);
                objRememberedValue2 = $composer.rememberedValue();
                if (!zChangedInstance2) {
                }
                Object obj2 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda45
                    public final Object invoke(Object obj3) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$46$0$1$0$0($speedPresets, $playbackSpeed$delegate, (LazyListScope) obj3);
                    }
                };
                $composer.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
                ComposerKt.sourceInformationMarkerEnd((Composer) r2);
                LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal3, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, (Composer) r2, 24576, 495);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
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
            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -766170656, "C438@20283L10,436@20177L149,440@20347L880,456@21248L817,472@22086L41:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g("Sleep Timer & Speed", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, 6, 0, 65534);
            Arrangement.Vertical vertical5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier4 = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(vertical5, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier($composer, modifier4);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i16 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy5, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer.getInserting()) {
            }
            composer.updateRememberedValue(Integer.valueOf(iHashCode));
            composer.apply(Integer.valueOf(iHashCode), setCompositeKeyHash5);
            Updater.set-impl(composer, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
            int i17 = (i16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
            int i18 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1770502387, "C443@20536L10,441@20430L214,446@20729L476,446@20669L536:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g("Sleep timer", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 65530);
            Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, -1858219029, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            zChangedInstance = $composer.changedInstance($timerPresets) | $composer.changedInstance($uiState) | $composer.changed($onStartSleepTimer);
            objRememberedValue = $composer.rememberedValue();
            if (zChangedInstance) {
                composer2 = $composer;
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer7 = composer2;
                LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal4, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue, composer7, 24576, 495);
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Arrangement.Vertical vertical6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier5 = Modifier.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(vertical6, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap currentCompositionLocalMap6 = $composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier($composer, modifier5);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i19 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
                composer3 = Updater.constructor-impl($composer);
                Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer3.getInserting()) {
                }
                composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash6);
                Updater.set-impl(composer3, modifierMaterializeModifier6, ComposeUiNode.Companion.getSetModifier());
                int i110 = (i19 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                int i111 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1209603299, "C459@21440L10,457@21331L217,462@21633L410,462@21573L470:RabbitMusicScreen.kt#j7kles");
                TextKt.Text--4IGK_g("Playback speed", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 65530);
                Arrangement.Horizontal horizontal5 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer, -1207897166, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                zChangedInstance2 = $composer.changedInstance($speedPresets);
                objRememberedValue2 = $composer.rememberedValue();
                if (!zChangedInstance2) {
                }
                Object obj3 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda45
                    public final Object invoke(Object obj4) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$46$0$1$0$0($speedPresets, $playbackSpeed$delegate, (LazyListScope) obj4);
                    }
                };
                $composer.updateRememberedValue(obj3);
                objRememberedValue2 = obj3;
                ComposerKt.sourceInformationMarkerEnd((Composer) r2);
                LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal5, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, (Composer) r2, 24576, 495);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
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
                composer2 = $composer;
            }
            objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda44
                public final Object invoke(Object obj4) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$46$0$0$0$0($timerPresets, $uiState, $onStartSleepTimer, (LazyListScope) obj4);
                }
            };
            $composer.updateRememberedValue(objRememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer8 = composer2;
            LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal4, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue, composer8, 24576, 495);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Arrangement.Vertical vertical7 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier6 = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(vertical7, Alignment.Companion.getStart(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap7 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier($composer, modifier6);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i112 = ((((48 << 3) & 112) << 6) & 896) | 6;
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
            composer3 = Updater.constructor-impl($composer);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash7);
            Updater.set-impl(composer3, modifierMaterializeModifier7, ComposeUiNode.Companion.getSetModifier());
            int i113 = (i112 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
            int i114 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1209603299, "C459@21440L10,457@21331L217,462@21633L410,462@21573L470:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g("Playback speed", (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge(), $composer, 6, 0, 65530);
            Arrangement.Horizontal horizontal6 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, -1207897166, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            zChangedInstance2 = $composer.changedInstance($speedPresets);
            objRememberedValue2 = $composer.rememberedValue();
            if (!zChangedInstance2) {
            }
            Object obj4 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda45
                public final Object invoke(Object obj5) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$46$0$1$0$0($speedPresets, $playbackSpeed$delegate, (LazyListScope) obj5);
                }
            };
            $composer.updateRememberedValue(obj4);
            objRememberedValue2 = obj4;
            ComposerKt.sourceInformationMarkerEnd((Composer) r2);
            LazyDslKt.LazyRow((Modifier) null, (LazyListState) null, (PaddingValues) null, false, horizontal6, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue2, (Composer) r2, 24576, 495);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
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
    public static final Unit RabbitMusicScreen$lambda$46$0$0$0$0(final List $timerPresets, final BrowserUiState $uiState, final Function1 $onStartSleepTimer, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda40
            public final Object invoke(Object obj) {
                return Integer.valueOf(((Integer) obj).intValue());
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$0$0$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m453invoke((Integer) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m453invoke(Integer num) {
                return null;
            }
        };
        $this$LazyRow.items($timerPresets.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$0$0$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($timerPresets.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$0$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke($timerPresets.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$0$0$0$$inlined$items$default$4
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
                final int iIntValue = ((Number) $timerPresets.get(it)).intValue();
                $composer.startReplaceGroup(-149760242);
                ComposerKt.sourceInformation($composer, "CN(mins)*450@20993L27,451@21066L49,448@20835L314:RabbitMusicScreen.kt#j7kles");
                Integer audioTimerTargetMinutes = $uiState.getAudioTimerTargetMinutes();
                boolean z = audioTimerTargetMinutes != null && audioTimerTargetMinutes.intValue() == iIntValue && iIntValue > 0;
                ComposerKt.sourceInformationMarkerStart($composer, 687910454, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean zChanged = $composer.changed($onStartSleepTimer) | ((((i & 112) ^ 48) > 32 && $composer.changed(iIntValue)) || (i & 48) == 32);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    final Function1 function3 = $onStartSleepTimer;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$6$1$1$1$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m451invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m451invoke() {
                            function3.invoke(Integer.valueOf(iIntValue));
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(z, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1206110770, true, new Function2<Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$6$1$1$1$1$2$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        String str;
                        ComposerKt.sourceInformation($composer2, "C451@21068L45:RabbitMusicScreen.kt#j7kles");
                        if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1206110770, $changed2, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:451)");
                        }
                        if (iIntValue == 0) {
                            str = "Off";
                        } else {
                            str = iIntValue + " min";
                        }
                        TextKt.Text--4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$46$0$1$0$0(final List $speedPresets, final MutableFloatState $playbackSpeed$delegate, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda39
            public final Object invoke(Object obj) {
                return Float.valueOf(((Float) obj).floatValue());
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$1$0$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m454invoke((Float) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m454invoke(Float f) {
                return null;
            }
        };
        $this$LazyRow.items($speedPresets.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$1$0$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($speedPresets.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$1$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke($speedPresets.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$46$0$1$0$0$$inlined$items$default$4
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
                final float fFloatValue = ((Number) $speedPresets.get(it)).floatValue();
                $composer.startReplaceGroup(-1902655303);
                ComposerKt.sourceInformation($composer, "CN(spd)*466@21865L23,467@21934L19,464@21738L249:RabbitMusicScreen.kt#j7kles");
                boolean z = RabbitMusicScreenKt.RabbitMusicScreen$lambda$25($playbackSpeed$delegate) == fFloatValue;
                ComposerKt.sourceInformationMarkerStart($composer, -477014136, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean z2 = (((i & 112) ^ 48) > 32 && $composer.changed(fFloatValue)) || (i & 48) == 32;
                Object objRememberedValue = $composer.rememberedValue();
                if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                    final MutableFloatState mutableFloatState = $playbackSpeed$delegate;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$6$1$2$1$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m452invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m452invoke() {
                            mutableFloatState.setFloatValue(fFloatValue);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(z, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(1079119652, true, new Function2<Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$6$1$2$1$1$2$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C467@21936L15:RabbitMusicScreen.kt#j7kles");
                        if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1079119652, $changed2, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:467)");
                        }
                        TextKt.Text--4IGK_g(fFloatValue + "x", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x034f  */
    public static final Unit RabbitMusicScreen$lambda$48(ColorScheme $colors, Function0 $onScanMusic, Function0 $onOpenSuiteSwitcher, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Composer composer;
        ComposerKt.sourceInformation($composer, "C484@22325L1098:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1124700139, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous> (RabbitMusicScreen.kt:484)");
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
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i3 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1383700503, "C494@22756L10,492@22672L172,497@22861L548:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g("Music", (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall(), $composer, 6, 0, 65530);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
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
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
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
                ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 2013556994, "C498@22939L211,504@23171L220:RabbitMusicScreen.kt#j7kles");
                ButtonKt.OutlinedButton($onScanMusic, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m419getLambda$1128523185$app_debug(), composer4, 805306416, 508);
                ButtonKt.OutlinedButton($onOpenSuiteSwitcher, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1051002374$app_debug(), composer4, 805306416, 508);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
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
            ComposerKt.sourceInformationMarkerStart(composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer5, 2013556994, "C498@22939L211,504@23171L220:RabbitMusicScreen.kt#j7kles");
            ButtonKt.OutlinedButton($onScanMusic, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m419getLambda$1128523185$app_debug(), composer5, 805306416, 508);
            ButtonKt.OutlinedButton($onOpenSuiteSwitcher, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(40), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1051002374$app_debug(), composer5, 805306416, 508);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            ComposerKt.sourceInformationMarkerEnd(composer5);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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
    /* JADX WARN: Code duplicated, block: B:28:0x0140  */
    /* JADX WARN: Code duplicated, block: B:30:0x0182  */
    /* JADX WARN: Code duplicated, block: B:31:0x0194  */
    /* JADX WARN: Code duplicated, block: B:33:0x01de  */
    /* JADX WARN: Code duplicated, block: B:36:0x0239  */
    public static final Unit RabbitMusicScreen$lambda$49(final LocalAudioTrack $currentTrack, final ColorScheme $colors, final MutableState $nowPlayingExpanded$delegate, final Function0 $onTogglePlayPause, final Function0 $onNextTrack, final BrowserUiState $uiState, final MutableState $navTab$delegate, Composer $composer, int $changed) {
        Function0 function0;
        int i;
        Object objRememberedValue;
        ComposerKt.sourceInformation($composer, "C514@23469L5252:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(130081878, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous> (RabbitMusicScreen.kt:514)");
            }
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.Companion);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifierNavigationBarsPadding);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i2 = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting()) {
                i = 0;
            } else {
                i = 0;
                if (!Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i3 = (i2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((i >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -7911865, "C584@27326L1381,581@27198L1509:RabbitMusicScreen.kt#j7kles");
                if ($currentTrack != null) {
                    $composer.startReplaceGroup(-7913602);
                    ComposerKt.sourceInformation($composer, "517@23630L29,521@23844L3319,516@23587L3576");
                    long j = $colors.getSurfaceVariant-0d7_KjU();
                    float f = Dp.constructor-impl(2);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1662310537, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                    objRememberedValue = $composer.rememberedValue();
                    if (objRememberedValue == Composer.Companion.getEmpty()) {
                        Object obj = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$0$0($nowPlayingExpanded$delegate);
                            }
                        };
                        $composer.updateRememberedValue(obj);
                        objRememberedValue = obj;
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SurfaceKt.Surface-o_FOJdg((Function0) objRememberedValue, modifierFillMaxWidth$default, false, (Shape) null, j, 0L, f, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1921161906, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda18
                        public final Object invoke(Object obj2, Object obj3) {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$1($colors, $onTogglePlayPause, $onNextTrack, $currentTrack, $uiState, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, $composer, 54), $composer, 1572918, 6, 940);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-4459210);
                    $composer.endReplaceGroup();
                }
                NavigationBarKt.NavigationBar-HsRjFd4((Modifier) null, $colors.getSurface-0d7_KjU(), 0L, Dp.constructor-impl(2), (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1253352435, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda19
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$2($navTab$delegate, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), $composer, 199680, 21);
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((i >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -7911865, "C584@27326L1381,581@27198L1509:RabbitMusicScreen.kt#j7kles");
            if ($currentTrack != null) {
                $composer.startReplaceGroup(-7913602);
                ComposerKt.sourceInformation($composer, "517@23630L29,521@23844L3319,516@23587L3576");
                long j2 = $colors.getSurfaceVariant-0d7_KjU();
                float f2 = Dp.constructor-impl(2);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1662310537, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda17
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$0$0($nowPlayingExpanded$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                    objRememberedValue = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                SurfaceKt.Surface-o_FOJdg((Function0) objRememberedValue, modifierFillMaxWidth$default2, false, (Shape) null, j2, 0L, f2, 0.0f, (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1921161906, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda18
                    public final Object invoke(Object obj3, Object obj4) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$1($colors, $onTogglePlayPause, $onNextTrack, $currentTrack, $uiState, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), $composer, 1572918, 6, 940);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-4459210);
                $composer.endReplaceGroup();
            }
            NavigationBarKt.NavigationBar-HsRjFd4((Modifier) null, $colors.getSurface-0d7_KjU(), 0L, Dp.constructor-impl(2), (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1253352435, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$2($navTab$delegate, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer, 54), $composer, 199680, 21);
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
    public static final Unit RabbitMusicScreen$lambda$49$0$0$0(MutableState $nowPlayingExpanded$delegate) {
        RabbitMusicScreen$lambda$11($nowPlayingExpanded$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:31:0x0200  */
    /* JADX WARN: Code duplicated, block: B:32:0x0206  */
    /* JADX WARN: Code duplicated, block: B:43:0x0390  */
    /* JADX WARN: Code duplicated, block: B:46:0x039c  */
    /* JADX WARN: Code duplicated, block: B:47:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x0545  */
    public static final Unit RabbitMusicScreen$lambda$49$0$1(final ColorScheme $colors, Function0 $onTogglePlayPause, Function0 $onNextTrack, LocalAudioTrack $currentTrack, final BrowserUiState $uiState, Composer $composer, int $changed) {
        Function0 function0;
        Composer composer;
        Composer composer2;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer3;
        int iHashCode2;
        Function0 constructor2;
        Function0 function2;
        Composer composer4;
        ComposerKt.sourceInformation($composer, "C522@23870L3271:RabbitMusicScreen.kt#j7kles");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1921161906, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:522)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor3;
                $composer.createNode(function0);
            } else {
                function0 = constructor3;
                $composer.useNode();
            }
            Composer composer5 = Updater.constructor-impl($composer);
            Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode3))) {
                }
                Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                int i2 = (i >> 6) & 14;
                composer2 = composer;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i3 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, 366969235, "C523@23907L68,524@24004L3111:RabbitMusicScreen.kt#j7kles");
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), $colors.getOutlineVariant-0d7_KjU(), composer2, 48, 1);
                Modifier modifier2 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8));
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifier2);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i4 = ((((390 << 3) & 112) << 6) & 896) | 6;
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
                Updater.set-impl(composer3, measurePolicyRowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                    composer3.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash2);
                }
                Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i5 = (i4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((390 >> 6) & 112) | 6;
                RowScope rowScope = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 981582909, "C534@24590L523,530@24339L774,544@25146L40,545@25219L1004,565@26435L315,562@26256L494,571@26783L302:RabbitMusicScreen.kt#j7kles");
                SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), $colors.getPrimaryContainer-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-2000200729, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda22
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$1$0$0$0($colors, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 12582918, 120);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), composer2, 6);
                Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                constructor2 = ComposeUiNode.Companion.getConstructor();
                int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    function2 = constructor2;
                    composer2.createNode(function2);
                } else {
                    function2 = constructor2;
                    composer2.useNode();
                }
                composer4 = Updater.constructor-impl(composer2);
                Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
                    composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash3);
                }
                Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -1314887260, "C548@25431L10,546@25296L460,556@25929L10,554@25793L396:RabbitMusicScreen.kt#j7kles");
                TextKt.Text--4IGK_g($currentTrack.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 196608, 3120, 55258);
                TextKt.Text--4IGK_g($currentTrack.getArtist(), (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                IconButtonKt.IconButton($onTogglePlayPause, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-739237463, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda33
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$1$0$0$2($uiState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 196656, 28);
                IconButtonKt.IconButton($onNextTrack, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1211928160$app_debug(), composer2, 196656, 28);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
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
            composer5.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer5.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash);
            Updater.set-impl(composer5, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i10 = (i >> 6) & 14;
            composer2 = composer;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            int i11 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, 366969235, "C523@23907L68,524@24004L3111:RabbitMusicScreen.kt#j7kles");
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), $colors.getOutlineVariant-0d7_KjU(), composer2, 48, 1);
            Modifier modifier3 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(8));
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifier3);
            constructor = ComposeUiNode.Companion.getConstructor();
            int i12 = ((((390 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer3, measurePolicyRowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer3.getInserting()) {
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode));
            composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
            Updater.set-impl(composer3, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
            int i13 = (i12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((390 >> 6) & 112) | 6;
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 981582909, "C534@24590L523,530@24339L774,544@25146L40,545@25219L1004,565@26435L315,562@26256L494,571@26783L302:RabbitMusicScreen.kt#j7kles");
            SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), $colors.getPrimaryContainer-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-2000200729, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda22
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$1$0$0$0($colors, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, 12582918, 120);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), composer2, 6);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default2);
            constructor2 = ComposeUiNode.Companion.getConstructor();
            int i15 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                function2 = constructor2;
                composer2.createNode(function2);
            } else {
                function2 = constructor2;
                composer2.useNode();
            }
            composer4 = Updater.constructor-impl(composer2);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!composer4.getInserting()) {
            }
            composer4.updateRememberedValue(Integer.valueOf(iHashCode2));
            composer4.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash5);
            Updater.set-impl(composer4, modifierMaterializeModifier5, ComposeUiNode.Companion.getSetModifier());
            int i16 = (i15 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            int i17 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -1314887260, "C548@25431L10,546@25296L460,556@25929L10,554@25793L396:RabbitMusicScreen.kt#j7kles");
            TextKt.Text--4IGK_g($currentTrack.getTitle(), (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodyMedium(), composer2, 196608, 3120, 55258);
            TextKt.Text--4IGK_g($currentTrack.getArtist(), (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            IconButtonKt.IconButton($onTogglePlayPause, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-739237463, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda33
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$1$0$0$2($uiState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, 196656, 28);
            IconButtonKt.IconButton($onNextTrack, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1211928160$app_debug(), composer2, 196656, 28);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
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
    /* JADX WARN: Code duplicated, block: B:28:0x0173  */
    public static final Unit RabbitMusicScreen$lambda$49$0$1$0$0$0(ColorScheme $colors, Composer $composer, int $changed) {
        int i;
        ComposerKt.sourceInformation($composer, "C535@24628L451:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2000200729, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:535)");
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
                ComposerKt.sourceInformationMarkerStart($composer, -740991496, "C536@24711L330:RabbitMusicScreen.kt#j7kles");
                IconKt.Icon-ww6aTOc(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $colors.getPrimary-0d7_KjU(), $composer, 432, 0);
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
            ComposerKt.sourceInformationMarkerStart($composer, -740991496, "C536@24711L330:RabbitMusicScreen.kt#j7kles");
            IconKt.Icon-ww6aTOc(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $colors.getPrimary-0d7_KjU(), $composer, 432, 0);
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
    public static final Unit RabbitMusicScreen$lambda$49$0$1$0$0$2(BrowserUiState $uiState, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C566@26473L243:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-739237463, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:566)");
            }
            IconKt.Icon-ww6aTOc($uiState.isLocalAudioPlaying() ? PauseKt.getPause(Icons.INSTANCE.getDefault()) : PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), "Play or Pause", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$49$0$2(final MutableState $navTab$delegate, RowScope $this$NavigationBar, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$NavigationBar, "$this$NavigationBar");
        ComposerKt.sourceInformation($composer, "C587@27464L29,585@27348L305,593@27793L32,591@27674L322,599@28138L34,597@28017L338,605@28494L31,603@28376L313:RabbitMusicScreen.kt#j7kles");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed($this$NavigationBar) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (!$composer.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1253352435, $dirty2, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:585)");
            }
            boolean z = RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.HOME;
            ComposerKt.sourceInformationMarkerStart($composer, 1880851600, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue = $composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda48
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$2$0$0($navTab$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            NavigationBarKt.NavigationBarItem($this$NavigationBar, z, (Function0) objRememberedValue, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m421getLambda$1583926568$app_debug(), (Modifier) null, false, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$2118266293$app_debug(), false, (NavigationBarItemColors) null, (MutableInteractionSource) null, $composer, ($dirty2 & 14) | 1576320, 472);
            boolean z2 = RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.LIBRARY;
            ComposerKt.sourceInformationMarkerStart($composer, 1880862131, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue2 = $composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$2$1$0($navTab$delegate);
                    }
                };
                $composer.updateRememberedValue(obj2);
                objRememberedValue2 = obj2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            NavigationBarKt.NavigationBarItem($this$NavigationBar, z2, (Function0) objRememberedValue2, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m420getLambda$1379991601$app_debug(), (Modifier) null, false, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$194426732$app_debug(), false, (NavigationBarItemColors) null, (MutableInteractionSource) null, $composer, ($dirty2 & 14) | 1576320, 472);
            boolean z3 = RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.PLAYLISTS;
            ComposerKt.sourceInformationMarkerStart($composer, 1880873173, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue3 = $composer.rememberedValue();
            if (objRememberedValue3 == Composer.Companion.getEmpty()) {
                Object obj3 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$2$2$0($navTab$delegate);
                    }
                };
                $composer.updateRememberedValue(obj3);
                objRememberedValue3 = obj3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            NavigationBarKt.NavigationBarItem($this$NavigationBar, z3, (Function0) objRememberedValue3, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1015059216$app_debug(), (Modifier) null, false, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m422getLambda$1705489747$app_debug(), false, (NavigationBarItemColors) null, (MutableInteractionSource) null, $composer, ($dirty2 & 14) | 1576320, 472);
            boolean z4 = RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.SEARCH;
            ComposerKt.sourceInformationMarkerStart($composer, 1880884562, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            Object objRememberedValue4 = $composer.rememberedValue();
            if (objRememberedValue4 == Composer.Companion.getEmpty()) {
                Object obj4 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$49$0$2$3$0($navTab$delegate);
                    }
                };
                $composer.updateRememberedValue(obj4);
                objRememberedValue4 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            NavigationBarKt.NavigationBarItem($this$NavigationBar, z4, (Function0) objRememberedValue4, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m423getLambda$884857263$app_debug(), (Modifier) null, false, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$689561070$app_debug(), false, (NavigationBarItemColors) null, (MutableInteractionSource) null, $composer, ($dirty2 & 14) | 1576320, 472);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$49$0$2$0$0(MutableState $navTab$delegate) {
        $navTab$delegate.setValue(MusicNavTab.HOME);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$49$0$2$1$0(MutableState $navTab$delegate) {
        $navTab$delegate.setValue(MusicNavTab.LIBRARY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$49$0$2$2$0(MutableState $navTab$delegate) {
        $navTab$delegate.setValue(MusicNavTab.PLAYLISTS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$49$0$2$3$0(MutableState $navTab$delegate) {
        $navTab$delegate.setValue(MusicNavTab.SEARCH);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:80:0x056d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0579  */
    /* JADX WARN: Code duplicated, block: B:84:0x057f  */
    /* JADX WARN: Code duplicated, block: B:87:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:90:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:91:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:95:0x0619  */
    /* JADX WARN: Code duplicated, block: B:96:0x061c  */
    public static final Unit RabbitMusicScreen$lambda$50(final List $tracks, final Function1 $onPlayTrack, final State $displayTracks$delegate, final Map $trackIndexById, final BrowserUiState $uiState, MutableState $navTab$delegate, final MutableState $libTab$delegate, final MutableState $searchQuery$delegate, ColorScheme $colors, Function0 $onScanMusic, final SnapshotStateList $favoriteIds, PaddingValues padding, Composer $composer, int $changed) {
        Composer composer;
        Composer composer2;
        Function0 function0;
        Composer composer3;
        Composer composer4;
        int iHashCode;
        Function0 constructor;
        Function0 function1;
        Composer composer5;
        Composer composer6;
        String str;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation($composer, "CN(padding)613@28759L4011:RabbitMusicScreen.kt#j7kles");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if ($composer.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1963533216, $dirty2, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous> (RabbitMusicScreen.kt:613)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor2);
            } else {
                $composer.useNode();
            }
            Composer composer7 = Updater.constructor-impl($composer);
            Updater.set-impl(composer7, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer7.getInserting() || !Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(iHashCode2))) {
                composer7.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer7.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash);
            }
            Updater.set-impl(composer7, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((0 >> 6) & 112) | 6;
            Composer composer8 = $composer;
            ComposerKt.sourceInformationMarkerStart($composer, -725271674, "C:RabbitMusicScreen.kt#j7kles");
            if (RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.LIBRARY) {
                $composer.startReplaceGroup(-725320624);
                ComposerKt.sourceInformation($composer, "623@29149L389,620@28986L552");
                Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(10), 7, (Object) null);
                Arrangement.Horizontal horizontal2 = horizontal;
                ComposerKt.sourceInformationMarkerStart($composer, 1639175599, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                Object objRememberedValue = $composer.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda34
                        public final Object invoke(Object obj) {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50$0$0$0($libTab$delegate, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                LazyDslKt.LazyRow(modifier2, (LazyListState) null, (PaddingValues) null, false, horizontal2, (Alignment.Vertical) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue, $composer, 805330950, 494);
                $composer.endReplaceGroup();
                composer = $composer;
            } else if (RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.SEARCH) {
                $composer.startReplaceGroup(-724702825);
                ComposerKt.sourceInformation($composer, "635@29706L20,633@29610L513");
                String strRabbitMusicScreen$lambda$7 = RabbitMusicScreen$lambda$7($searchQuery$delegate);
                Shape row = RabbitShapes.INSTANCE.getRow();
                Modifier modifier3 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(10), 7, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1639193054, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                Object objRememberedValue2 = $composer.rememberedValue();
                if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    Object obj = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda35
                        public final Object invoke(Object obj2) {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50$0$1$0($searchQuery$delegate, (String) obj2);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue2 = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                OutlinedTextFieldKt.OutlinedTextField(strRabbitMusicScreen$lambda$7, (Function1) objRememberedValue2, modifier3, false, false, (TextStyle) null, (Function2) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1334347597$app_debug(), ComposableSingletons$RabbitMusicScreenKt.INSTANCE.getLambda$1385032590$app_debug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, row, (TextFieldColors) null, $composer, 113246640, 12582912, 48, 6159992);
                $composer.endReplaceGroup();
                composer = $composer;
            } else if (RabbitMusicScreen$lambda$1($navTab$delegate) != MusicNavTab.HOME || $tracks.isEmpty()) {
                composer = $composer;
                composer.startReplaceGroup(-723527336);
                composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-724099565);
                ComposerKt.sourceInformation($composer, "646@30265L40,652@30547L250,645@30216L581");
                Shape row2 = RabbitShapes.INSTANCE.getRow();
                Modifier modifier4 = PaddingKt.padding-qDBjuR0$default(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(48), 0.0f, 2, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12), 7, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1639210962, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean zChanged = $composer.changed($onPlayTrack) | $composer.changedInstance($tracks);
                Object objRememberedValue3 = $composer.rememberedValue();
                if (zChanged || objRememberedValue3 == Composer.Companion.getEmpty()) {
                    Object obj2 = new Function0() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda36
                        public final Object invoke() {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50$0$2$0($onPlayTrack, $tracks);
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                    objRememberedValue3 = obj2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ButtonKt.FilledTonalButton((Function0) objRememberedValue3, modifier4, false, row2, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(776510229, true, new Function3() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda37
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50$0$3($tracks, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer, 54), $composer, 805309488, 500);
                composer = $composer;
                composer.endReplaceGroup();
            }
            if (RabbitMusicScreen$lambda$41($displayTracks$delegate).isEmpty()) {
                composer.startReplaceGroup(-723456129);
                ComposerKt.sourceInformation(composer, "660@30872L889");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment center = Alignment.Companion.getCenter();
                Composer composer9 = composer;
                ComposerKt.sourceInformationMarkerStart(composer9, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer9, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer9, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer9.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer9, modifierFillMaxSize$default);
                Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
                int i4 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer9, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer9.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer9.startReusableNode();
                if (composer9.getInserting()) {
                    function0 = constructor3;
                    composer9.createNode(function0);
                } else {
                    function0 = constructor3;
                    composer9.useNode();
                }
                Composer composer10 = Updater.constructor-impl(composer9);
                Updater.set-impl(composer10, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer10, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer10.getInserting()) {
                    composer3 = composer9;
                } else {
                    composer3 = composer9;
                    if (!Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(iHashCode3))) {
                    }
                    Updater.set-impl(composer10, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                    int i5 = (i4 >> 6) & 14;
                    composer4 = composer3;
                    ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i6 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, 894700940, "C661@30970L773:RabbitMusicScreen.kt#j7kles");
                    Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                    Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier5 = Modifier.Companion;
                    MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(vertical, centerHorizontally, composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifier5);
                    constructor = ComposeUiNode.Companion.getConstructor();
                    int i7 = ((((432 << 3) & 112) << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer4.startReusableNode();
                    if (composer4.getInserting()) {
                        function1 = constructor;
                        composer4.createNode(function1);
                    } else {
                        function1 = constructor;
                        composer4.useNode();
                    }
                    composer5 = Updater.constructor-impl(composer4);
                    Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl(composer5, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!composer5.getInserting()) {
                        composer6 = composer4;
                        if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode))) {
                        }
                        Updater.set-impl(composer5, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                        int i8 = (i7 >> 6) & 14;
                        Composer composer11 = composer6;
                        ComposerKt.sourceInformationMarkerStart(composer11, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i9 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart(composer11, 1226223718, "C667@31358L10,665@31176L284,670@31485L236:RabbitMusicScreen.kt#j7kles");
                        if (RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.PLAYLISTS) {
                            str = "No favorite tracks yet";
                        } else {
                            str = "No local audio found";
                        }
                        TextKt.Text--4IGK_g(str, (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer11, MaterialTheme.$stable).getTitleMedium(), composer11, 0, 0, 65530);
                        ButtonKt.Button($onScanMusic, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m424getLambda$890154260$app_debug(), composer11, 805306416, 508);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        ComposerKt.sourceInformationMarkerEnd(composer11);
                        composer6.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer6);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer.endReplaceGroup();
                        composer2 = composer;
                        composer8 = composer8;
                    } else {
                        composer6 = composer4;
                    }
                    composer5.updateRememberedValue(Integer.valueOf(iHashCode));
                    composer5.apply(Integer.valueOf(iHashCode), setCompositeKeyHash3);
                    Updater.set-impl(composer5, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                    int i10 = (i7 >> 6) & 14;
                    Composer composer12 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer12, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                    int i11 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer12, 1226223718, "C667@31358L10,665@31176L284,670@31485L236:RabbitMusicScreen.kt#j7kles");
                    if (RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.PLAYLISTS) {
                        str = "No favorite tracks yet";
                    } else {
                        str = "No local audio found";
                    }
                    TextKt.Text--4IGK_g(str, (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer12, MaterialTheme.$stable).getTitleMedium(), composer12, 0, 0, 65530);
                    ButtonKt.Button($onScanMusic, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m424getLambda$890154260$app_debug(), composer12, 805306416, 508);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    ComposerKt.sourceInformationMarkerEnd(composer12);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer.endReplaceGroup();
                    composer2 = composer;
                    composer8 = composer8;
                }
                composer10.updateRememberedValue(Integer.valueOf(iHashCode3));
                composer10.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash2);
                Updater.set-impl(composer10, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
                int i12 = (i4 >> 6) & 14;
                composer4 = composer3;
                ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i13 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, 894700940, "C661@30970L773:RabbitMusicScreen.kt#j7kles");
                Alignment.Horizontal centerHorizontally2 = Alignment.Companion.getCenterHorizontally();
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                ComposerKt.sourceInformationMarkerStart(composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier6 = Modifier.Companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(vertical2, centerHorizontally2, composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, modifier6);
                constructor = ComposeUiNode.Companion.getConstructor();
                int i14 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer4.startReusableNode();
                if (composer4.getInserting()) {
                    function1 = constructor;
                    composer4.createNode(function1);
                } else {
                    function1 = constructor;
                    composer4.useNode();
                }
                composer5 = Updater.constructor-impl(composer4);
                Updater.set-impl(composer5, measurePolicyColumnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!composer5.getInserting()) {
                    composer6 = composer4;
                    if (!Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(iHashCode))) {
                    }
                    Updater.set-impl(composer5, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                    int i15 = (i14 >> 6) & 14;
                    Composer composer13 = composer6;
                    ComposerKt.sourceInformationMarkerStart(composer13, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                    int i16 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart(composer13, 1226223718, "C667@31358L10,665@31176L284,670@31485L236:RabbitMusicScreen.kt#j7kles");
                    if (RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.PLAYLISTS) {
                        str = "No favorite tracks yet";
                    } else {
                        str = "No local audio found";
                    }
                    TextKt.Text--4IGK_g(str, (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer13, MaterialTheme.$stable).getTitleMedium(), composer13, 0, 0, 65530);
                    ButtonKt.Button($onScanMusic, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m424getLambda$890154260$app_debug(), composer13, 805306416, 508);
                    ComposerKt.sourceInformationMarkerEnd(composer13);
                    ComposerKt.sourceInformationMarkerEnd(composer13);
                    composer6.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer6);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    ComposerKt.sourceInformationMarkerEnd(composer3);
                    composer.endReplaceGroup();
                    composer2 = composer;
                    composer8 = composer8;
                } else {
                    composer6 = composer4;
                }
                composer5.updateRememberedValue(Integer.valueOf(iHashCode));
                composer5.apply(Integer.valueOf(iHashCode), setCompositeKeyHash4);
                Updater.set-impl(composer5, modifierMaterializeModifier4, ComposeUiNode.Companion.getSetModifier());
                int i17 = (i14 >> 6) & 14;
                Composer composer14 = composer6;
                ComposerKt.sourceInformationMarkerStart(composer14, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                int i18 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer14, 1226223718, "C667@31358L10,665@31176L284,670@31485L236:RabbitMusicScreen.kt#j7kles");
                if (RabbitMusicScreen$lambda$1($navTab$delegate) == MusicNavTab.PLAYLISTS) {
                    str = "No favorite tracks yet";
                } else {
                    str = "No local audio found";
                }
                TextKt.Text--4IGK_g(str, (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer14, MaterialTheme.$stable).getTitleMedium(), composer14, 0, 0, 65530);
                ButtonKt.Button($onScanMusic, SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(48), 0.0f, 2, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RabbitMusicScreenKt.INSTANCE.m424getLambda$890154260$app_debug(), composer14, 805306416, 508);
                ComposerKt.sourceInformationMarkerEnd(composer14);
                ComposerKt.sourceInformationMarkerEnd(composer14);
                composer6.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer6);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer.endReplaceGroup();
                composer2 = composer;
                composer8 = composer8;
            } else {
                composer.startReplaceGroup(-722517883);
                ComposerKt.sourceInformation(composer, "682@31966L780,679@31799L947");
                Arrangement.Vertical vertical3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
                PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(16), 7, (Object) null);
                Arrangement.Vertical vertical4 = vertical3;
                ComposerKt.sourceInformationMarkerStart(composer, 1639266134, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean zChanged2 = composer.changed($displayTracks$delegate) | composer.changedInstance($trackIndexById) | composer.changedInstance($uiState) | composer.changed($onPlayTrack);
                Composer composer15 = composer;
                Object objRememberedValue4 = composer15.rememberedValue();
                if (zChanged2 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                    Object obj3 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda38
                        public final Object invoke(Object obj4) {
                            return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50$0$5$0($displayTracks$delegate, $trackIndexById, $uiState, $favoriteIds, $onPlayTrack, (LazyListScope) obj4);
                        }
                    };
                    composer15.updateRememberedValue(obj3);
                    objRememberedValue4 = obj3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                LazyDslKt.LazyColumn((Modifier) null, (LazyListState) null, paddingValues, false, vertical4, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) objRememberedValue4, composer2, 24960, 491);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer8);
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
    public static final Unit RabbitMusicScreen$lambda$50$0$0$0(final MutableState $libTab$delegate, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final List entries = LibrarySubTab.getEntries();
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50$0$0$0$0((LibrarySubTab) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$0$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m455invoke((LibrarySubTab) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m455invoke(LibrarySubTab librarySubTab) {
                return null;
            }
        };
        $this$LazyRow.items(entries.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$0$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(entries.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$0$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke(entries.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$0$0$$inlined$items$default$4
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
                final LibrarySubTab librarySubTab = (LibrarySubTab) entries.get(it);
                $composer.startReplaceGroup(1444281520);
                ComposerKt.sourceInformation($composer, "CN(st)*627@29354L15,628@29407L65,625@29251L247:RabbitMusicScreen.kt#j7kles");
                boolean z = RabbitMusicScreenKt.RabbitMusicScreen$lambda$4($libTab$delegate) == librarySubTab;
                ComposerKt.sourceInformationMarkerStart($composer, 739329451, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean z2 = (((i & 112) ^ 48) > 32 && $composer.changed(librarySubTab.ordinal())) || (i & 48) == 32;
                Object objRememberedValue = $composer.rememberedValue();
                if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                    final MutableState mutableState = $libTab$delegate;
                    Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$10$1$1$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m448invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m448invoke() {
                            mutableState.setValue(librarySubTab);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                    objRememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(z, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-248008465, true, new Function2<Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$10$1$1$1$2$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C628@29409L61:RabbitMusicScreen.kt#j7kles");
                        if (!$composer2.shouldExecute(($changed2 & 3) != 2, $changed2 & 1)) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-248008465, $changed2, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:628)");
                        }
                        String lowerCase = librarySubTab.name().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (lowerCase.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf = String.valueOf(lowerCase.charAt(0));
                            Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            StringBuilder sbAppend = sb.append((Object) upperCase);
                            String strSubstring = lowerCase.substring(1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            lowerCase = sbAppend.append(strSubstring).toString();
                        }
                        TextKt.Text--4IGK_g(lowerCase, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitMusicScreen$lambda$50$0$0$0$0(LibrarySubTab it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.name();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$50$0$1$0(MutableState $searchQuery$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $searchQuery$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$50$0$2$0(Function1 $onPlayTrack, List $tracks) {
        $onPlayTrack.invoke(Integer.valueOf(RangesKt.random(CollectionsKt.getIndices($tracks), Random.Default)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$50$0$3(List $tracks, RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C653@30569L87,654@30677L39,655@30737L42:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 17) != 16, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(776510229, $changed, -1, "com.universalbrowser.app.ui.music.RabbitMusicScreen.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:653)");
            }
            IconKt.Icon-ww6aTOc(ShuffleKt.getShuffle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            TextKt.Text--4IGK_g("Shuffle All (" + $tracks.size() + " songs)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RabbitMusicScreen$lambda$50$0$5$0(State $displayTracks$delegate, final Map $trackIndexById, final BrowserUiState $uiState, final SnapshotStateList $favoriteIds, final Function1 $onPlayTrack, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List<LocalAudioTrack> listRabbitMusicScreen$lambda$41 = RabbitMusicScreen$lambda$41($displayTracks$delegate);
        final Function1 function1 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return RabbitMusicScreenKt.RabbitMusicScreen$lambda$50$0$5$0$0((LocalAudioTrack) obj);
            }
        };
        final Function1 function2 = new Function1() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$5$0$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m456invoke((LocalAudioTrack) p1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m456invoke(LocalAudioTrack localAudioTrack) {
                return null;
            }
        };
        $this$LazyColumn.items(listRabbitMusicScreen$lambda$41.size(), new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$5$0$$inlined$items$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(listRabbitMusicScreen$lambda$41.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$5$0$$inlined$items$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function2.invoke(listRabbitMusicScreen$lambda$41.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$lambda$50$0$5$0$$inlined$items$default$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:54:0x013e  */
            /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Function0 function0;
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
                final LocalAudioTrack localAudioTrack = (LocalAudioTrack) listRabbitMusicScreen$lambda$41.get(it);
                $composer.startReplaceGroup(1038889214);
                ComposerKt.sourceInformation($composer, "CN(track)*691@32471L26,692@32546L134,687@32277L429:RabbitMusicScreen.kt#j7kles");
                Integer num = (Integer) $trackIndexById.get(Long.valueOf(localAudioTrack.getId()));
                final int iIntValue = num != null ? num.intValue() : 0;
                Integer currentAudioIndex = $uiState.getCurrentAudioIndex();
                boolean z = currentAudioIndex != null && currentAudioIndex.intValue() == iIntValue;
                final boolean zContains = $favoriteIds.contains(Long.valueOf(localAudioTrack.getId()));
                ComposerKt.sourceInformationMarkerStart($composer, 1973187706, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean zChanged = $composer.changed($onPlayTrack) | $composer.changed(iIntValue);
                Object objRememberedValue = $composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                    final Function1 function3 = $onPlayTrack;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$10$1$6$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m449invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m449invoke() {
                            function3.invoke(Integer.valueOf(iIntValue));
                        }
                    };
                    $composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function4 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerStart($composer, 1973190214, "CC(remember):RabbitMusicScreen.kt#9igjgp");
                boolean zChanged2 = $composer.changed(zContains) | $composer.changedInstance(localAudioTrack);
                Object objRememberedValue2 = $composer.rememberedValue();
                if (!zChanged2) {
                    function0 = function4;
                    if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    RabbitMusicScreenKt.TrackListRow(localAudioTrack, z, zContains, function0, (Function0) objRememberedValue2, $composer, (i >> 3) & 14);
                    $composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                function0 = function4;
                final SnapshotStateList snapshotStateList = $favoriteIds;
                Object obj = (Function0) new Function0<Unit>() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$RabbitMusicScreen$10$1$6$1$2$2$1
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m450invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m450invoke() {
                        if (zContains) {
                            snapshotStateList.remove(Long.valueOf(localAudioTrack.getId()));
                        } else {
                            snapshotStateList.add(Long.valueOf(localAudioTrack.getId()));
                        }
                    }
                };
                $composer.updateRememberedValue(obj);
                objRememberedValue2 = obj;
                ComposerKt.sourceInformationMarkerEnd($composer);
                RabbitMusicScreenKt.TrackListRow(localAudioTrack, z, zContains, function0, (Function0) objRememberedValue2, $composer, (i >> 3) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RabbitMusicScreen$lambda$50$0$5$0$0(LocalAudioTrack it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TrackListRow(final LocalAudioTrack track, final boolean isCurrent, final boolean isFavorite, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        LocalAudioTrack localAudioTrack;
        final boolean z;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1245315244);
        ComposerKt.sourceInformation($composer3, "C(TrackListRow)N(track,isCurrent,isFavorite,onClick,onToggleFavorite)711@32988L11,712@33024L240,727@33630L2237,718@33270L2597:RabbitMusicScreen.kt#j7kles");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            localAudioTrack = track;
            $dirty |= $composer3.changedInstance(localAudioTrack) ? 4 : 2;
        } else {
            localAudioTrack = track;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(isCurrent) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            z = isFavorite;
            $dirty |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = isFavorite;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (!$composer3.shouldExecute(($dirty2 & 9363) != 9362, $dirty2 & 1)) {
            $composer2 = $composer3;
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1245315244, $dirty2, -1, "com.universalbrowser.app.ui.music.TrackListRow (RabbitMusicScreen.kt:710)");
            }
            final ColorScheme colors = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable);
            long durationMs = localAudioTrack.getDurationMs();
            ComposerKt.sourceInformationMarkerStart($composer3, 1547933508, "CC(remember):RabbitMusicScreen.kt#9igjgp");
            boolean zChanged = $composer3.changed(durationMs);
            Object objRememberedValue = $composer3.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                Object obj = RangesKt.coerceAtLeast((int) (localAudioTrack.getDurationMs() / 60000), 0) + ":" + StringsKt.padStart(String.valueOf(RangesKt.coerceAtLeast((int) ((localAudioTrack.getDurationMs() % 60000) / 1000), 0)), 2, '0');
                $composer3.updateRememberedValue(obj);
                objRememberedValue = obj;
            }
            final String durationLabel = (String) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final LocalAudioTrack localAudioTrack2 = localAudioTrack;
            $composer2 = $composer3;
            SurfaceKt.Surface-o_FOJdg(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, RabbitShapes.INSTANCE.getRow(), isCurrent ? colors.getPrimaryContainer-0d7_KjU() : colors.getSurface-0d7_KjU(), 0L, 0.0f, 0.0f, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), isCurrent ? Color.copy-wmQWz5c$default(colors.getPrimary-0d7_KjU(), 0.45f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : colors.getOutlineVariant-0d7_KjU()), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1603032033, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda41
                public final Object invoke(Object obj2, Object obj3) {
                    return RabbitMusicScreenKt.TrackListRow$lambda$1(isCurrent, colors, function1, localAudioTrack2, durationLabel, z, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer2, (($dirty2 >> 9) & 14) | 3120, 6, 740);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda42
                public final Object invoke(Object obj2, Object obj3) {
                    return RabbitMusicScreenKt.TrackListRow$lambda$2(track, isCurrent, isFavorite, function0, function1, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:66:0x0480  */
    /* JADX WARN: Code duplicated, block: B:67:0x0485  */
    /* JADX WARN: Code duplicated, block: B:70:0x056f  */
    public static final Unit TrackListRow$lambda$1(boolean $isCurrent, final ColorScheme $colors, Function0 $onToggleFavorite, LocalAudioTrack $track, String $durationLabel, final boolean $isFavorite, Composer $composer, int $changed) {
        Function0 function0;
        Function0 function1;
        Function0 function2;
        Composer composer;
        FontWeight.Companion companion;
        FontWeight medium;
        ComposerKt.sourceInformation($composer, "C728@33640L2221:RabbitMusicScreen.kt#j7kles");
        if ($composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1603032033, $changed, -1, "com.universalbrowser.app.ui.music.TrackListRow.<anonymous> (RabbitMusicScreen.kt:728)");
            }
            Modifier modifier = PaddingKt.padding-qDBjuR0(SizeKt.heightIn-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(60), 0.0f, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8), Dp.constructor-impl(4), Dp.constructor-impl(8));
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
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(iHashCode))) {
                composer2.updateRememberedValue(Integer.valueOf(iHashCode));
                composer2.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i3 = ((384 >> 6) & 112) | 6;
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 612576972, "C735@33911L650,751@34574L40,752@34627L737,772@35495L356,769@35377L474:RabbitMusicScreen.kt#j7kles");
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), $isCurrent ? Color.copy-wmQWz5c$default($colors.getPrimary-0d7_KjU(), 0.16f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : $colors.getSurfaceVariant-0d7_KjU(), (Shape) null, 2, (Object) null);
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier($composer, modifier2);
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
            Updater.set-impl(composer3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode2))) {
                composer3.updateRememberedValue(Integer.valueOf(iHashCode2));
                composer3.apply(Integer.valueOf(iHashCode2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, modifierMaterializeModifier2, ComposeUiNode.Companion.getSetModifier());
            int i5 = (i4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1721755890, "C744@34279L268:RabbitMusicScreen.kt#j7kles");
            IconKt.Icon-ww6aTOc(MusicNoteKt.getMusicNote(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $isCurrent ? $colors.getPrimary-0d7_KjU() : $colors.getOnSurfaceVariant-0d7_KjU(), $composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = $composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier($composer, modifierWeight$default);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            int i7 = ((((0 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor3;
                $composer.createNode(function2);
            } else {
                function2 = constructor3;
                $composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl($composer);
            Updater.set-impl(composer4, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting()) {
                composer = $composer;
            } else {
                composer = $composer;
                if (!Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(iHashCode3))) {
                }
                Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
                int i8 = (i7 >> 6) & 14;
                Composer composer5 = composer;
                ComposerKt.sourceInformationMarkerStart(composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer5, 679548112, "C755@34772L10,753@34684L353,763@35170L10,761@35054L296:RabbitMusicScreen.kt#j7kles");
                String title = $track.getTitle();
                TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getBodyMedium();
                companion = FontWeight.Companion;
                if ($isCurrent) {
                    medium = companion.getSemiBold();
                } else {
                    medium = companion.getMedium();
                }
                TextKt.Text--4IGK_g(title, (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, bodyMedium, composer5, 0, 3120, 55258);
                TextKt.Text--4IGK_g($track.getArtist() + " · " + $durationLabel, (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer5, MaterialTheme.$stable).getLabelSmall(), composer5, 0, 3120, 55290);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.IconButton($onToggleFavorite, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(904358880, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda43
                    public final Object invoke(Object obj, Object obj2) {
                        return RabbitMusicScreenKt.TrackListRow$lambda$1$0$2($isFavorite, $colors, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, $composer, 54), $composer, 196656, 28);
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
            composer4.updateRememberedValue(Integer.valueOf(iHashCode3));
            composer4.apply(Integer.valueOf(iHashCode3), setCompositeKeyHash3);
            Updater.set-impl(composer4, modifierMaterializeModifier3, ComposeUiNode.Companion.getSetModifier());
            int i10 = (i7 >> 6) & 14;
            Composer composer6 = composer;
            ComposerKt.sourceInformationMarkerStart(composer6, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i11 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer6, 679548112, "C755@34772L10,753@34684L353,763@35170L10,761@35054L296:RabbitMusicScreen.kt#j7kles");
            String title2 = $track.getTitle();
            TextStyle bodyMedium2 = MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getBodyMedium();
            companion = FontWeight.Companion;
            if ($isCurrent) {
                medium = companion.getSemiBold();
            } else {
                medium = companion.getMedium();
            }
            TextKt.Text--4IGK_g(title2, (Modifier) null, $colors.getOnSurface-0d7_KjU(), 0L, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, bodyMedium2, composer6, 0, 3120, 55258);
            TextKt.Text--4IGK_g($track.getArtist() + " · " + $durationLabel, (Modifier) null, $colors.getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer6, MaterialTheme.$stable).getLabelSmall(), composer6, 0, 3120, 55290);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton($onToggleFavorite, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(904358880, true, new Function2() { // from class: com.universalbrowser.app.ui.music.RabbitMusicScreenKt$$ExternalSyntheticLambda43
                public final Object invoke(Object obj, Object obj2) {
                    return RabbitMusicScreenKt.TrackListRow$lambda$1$0$2($isFavorite, $colors, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 196656, 28);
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
    public static final Unit TrackListRow$lambda$1$0$2(boolean $isFavorite, ColorScheme $colors, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C773@35513L324:RabbitMusicScreen.kt#j7kles");
        if (!$composer.shouldExecute(($changed & 3) != 2, $changed & 1)) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(904358880, $changed, -1, "com.universalbrowser.app.ui.music.TrackListRow.<anonymous>.<anonymous>.<anonymous> (RabbitMusicScreen.kt:773)");
            }
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            IconKt.Icon-ww6aTOc($isFavorite ? FavoriteKt.getFavorite(filled) : FavoriteBorderKt.getFavoriteBorder(filled), "Favorite", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $isFavorite ? $colors.getPrimary-0d7_KjU() : $colors.getOnSurfaceVariant-0d7_KjU(), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
