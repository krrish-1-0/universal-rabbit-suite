package com.universalbrowser.app.browser;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.widget.Toast;
import androidx.glance.appwidget.GlanceAppWidgetKt;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ketch.Status;
import com.universalbrowser.app.DetectedMediaItem;
import com.universalbrowser.app.UniversalBrowserApp;
import com.universalbrowser.app.core.profile.ProfileSessionFactory;
import com.universalbrowser.app.core.telemetry.RealTelemetryStore;
import com.universalbrowser.app.core.telemetry.TelemetrySnapshot;
import com.universalbrowser.app.core.vpn.RabbitVpnManager;
import com.universalbrowser.app.core.vpn.VpnProbeResult;
import com.universalbrowser.app.core.vpn.WireGuardStatus;
import com.universalbrowser.app.data.AppearanceConfig;
import com.universalbrowser.app.data.AppearanceStore;
import com.universalbrowser.app.data.Bookmark;
import com.universalbrowser.app.data.BookmarkStore;
import com.universalbrowser.app.data.BrowserProfile;
import com.universalbrowser.app.data.ClonedApp;
import com.universalbrowser.app.data.ClonedAppStore;
import com.universalbrowser.app.data.CustomPlatformRule;
import com.universalbrowser.app.data.DownloadHistoryStore;
import com.universalbrowser.app.data.DownloadRecord;
import com.universalbrowser.app.data.FreeProxyNode;
import com.universalbrowser.app.data.HistoryStore;
import com.universalbrowser.app.data.InstalledWebApp;
import com.universalbrowser.app.data.LocalAudioTrack;
import com.universalbrowser.app.data.MusicPlayCountStore;
import com.universalbrowser.app.data.PlaylistCsvParser;
import com.universalbrowser.app.data.PlaylistStore;
import com.universalbrowser.app.data.PlaylistTrack;
import com.universalbrowser.app.data.PrivacyStats;
import com.universalbrowser.app.data.ProfileStore;
import com.universalbrowser.app.data.ProxyConfig;
import com.universalbrowser.app.data.ProxyStore;
import com.universalbrowser.app.data.SearchEngine;
import com.universalbrowser.app.data.SmartPlaylist;
import com.universalbrowser.app.data.SocialPlatform;
import com.universalbrowser.app.data.StatsStore;
import com.universalbrowser.app.data.WebAppStore;
import com.universalbrowser.app.media.MediaPlaybackService;
import com.universalbrowser.app.media.MediaSessionBridge;
import com.universalbrowser.app.media.VlcMediaPlayerEngine;
import com.universalbrowser.app.util.DownloadHelper;
import com.universalbrowser.app.util.ExtractedYouTubeStreams;
import com.universalbrowser.app.util.KetchDownloadBridge;
import com.universalbrowser.app.util.LiveDownloadTask;
import com.universalbrowser.app.util.MediaDownloadEngine;
import com.universalbrowser.app.util.MediaDownloadTask;
import com.universalbrowser.app.util.PlaylistImportEntry;
import com.universalbrowser.app.util.PlaylistImportResult;
import com.universalbrowser.app.util.RabbitMediaKind;
import com.universalbrowser.app.util.UrlUtils;
import com.universalbrowser.app.util.YouTubeStreamExtractor;
import com.universalbrowser.app.widget.RabbitAppsVpnWidget;
import com.universalbrowser.app.widget.RabbitQuickWidget;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONException;
import org.mozilla.geckoview.ContentBlocking;
import org.mozilla.geckoview.GeckoResult;
import org.mozilla.geckoview.GeckoRuntime;
import org.mozilla.geckoview.GeckoRuntimeSettings;
import org.mozilla.geckoview.GeckoSession;
import org.mozilla.geckoview.GeckoSessionSettings;
import org.mozilla.geckoview.MediaSession;
import org.mozilla.geckoview.StorageController;
import org.mozilla.geckoview.WebResponse;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000Ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010N\u001a\u00020:2\u0006\u0010O\u001a\u00020:H\u0002J\b\u0010P\u001a\u00020:H\u0002J:\u0010Q\u001a\u00020R2\b\b\u0002\u0010S\u001a\u0002032\b\b\u0002\u0010T\u001a\u00020U2\b\b\u0002\u0010V\u001a\u0002032\b\b\u0002\u0010W\u001a\u0002032\b\b\u0002\u0010X\u001a\u000203H\u0002J\u0010\u0010Y\u001a\u00020R2\u0006\u0010Z\u001a\u00020:H\u0002J`\u0010[\u001a\u00020$2\u0006\u0010\\\u001a\u0002032\b\b\u0002\u0010]\u001a\u00020:2\b\b\u0002\u0010O\u001a\u00020:2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010:H\u0002J\u0012\u0010c\u001a\u0004\u0018\u00010$2\u0006\u0010d\u001a\u00020:H\u0002J\u0010\u0010e\u001a\u0002032\u0006\u0010d\u001a\u00020:H\u0002J\u000e\u0010f\u001a\b\u0012\u0004\u0012\u00020h0gH\u0002J\u000e\u0010i\u001a\b\u0012\u0004\u0012\u00020j0gH\u0002J\u0012\u0010k\u001a\u00020R2\b\b\u0002\u0010l\u001a\u000203H\u0002J$\u0010m\u001a\u00020/2\u0006\u0010d\u001a\u00020:2\u0006\u0010n\u001a\u0002032\n\b\u0002\u0010^\u001a\u0004\u0018\u00010:H\u0002J\u0010\u0010o\u001a\u00020R2\u0006\u0010p\u001a\u00020/H\u0002J\u000e\u0010q\u001a\u00020R2\u0006\u0010\u0006\u001a\u00020rJ\u001a\u0010s\u001a\u00020R2\b\b\u0002\u0010t\u001a\u00020:2\b\b\u0002\u0010\\\u001a\u000203J\u000e\u0010u\u001a\u00020R2\u0006\u0010d\u001a\u00020:J\u000e\u0010v\u001a\u00020R2\u0006\u0010d\u001a\u00020:J\u000e\u0010w\u001a\u00020R2\u0006\u0010x\u001a\u000203J\u000e\u0010y\u001a\u00020R2\u0006\u0010x\u001a\u000203J\u000e\u0010z\u001a\u00020R2\u0006\u0010x\u001a\u000203J\u000e\u0010{\u001a\u00020R2\u0006\u0010|\u001a\u000203J\u000e\u0010}\u001a\u00020R2\u0006\u0010n\u001a\u000203J\u000e\u0010~\u001a\u00020R2\u0006\u0010\u007f\u001a\u00020UJ\u0007\u0010\u0080\u0001\u001a\u00020RJ\u0011\u0010\u0081\u0001\u001a\u00020R2\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001J\u0007\u0010\u0084\u0001\u001a\u00020RJ\u0010\u0010\u0085\u0001\u001a\u00020R2\u0007\u0010\u0086\u0001\u001a\u00020:J\u0011\u0010\u0087\u0001\u001a\u00020R2\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020R2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001J\u0007\u0010\u008d\u0001\u001a\u00020RJ\u0007\u0010\u008e\u0001\u001a\u00020RJ\u0010\u0010\u008f\u0001\u001a\u00020R2\u0007\u0010\u0090\u0001\u001a\u00020:J\u0007\u0010\u0091\u0001\u001a\u00020RJ\u0007\u0010\u0092\u0001\u001a\u00020RJ\u0007\u0010\u0093\u0001\u001a\u00020RJ\u000f\u0010\u0094\u0001\u001a\u00020R2\u0006\u0010t\u001a\u00020:J\u0010\u0010\u0095\u0001\u001a\u00020R2\u0007\u0010\u0096\u0001\u001a\u000203J\u0007\u0010\u0097\u0001\u001a\u00020RJ\u0010\u0010\u0098\u0001\u001a\u00020R2\u0007\u0010\u0099\u0001\u001a\u00020&J\u001d\u0010\u009a\u0001\u001a\u00020R2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010:2\t\b\u0002\u0010\u009c\u0001\u001a\u000203J\u0010\u0010\u009d\u0001\u001a\u00020R2\u0007\u0010\u009e\u0001\u001a\u00020:J\u0011\u0010\u009f\u0001\u001a\u00020R2\b\u0010 \u0001\u001a\u00030¡\u0001J\u0007\u0010¢\u0001\u001a\u00020RJ\u0010\u0010£\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0011\u0010¥\u0001\u001a\u00020R2\b\u0010¦\u0001\u001a\u00030§\u0001J\u0010\u0010¨\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0007\u0010©\u0001\u001a\u00020RJ#\u0010ª\u0001\u001a\u00020R2\u0007\u0010«\u0001\u001a\u00020:2\u0006\u0010t\u001a\u00020:2\t\b\u0002\u0010¬\u0001\u001a\u000203J\u0019\u0010\u00ad\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:2\u0007\u0010®\u0001\u001a\u00020:J \u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020R0°\u00012\u0007\u0010¤\u0001\u001a\u00020&¢\u0006\u0006\b±\u0001\u0010²\u0001J \u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020R0°\u00012\u0007\u0010¤\u0001\u001a\u00020&¢\u0006\u0006\b´\u0001\u0010²\u0001J \u0010µ\u0001\u001a\t\u0012\u0004\u0012\u00020R0°\u00012\u0007\u0010¤\u0001\u001a\u00020&¢\u0006\u0006\b¶\u0001\u0010²\u0001J \u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020R0°\u00012\u0007\u0010¤\u0001\u001a\u00020&¢\u0006\u0006\b¸\u0001\u0010²\u0001J \u0010¹\u0001\u001a\t\u0012\u0004\u0012\u00020R0°\u00012\u0007\u0010¤\u0001\u001a\u00020&¢\u0006\u0006\bº\u0001\u0010²\u0001J\u0010\u0010»\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0010\u0010¼\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0010\u0010½\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0010\u0010¾\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0010\u0010¿\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0011\u0010À\u0001\u001a\u00020R2\b\u0010Á\u0001\u001a\u00030Â\u0001J$\u0010Ã\u0001\u001a\u00020R2\u0006\u0010t\u001a\u00020:2\b\u0010Á\u0001\u001a\u00030Â\u00012\t\b\u0002\u0010Ä\u0001\u001a\u00020:J\u0010\u0010Å\u0001\u001a\u00020R2\u0007\u0010Æ\u0001\u001a\u00020:J\u001d\u0010Ç\u0001\u001a\u00020R2\u0007\u0010\u0096\u0001\u001a\u0002032\u000b\b\u0002\u0010È\u0001\u001a\u0004\u0018\u00010:J!\u0010É\u0001\u001a\u00020R2\u0007\u0010«\u0001\u001a\u00020:2\u0006\u0010t\u001a\u00020:2\u0007\u0010Ê\u0001\u001a\u000203J\u0011\u0010Ë\u0001\u001a\u00020R2\b\u0010Ì\u0001\u001a\u00030Í\u0001J\u0010\u0010Î\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u001b\u0010Ï\u0001\u001a\u00020R2\u0007\u0010«\u0001\u001a\u00020:2\t\b\u0002\u0010Ð\u0001\u001a\u00020:J\u000f\u0010Ñ\u0001\u001a\u00020R2\u0006\u0010O\u001a\u00020:J\u000f\u0010Ò\u0001\u001a\u00020R2\u0006\u0010O\u001a\u00020:J\u0007\u0010Ó\u0001\u001a\u00020RJ\u0007\u0010Ô\u0001\u001a\u00020RJ\u0014\u0010Õ\u0001\u001a\u00020R2\u000b\b\u0002\u0010Ö\u0001\u001a\u0004\u0018\u00010:J\u0007\u0010×\u0001\u001a\u00020RJ\u0007\u0010Ø\u0001\u001a\u00020RJ\u0007\u0010Ù\u0001\u001a\u00020RJ\u0007\u0010Ú\u0001\u001a\u00020RJ\u0007\u0010Û\u0001\u001a\u00020RJ\u0007\u0010Ü\u0001\u001a\u00020RJ\u000f\u0010Ý\u0001\u001a\u00020R2\u0006\u0010t\u001a\u00020:J\u000f\u0010Þ\u0001\u001a\u00020R2\u0006\u0010x\u001a\u000203J\u000f\u0010ß\u0001\u001a\u00020R2\u0006\u0010x\u001a\u000203J\u0007\u0010à\u0001\u001a\u00020RJ\u0007\u0010á\u0001\u001a\u00020RJ\u0007\u0010â\u0001\u001a\u00020RJ\u0007\u0010ã\u0001\u001a\u00020RJ\u0011\u0010ä\u0001\u001a\u00020&2\b\u0010å\u0001\u001a\u00030æ\u0001J\u001b\u0010ç\u0001\u001a\u00020&2\u0007\u0010è\u0001\u001a\u00020:2\t\b\u0002\u0010é\u0001\u001a\u000203J\u0010\u0010ê\u0001\u001a\u00020R2\u0007\u0010ë\u0001\u001a\u00020&J\u0007\u0010ì\u0001\u001a\u00020RJ\u0007\u0010í\u0001\u001a\u00020RJ\u0010\u0010î\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0007\u0010ï\u0001\u001a\u00020RJ\u001e\u0010ð\u0001\u001a\u00020R2\b\u0010ñ\u0001\u001a\u00030ò\u00012\u000b\b\u0002\u0010ó\u0001\u001a\u0004\u0018\u00010:J\u000f\u0010ô\u0001\u001a\u00020R2\u0006\u0010x\u001a\u000203J\"\u0010õ\u0001\u001a\u00020R2\u0007\u0010«\u0001\u001a\u00020:2\u0007\u0010ö\u0001\u001a\u00020:2\u0007\u0010÷\u0001\u001a\u00020:J\u0010\u0010ø\u0001\u001a\u00020R2\u0007\u0010¤\u0001\u001a\u00020:J\u0010\u0010ù\u0001\u001a\u00020R2\u0007\u0010ú\u0001\u001a\u000203J\t\u0010û\u0001\u001a\u0004\u0018\u00010:J\u0012\u0010ü\u0001\u001a\u0004\u0018\u00010:2\u0007\u0010ý\u0001\u001a\u00020:J!\u0010þ\u0001\u001a\u00020R2\u0007\u0010«\u0001\u001a\u00020:2\t\u0010ÿ\u0001\u001a\u0004\u0018\u00010&¢\u0006\u0003\u0010\u0080\u0002J\u0010\u0010\u0081\u0002\u001a\u00020R2\u0007\u0010ý\u0001\u001a\u00020:J\u0010\u0010\u0082\u0002\u001a\u00020R2\u0007\u0010ý\u0001\u001a\u00020:J\u0010\u0010\u0083\u0002\u001a\u00020R2\u0007\u0010ý\u0001\u001a\u00020:J\u0007\u0010\u0084\u0002\u001a\u00020RJ\u0010\u0010\u0085\u0002\u001a\u00020R2\u0007\u0010ë\u0001\u001a\u00020&J\u0007\u0010\u0086\u0002\u001a\u00020RJ\u0007\u0010\u0087\u0002\u001a\u00020RJ\u0007\u0010\u0088\u0002\u001a\u00020RJ\u0018\u0010\u0089\u0002\u001a\u00020R2\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010&¢\u0006\u0003\u0010\u008a\u0002J\u001e\u0010\u008b\u0002\u001a\u00020R2\n\b\u0002\u0010t\u001a\u0004\u0018\u00010:2\t\b\u0002\u0010Ä\u0001\u001a\u00020:J\u001a\u0010\u008c\u0002\u001a\u00020R2\b\u0010å\u0001\u001a\u00030æ\u00012\u0007\u0010Ä\u0001\u001a\u00020:J\u0007\u0010\u008d\u0002\u001a\u00020RJ\u0007\u0010\u008e\u0002\u001a\u00020RJ\u0007\u0010\u008f\u0002\u001a\u00020RJ\u0007\u0010\u0090\u0002\u001a\u00020RJ\u0011\u0010\u0091\u0002\u001a\u00020R2\b\u0010\u0092\u0002\u001a\u00030\u0093\u0002J\t\u0010\u0094\u0002\u001a\u00020RH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020)0+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020:0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010@\u001a\u00020?8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001b\u0010C\u001a\u00020D8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bE\u0010FR\u001b\u0010I\u001a\u00020J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010H\u001a\u0004\bK\u0010L¨\u0006\u0095\u0002"}, d2 = {"Lcom/universalbrowser/app/browser/BrowserViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "app", "Lcom/universalbrowser/app/UniversalBrowserApp;", "bookmarkStore", "Lcom/universalbrowser/app/data/BookmarkStore;", "historyStore", "Lcom/universalbrowser/app/data/HistoryStore;", "webAppStore", "Lcom/universalbrowser/app/data/WebAppStore;", "downloadStore", "Lcom/universalbrowser/app/data/DownloadHistoryStore;", "proxyStore", "Lcom/universalbrowser/app/data/ProxyStore;", "statsStore", "Lcom/universalbrowser/app/data/StatsStore;", "appearanceStore", "Lcom/universalbrowser/app/data/AppearanceStore;", "playlistStore", "Lcom/universalbrowser/app/data/PlaylistStore;", "musicCountStore", "Lcom/universalbrowser/app/data/MusicPlayCountStore;", "clonedAppStore", "Lcom/universalbrowser/app/data/ClonedAppStore;", "profileStore", "Lcom/universalbrowser/app/data/ProfileStore;", "vpnManager", "Lcom/universalbrowser/app/core/vpn/RabbitVpnManager;", "getVpnManager", "()Lcom/universalbrowser/app/core/vpn/RabbitVpnManager;", "managedTabs", "", "Lcom/universalbrowser/app/browser/ManagedTab;", "activeTabIndex", "", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/universalbrowser/app/browser/BrowserUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "geckoSession", "Lorg/mozilla/geckoview/GeckoSession;", "getGeckoSession", "()Lorg/mozilla/geckoview/GeckoSession;", "hasLoadedInitialPage", "", "sleepTimerJob", "Lkotlinx/coroutines/Job;", "audioTimerJob", "vpnJob", "blockedFlushJob", "pendingBlockedHosts", "", "localMediaPlayer", "Landroid/media/MediaPlayer;", "vlcEngineLazy", "Lkotlin/Lazy;", "Lcom/universalbrowser/app/media/VlcMediaPlayerEngine;", "vlcEngine", "getVlcEngine", "()Lcom/universalbrowser/app/media/VlcMediaPlayerEngine;", "ketchBridge", "Lcom/universalbrowser/app/util/KetchDownloadBridge;", "getKetchBridge", "()Lcom/universalbrowser/app/util/KetchDownloadBridge;", "ketchBridge$delegate", "Lkotlin/Lazy;", "mediaDownloadEngine", "Lcom/universalbrowser/app/util/MediaDownloadEngine;", "getMediaDownloadEngine", "()Lcom/universalbrowser/app/util/MediaDownloadEngine;", "mediaDownloadEngine$delegate", "resolveProfileContextId", "profileId", "resolveActiveProfileContextId", "pushCurrentExtensionConfig", "", "shieldEnabled", "proxyConfig", "Lcom/universalbrowser/app/data/ProxyConfig;", "fingerprintProtection", "backgroundPlayEnabled", "blockShorts", "enqueueBlockedHost", "host", "createManagedTab", "isPrivate", "initialUrl", "contextId", "cloneId", "cloneName", "themeColor", "iconUrl", "findTab", "tabId", "isActiveTab", "buildTabSummaries", "", "Lcom/universalbrowser/app/browser/TabUiSummary;", "buildCloneTabSummaries", "Lcom/universalbrowser/app/browser/CloneTabSummary;", "syncActiveTabToUi", "bumpSessionVersion", "createConfiguredSession", "privateMode", "openSession", "session", "setSuiteApp", "Lcom/universalbrowser/app/browser/SuiteApp;", "newTab", "url", "switchTab", "closeTab", "toggleShield", "enabled", "toggleHttpsOnly", "toggleFingerprintProtection", "toggleBlockScripts", "blocked", "togglePrivateMode", "updateProxyConfig", "newConfig", "autoConnectFreeProxy", "connectToFreeProxy", "node", "Lcom/universalbrowser/app/data/FreeProxyNode;", "disconnectProxy", "connectWireGuard", "confText", "setSearchEngine", "engine", "Lcom/universalbrowser/app/data/SearchEngine;", "updateAppearanceConfig", "config", "Lcom/universalbrowser/app/data/AppearanceConfig;", "clearAllBrowsingData", "openFindInPage", "updateFindInPage", "query", "findNext", "findPrevious", "closeFindInPage", "enqueueDirectDownload", "downloadCurrentYouTube", "audioOnly", "playCurrentYouTubeAdFreeInVlc", "startSleepTimer", "minutes", "loadInitialUrlIfNeeded", "intentUrl", "standalonePwa", "loadInput", "rawInput", "openWebApp", "webApp", "Lcom/universalbrowser/app/data/InstalledWebApp;", "installCurrentPageAsWebApp", "uninstallWebApp", "id", "removeDownloadRecord", "downloadId", "", "removeHistoryItem", "clearHistory", "cloneApp", "name", "useProfileLogin", "renameClonedApp", "newName", "pauseKetchDownload", "Lkotlin/Result;", "pauseKetchDownload-IoAF18A", "(I)Ljava/lang/Object;", "resumeKetchDownload", "resumeKetchDownload-IoAF18A", "cancelKetchDownload", "cancelKetchDownload-IoAF18A", "retryKetchDownload", "retryKetchDownload-IoAF18A", "deleteKetchDownload", "deleteKetchDownload-IoAF18A", "pauseMediaDownload", "resumeMediaDownload", "cancelMediaDownload", "retryMediaDownload", "removeMediaDownload", "downloadCurrentPageMedia", "kind", "Lcom/universalbrowser/app/util/RabbitMediaKind;", "downloadDetectedMedia", "title", "importPlaylistFromUrl", "rawUrl", "downloadWholePlaylist", "playlistName", "convertAndLaunchApp", "isolated", "launchClonedApp", "clone", "Lcom/universalbrowser/app/data/ClonedApp;", "removeClonedApp", "createProfile", "emoji", "switchProfile", "deleteProfile", "syncTelemetryAndWidgets", "openEmbeddedNativeApp", "returnToBrowser", "optionalUrl", "goBack", "goForward", "reloadOrStop", "goHome", "toggleDesktopMode", "toggleBookmark", "removeBookmark", "toggleBackgroundPlay", "toggleBlockShorts", "cyclePlaybackSpeed", "toggleMediaLoop", "toggleReaderMode", "toggleSplitScreen", "importCsvFromUri", "uri", "Landroid/net/Uri;", "importCsvText", "rawText", "autoPlayFirst", "playPlaylistTrack", "index", "playNextPlaylistTrack", "playPrevPlaylistTrack", "removePlaylistTrack", "clearPlaylist", "setPlaylistTargetPlatform", "platform", "Lcom/universalbrowser/app/data/SocialPlatform;", "customId", "toggleAutoAddMode", "addCustomPlatform", "domainsCsv", "searchTemplate", "removeCustomPlatform", "toggleQuickPlaylistDock", "show", "tapLikeAndAutoSort", "addCurrentVideoToSmartPlaylist", "playlistId", "createSmartPlaylist", "triggerLikes", "(Ljava/lang/String;Ljava/lang/Integer;)V", "deleteSmartPlaylist", "playSmartPlaylist", "exportSmartPlaylistCsv", "scanLocalMusic", "playLocalAudio", "togglePlayPauseLocalAudio", "playNextLocalAudio", "playPrevLocalAudio", "setAudioTickTimer", "(Ljava/lang/Integer;)V", "openVlcWorkspace", "playVlcUri", "toggleVlcPlayPause", "stopVlc", "cycleVlcSpeed", "toggleVlcLoop", "seekVlc", "percent", "", "onCleared", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BrowserViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<BrowserUiState> _uiState;
    private int activeTabIndex;
    private final UniversalBrowserApp app;
    private final AppearanceStore appearanceStore;
    private Job audioTimerJob;
    private Job blockedFlushJob;
    private final BookmarkStore bookmarkStore;
    private final ClonedAppStore clonedAppStore;
    private final DownloadHistoryStore downloadStore;
    private boolean hasLoadedInitialPage;
    private final HistoryStore historyStore;

    /* JADX INFO: renamed from: ketchBridge$delegate, reason: from kotlin metadata */
    private final Lazy ketchBridge;
    private MediaPlayer localMediaPlayer;
    private final List<ManagedTab> managedTabs;

    /* JADX INFO: renamed from: mediaDownloadEngine$delegate, reason: from kotlin metadata */
    private final Lazy mediaDownloadEngine;
    private final MusicPlayCountStore musicCountStore;
    private final List<String> pendingBlockedHosts;
    private final PlaylistStore playlistStore;
    private final ProfileStore profileStore;
    private final ProxyStore proxyStore;
    private Job sleepTimerJob;
    private final StatsStore statsStore;
    private final StateFlow<BrowserUiState> uiState;
    private final Lazy<VlcMediaPlayerEngine> vlcEngineLazy;
    private Job vpnJob;
    private final RabbitVpnManager vpnManager;
    private final WebAppStore webAppStore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrowserViewModel(Application application) throws JSONException {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        String str;
        boolean z;
        ManagedTab initialTab;
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.app = (UniversalBrowserApp) application;
        this.bookmarkStore = new BookmarkStore(application);
        this.historyStore = new HistoryStore(application);
        this.webAppStore = new WebAppStore(application);
        this.downloadStore = new DownloadHistoryStore(application);
        this.proxyStore = new ProxyStore(application);
        this.statsStore = new StatsStore(application);
        this.appearanceStore = new AppearanceStore(application);
        this.playlistStore = new PlaylistStore(application);
        this.musicCountStore = new MusicPlayCountStore(application);
        this.clonedAppStore = new ClonedAppStore(application);
        this.profileStore = new ProfileStore(application);
        this.vpnManager = new RabbitVpnManager(application);
        this.managedTabs = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(this.bookmarkStore.getAll());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List list = (List) (Result.isFailure-impl(obj) ? CollectionsKt.emptyList() : obj);
        try {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(this.historyStore.getAll());
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        List list2 = (List) (Result.isFailure-impl(obj2) ? CollectionsKt.emptyList() : obj2);
        try {
            Result.Companion companion5 = Result.Companion;
            BrowserViewModel browserViewModel = this;
            obj3 = Result.constructor-impl(browserViewModel.webAppStore.getAll(browserViewModel.profileStore.getActiveId()));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        List list3 = (List) (Result.isFailure-impl(obj3) ? CollectionsKt.emptyList() : obj3);
        try {
            Result.Companion companion7 = Result.Companion;
            obj4 = Result.constructor-impl(this.downloadStore.getAll());
        } catch (Throwable th4) {
            Result.Companion companion8 = Result.Companion;
            obj4 = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        List list4 = (List) (Result.isFailure-impl(obj4) ? CollectionsKt.emptyList() : obj4);
        try {
            Result.Companion companion9 = Result.Companion;
            obj5 = Result.constructor-impl(this.proxyStore.load());
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.Companion;
            obj5 = Result.constructor-impl(ResultKt.createFailure(th5));
        }
        ProxyConfig proxyConfig = (ProxyConfig) (Result.isFailure-impl(obj5) ? new ProxyConfig(false, null, null, 0, null, null, null, 127, null) : obj5);
        try {
            Result.Companion companion11 = Result.Companion;
            obj6 = Result.constructor-impl(this.statsStore.loadStats());
        } catch (Throwable th6) {
            Result.Companion companion12 = Result.Companion;
            obj6 = Result.constructor-impl(ResultKt.createFailure(th6));
        }
        PrivacyStats privacyStats = (PrivacyStats) (Result.isFailure-impl(obj6) ? new PrivacyStats(0L, 0L, 3, null) : obj6);
        try {
            Result.Companion companion13 = Result.Companion;
            obj7 = Result.constructor-impl(this.statsStore.getSearchEngine());
        } catch (Throwable th7) {
            Result.Companion companion14 = Result.Companion;
            obj7 = Result.constructor-impl(ResultKt.createFailure(th7));
        }
        SearchEngine searchEngine = (SearchEngine) (Result.isFailure-impl(obj7) ? SearchEngine.GOOGLE : obj7);
        try {
            Result.Companion companion15 = Result.Companion;
            obj8 = Result.constructor-impl(Boolean.valueOf(this.statsStore.getFingerprintProtection()));
        } catch (Throwable th8) {
            Result.Companion companion16 = Result.Companion;
            obj8 = Result.constructor-impl(ResultKt.createFailure(th8));
        }
        boolean zBooleanValue = ((Boolean) (Result.isFailure-impl(obj8) ? true : obj8)).booleanValue();
        try {
            Result.Companion companion17 = Result.Companion;
            obj9 = Result.constructor-impl(this.appearanceStore.load());
        } catch (Throwable th9) {
            Result.Companion companion18 = Result.Companion;
            obj9 = Result.constructor-impl(ResultKt.createFailure(th9));
        }
        AppearanceConfig appearanceConfig = (AppearanceConfig) (Result.isFailure-impl(obj9) ? new AppearanceConfig(null, null, null, false, false, false, false, false, false, 511, null) : obj9);
        try {
            Result.Companion companion19 = Result.Companion;
            obj10 = Result.constructor-impl(this.playlistStore.loadTracks());
        } catch (Throwable th10) {
            Result.Companion companion20 = Result.Companion;
            obj10 = Result.constructor-impl(ResultKt.createFailure(th10));
        }
        List list5 = (List) (Result.isFailure-impl(obj10) ? CollectionsKt.emptyList() : obj10);
        try {
            Result.Companion companion21 = Result.Companion;
            obj11 = Result.constructor-impl(this.playlistStore.loadCustomPlatforms());
        } catch (Throwable th11) {
            Result.Companion companion22 = Result.Companion;
            obj11 = Result.constructor-impl(ResultKt.createFailure(th11));
        }
        List list6 = (List) (Result.isFailure-impl(obj11) ? CollectionsKt.emptyList() : obj11);
        try {
            Result.Companion companion23 = Result.Companion;
            obj12 = Result.constructor-impl(this.playlistStore.getTargetPlatform());
        } catch (Throwable th12) {
            Result.Companion companion24 = Result.Companion;
            obj12 = Result.constructor-impl(ResultKt.createFailure(th12));
        }
        SocialPlatform socialPlatform = (SocialPlatform) (Result.isFailure-impl(obj12) ? SocialPlatform.AUTO : obj12);
        try {
            Result.Companion companion25 = Result.Companion;
            obj13 = Result.constructor-impl(Boolean.valueOf(this.playlistStore.getAutoAddMode()));
        } catch (Throwable th13) {
            Result.Companion companion26 = Result.Companion;
            obj13 = Result.constructor-impl(ResultKt.createFailure(th13));
        }
        boolean zBooleanValue2 = ((Boolean) (Result.isFailure-impl(obj13) ? true : obj13)).booleanValue();
        try {
            Result.Companion companion27 = Result.Companion;
            obj14 = Result.constructor-impl(this.playlistStore.loadSmartPlaylists());
        } catch (Throwable th14) {
            Result.Companion companion28 = Result.Companion;
            obj14 = Result.constructor-impl(ResultKt.createFailure(th14));
        }
        List list7 = (List) (Result.isFailure-impl(obj14) ? CollectionsKt.emptyList() : obj14);
        try {
            Result.Companion companion29 = Result.Companion;
            obj15 = Result.constructor-impl(this.musicCountStore.getAll());
        } catch (Throwable th15) {
            Result.Companion companion30 = Result.Companion;
            obj15 = Result.constructor-impl(ResultKt.createFailure(th15));
        }
        Map map = (Map) (Result.isFailure-impl(obj15) ? MapsKt.emptyMap() : obj15);
        try {
            Result.Companion companion31 = Result.Companion;
            BrowserViewModel browserViewModel2 = this;
            obj16 = Result.constructor-impl(browserViewModel2.clonedAppStore.getAll(browserViewModel2.profileStore.getActiveId()));
        } catch (Throwable th16) {
            Result.Companion companion32 = Result.Companion;
            obj16 = Result.constructor-impl(ResultKt.createFailure(th16));
        }
        List list8 = (List) (Result.isFailure-impl(obj16) ? CollectionsKt.emptyList() : obj16);
        try {
            Result.Companion companion33 = Result.Companion;
            obj17 = Result.constructor-impl(this.profileStore.getAll());
        } catch (Throwable th17) {
            Result.Companion companion34 = Result.Companion;
            obj17 = Result.constructor-impl(ResultKt.createFailure(th17));
        }
        List list9 = (List) (Result.isFailure-impl(obj17) ? CollectionsKt.emptyList() : obj17);
        try {
            Result.Companion companion35 = Result.Companion;
            str = Result.constructor-impl(this.profileStore.getActiveId());
        } catch (Throwable th18) {
            Result.Companion companion36 = Result.Companion;
            str = Result.constructor-impl(ResultKt.createFailure(th18));
        }
        this._uiState = StateFlowKt.MutableStateFlow(new BrowserUiState(null, null, 0, false, false, false, false, false, false, null, false, false, zBooleanValue, false, false, proxyConfig, 0, null, privacyStats, searchEngine, false, list, false, list2, list3, list4, null, null, null, 0, null, null, null, 0, null, appearanceConfig, null, list5, list6, socialPlatform, null, null, zBooleanValue2, list7, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, map, list8, null, list9, (String) (Result.isFailure-impl(str) ? "profile_main" : str), null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -61640705, -1811942633, 8191, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.pendingBlockedHosts = new ArrayList();
        this.vlcEngineLazy = LazyKt.lazy(new Function0() { // from class: com.universalbrowser.app.browser.BrowserViewModel$$ExternalSyntheticLambda0
            public final Object invoke() {
                return BrowserViewModel.vlcEngineLazy$lambda$0(this.f$0);
            }
        });
        this.ketchBridge = LazyKt.lazy(new Function0() { // from class: com.universalbrowser.app.browser.BrowserViewModel$$ExternalSyntheticLambda1
            public final Object invoke() {
                return BrowserViewModel.ketchBridge_delegate$lambda$0(this.f$0);
            }
        });
        this.mediaDownloadEngine = LazyKt.lazy(new Function0() { // from class: com.universalbrowser.app.browser.BrowserViewModel$$ExternalSyntheticLambda2
            public final Object invoke() {
                return BrowserViewModel.mediaDownloadEngine_delegate$lambda$0(this.f$0);
            }
        });
        GeckoSession backgroundPlayingSession = this.app.getBackgroundPlayingSession();
        if (backgroundPlayingSession != null) {
            this.app.setBackgroundPlayingSession(null);
        } else {
            backgroundPlayingSession = null;
        }
        GeckoSession resumedSession = backgroundPlayingSession;
        String activeProfId = ((BrowserUiState) this._uiState.getValue()).getActiveProfileId();
        String activeProfCtx = resolveActiveProfileContextId();
        if (resumedSession == null || !resumedSession.isOpen()) {
            z = true;
            initialTab = createManagedTab$default(this, false, "universal://home", activeProfId, activeProfCtx, null, null, null, null, 240, null);
        } else {
            this.hasLoadedInitialPage = true;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            boolean usePrivateMode = resumedSession.getSettings().getUsePrivateMode();
            String contextId = resumedSession.getSettings().getContextId();
            initialTab = new ManagedTab(string, usePrivateMode, activeProfId, contextId == null ? activeProfCtx : contextId, "https://", MediaSessionBridge.INSTANCE.getCurrentTitle(), 0, false, false, false, false, 0, false, false, null, null, null, null, resumedSession, 262080, null);
            z = true;
        }
        this.managedTabs.add(initialTab);
        this.activeTabIndex = 0;
        syncActiveTabToUi(z);
        pushCurrentExtensionConfig$default(this, false, null, false, false, false, 31, null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass5(null), 3, (Object) null);
    }

    public final RabbitVpnManager getVpnManager() {
        return this.vpnManager;
    }

    public final StateFlow<BrowserUiState> getUiState() {
        return this.uiState;
    }

    public final GeckoSession getGeckoSession() {
        return this.managedTabs.get(this.activeTabIndex).getSession();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VlcMediaPlayerEngine vlcEngineLazy$lambda$0(BrowserViewModel this$0) {
        return new VlcMediaPlayerEngine(this$0.app, null, null, 6, null);
    }

    public final VlcMediaPlayerEngine getVlcEngine() {
        return (VlcMediaPlayerEngine) this.vlcEngineLazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KetchDownloadBridge ketchBridge_delegate$lambda$0(BrowserViewModel this$0) {
        return new KetchDownloadBridge(this$0.app);
    }

    public final KetchDownloadBridge getKetchBridge() {
        return (KetchDownloadBridge) this.ketchBridge.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaDownloadEngine mediaDownloadEngine_delegate$lambda$0(BrowserViewModel this$0) {
        return new MediaDownloadEngine(this$0.app);
    }

    public final MediaDownloadEngine getMediaDownloadEngine() {
        return (MediaDownloadEngine) this.mediaDownloadEngine.getValue();
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$1", f = "BrowserViewModel.kt", i = {}, l = {346}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<WireGuardStatus> status = BrowserViewModel.this.getVpnManager().getStatus();
                    final BrowserViewModel browserViewModel = BrowserViewModel.this;
                    this.label = 1;
                    if (status.collect(new FlowCollector() { // from class: com.universalbrowser.app.browser.BrowserViewModel.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((WireGuardStatus) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(WireGuardStatus wg, Continuation<? super Unit> continuation) {
                            Object value;
                            MutableStateFlow mutableStateFlow = browserViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                            } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, wg, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 8183, null)));
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$2", f = "BrowserViewModel.kt", i = {0, 0, 0}, l = {353}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-BrowserViewModel$2$1\\1\\352\\0"}, nl = {357}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = BrowserViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        final BrowserViewModel browserViewModel = BrowserViewModel.this;
                        Result.Companion companion = Result.Companion;
                        StateFlow<List<LiveDownloadTask>> tasks = browserViewModel.getKetchBridge().getTasks();
                        FlowCollector flowCollector = new FlowCollector() { // from class: com.universalbrowser.app.browser.BrowserViewModel$2$1$1
                            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                                return emit((List<LiveDownloadTask>) value, (Continuation<? super Unit>) $completion);
                            }

                            public final Object emit(List<LiveDownloadTask> list, Continuation<? super Unit> continuation) {
                                Object value;
                                MutableStateFlow mutableStateFlow = browserViewModel._uiState;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, list, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -67108865, -1, 8191, null)));
                                return Unit.INSTANCE;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.I$0 = 0;
                        this.label = 1;
                        if (tasks.collect(flowCollector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        int i = this.I$0;
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$3", f = "BrowserViewModel.kt", i = {0, 0, 0}, l = {361}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240\\1", "$i$a$-runCatching-BrowserViewModel$3$1\\1\\360\\0"}, nl = {365}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = BrowserViewModel.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        final BrowserViewModel browserViewModel = BrowserViewModel.this;
                        Result.Companion companion = Result.Companion;
                        StateFlow<List<MediaDownloadTask>> tasks = browserViewModel.getMediaDownloadEngine().getTasks();
                        FlowCollector flowCollector = new FlowCollector() { // from class: com.universalbrowser.app.browser.BrowserViewModel$3$1$1
                            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                                return emit((List<MediaDownloadTask>) value, (Continuation<? super Unit>) $completion);
                            }

                            public final Object emit(List<MediaDownloadTask> list, Continuation<? super Unit> continuation) {
                                Object value;
                                MutableStateFlow mutableStateFlow = browserViewModel._uiState;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, list, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 8190, null)));
                                return Unit.INSTANCE;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.I$0 = 0;
                        this.label = 1;
                        if (tasks.collect(flowCollector, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        int i = this.I$0;
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$4, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$4", f = "BrowserViewModel.kt", i = {}, l = {368}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new AnonymousClass4(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    SharedFlow<DetectedMediaItem> detectedMediaEvents = BrowserViewModel.this.app.getDetectedMediaEvents();
                    final BrowserViewModel browserViewModel = BrowserViewModel.this;
                    this.label = 1;
                    if (detectedMediaEvents.collect(new FlowCollector() { // from class: com.universalbrowser.app.browser.BrowserViewModel.4.1
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((DetectedMediaItem) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(DetectedMediaItem mediaItem, Continuation<? super Unit> continuation) {
                            Object value;
                            BrowserUiState browserUiState;
                            List listListOf;
                            Collection arrayList;
                            MutableStateFlow mutableStateFlow = browserViewModel._uiState;
                            do {
                                value = mutableStateFlow.getValue();
                                browserUiState = (BrowserUiState) value;
                                listListOf = CollectionsKt.listOf(mediaItem);
                                Iterable detectedMedia = browserUiState.getDetectedMedia();
                                arrayList = new ArrayList();
                                for (Object obj : detectedMedia) {
                                    if (!Intrinsics.areEqual(((DetectedMediaItem) obj).getUrl(), mediaItem.getUrl())) {
                                        arrayList.add(obj);
                                    }
                                }
                            } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, CollectionsKt.take(CollectionsKt.plus(listListOf, (List) arrayList), 15), null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -17, 8191, null)));
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$5, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$5", f = "BrowserViewModel.kt", i = {}, l = {377}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new AnonymousClass5(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    SharedFlow<String> blockedEvents = BrowserViewModel.this.app.getBlockedEvents();
                    final BrowserViewModel browserViewModel = BrowserViewModel.this;
                    this.label = 1;
                    if (blockedEvents.collect(new FlowCollector() { // from class: com.universalbrowser.app.browser.BrowserViewModel.5.1
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((String) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(String host, Continuation<? super Unit> continuation) {
                            browserViewModel.enqueueBlockedHost(host);
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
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
    }

    private final String resolveProfileContextId(String profileId) {
        Object next;
        String contextId;
        Iterator it = ((BrowserUiState) this._uiState.getValue()).getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((BrowserProfile) next).getId(), profileId));
        BrowserProfile prof = (BrowserProfile) next;
        ProfileSessionFactory profileSessionFactory = ProfileSessionFactory.INSTANCE;
        if (prof == null || (contextId = prof.getContextId()) == null) {
            contextId = profileId;
        }
        return profileSessionFactory.normalizeProfileId(contextId);
    }

    private final String resolveActiveProfileContextId() {
        return resolveProfileContextId(((BrowserUiState) this._uiState.getValue()).getActiveProfileId());
    }

    static /* synthetic */ void pushCurrentExtensionConfig$default(BrowserViewModel browserViewModel, boolean z, ProxyConfig proxyConfig, boolean z2, boolean z3, boolean z4, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            z = ((BrowserUiState) browserViewModel._uiState.getValue()).getShieldEnabled();
        }
        if ((i & 2) != 0) {
            proxyConfig = ((BrowserUiState) browserViewModel._uiState.getValue()).getProxyConfig();
        }
        if ((i & 4) != 0) {
            z2 = ((BrowserUiState) browserViewModel._uiState.getValue()).getFingerprintProtection();
        }
        if ((i & 8) != 0) {
            z3 = ((BrowserUiState) browserViewModel._uiState.getValue()).getAppearanceConfig().getBackgroundPlayEnabled();
        }
        browserViewModel.pushCurrentExtensionConfig(z, proxyConfig, z2, z3, (i & 16) != 0 ? ((BrowserUiState) browserViewModel._uiState.getValue()).getAppearanceConfig().getBlockShorts() : z4);
    }

    private final void pushCurrentExtensionConfig(boolean shieldEnabled, ProxyConfig proxyConfig, boolean fingerprintProtection, boolean backgroundPlayEnabled, boolean blockShorts) throws JSONException {
        this.app.pushExtensionConfig(shieldEnabled, proxyConfig, fingerprintProtection, backgroundPlayEnabled, blockShorts);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueueBlockedHost(String host) {
        synchronized (this.pendingBlockedHosts) {
            this.pendingBlockedHosts.add(host);
        }
        Job job = this.blockedFlushJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (!z) {
            this.blockedFlushJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00092(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$enqueueBlockedHost$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$enqueueBlockedHost$2", f = "BrowserViewModel.kt", i = {1, 1}, l = {413, 422}, m = "invokeSuspend", n = {"batch", "tab"}, nl = {414, 425}, s = {"L$0", "L$1"}, v = 2)
    static final class C00092 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C00092(Continuation<? super C00092> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new C00092(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0042  */
        /* JADX WARN: Code duplicated, block: B:26:0x00a3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00a4  */
        public final Object invokeSuspend(Object $result) {
            List list;
            BrowserViewModel browserViewModel;
            List batch;
            ManagedTab tab;
            Object objWithContext;
            ManagedTab tab2;
            List batch2;
            PrivacyStats updatedStats;
            MutableStateFlow mutableStateFlow;
            Object value;
            BrowserUiState browserUiState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (DelayKt.delay(250L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = BrowserViewModel.this.pendingBlockedHosts;
                    browserViewModel = BrowserViewModel.this;
                    synchronized (list) {
                        batch = CollectionsKt.toList(browserViewModel.pendingBlockedHosts);
                        browserViewModel.pendingBlockedHosts.clear();
                    }
                    if (batch.isEmpty() && (tab = (ManagedTab) CollectionsKt.getOrNull(BrowserViewModel.this.managedTabs, BrowserViewModel.this.activeTabIndex)) != null) {
                        tab.setBlockedCount(tab.getBlockedCount() + batch.size());
                        this.L$0 = batch;
                        this.L$1 = tab;
                        this.label = 2;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BrowserViewModel$enqueueBlockedHost$2$updatedStats$1(BrowserViewModel.this, batch, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tab2 = tab;
                        batch2 = batch;
                        updatedStats = (PrivacyStats) objWithContext;
                        mutableStateFlow = BrowserViewModel.this._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                            browserUiState = (BrowserUiState) value;
                        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, tab2.getBlockedCount(), CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.plus(CollectionsKt.asReversed(batch2), browserUiState.getRecentBlockedHosts())), 12), updatedStats, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -458753, -1, 8191, null)));
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    list = BrowserViewModel.this.pendingBlockedHosts;
                    browserViewModel = BrowserViewModel.this;
                    synchronized (list) {
                        batch = CollectionsKt.toList(browserViewModel.pendingBlockedHosts);
                        browserViewModel.pendingBlockedHosts.clear();
                        if (batch.isEmpty()) {
                            return Unit.INSTANCE;
                        }
                        tab.setBlockedCount(tab.getBlockedCount() + batch.size());
                        this.L$0 = batch;
                        this.L$1 = tab;
                        this.label = 2;
                        objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BrowserViewModel$enqueueBlockedHost$2$updatedStats$1(BrowserViewModel.this, batch, null), (Continuation) this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        tab2 = tab;
                        batch2 = batch;
                        updatedStats = (PrivacyStats) objWithContext;
                        mutableStateFlow = BrowserViewModel.this._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                            browserUiState = (BrowserUiState) value;
                        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, tab2.getBlockedCount(), CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.plus(CollectionsKt.asReversed(batch2), browserUiState.getRecentBlockedHosts())), 12), updatedStats, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -458753, -1, 8191, null)));
                        return Unit.INSTANCE;
                    }
                case 2:
                    tab2 = (ManagedTab) this.L$1;
                    List batch3 = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    batch2 = batch3;
                    updatedStats = (PrivacyStats) objWithContext;
                    mutableStateFlow = BrowserViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        browserUiState = (BrowserUiState) value;
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, tab2.getBlockedCount(), CollectionsKt.take(CollectionsKt.distinct(CollectionsKt.plus(CollectionsKt.asReversed(batch2), browserUiState.getRecentBlockedHosts())), 12), updatedStats, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -458753, -1, 8191, null)));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    static /* synthetic */ ManagedTab createManagedTab$default(BrowserViewModel browserViewModel, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        return browserViewModel.createManagedTab(z, (i & 2) != 0 ? "universal://home" : str, (i & 4) != 0 ? ((BrowserUiState) browserViewModel._uiState.getValue()).getActiveProfileId() : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    private final ManagedTab createManagedTab(boolean isPrivate, String initialUrl, String profileId, String contextId, String cloneId, String cloneName, String themeColor, String iconUrl) {
        String str;
        String effectiveContext;
        String strResolveProfileContextId;
        String strDisplayHost;
        String tabId = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(tabId, "toString(...)");
        if (!isPrivate) {
            if (contextId == null) {
                str = profileId;
                strResolveProfileContextId = resolveProfileContextId(str);
            } else {
                str = profileId;
                effectiveContext = contextId;
            }
            GeckoSession session = createConfiguredSession(tabId, isPrivate, effectiveContext);
            openSession(session);
            if (cloneName == null) {
                strDisplayHost = cloneName;
            } else if (UrlUtils.INSTANCE.isHomeUrl(initialUrl)) {
                strDisplayHost = "New Tab";
            } else {
                strDisplayHost = UrlUtils.INSTANCE.displayHost(initialUrl);
            }
            return new ManagedTab(tabId, isPrivate, str, effectiveContext, initialUrl, strDisplayHost, 0, false, false, false, false, 0, false, false, cloneId, cloneName, themeColor, iconUrl, session, 16320, null);
        }
        strResolveProfileContextId = null;
        str = profileId;
        effectiveContext = strResolveProfileContextId;
        GeckoSession session2 = createConfiguredSession(tabId, isPrivate, effectiveContext);
        openSession(session2);
        if (cloneName == null) {
            strDisplayHost = cloneName;
        } else if (UrlUtils.INSTANCE.isHomeUrl(initialUrl)) {
            strDisplayHost = "New Tab";
        } else {
            strDisplayHost = UrlUtils.INSTANCE.displayHost(initialUrl);
        }
        return new ManagedTab(tabId, isPrivate, str, effectiveContext, initialUrl, strDisplayHost, 0, false, false, false, false, 0, false, false, cloneId, cloneName, themeColor, iconUrl, session2, 16320, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ManagedTab findTab(String tabId) {
        Object next;
        Iterator it = this.managedTabs.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((ManagedTab) next).getId(), tabId)) {
                return (ManagedTab) next;
            }
        }
        next = null;
        return (ManagedTab) next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isActiveTab(String tabId) {
        ManagedTab managedTab = (ManagedTab) CollectionsKt.getOrNull(this.managedTabs, this.activeTabIndex);
        return Intrinsics.areEqual(managedTab != null ? managedTab.getId() : null, tabId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<TabUiSummary> buildTabSummaries() {
        Iterable<ManagedTab> iterable = this.managedTabs;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (ManagedTab managedTab : iterable) {
            String id = managedTab.getId();
            String cloneName = managedTab.getCloneName();
            if (cloneName == null) {
                cloneName = managedTab.getTitle();
            }
            arrayList.add(new TabUiSummary(id, cloneName, managedTab.getUrl(), managedTab.getIsPrivate(), managedTab.getIsLoading(), managedTab.getBlockedCount(), managedTab.getCloneId()));
        }
        return (List) arrayList;
    }

    private final List<CloneTabSummary> buildCloneTabSummaries() {
        CloneTabSummary cloneTabSummary;
        ManagedTab managedTab = (ManagedTab) CollectionsKt.getOrNull(this.managedTabs, this.activeTabIndex);
        String activeId = managedTab != null ? managedTab.getId() : null;
        Iterable<ManagedTab> iterable = this.managedTabs;
        Collection arrayList = new ArrayList();
        for (ManagedTab managedTab2 : iterable) {
            String cloneId = managedTab2.getCloneId();
            if (cloneId == null) {
                cloneTabSummary = null;
            } else {
                String id = managedTab2.getId();
                String cloneName = managedTab2.getCloneName();
                if (cloneName == null) {
                    cloneName = managedTab2.getTitle();
                }
                String str = cloneName;
                String themeColor = managedTab2.getThemeColor();
                if (themeColor == null) {
                    themeColor = "#38BDF8";
                }
                String str2 = themeColor;
                String iconUrl = managedTab2.getIconUrl();
                if (iconUrl == null) {
                    iconUrl = "";
                }
                cloneTabSummary = new CloneTabSummary(id, cloneId, str, str2, iconUrl, Intrinsics.areEqual(managedTab2.getId(), activeId));
            }
            if (cloneTabSummary != null) {
                arrayList.add(cloneTabSummary);
            }
        }
        return (List) arrayList;
    }

    static /* synthetic */ void syncActiveTabToUi$default(BrowserViewModel browserViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        browserViewModel.syncActiveTabToUi(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncActiveTabToUi(boolean bumpSessionVersion) {
        Object value;
        BrowserUiState browserUiState;
        String url;
        String title;
        int progress;
        boolean isLoading;
        boolean canGoBack;
        boolean canGoForward;
        boolean isSecure;
        boolean isPrivate;
        int blockedCount;
        boolean desktopMode;
        boolean scriptsBlocked;
        boolean zIsBookmarked;
        List<TabUiSummary> listBuildTabSummaries;
        List<CloneTabSummary> listBuildCloneTabSummaries;
        String str;
        String id;
        int sessionVersion;
        ManagedTab tab = this.managedTabs.get(this.activeTabIndex);
        int i = 0;
        for (Object obj : this.managedTabs) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ManagedTab managedTab = (ManagedTab) obj;
            int i3 = i;
            try {
                Result.Companion companion = Result.Companion;
                managedTab.getSession().setActive(i3 == this.activeTabIndex);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            i = i2;
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
            url = tab.getUrl();
            title = tab.getTitle();
            progress = tab.getProgress();
            isLoading = tab.getIsLoading();
            canGoBack = tab.getCanGoBack();
            canGoForward = tab.getCanGoForward();
            isSecure = tab.getIsSecure();
            isPrivate = tab.getIsPrivate();
            blockedCount = tab.getBlockedCount();
            desktopMode = tab.getDesktopMode();
            scriptsBlocked = tab.getScriptsBlocked();
            zIsBookmarked = this.bookmarkStore.isBookmarked(tab.getUrl());
            listBuildTabSummaries = buildTabSummaries();
            listBuildCloneTabSummaries = buildCloneTabSummaries();
            String themeColor = tab.getThemeColor();
            if (themeColor == null) {
                themeColor = "#38BDF8";
            }
            str = themeColor;
            id = tab.getId();
            sessionVersion = browserUiState.getSessionVersion();
            if (bumpSessionVersion) {
                sessionVersion++;
            }
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, url, title, progress, isLoading, canGoBack, canGoForward, isSecure, false, false, null, false, false, false, scriptsBlocked, isPrivate, null, blockedCount, null, null, null, desktopMode, null, zIsBookmarked, null, null, null, null, listBuildTabSummaries, id, sessionVersion, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, listBuildCloneTabSummaries, null, null, str, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -944857216, 1879048191, 8191, null)));
    }

    static /* synthetic */ GeckoSession createConfiguredSession$default(BrowserViewModel browserViewModel, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return browserViewModel.createConfiguredSession(str, z, str2);
    }

    private final GeckoSession createConfiguredSession(final String tabId, boolean privateMode, String contextId) {
        GeckoSessionSettings settings = ProfileSessionFactory.buildSessionSettings$default(ProfileSessionFactory.INSTANCE, contextId == null ? "profile_main" : contextId, null, privateMode, !((BrowserUiState) this._uiState.getValue()).getAppearanceConfig().getBackgroundPlayEnabled(), ((BrowserUiState) this._uiState.getValue()).getShieldEnabled(), 2, null);
        GeckoSession geckoSession = new GeckoSession(settings);
        geckoSession.setNavigationDelegate(new GeckoSession.NavigationDelegate() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$1
            public /* bridge */ /* synthetic */ void onLocationChange(GeckoSession p0, String p1, List p2, Boolean p3) {
                onLocationChange(p0, p1, (List<GeckoSession.PermissionDelegate.ContentPermission>) p2, p3.booleanValue());
            }

            public void onLocationChange(GeckoSession session, String url, List<GeckoSession.PermissionDelegate.ContentPermission> perms, boolean hasUserGesture) {
                ManagedTab tab;
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(perms, "perms");
                if (url == null || (tab = this.this$0.findTab(tabId)) == null) {
                    return;
                }
                if (Intrinsics.areEqual(url, "about:blank") && UrlUtils.INSTANCE.isHomeUrl(tab.getUrl())) {
                    return;
                }
                tab.setUrl(url);
                tab.setBlockedCount(0);
                if (!this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    BrowserViewModel browserViewModel = this.this$0;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, browserViewModel.buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -134217729, -1, 8191, null)));
                    return;
                }
                MutableStateFlow mutableStateFlow2 = this.this$0._uiState;
                BrowserViewModel browserViewModel2 = this.this$0;
                while (true) {
                    Object value2 = mutableStateFlow2.getValue();
                    MutableStateFlow mutableStateFlow3 = mutableStateFlow2;
                    BrowserViewModel browserViewModel3 = browserViewModel2;
                    ManagedTab tab2 = tab;
                    if (mutableStateFlow3.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, url, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, CollectionsKt.emptyList(), null, null, false, null, browserViewModel2.bookmarkStore.isBookmarked(url), null, null, null, null, browserViewModel2.buildTabSummaries(), null, 0, null, null, null, 0, null, null, CollectionsKt.emptyList(), null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -138608642, -69649, 8191, null))) {
                        return;
                    }
                    mutableStateFlow2 = mutableStateFlow3;
                    browserViewModel2 = browserViewModel3;
                    tab = tab2;
                }
            }

            public void onCanGoBack(GeckoSession session, boolean canGoBack) {
                Intrinsics.checkNotNullParameter(session, "session");
                ManagedTab tab = this.this$0.findTab(tabId);
                if (tab == null) {
                    return;
                }
                boolean z = canGoBack;
                tab.setCanGoBack(z);
                if (this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        MutableStateFlow mutableStateFlow2 = mutableStateFlow;
                        ManagedTab tab2 = tab;
                        if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, z, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -17, -1, 8191, null))) {
                            return;
                        }
                        z = canGoBack;
                        mutableStateFlow = mutableStateFlow2;
                        tab = tab2;
                    }
                }
            }

            public void onCanGoForward(GeckoSession session, boolean canGoForward) {
                Intrinsics.checkNotNullParameter(session, "session");
                ManagedTab tab = this.this$0.findTab(tabId);
                if (tab == null) {
                    return;
                }
                boolean z = canGoForward;
                tab.setCanGoForward(z);
                if (this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        MutableStateFlow mutableStateFlow2 = mutableStateFlow;
                        ManagedTab tab2 = tab;
                        if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, z, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -33, -1, 8191, null))) {
                            return;
                        }
                        z = canGoForward;
                        mutableStateFlow = mutableStateFlow2;
                        tab = tab2;
                    }
                }
            }

            public GeckoResult<GeckoSession> onNewSession(GeckoSession session, String uri) {
                String activeProfileId;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(uri, "uri");
                ManagedTab parentTab = this.this$0.findTab(tabId);
                boolean parentPrivate = parentTab != null ? parentTab.getIsPrivate() : false;
                BrowserViewModel browserViewModel = this.this$0;
                if (parentTab == null || (activeProfileId = parentTab.getProfileId()) == null) {
                    activeProfileId = ((BrowserUiState) this.this$0._uiState.getValue()).getActiveProfileId();
                }
                String str = activeProfileId;
                String contextId2 = null;
                if (!parentPrivate && parentTab != null) {
                    contextId2 = parentTab.getContextId();
                }
                ManagedTab created = BrowserViewModel.createManagedTab$default(browserViewModel, parentPrivate, uri, str, contextId2, null, null, null, null, 240, null);
                this.this$0.managedTabs.add(created);
                this.this$0.activeTabIndex = CollectionsKt.getLastIndex(this.this$0.managedTabs);
                this.this$0.syncActiveTabToUi(true);
                GeckoResult<GeckoSession> geckoResultFromValue = GeckoResult.fromValue(created.getSession());
                Intrinsics.checkNotNullExpressionValue(geckoResultFromValue, "fromValue(...)");
                return geckoResultFromValue;
            }
        });
        geckoSession.setProgressDelegate(new GeckoSession.ProgressDelegate() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$2
            public void onPageStart(GeckoSession session, String url) {
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(url, "url");
                ManagedTab tab = this.this$0.findTab(tabId);
                if (tab == null) {
                    return;
                }
                if (Intrinsics.areEqual(url, "about:blank") && UrlUtils.INSTANCE.isHomeUrl(tab.getUrl())) {
                    return;
                }
                tab.setLoading(true);
                tab.setProgress(12);
                if (this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    BrowserViewModel browserViewModel = this.this$0;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 12, true, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, browserViewModel.buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -134217741, -1, 8191, null)));
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void onProgressChange(GeckoSession session, int progress) {
                int i = progress;
                Intrinsics.checkNotNullParameter(session, "session");
                ManagedTab managedTabFindTab = this.this$0.findTab(tabId);
                if (managedTabFindTab == null) {
                    return;
                }
                managedTabFindTab.setProgress(i);
                int i2 = 100;
                int i3 = 1;
                managedTabFindTab.setLoading(1 <= i && i < 100);
                if (this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        ManagedTab managedTab = managedTabFindTab;
                        BrowserUiState browserUiState = (BrowserUiState) value;
                        boolean z = (i3 > i || i >= i2) ? 0 : i3;
                        int i4 = i2;
                        MutableStateFlow mutableStateFlow2 = mutableStateFlow;
                        boolean z2 = i3 == true ? 1 : 0;
                        if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, i, z, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -13, -1, 8191, null))) {
                            return;
                        }
                        i = progress;
                        mutableStateFlow = mutableStateFlow2;
                        managedTabFindTab = managedTab;
                        i3 = z2 ? 1 : 0;
                        i2 = i4;
                    }
                }
            }

            public void onPageStop(GeckoSession session, boolean success) {
                Object value;
                Object value2;
                Intrinsics.checkNotNullParameter(session, "session");
                ManagedTab tab = this.this$0.findTab(tabId);
                if (tab == null) {
                    return;
                }
                tab.setLoading(false);
                tab.setProgress(100);
                if (!tab.getIsPrivate() && !UrlUtils.INSTANCE.isHomeUrl(tab.getUrl())) {
                    String titleSnap = tab.getTitle();
                    String urlSnap = tab.getUrl();
                    BuildersKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), Dispatchers.getIO(), (CoroutineStart) null, new BrowserViewModel$createConfiguredSession$1$2$onPageStop$1(this.this$0, titleSnap, urlSnap, null), 2, (Object) null);
                }
                if (this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    BrowserViewModel browserViewModel = this.this$0;
                    do {
                        value2 = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 100, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, browserViewModel.buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -134217741, -1, 8191, null)));
                    return;
                }
                MutableStateFlow mutableStateFlow2 = this.this$0._uiState;
                BrowserViewModel browserViewModel2 = this.this$0;
                do {
                    value = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, browserViewModel2.buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -134217729, -1, 8191, null)));
            }

            public void onSecurityChange(GeckoSession session, GeckoSession.ProgressDelegate.SecurityInformation securityInfo) {
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(securityInfo, "securityInfo");
                ManagedTab tab = this.this$0.findTab(tabId);
                if (tab == null) {
                    return;
                }
                tab.setSecure(securityInfo.isSecure);
                if (this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, securityInfo.isSecure, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -65, -1, 8191, null)));
                }
            }
        });
        geckoSession.setContentDelegate(new GeckoSession.ContentDelegate() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$3
            public void onTitleChange(GeckoSession session, String title) {
                Object value;
                String str = title;
                Intrinsics.checkNotNullParameter(session, "session");
                ManagedTab tab = this.this$0.findTab(tabId);
                if (tab == null) {
                    return;
                }
                String str2 = str;
                if (!(str2 == null || StringsKt.isBlank(str2)) && !UrlUtils.INSTANCE.isHomeUrl(tab.getUrl())) {
                    tab.setTitle(str);
                    if (!tab.getIsPrivate()) {
                        String urlSnap = tab.getUrl();
                        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), Dispatchers.getIO(), (CoroutineStart) null, new BrowserViewModel$createConfiguredSession$1$3$onTitleChange$1(this.this$0, str, urlSnap, null), 2, (Object) null);
                    }
                    if (this.this$0.isActiveTab(tabId)) {
                        MutableStateFlow mutableStateFlow = this.this$0._uiState;
                        BrowserViewModel browserViewModel = this.this$0;
                        while (true) {
                            Object value2 = mutableStateFlow.getValue();
                            ManagedTab tab2 = tab;
                            MutableStateFlow mutableStateFlow2 = mutableStateFlow;
                            BrowserViewModel browserViewModel2 = browserViewModel;
                            if (mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, str, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, browserViewModel.buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -134217731, -1, 8191, null))) {
                                return;
                            }
                            str = title;
                            mutableStateFlow = mutableStateFlow2;
                            browserViewModel = browserViewModel2;
                            tab = tab2;
                        }
                    } else {
                        MutableStateFlow mutableStateFlow3 = this.this$0._uiState;
                        BrowserViewModel browserViewModel3 = this.this$0;
                        do {
                            value = mutableStateFlow3.getValue();
                        } while (!mutableStateFlow3.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, browserViewModel3.buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -134217729, -1, 8191, null)));
                    }
                }
            }

            public void onFullScreen(GeckoSession session, boolean fullScreen) {
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                if (this.this$0.isActiveTab(tabId)) {
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, fullScreen, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -129, -1, 8191, null)));
                }
            }

            public void onExternalResponse(GeckoSession session, WebResponse response) {
                Object obj;
                DownloadRecord downloadRecordEnqueueDownload;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(response, "response");
                String str = response.uri;
                Intrinsics.checkNotNullExpressionValue(str, "uri");
                String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.substringAfterLast$default(str, '/', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null);
                if (StringsKt.isBlank(strSubstringBefore$default)) {
                    strSubstringBefore$default = "download_" + System.currentTimeMillis();
                }
                String fileName = strSubstringBefore$default;
                BrowserViewModel browserViewModel = this.this$0;
                try {
                    Result.Companion companion = Result.Companion;
                    BrowserViewModel$createConfiguredSession$1$3 browserViewModel$createConfiguredSession$1$3 = this;
                    KetchDownloadBridge ketchBridge = browserViewModel.getKetchBridge();
                    String str2 = response.uri;
                    Intrinsics.checkNotNullExpressionValue(str2, "uri");
                    KetchDownloadBridge.enqueue$default(ketchBridge, str2, fileName, null, 4, null);
                    Toast.makeText(browserViewModel.app, "Downloading " + fileName, 0).show();
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                BrowserViewModel browserViewModel2 = this.this$0;
                Object obj2 = Result.exceptionOrNull-impl(obj);
                if (obj2 != null && (downloadRecordEnqueueDownload = DownloadHelper.INSTANCE.enqueueDownload(browserViewModel2.app, response)) != null) {
                    List<DownloadRecord> listAdd = browserViewModel2.downloadStore.add(downloadRecordEnqueueDownload);
                    MutableStateFlow mutableStateFlow = browserViewModel2._uiState;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        Object obj3 = obj2;
                        if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, listAdd, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -33554433, -1, 8191, null))) {
                            return;
                        } else {
                            obj2 = obj3;
                        }
                    }
                }
            }

            public void onCrash(GeckoSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                ManagedTab tab = this.this$0.findTab(tabId);
                if (tab == null) {
                    return;
                }
                if (!session.isOpen()) {
                    session.open(this.this$0.app.getGeckoRuntime());
                }
                if (!UrlUtils.INSTANCE.isHomeUrl(tab.getUrl())) {
                    session.loadUri(tab.getUrl());
                }
            }
        });
        geckoSession.setContentBlockingDelegate(new ContentBlocking.Delegate() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$4
            public void onContentBlocked(GeckoSession session, ContentBlocking.BlockEvent event) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(event, "event");
                UrlUtils urlUtils = UrlUtils.INSTANCE;
                String str = event.uri;
                Intrinsics.checkNotNullExpressionValue(str, "uri");
                String host = urlUtils.displayHost(str);
                if (this.this$0.isActiveTab(tabId)) {
                    this.this$0.enqueueBlockedHost(host);
                    return;
                }
                ManagedTab managedTabFindTab = this.this$0.findTab(tabId);
                if (managedTabFindTab != null) {
                    managedTabFindTab.setBlockedCount(managedTabFindTab.getBlockedCount() + 1);
                }
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this.this$0), Dispatchers.getIO(), (CoroutineStart) null, new BrowserViewModel$createConfiguredSession$1$4$onContentBlocked$2(this.this$0, null), 2, (Object) null);
            }
        });
        geckoSession.setPermissionDelegate(new BrowserViewModel$createConfiguredSession$1$5(this));
        geckoSession.setPromptDelegate(new BrowserViewModel$createConfiguredSession$1$6(this));
        geckoSession.setMediaSessionDelegate(new MediaSession.Delegate() { // from class: com.universalbrowser.app.browser.BrowserViewModel$createConfiguredSession$1$7
            public void onActivated(GeckoSession session, MediaSession mediaSession) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
                MediaSessionBridge.INSTANCE.setActiveMediaSession(mediaSession);
                MediaSessionBridge.INSTANCE.setCurrentTitle(((BrowserUiState) this.this$0._uiState.getValue()).getPageTitle());
                MediaSessionBridge.INSTANCE.setCurrentArtist(UrlUtils.INSTANCE.displayHost(((BrowserUiState) this.this$0._uiState.getValue()).getCurrentUrl()));
            }

            public void onDeactivated(GeckoSession session, MediaSession mediaSession) {
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
                if (Intrinsics.areEqual(MediaSessionBridge.INSTANCE.getActiveMediaSession(), mediaSession)) {
                    MediaSessionBridge.INSTANCE.setActiveMediaSession(null);
                    MediaSessionBridge.INSTANCE.setPlaying(false);
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -257, -1, 8191, null)));
                    MediaPlaybackService.INSTANCE.notifyStop(this.this$0.app);
                }
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0051  */
            /* JADX WARN: Code duplicated, block: B:9:0x002a  */
            public void onMetadata(GeckoSession session, MediaSession mediaSession, MediaSession.Metadata meta) {
                String strDisplayHost;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
                Intrinsics.checkNotNullParameter(meta, "meta");
                MediaSessionBridge.INSTANCE.setActiveMediaSession(mediaSession);
                MediaSessionBridge mediaSessionBridge = MediaSessionBridge.INSTANCE;
                String pageTitle = meta.title;
                if (pageTitle == null) {
                    pageTitle = ((BrowserUiState) this.this$0._uiState.getValue()).getPageTitle();
                } else {
                    if (StringsKt.isBlank(pageTitle)) {
                        pageTitle = null;
                    }
                    if (pageTitle == null) {
                        pageTitle = ((BrowserUiState) this.this$0._uiState.getValue()).getPageTitle();
                    }
                }
                mediaSessionBridge.setCurrentTitle(pageTitle);
                MediaSessionBridge mediaSessionBridge2 = MediaSessionBridge.INSTANCE;
                String str = meta.artist;
                if (str == null) {
                    strDisplayHost = UrlUtils.INSTANCE.displayHost(((BrowserUiState) this.this$0._uiState.getValue()).getCurrentUrl());
                } else {
                    strDisplayHost = StringsKt.isBlank(str) ? null : str;
                    if (strDisplayHost == null) {
                        strDisplayHost = UrlUtils.INSTANCE.displayHost(((BrowserUiState) this.this$0._uiState.getValue()).getCurrentUrl());
                    }
                }
                mediaSessionBridge2.setCurrentArtist(strDisplayHost);
                MediaPlaybackService.INSTANCE.notifyUpdate(this.this$0.app);
            }

            public void onPlay(GeckoSession session, MediaSession mediaSession) {
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
                MediaSessionBridge.INSTANCE.setActiveMediaSession(mediaSession);
                MediaSessionBridge.INSTANCE.setPlaying(true);
                MutableStateFlow mutableStateFlow = this.this$0._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, true, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -257, -1, 8191, null)));
                MediaPlaybackService.INSTANCE.notifyUpdate(this.this$0.app);
            }

            public void onPause(GeckoSession session, MediaSession mediaSession) {
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
                MediaSessionBridge.INSTANCE.setActiveMediaSession(mediaSession);
                MediaSessionBridge.INSTANCE.setPlaying(false);
                MutableStateFlow mutableStateFlow = this.this$0._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -257, -1, 8191, null)));
                MediaPlaybackService.INSTANCE.notifyUpdate(this.this$0.app);
            }

            public void onStop(GeckoSession session, MediaSession mediaSession) {
                Object value;
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(mediaSession, "mediaSession");
                MediaSessionBridge.INSTANCE.setPlaying(false);
                MutableStateFlow mutableStateFlow = this.this$0._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -257, -1, 8191, null)));
                MediaPlaybackService.INSTANCE.notifyStop(this.this$0.app);
            }
        });
        return geckoSession;
    }

    private final void openSession(GeckoSession session) {
        try {
            Result.Companion companion = Result.Companion;
            BrowserViewModel browserViewModel = this;
            if (!session.isOpen()) {
                session.open(browserViewModel.app.getGeckoRuntime());
            }
            session.setActive(true);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void setSuiteApp(SuiteApp app) {
        Intrinsics.checkNotNullParameter(app, "app");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.BROWSER, app, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, 1073741823, -1, 8191, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public static /* synthetic */ void newTab$default(BrowserViewModel browserViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "universal://home";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        browserViewModel.newTab(str, z);
    }

    public final void newTab(String url, boolean isPrivate) {
        Object next;
        String activeProfContext;
        Object value;
        Intrinsics.checkNotNullParameter(url, "url");
        if (isPrivate) {
            activeProfContext = null;
        } else {
            Iterator it = ((BrowserUiState) this._uiState.getValue()).getProfiles().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((BrowserProfile) next).getId(), ((BrowserUiState) this._uiState.getValue()).getActiveProfileId()));
            BrowserProfile browserProfile = (BrowserProfile) next;
            activeProfContext = browserProfile != null ? browserProfile.getContextId() : null;
        }
        ManagedTab created = createManagedTab$default(this, isPrivate, url, null, activeProfContext, null, null, null, null, 244, null);
        this.managedTabs.add(created);
        this.activeTabIndex = CollectionsKt.getLastIndex(this.managedTabs);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.BROWSER, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, -1, 8191, null)));
        syncActiveTabToUi(true);
        if (!UrlUtils.INSTANCE.isHomeUrl(url)) {
            loadInput(url);
        }
    }

    public final void switchTab(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        int idx = 0;
        Iterator<ManagedTab> it = this.managedTabs.iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((ManagedTab) it.next()).getId(), tabId)) {
                    break;
                } else {
                    idx++;
                }
            } else {
                idx = -1;
                break;
            }
        }
        if (idx >= 0 && idx != this.activeTabIndex) {
            this.activeTabIndex = idx;
            syncActiveTabToUi(true);
        }
    }

    public final void closeTab(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        int i = 0;
        Iterator<ManagedTab> it = this.managedTabs.iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((ManagedTab) it.next()).getId(), tabId)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int idx = i;
        if (idx < 0) {
            return;
        }
        ManagedTab removed = this.managedTabs.remove(idx);
        if (removed.getSession().isOpen()) {
            removed.getSession().close();
        }
        if (this.managedTabs.isEmpty()) {
            this.managedTabs.add(createManagedTab$default(this, false, "universal://home", ((BrowserUiState) this._uiState.getValue()).getActiveProfileId(), resolveActiveProfileContextId(), null, null, null, null, 240, null));
            this.activeTabIndex = 0;
        } else if (this.activeTabIndex >= this.managedTabs.size()) {
            this.activeTabIndex = CollectionsKt.getLastIndex(this.managedTabs);
        } else if (idx < this.activeTabIndex) {
            this.activeTabIndex--;
        }
        syncActiveTabToUi(true);
    }

    public final void toggleShield(boolean enabled) throws JSONException {
        Object value;
        for (ManagedTab managedTab : this.managedTabs) {
            try {
                Result.Companion companion = Result.Companion;
                BrowserViewModel browserViewModel = this;
                try {
                    managedTab.getSession().getSettings().setUseTrackingProtection(enabled);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, enabled, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1025, -1, 8191, null)));
        pushCurrentExtensionConfig$default(this, enabled, null, false, false, false, 30, null);
        if (!UrlUtils.INSTANCE.isHomeUrl(((BrowserUiState) this._uiState.getValue()).getCurrentUrl())) {
            getGeckoSession().reload();
        }
    }

    public final void toggleHttpsOnly(boolean enabled) {
        int i;
        Object value;
        Object value2;
        GeckoRuntime runtime = this.app.getGeckoRuntime();
        GeckoRuntimeSettings settings = runtime.getSettings();
        if (enabled) {
            i = 2;
        } else {
            i = 0;
        }
        settings.setAllowInsecureConnections(i);
        if (enabled) {
            PrivacyStats stats = this.statsStore.incrementHttpsUpgrades(1L);
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, true, false, false, false, null, 0, null, stats, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -264193, -1, 8191, null)));
            return;
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow2 = this._uiState;
        do {
            value = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -2049, -1, 8191, null)));
    }

    public final void toggleFingerprintProtection(boolean enabled) throws JSONException {
        boolean z = enabled;
        this.statsStore.setFingerprintProtection(z);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, z, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -4097, -1, 8191, null))) {
                UniversalBrowserApp universalBrowserApp = this.app;
                universalBrowserApp.pushExtensionConfig(((BrowserUiState) this._uiState.getValue()).getShieldEnabled(), ((BrowserUiState) this._uiState.getValue()).getProxyConfig(), (24 & 4) != 0 ? universalBrowserApp.latestFingerprintProtection : enabled, (24 & 8) != 0 ? universalBrowserApp.latestBackgroundPlayEnabled : false, (24 & 16) != 0 ? universalBrowserApp.latestBlockShorts : false);
                return;
            }
            z = enabled;
        }
    }

    public final void toggleBlockScripts(boolean blocked) {
        ManagedTab tab;
        boolean z = blocked;
        ManagedTab tab2 = this.managedTabs.get(this.activeTabIndex);
        tab2.setScriptsBlocked(z);
        tab2.getSession().getSettings().setAllowJavascript(!z);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            tab = tab2;
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, z, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -8193, -1, 8191, null))) {
                break;
            }
            z = blocked;
            mutableStateFlow = mutableStateFlow2;
            tab2 = tab;
        }
        if (!UrlUtils.INSTANCE.isHomeUrl(tab.getUrl())) {
            tab.getSession().reload();
        }
    }

    public final void togglePrivateMode(boolean privateMode) {
        int existingPrivateIdx = 0;
        Iterator<ManagedTab> it = this.managedTabs.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((ManagedTab) it.next()).getIsPrivate() == privateMode) {
                    break;
                } else {
                    existingPrivateIdx++;
                }
            } else {
                existingPrivateIdx = -1;
                break;
            }
        }
        if (existingPrivateIdx >= 0 && this.managedTabs.get(this.activeTabIndex).getIsPrivate() != privateMode) {
            switchTab(this.managedTabs.get(existingPrivateIdx).getId());
        } else {
            if (this.managedTabs.get(this.activeTabIndex).getIsPrivate() == privateMode) {
                return;
            }
            newTab(((BrowserUiState) this._uiState.getValue()).getCurrentUrl(), privateMode);
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$updateProxyConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$updateProxyConfig$1", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C00171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProxyConfig $newConfig;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00171(ProxyConfig proxyConfig, Continuation<? super C00171> continuation) {
            super(2, continuation);
            this.$newConfig = proxyConfig;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00171 = BrowserViewModel.this.new C00171(this.$newConfig, continuation);
            c00171.L$0 = obj;
            return c00171;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BrowserViewModel browserViewModel = BrowserViewModel.this;
                    ProxyConfig proxyConfig = this.$newConfig;
                    try {
                        Result.Companion companion = Result.Companion;
                        browserViewModel.proxyStore.save(proxyConfig);
                        Result.constructor-impl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void updateProxyConfig(ProxyConfig newConfig) throws JSONException {
        String str;
        ProxyConfig proxyConfig = newConfig;
        Intrinsics.checkNotNullParameter(proxyConfig, "newConfig");
        Job job = this.vpnJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), Dispatchers.getIO(), (CoroutineStart) null, new C00171(proxyConfig, null), 2, (Object) null);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            BrowserUiState browserUiState = (BrowserUiState) value;
            if (proxyConfig.getEnabled() && !StringsKt.isBlank(proxyConfig.getHost())) {
                String upperCase = proxyConfig.getType().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                str = "Proxy active: " + upperCase + " " + proxyConfig.getHost() + ":" + proxyConfig.getPort();
            } else {
                str = "Disconnected (Direct connection)";
            }
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newConfig, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, str, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -32769, -786433, 8191, null))) {
                pushCurrentExtensionConfig$default(this, false, newConfig, false, false, false, 29, null);
                syncTelemetryAndWidgets();
                return;
            } else {
                proxyConfig = newConfig;
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void autoConnectFreeProxy() {
        Object value;
        if (((BrowserUiState) this._uiState.getValue()).isFetchingFreeProxies()) {
            return;
        }
        Job job = this.vpnJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, true, "Scanning & verifying proxies via 1.1.1.1...", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -786433, 8191, null)));
        this.vpnJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00042(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$autoConnectFreeProxy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$autoConnectFreeProxy$2", f = "BrowserViewModel.kt", i = {1, 2, 2, 2, 3, 3, 3, 3, 3}, l = {1096, 1108, 1111, 1136}, m = "invokeSuspend", n = {"nodes", "nodes", "verified", "offCfg", "nodes", "verified", "best", "probe", "newCfg"}, nl = {1099, 1109, 1112, 1137}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class C00042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        C00042(Continuation<? super C00042> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new C00042(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x007d  */
        /* JADX WARN: Code duplicated, block: B:20:0x013a  */
        /* JADX WARN: Code duplicated, block: B:22:0x0159 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x015a  */
        /* JADX WARN: Code duplicated, block: B:26:0x015f  */
        /* JADX WARN: Code duplicated, block: B:28:0x01a2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:35:0x027d  */
        /* JADX WARN: Code duplicated, block: B:37:0x02e3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x02e4  */
        public final Object invokeSuspend(Object $result) throws JSONException {
            Object objWithContext;
            List nodes;
            Object objProbeFirstWorkingProxy$default;
            List nodes2;
            MutableStateFlow mutableStateFlow;
            Object value;
            Pair verified;
            VpnProbeResult probe;
            ProxyConfig newCfg;
            VpnProbeResult probe2;
            ProxyConfig newCfg2;
            List nodes3;
            ProxyConfig offCfg;
            ProxyConfig offCfg2;
            List nodes4;
            MutableStateFlow mutableStateFlow2;
            Object value2;
            MutableStateFlow mutableStateFlow3;
            Object value3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BrowserViewModel$autoConnectFreeProxy$2$nodes$1(null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    nodes = (List) objWithContext;
                    if (nodes.isEmpty()) {
                        mutableStateFlow = BrowserViewModel.this._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "No reachable proxy passed 1.1.1.1 verification.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -786433, 8191, null)));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = nodes;
                    this.label = 2;
                    objProbeFirstWorkingProxy$default = RabbitVpnManager.probeFirstWorkingProxy$default(BrowserViewModel.this.getVpnManager(), CollectionsKt.take(nodes, 6), 0, (Continuation) this, 2, null);
                    if (objProbeFirstWorkingProxy$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    nodes2 = nodes;
                    verified = (Pair) objProbeFirstWorkingProxy$default;
                    if (verified == null) {
                        offCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), false, null, null, 0, null, null, null, 126, null);
                        this.L$0 = nodes2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(verified);
                        this.L$2 = offCfg;
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C00012(BrowserViewModel.this, offCfg, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        offCfg2 = offCfg;
                        nodes4 = nodes2;
                        mutableStateFlow2 = BrowserViewModel.this._uiState;
                        do {
                            value2 = mutableStateFlow2.getValue();
                        } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes4, false, "Verification failed (all nodes unreachable). Rolled back to Direct.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, "", "", 0L, null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                        BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, offCfg2, false, false, false, 29, null);
                        BrowserViewModel.this.syncTelemetryAndWidgets();
                        return Unit.INSTANCE;
                    }
                    FreeProxyNode best = (FreeProxyNode) verified.component1();
                    probe = (VpnProbeResult) verified.component2();
                    newCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), true, best.getType(), best.getHost(), best.getPort(), "", "", null, 64, null);
                    this.L$0 = nodes2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(verified);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(best);
                    this.L$3 = probe;
                    this.L$4 = newCfg;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass4(BrowserViewModel.this, newCfg, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    probe2 = probe;
                    newCfg2 = newCfg;
                    nodes3 = nodes2;
                    mutableStateFlow3 = BrowserViewModel.this._uiState;
                    do {
                        value3 = mutableStateFlow3.getValue();
                    } while (!mutableStateFlow3.compareAndSet(value3, BrowserUiState.copy$default((BrowserUiState) value3, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes3, false, "Connected: " + probe2.getIp() + " (" + probe2.getCountry() + ") · " + probe2.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, probe2.getIp(), probe2.getCountry(), probe2.getLatencyMs(), null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, newCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    nodes = (List) objWithContext;
                    if (nodes.isEmpty()) {
                        mutableStateFlow = BrowserViewModel.this._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "No reachable proxy passed 1.1.1.1 verification.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -786433, 8191, null)));
                        return Unit.INSTANCE;
                    }
                    this.L$0 = nodes;
                    this.label = 2;
                    objProbeFirstWorkingProxy$default = RabbitVpnManager.probeFirstWorkingProxy$default(BrowserViewModel.this.getVpnManager(), CollectionsKt.take(nodes, 6), 0, (Continuation) this, 2, null);
                    if (objProbeFirstWorkingProxy$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    nodes2 = nodes;
                    verified = (Pair) objProbeFirstWorkingProxy$default;
                    if (verified == null) {
                        offCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), false, null, null, 0, null, null, null, 126, null);
                        this.L$0 = nodes2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(verified);
                        this.L$2 = offCfg;
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C00012(BrowserViewModel.this, offCfg, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        offCfg2 = offCfg;
                        nodes4 = nodes2;
                        mutableStateFlow2 = BrowserViewModel.this._uiState;
                        do {
                            value2 = mutableStateFlow2.getValue();
                        } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes4, false, "Verification failed (all nodes unreachable). Rolled back to Direct.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, "", "", 0L, null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                        BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, offCfg2, false, false, false, 29, null);
                        BrowserViewModel.this.syncTelemetryAndWidgets();
                        return Unit.INSTANCE;
                    }
                    FreeProxyNode best2 = (FreeProxyNode) verified.component1();
                    probe = (VpnProbeResult) verified.component2();
                    newCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), true, best2.getType(), best2.getHost(), best2.getPort(), "", "", null, 64, null);
                    this.L$0 = nodes2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(verified);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(best2);
                    this.L$3 = probe;
                    this.L$4 = newCfg;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass4(BrowserViewModel.this, newCfg, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    probe2 = probe;
                    newCfg2 = newCfg;
                    nodes3 = nodes2;
                    mutableStateFlow3 = BrowserViewModel.this._uiState;
                    do {
                        value3 = mutableStateFlow3.getValue();
                    } while (!mutableStateFlow3.compareAndSet(value3, BrowserUiState.copy$default((BrowserUiState) value3, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes3, false, "Connected: " + probe2.getIp() + " (" + probe2.getCountry() + ") · " + probe2.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, probe2.getIp(), probe2.getCountry(), probe2.getLatencyMs(), null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, newCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 2:
                    List nodes5 = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    objProbeFirstWorkingProxy$default = $result;
                    nodes2 = nodes5;
                    verified = (Pair) objProbeFirstWorkingProxy$default;
                    if (verified == null) {
                        offCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), false, null, null, 0, null, null, null, 126, null);
                        this.L$0 = nodes2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(verified);
                        this.L$2 = offCfg;
                        this.label = 3;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C00012(BrowserViewModel.this, offCfg, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        offCfg2 = offCfg;
                        nodes4 = nodes2;
                        mutableStateFlow2 = BrowserViewModel.this._uiState;
                        do {
                            value2 = mutableStateFlow2.getValue();
                        } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes4, false, "Verification failed (all nodes unreachable). Rolled back to Direct.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, "", "", 0L, null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                        BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, offCfg2, false, false, false, 29, null);
                        BrowserViewModel.this.syncTelemetryAndWidgets();
                        return Unit.INSTANCE;
                    }
                    FreeProxyNode best3 = (FreeProxyNode) verified.component1();
                    probe = (VpnProbeResult) verified.component2();
                    newCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), true, best3.getType(), best3.getHost(), best3.getPort(), "", "", null, 64, null);
                    this.L$0 = nodes2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(verified);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(best3);
                    this.L$3 = probe;
                    this.L$4 = newCfg;
                    this.label = 4;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass4(BrowserViewModel.this, newCfg, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    probe2 = probe;
                    newCfg2 = newCfg;
                    nodes3 = nodes2;
                    mutableStateFlow3 = BrowserViewModel.this._uiState;
                    do {
                        value3 = mutableStateFlow3.getValue();
                    } while (!mutableStateFlow3.compareAndSet(value3, BrowserUiState.copy$default((BrowserUiState) value3, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes3, false, "Connected: " + probe2.getIp() + " (" + probe2.getCountry() + ") · " + probe2.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, probe2.getIp(), probe2.getCountry(), probe2.getLatencyMs(), null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, newCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 3:
                    ProxyConfig offCfg3 = (ProxyConfig) this.L$2;
                    List nodes6 = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    offCfg2 = offCfg3;
                    nodes4 = nodes6;
                    mutableStateFlow2 = BrowserViewModel.this._uiState;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes4, false, "Verification failed (all nodes unreachable). Rolled back to Direct.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, "", "", 0L, null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, offCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 4:
                    ProxyConfig newCfg3 = (ProxyConfig) this.L$4;
                    probe2 = (VpnProbeResult) this.L$3;
                    List nodes7 = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    newCfg2 = newCfg3;
                    nodes3 = nodes7;
                    mutableStateFlow3 = BrowserViewModel.this._uiState;
                    do {
                        value3 = mutableStateFlow3.getValue();
                    } while (!mutableStateFlow3.compareAndSet(value3, BrowserUiState.copy$default((BrowserUiState) value3, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, nodes3, false, "Connected: " + probe2.getIp() + " (" + probe2.getCountry() + ") · " + probe2.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, probe2.getIp(), probe2.getCountry(), probe2.getLatencyMs(), null, null, false, 0.0f, false, false, -32769, -917505, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, newCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$autoConnectFreeProxy$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$autoConnectFreeProxy$2$2", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ ProxyConfig $offCfg;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BrowserViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00012(BrowserViewModel browserViewModel, ProxyConfig proxyConfig, Continuation<? super C00012> continuation) {
                super(2, continuation);
                this.this$0 = browserViewModel;
                this.$offCfg = proxyConfig;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> c00012 = new C00012(this.this$0, this.$offCfg, continuation);
                c00012.L$0 = obj;
                return c00012;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object obj;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        BrowserViewModel browserViewModel = this.this$0;
                        ProxyConfig proxyConfig = this.$offCfg;
                        try {
                            Result.Companion companion = Result.Companion;
                            browserViewModel.proxyStore.save(proxyConfig);
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        return Result.box-impl(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$autoConnectFreeProxy$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$autoConnectFreeProxy$2$4", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ ProxyConfig $newCfg;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BrowserViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(BrowserViewModel browserViewModel, ProxyConfig proxyConfig, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = browserViewModel;
                this.$newCfg = proxyConfig;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass4 = new AnonymousClass4(this.this$0, this.$newCfg, continuation);
                anonymousClass4.L$0 = obj;
                return anonymousClass4;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object obj;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        BrowserViewModel browserViewModel = this.this$0;
                        ProxyConfig proxyConfig = this.$newCfg;
                        try {
                            Result.Companion companion = Result.Companion;
                            browserViewModel.proxyStore.save(proxyConfig);
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        return Result.box-impl(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void connectToFreeProxy(FreeProxyNode node) {
        Object value;
        Intrinsics.checkNotNullParameter(node, "node");
        Job job = this.vpnJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Verifying " + node.getHost() + ":" + node.getPort() + " via 1.1.1.1...", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -786433, 8191, null)));
        this.vpnJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00052(node, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$connectToFreeProxy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$connectToFreeProxy$2", f = "BrowserViewModel.kt", i = {1, 1, 2, 2}, l = {1162, 1165, 1187}, m = "invokeSuspend", n = {"probe", "offCfg", "probe", "newCfg"}, nl = {1163, 1166, 1188}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 2)
    static final class C00052 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FreeProxyNode $node;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00052(FreeProxyNode freeProxyNode, Continuation<? super C00052> continuation) {
            super(2, continuation);
            this.$node = freeProxyNode;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new C00052(this.$node, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x006f  */
        /* JADX WARN: Code duplicated, block: B:16:0x00ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:17:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:21:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:26:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:28:0x01f4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x01f5  */
        public final Object invokeSuspend(Object $result) throws JSONException {
            Object objProbeConnection$default;
            VpnProbeResult probe;
            ProxyConfig newCfg;
            ProxyConfig newCfg2;
            ProxyConfig offCfg;
            ProxyConfig offCfg2;
            VpnProbeResult probe2;
            MutableStateFlow mutableStateFlow;
            Object value;
            BrowserUiState browserUiState;
            String error;
            MutableStateFlow mutableStateFlow2;
            Object value2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objProbeConnection$default = RabbitVpnManager.probeConnection$default(BrowserViewModel.this.getVpnManager(), this.$node.getHost(), this.$node.getPort(), this.$node.getType(), null, null, 0, (Continuation) this, 56, null);
                    if (objProbeConnection$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    probe = (VpnProbeResult) objProbeConnection$default;
                    if (!probe.getOk()) {
                        offCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), false, null, null, 0, null, null, null, 126, null);
                        this.L$0 = probe;
                        this.L$1 = offCfg;
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(BrowserViewModel.this, offCfg, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        offCfg2 = offCfg;
                        probe2 = probe;
                        mutableStateFlow = BrowserViewModel.this._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                            browserUiState = (BrowserUiState) value;
                            error = probe2.getError();
                            if (error == null) {
                                error = "Unreachable";
                            }
                        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Failed: " + error + ". Rolled back to Direct.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, "", "", 0L, null, null, false, 0.0f, false, false, -32769, -524289, 8079, null)));
                        BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, offCfg2, false, false, false, 29, null);
                        BrowserViewModel.this.syncTelemetryAndWidgets();
                        return Unit.INSTANCE;
                    }
                    newCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), true, this.$node.getType(), this.$node.getHost(), this.$node.getPort(), "", "", null, 64, null);
                    this.L$0 = probe;
                    this.L$1 = newCfg;
                    this.label = 3;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(BrowserViewModel.this, newCfg, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    newCfg2 = newCfg;
                    mutableStateFlow2 = BrowserViewModel.this._uiState;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Connected: " + probe.getIp() + " (" + probe.getCountry() + ") · " + probe.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, probe.getIp(), probe.getCountry(), probe.getLatencyMs(), null, null, false, 0.0f, false, false, -32769, -524289, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, newCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objProbeConnection$default = $result;
                    probe = (VpnProbeResult) objProbeConnection$default;
                    if (!probe.getOk()) {
                        offCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), false, null, null, 0, null, null, null, 126, null);
                        this.L$0 = probe;
                        this.L$1 = offCfg;
                        this.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(BrowserViewModel.this, offCfg, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        offCfg2 = offCfg;
                        probe2 = probe;
                        mutableStateFlow = BrowserViewModel.this._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                            browserUiState = (BrowserUiState) value;
                            error = probe2.getError();
                            if (error == null) {
                                error = "Unreachable";
                            }
                        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Failed: " + error + ". Rolled back to Direct.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, "", "", 0L, null, null, false, 0.0f, false, false, -32769, -524289, 8079, null)));
                        BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, offCfg2, false, false, false, 29, null);
                        BrowserViewModel.this.syncTelemetryAndWidgets();
                        return Unit.INSTANCE;
                    }
                    newCfg = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), true, this.$node.getType(), this.$node.getHost(), this.$node.getPort(), "", "", null, 64, null);
                    this.L$0 = probe;
                    this.L$1 = newCfg;
                    this.label = 3;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(BrowserViewModel.this, newCfg, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    newCfg2 = newCfg;
                    mutableStateFlow2 = BrowserViewModel.this._uiState;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Connected: " + probe.getIp() + " (" + probe.getCountry() + ") · " + probe.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, probe.getIp(), probe.getCountry(), probe.getLatencyMs(), null, null, false, 0.0f, false, false, -32769, -524289, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, newCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 2:
                    ProxyConfig offCfg3 = (ProxyConfig) this.L$1;
                    VpnProbeResult probe3 = (VpnProbeResult) this.L$0;
                    ResultKt.throwOnFailure($result);
                    offCfg2 = offCfg3;
                    probe2 = probe3;
                    mutableStateFlow = BrowserViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                        browserUiState = (BrowserUiState) value;
                        error = probe2.getError();
                        if (error == null) {
                            error = "Unreachable";
                        }
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Failed: " + error + ". Rolled back to Direct.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, "", "", 0L, null, null, false, 0.0f, false, false, -32769, -524289, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, offCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 3:
                    ProxyConfig newCfg3 = (ProxyConfig) this.L$1;
                    probe = (VpnProbeResult) this.L$0;
                    ResultKt.throwOnFailure($result);
                    newCfg2 = newCfg3;
                    mutableStateFlow2 = BrowserViewModel.this._uiState;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, newCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Connected: " + probe.getIp() + " (" + probe.getCountry() + ") · " + probe.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, probe.getIp(), probe.getCountry(), probe.getLatencyMs(), null, null, false, 0.0f, false, false, -32769, -524289, 8079, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, newCfg2, false, false, false, 29, null);
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$connectToFreeProxy$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$connectToFreeProxy$2$1", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ ProxyConfig $offCfg;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BrowserViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(BrowserViewModel browserViewModel, ProxyConfig proxyConfig, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = browserViewModel;
                this.$offCfg = proxyConfig;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, this.$offCfg, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object obj;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        BrowserViewModel browserViewModel = this.this$0;
                        ProxyConfig proxyConfig = this.$offCfg;
                        try {
                            Result.Companion companion = Result.Companion;
                            browserViewModel.proxyStore.save(proxyConfig);
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        return Result.box-impl(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$connectToFreeProxy$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$connectToFreeProxy$2$3", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ ProxyConfig $newCfg;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BrowserViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(BrowserViewModel browserViewModel, ProxyConfig proxyConfig, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = browserViewModel;
                this.$newCfg = proxyConfig;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.this$0, this.$newCfg, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object obj;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        BrowserViewModel browserViewModel = this.this$0;
                        ProxyConfig proxyConfig = this.$newCfg;
                        try {
                            Result.Companion companion = Result.Companion;
                            browserViewModel.proxyStore.save(proxyConfig);
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        return Result.box-impl(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void disconnectProxy() throws JSONException {
        BrowserViewModel browserViewModel = this;
        Job job = browserViewModel.vpnJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        ProxyConfig offCfg = ProxyConfig.copy$default(((BrowserUiState) browserViewModel._uiState.getValue()).getProxyConfig(), false, null, null, 0, null, null, null, 126, null);
        browserViewModel.vpnJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) browserViewModel), Dispatchers.getIO(), (CoroutineStart) null, browserViewModel.new C00081(offCfg, null), 2, (Object) null);
        MutableStateFlow<BrowserUiState> mutableStateFlow = browserViewModel._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            ProxyConfig offCfg2 = offCfg;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, offCfg2, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Disconnected (Direct connection)", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, new WireGuardStatus(false, 0L, 0L, null, null, 0L, null, 127, null), "", "", 0L, null, null, false, 0.0f, false, false, -32769, -786433, 8071, null))) {
                pushCurrentExtensionConfig$default(browserViewModel, false, offCfg2, false, false, false, 29, null);
                syncTelemetryAndWidgets();
                return;
            } else {
                browserViewModel = this;
                offCfg = offCfg2;
            }
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$disconnectProxy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$disconnectProxy$1", f = "BrowserViewModel.kt", i = {0, 0, 0}, l = {1207}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u241\\2", "$i$a$-runCatching-BrowserViewModel$disconnectProxy$1$2\\2\\1207\\0"}, nl = {1207}, s = {"L$0", "L$1", "I$0"}, v = 2)
    static final class C00081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProxyConfig $offCfg;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00081(ProxyConfig proxyConfig, Continuation<? super C00081> continuation) {
            super(2, continuation);
            this.$offCfg = proxyConfig;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00081 = BrowserViewModel.this.new C00081(this.$offCfg, continuation);
            c00081.L$0 = obj;
            return c00081;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        BrowserViewModel browserViewModel = BrowserViewModel.this;
                        ProxyConfig proxyConfig = this.$offCfg;
                        try {
                            Result.Companion companion = Result.Companion;
                            browserViewModel.proxyStore.save(proxyConfig);
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        BrowserViewModel browserViewModel2 = BrowserViewModel.this;
                        Result.Companion companion3 = Result.Companion;
                        RabbitVpnManager vpnManager = browserViewModel2.getVpnManager();
                        this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                        this.I$0 = 0;
                        this.label = 1;
                        if (vpnManager.disconnectWireGuard(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        int i = this.I$0;
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            return Unit.INSTANCE;
        }
    }

    public final void connectWireGuard(String confText) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(confText, "confText");
        if (StringsKt.isBlank(confText)) {
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Paste a valid WireGuard .conf first.", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -524289, 8191, null)));
            return;
        }
        Job job = this.vpnJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow2 = this._uiState;
        do {
            value = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "Starting WireGuard tunnel & verifying 1.1.1.1...", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -786433, 8191, null)));
        this.vpnJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00063(confText, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$connectWireGuard$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$connectWireGuard$3", f = "BrowserViewModel.kt", i = {0}, l = {1240, 1244}, m = "invokeSuspend", n = {"directCfg"}, nl = {1241, 1245}, s = {"L$0"}, v = 2)
    static final class C00063 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $confText;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00063(String str, Continuation<? super C00063> continuation) {
            super(2, continuation);
            this.$confText = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new C00063(this.$confText, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x01f5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:25:0x0212  */
        /* JADX WARN: Code duplicated, block: B:29:0x039d A[LOOP:0: B:26:0x021e->B:29:0x039d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:30:0x03a1  */
        /* JADX WARN: Code duplicated, block: B:33:0x03ab  */
        /* JADX WARN: Code duplicated, block: B:36:0x03d9  */
        /* JADX WARN: Code duplicated, block: B:41:0x03a3 A[SYNTHETIC] */
        public final Object invokeSuspend(Object $result) throws JSONException {
            ProxyConfig directCfg;
            Object objM19connectWireGuardgIAlus;
            Object result;
            MutableStateFlow mutableStateFlow;
            Object value;
            WireGuardStatus wgStatus;
            BrowserViewModel browserViewModel;
            Object result2;
            BrowserViewModel browserViewModel2;
            Throwable th;
            MutableStateFlow mutableStateFlow2;
            Object value2;
            BrowserUiState browserUiState;
            WireGuardStatus wireGuardStatus;
            String message;
            VpnProbeResult vpnProbeResult;
            MutableStateFlow mutableStateFlow3;
            Object value3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig().getEnabled()) {
                        ProxyConfig directCfg2 = ProxyConfig.copy$default(((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getProxyConfig(), false, null, null, 0, null, null, null, 126, null);
                        this.L$0 = directCfg2;
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(BrowserViewModel.this, directCfg2, null), (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        directCfg = directCfg2;
                        mutableStateFlow = BrowserViewModel.this._uiState;
                        do {
                            value = mutableStateFlow.getValue();
                        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, directCfg, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -32769, -1, 8191, null)));
                        BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, directCfg, false, false, false, 29, null);
                    }
                    this.L$0 = null;
                    this.label = 2;
                    objM19connectWireGuardgIAlus = BrowserViewModel.this.getVpnManager().m19connectWireGuardgIAlus(this.$confText, (Continuation) this);
                    if (objM19connectWireGuardgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = objM19connectWireGuardgIAlus;
                    wgStatus = (WireGuardStatus) BrowserViewModel.this.getVpnManager().getStatus().getValue();
                    browserViewModel = BrowserViewModel.this;
                    if (Result.isSuccess-impl(result)) {
                        vpnProbeResult = (VpnProbeResult) result;
                        mutableStateFlow3 = browserViewModel._uiState;
                        while (true) {
                            value3 = mutableStateFlow3.getValue();
                            result2 = result;
                            if (!mutableStateFlow3.compareAndSet(value3, BrowserUiState.copy$default((BrowserUiState) value3, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "WireGuard UP: " + vpnProbeResult.getIp() + " (" + vpnProbeResult.getCountry() + ") · " + vpnProbeResult.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, wgStatus, vpnProbeResult.getIp(), vpnProbeResult.getCountry(), vpnProbeResult.getLatencyMs(), null, null, false, 0.0f, false, false, -1, -524289, 8071, null))) {
                                result = result2;
                            }
                        }
                    } else {
                        result2 = result;
                    }
                    browserViewModel2 = BrowserViewModel.this;
                    th = Result.exceptionOrNull-impl(result2);
                    if (th != null) {
                        mutableStateFlow2 = browserViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow2.getValue();
                            browserUiState = (BrowserUiState) value2;
                            wireGuardStatus = new WireGuardStatus(false, 0L, 0L, null, null, 0L, th.getMessage(), 62, null);
                            message = th.getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                        } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "WireGuard failed: " + message, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, wireGuardStatus, "", "", 0L, null, null, false, 0.0f, false, false, -1, -524289, 8071, null)));
                    }
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 1:
                    ProxyConfig directCfg3 = (ProxyConfig) this.L$0;
                    ResultKt.throwOnFailure($result);
                    directCfg = directCfg3;
                    mutableStateFlow = BrowserViewModel.this._uiState;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, directCfg, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -32769, -1, 8191, null)));
                    BrowserViewModel.pushCurrentExtensionConfig$default(BrowserViewModel.this, false, directCfg, false, false, false, 29, null);
                    this.L$0 = null;
                    this.label = 2;
                    objM19connectWireGuardgIAlus = BrowserViewModel.this.getVpnManager().m19connectWireGuardgIAlus(this.$confText, (Continuation) this);
                    if (objM19connectWireGuardgIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = objM19connectWireGuardgIAlus;
                    wgStatus = (WireGuardStatus) BrowserViewModel.this.getVpnManager().getStatus().getValue();
                    browserViewModel = BrowserViewModel.this;
                    if (Result.isSuccess-impl(result)) {
                        vpnProbeResult = (VpnProbeResult) result;
                        mutableStateFlow3 = browserViewModel._uiState;
                        while (true) {
                            value3 = mutableStateFlow3.getValue();
                            result2 = result;
                            if (!mutableStateFlow3.compareAndSet(value3, BrowserUiState.copy$default((BrowserUiState) value3, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "WireGuard UP: " + vpnProbeResult.getIp() + " (" + vpnProbeResult.getCountry() + ") · " + vpnProbeResult.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, wgStatus, vpnProbeResult.getIp(), vpnProbeResult.getCountry(), vpnProbeResult.getLatencyMs(), null, null, false, 0.0f, false, false, -1, -524289, 8071, null))) {
                                result = result2;
                            }
                        }
                    } else {
                        result2 = result;
                    }
                    browserViewModel2 = BrowserViewModel.this;
                    th = Result.exceptionOrNull-impl(result2);
                    if (th != null) {
                        mutableStateFlow2 = browserViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow2.getValue();
                            browserUiState = (BrowserUiState) value2;
                            wireGuardStatus = new WireGuardStatus(false, 0L, 0L, null, null, 0L, th.getMessage(), 62, null);
                            message = th.getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                        } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "WireGuard failed: " + message, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, wireGuardStatus, "", "", 0L, null, null, false, 0.0f, false, false, -1, -524289, 8071, null)));
                    }
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    result = ((Result) $result).unbox-impl();
                    wgStatus = (WireGuardStatus) BrowserViewModel.this.getVpnManager().getStatus().getValue();
                    browserViewModel = BrowserViewModel.this;
                    if (Result.isSuccess-impl(result)) {
                        vpnProbeResult = (VpnProbeResult) result;
                        mutableStateFlow3 = browserViewModel._uiState;
                        while (true) {
                            value3 = mutableStateFlow3.getValue();
                            result2 = result;
                            if (!mutableStateFlow3.compareAndSet(value3, BrowserUiState.copy$default((BrowserUiState) value3, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "WireGuard UP: " + vpnProbeResult.getIp() + " (" + vpnProbeResult.getCountry() + ") · " + vpnProbeResult.getLatencyMs() + "ms", false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, wgStatus, vpnProbeResult.getIp(), vpnProbeResult.getCountry(), vpnProbeResult.getLatencyMs(), null, null, false, 0.0f, false, false, -1, -524289, 8071, null))) {
                                result = result2;
                            }
                        }
                    } else {
                        result2 = result;
                    }
                    browserViewModel2 = BrowserViewModel.this;
                    th = Result.exceptionOrNull-impl(result2);
                    if (th != null) {
                        mutableStateFlow2 = browserViewModel2._uiState;
                        do {
                            value2 = mutableStateFlow2.getValue();
                            browserUiState = (BrowserUiState) value2;
                            wireGuardStatus = new WireGuardStatus(false, 0L, 0L, null, null, 0L, th.getMessage(), 62, null);
                            message = th.getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                        } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, "WireGuard failed: " + message, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, wireGuardStatus, "", "", 0L, null, null, false, 0.0f, false, false, -1, -524289, 8071, null)));
                    }
                    BrowserViewModel.this.syncTelemetryAndWidgets();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$connectWireGuard$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$connectWireGuard$3$1", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ ProxyConfig $directCfg;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ BrowserViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(BrowserViewModel browserViewModel, ProxyConfig proxyConfig, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = browserViewModel;
                this.$directCfg = proxyConfig;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                Continuation<Unit> anonymousClass1 = new AnonymousClass1(this.this$0, this.$directCfg, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object obj;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        BrowserViewModel browserViewModel = this.this$0;
                        ProxyConfig proxyConfig = this.$directCfg;
                        try {
                            Result.Companion companion = Result.Companion;
                            browserViewModel.proxyStore.save(proxyConfig);
                            obj = Result.constructor-impl(Unit.INSTANCE);
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        return Result.box-impl(obj);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void setSearchEngine(SearchEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.statsStore.setSearchEngine(engine);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, engine, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -524289, -1, 8191, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void updateAppearanceConfig(AppearanceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.appearanceStore.save(config);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, config, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -9, 8191, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void clearAllBrowsingData() {
        Object value;
        GeckoRuntime runtime = this.app.getGeckoRuntime();
        runtime.getStorageController().clearData(512L);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, this.historyStore.clearAll(), null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -8388609, -1, 8191, null)));
    }

    public final void openFindInPage() {
        Object value;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, "", 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -4, 8191, null)));
    }

    public final void updateFindInPage(String query) {
        Object value;
        Intrinsics.checkNotNullParameter(query, "query");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value2 = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, query, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -2, 8191, null))) {
                break;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
        if (StringsKt.isBlank(query)) {
            getGeckoSession().getFinder().clear();
            MutableStateFlow<BrowserUiState> mutableStateFlow3 = this._uiState;
            do {
                value = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -3, 8191, null)));
            return;
        }
        Intrinsics.checkNotNull(getGeckoSession().getFinder().find(query, 0).accept(new GeckoResult.Consumer() { // from class: com.universalbrowser.app.browser.BrowserViewModel$$ExternalSyntheticLambda6
            public final void accept(Object obj) {
                BrowserViewModel.updateFindInPage$lambda$2(this.f$0, (GeckoSession.FinderResult) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFindInPage$lambda$2(BrowserViewModel this$0, GeckoSession.FinderResult res) {
        Object value;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this$0._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, res != null ? res.total : 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -3, 8191, null)));
    }

    public final void findNext() {
        String query = ((BrowserUiState) this._uiState.getValue()).getFindInPageQuery();
        if (query == null) {
            query = "";
        }
        if (!StringsKt.isBlank(query)) {
            getGeckoSession().getFinder().find(query, 0);
        }
    }

    public final void findPrevious() {
        String query = ((BrowserUiState) this._uiState.getValue()).getFindInPageQuery();
        if (query == null) {
            query = "";
        }
        if (!StringsKt.isBlank(query)) {
            getGeckoSession().getFinder().find(query, 1);
        }
    }

    public final void closeFindInPage() {
        Object value;
        getGeckoSession().getFinder().clear();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -4, 8191, null)));
    }

    public final void enqueueDirectDownload(String url) {
        Object value;
        Intrinsics.checkNotNullParameter(url, "url");
        DownloadRecord record = DownloadHelper.enqueueDirectUrl$default(DownloadHelper.INSTANCE, this.app, url, null, null, null, 28, null);
        if (record != null) {
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, this.downloadStore.add(record), null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -33554433, -1, 8191, null)));
        }
    }

    public final void downloadCurrentYouTube(boolean audioOnly) {
        BrowserUiState state = (BrowserUiState) this._uiState.getValue();
        String url = state.getCurrentUrl();
        if (!StringsKt.startsWith$default(url, "http", false, 2, (Object) null)) {
            Toast.makeText(this.app, "Open a video page first", 0).show();
            return;
        }
        String pageTitle = state.getPageTitle();
        if (StringsKt.isBlank(pageTitle)) {
            pageTitle = UrlUtils.INSTANCE.displayHost(url);
        }
        String title = pageTitle;
        getMediaDownloadEngine().start(url, title, audioOnly ? RabbitMediaKind.AUDIO : RabbitMediaKind.VIDEO, (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? 0L : 0L, (56 & 32) != 0 ? "" : null);
        Toast.makeText(this.app, audioOnly ? "Downloading MP3 to Downloads/RabbitBrowser/Audio…" : "Downloading merged MP4 to Downloads/RabbitBrowser/Videos…", 0).show();
    }

    public final void playCurrentYouTubeAdFreeInVlc() {
        Object value;
        String url = ((BrowserUiState) this._uiState.getValue()).getCurrentUrl();
        if (YouTubeStreamExtractor.INSTANCE.isYouTubeVideoUrl(url)) {
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, true, -1, -1, 4095, null)));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00122(url, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$playCurrentYouTubeAdFreeInVlc$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$playCurrentYouTubeAdFreeInVlc$2", f = "BrowserViewModel.kt", i = {}, l = {1359}, m = "invokeSuspend", n = {}, nl = {1362}, s = {}, v = 2)
    static final class C00122 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00122(String str, Continuation<? super C00122> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new C00122(this.$url, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objWithContext;
            Object value;
            String videoUrl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String playUrl = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BrowserViewModel$playCurrentYouTubeAdFreeInVlc$2$streams$1(this.$url, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ExtractedYouTubeStreams streams = (ExtractedYouTubeStreams) objWithContext;
            MutableStateFlow mutableStateFlow = BrowserViewModel.this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 4095, null)));
            if (streams != null && (videoUrl = streams.getVideoUrl()) != null) {
                playUrl = videoUrl;
            } else if (streams != null) {
                playUrl = streams.getAudioUrl();
            }
            if (playUrl == null || streams == null) {
                Toast.makeText(BrowserViewModel.this.app, "Could not open stream in VLC", 0).show();
            } else {
                BrowserViewModel.this.openVlcWorkspace(playUrl, streams.getTitle());
            }
            return Unit.INSTANCE;
        }
    }

    public final void startSleepTimer(int minutes) {
        Object value;
        Job job = this.sleepTimerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (minutes > 0) {
            this.sleepTimerJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00152(minutes, this, null), 3, (Object) null);
            return;
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -513, -1, 8191, null)));
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$startSleepTimer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$startSleepTimer$2", f = "BrowserViewModel.kt", i = {0}, l = {1382}, m = "invokeSuspend", n = {"remaining"}, nl = {1383}, s = {"L$0"}, v = 2)
    static final class C00152 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $minutes;
        Object L$0;
        int label;
        final /* synthetic */ BrowserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00152(int i, BrowserViewModel browserViewModel, Continuation<? super C00152> continuation) {
            super(2, continuation);
            this.$minutes = i;
            this.this$0 = browserViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00152(this.$minutes, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0032  */
        /* JADX WARN: Code duplicated, block: B:15:0x00ff A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00fd -> B:16:0x0100). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r93) {
            /*
                Method dump skipped, instruction units count: 464
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.universalbrowser.app.browser.BrowserViewModel.C00152.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static /* synthetic */ void loadInitialUrlIfNeeded$default(BrowserViewModel browserViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        browserViewModel.loadInitialUrlIfNeeded(str, z);
    }

    public final void loadInitialUrlIfNeeded(String intentUrl, boolean standalonePwa) {
        Object value;
        String target = null;
        if (intentUrl != null && !StringsKt.isBlank(intentUrl)) {
            target = intentUrl;
        }
        if (target != null) {
            this.hasLoadedInitialPage = true;
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, standalonePwa ? ActiveWorkspace.STANDALONE_PWA : ActiveWorkspace.BROWSER, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, -1, 8191, null)));
            loadInput(target);
            return;
        }
        if (!this.hasLoadedInitialPage) {
            this.hasLoadedInitialPage = true;
            goHome();
        }
    }

    public final void loadInput(String rawInput) {
        BrowserViewModel browserViewModel = this;
        Intrinsics.checkNotNullParameter(rawInput, "rawInput");
        String url = UrlUtils.INSTANCE.toNavigableUrl(rawInput, ((BrowserUiState) browserViewModel._uiState.getValue()).getSearchEngine());
        ManagedTab tab = browserViewModel.managedTabs.get(browserViewModel.activeTabIndex);
        tab.setUrl(url);
        if (UrlUtils.INSTANCE.isHomeUrl(url)) {
            tab.setTitle("New Tab");
            tab.setLoading(false);
            tab.setProgress(100);
            syncActiveTabToUi$default(browserViewModel, false, 1, null);
            return;
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = browserViewModel._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, url, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, browserViewModel.bookmarkStore.isBookmarked(url), null, null, null, null, browserViewModel.buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -138412034, -1, 8191, null))) {
                getGeckoSession().loadUri(url);
                return;
            }
            browserViewModel = this;
        }
    }

    public final void openWebApp(InstalledWebApp webApp) {
        Object value;
        Intrinsics.checkNotNullParameter(webApp, "webApp");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.STANDALONE_PWA, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, -1, 8191, null)));
        loadInput(webApp.getUrl());
    }

    public final void installCurrentPageAsWebApp() {
        Object value;
        BrowserUiState state = (BrowserUiState) this._uiState.getValue();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, this.webAppStore.install(state.getPageTitle(), state.getCurrentUrl(), (24 & 4) != 0 ? "profile_main" : state.getActiveProfileId(), (24 & 8) != 0 ? "" : null, (24 & 16) != 0 ? "#38BDF8" : null), null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -16777217, -1, 8191, null)));
    }

    public final void uninstallWebApp(String id) {
        Object value;
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, this.webAppStore.uninstall(id, ((BrowserUiState) this._uiState.getValue()).getActiveProfileId()), null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -16777217, -1, 8191, null)));
    }

    public final void removeDownloadRecord(long downloadId) {
        Object value;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, this.downloadStore.remove(downloadId), null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -33554433, -1, 8191, null)));
    }

    public final void removeHistoryItem(String id) {
        Object value;
        Intrinsics.checkNotNullParameter(id, "id");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, this.historyStore.remove(id), null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -8388609, -1, 8191, null)));
    }

    public final void clearHistory() {
        Object value;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, this.historyStore.clearAll(), null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -8388609, -1, 8191, null)));
    }

    public static /* synthetic */ void cloneApp$default(BrowserViewModel browserViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        browserViewModel.cloneApp(str, str2, z);
    }

    public final void cloneApp(String name, String url, boolean useProfileLogin) {
        Object next;
        String activeProfileId;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        BrowserUiState state = (BrowserUiState) this._uiState.getValue();
        Iterator it = state.getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((BrowserProfile) next).getId(), state.getActiveProfileId()));
        BrowserProfile profile = (BrowserProfile) next;
        ClonedAppStore clonedAppStore = this.clonedAppStore;
        String navigableUrl$default = UrlUtils.toNavigableUrl$default(UrlUtils.INSTANCE, url, null, 2, null);
        String activeProfileId2 = state.getActiveProfileId();
        if (profile == null || (activeProfileId = profile.getContextId()) == null) {
            activeProfileId = state.getActiveProfileId();
        }
        Iterable updated = ClonedAppStore.cloneApp$default(clonedAppStore, name, navigableUrl$default, activeProfileId2, activeProfileId, useProfileLogin, null, null, 96, null);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            BrowserUiState browserUiState = (BrowserUiState) value;
            Collection arrayList = new ArrayList();
            for (Object obj : updated) {
                BrowserUiState state2 = state;
                if (Intrinsics.areEqual(((ClonedApp) obj).getProfileId(), state2.getActiveProfileId())) {
                    arrayList.add(obj);
                }
                state = state2;
            }
            BrowserUiState state3 = state;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, (List) arrayList, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -134217729, 8191, null))) {
                return;
            } else {
                state = state3;
            }
        }
    }

    public final void renameClonedApp(String id, String newName) throws JSONException {
        Object value;
        BrowserUiState browserUiState;
        Collection arrayList;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Iterable iterableRename = this.clonedAppStore.rename(id, newName);
        Iterable iterable = this.managedTabs;
        Collection arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            if (Intrinsics.areEqual(((ManagedTab) obj).getCloneId(), id)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = ((List) arrayList2).iterator();
        while (it.hasNext()) {
            ((ManagedTab) it.next()).setCloneName(StringsKt.take(StringsKt.trim(newName).toString(), 60));
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
            arrayList = new ArrayList();
            for (Object obj2 : iterableRename) {
                if (Intrinsics.areEqual(((ClonedApp) obj2).getProfileId(), browserUiState.getActiveProfileId())) {
                    arrayList.add(obj2);
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, buildTabSummaries(), null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, (List) arrayList, buildCloneTabSummaries(), null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -134217729, -402653185, 8191, null)));
    }

    /* JADX INFO: renamed from: pauseKetchDownload-IoAF18A, reason: not valid java name */
    public final Object m9pauseKetchDownloadIoAF18A(int id) {
        try {
            Result.Companion companion = Result.Companion;
            getKetchBridge().pause(id);
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: resumeKetchDownload-IoAF18A, reason: not valid java name */
    public final Object m10resumeKetchDownloadIoAF18A(int id) {
        try {
            Result.Companion companion = Result.Companion;
            getKetchBridge().resume(id);
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: cancelKetchDownload-IoAF18A, reason: not valid java name */
    public final Object m7cancelKetchDownloadIoAF18A(int id) {
        try {
            Result.Companion companion = Result.Companion;
            getKetchBridge().cancel(id);
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: retryKetchDownload-IoAF18A, reason: not valid java name */
    public final Object m11retryKetchDownloadIoAF18A(int id) {
        try {
            Result.Companion companion = Result.Companion;
            getKetchBridge().retry(id);
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: renamed from: deleteKetchDownload-IoAF18A, reason: not valid java name */
    public final Object m8deleteKetchDownloadIoAF18A(int id) {
        try {
            Result.Companion companion = Result.Companion;
            getKetchBridge().clear(id);
            return Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void pauseMediaDownload(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getMediaDownloadEngine().pause(id);
    }

    public final void resumeMediaDownload(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getMediaDownloadEngine().resume(id);
    }

    public final void cancelMediaDownload(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getMediaDownloadEngine().cancel(id);
    }

    public final void retryMediaDownload(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getMediaDownloadEngine().retry(id);
    }

    public final void removeMediaDownload(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getMediaDownloadEngine().remove(id);
    }

    public final void downloadCurrentPageMedia(RabbitMediaKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        BrowserUiState state = (BrowserUiState) this._uiState.getValue();
        String url = state.getCurrentUrl();
        if (UrlUtils.INSTANCE.isHomeUrl(url) || !StringsKt.startsWith$default(url, "http", false, 2, (Object) null)) {
            Toast.makeText(this.app, "Open a video or audio page first", 0).show();
            return;
        }
        String pageTitle = state.getPageTitle();
        if (StringsKt.isBlank(pageTitle)) {
            pageTitle = UrlUtils.INSTANCE.displayHost(url);
        }
        String title = pageTitle;
        getMediaDownloadEngine().start(url, title, kind, (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? 0L : 0L, (56 & 32) != 0 ? "" : null);
        Toast.makeText(this.app, kind == RabbitMediaKind.AUDIO ? "Downloading audio (MP3)…" : "Downloading video + audio (MP4)…", 0).show();
    }

    public static /* synthetic */ void downloadDetectedMedia$default(BrowserViewModel browserViewModel, String str, RabbitMediaKind rabbitMediaKind, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        browserViewModel.downloadDetectedMedia(str, rabbitMediaKind, str2);
    }

    public final void downloadDetectedMedia(String url, RabbitMediaKind kind, String title) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(title, "title");
        if (StringsKt.isBlank(url)) {
            return;
        }
        MediaDownloadEngine mediaDownloadEngine = getMediaDownloadEngine();
        String str = title;
        if (StringsKt.isBlank(str)) {
            String pageTitle = ((BrowserUiState) this._uiState.getValue()).getPageTitle();
            if (StringsKt.isBlank(pageTitle)) {
                pageTitle = "Media";
            }
            str = pageTitle;
        }
        mediaDownloadEngine.start(url, str, kind, (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? 0L : 0L, (56 & 32) != 0 ? "" : null);
    }

    public final void importPlaylistFromUrl(String rawUrl) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
        String url = UrlUtils.toNavigableUrl$default(UrlUtils.INSTANCE, rawUrl, null, 2, null);
        if (!StringsKt.startsWith$default(url, "http", false, 2, (Object) null)) {
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, "Enter a valid playlist URL", null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 8187, null)));
        } else {
            if (((BrowserUiState) this._uiState.getValue()).isImportingPlaylist()) {
                return;
            }
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = this._uiState;
            do {
                value = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, true, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 8185, null)));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00113(url, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$importPlaylistFromUrl$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$importPlaylistFromUrl$3", f = "BrowserViewModel.kt", i = {}, l = {1523}, m = "invokeSuspend", n = {}, nl = {1524}, s = {}, v = 2)
    static final class C00113 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00113(String str, Continuation<? super C00113> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new C00113(this.$url, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objWithContext;
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BrowserViewModel$importPlaylistFromUrl$3$imported$1(BrowserViewModel.this, this.$url, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            PlaylistImportResult imported = (PlaylistImportResult) objWithContext;
            if (imported == null) {
                MutableStateFlow mutableStateFlow = BrowserViewModel.this._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, "Could not read this playlist (is yt-dlp available?)", null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 8185, null)));
                return Unit.INSTANCE;
            }
            Iterable<PlaylistImportEntry> entries = imported.getEntries();
            BrowserViewModel browserViewModel = BrowserViewModel.this;
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
            for (PlaylistImportEntry playlistImportEntry : entries) {
                String title = playlistImportEntry.getTitle();
                if (StringsKt.isBlank(title)) {
                    title = playlistImportEntry.getUrl();
                }
                arrayList.add(new PlaylistTrack(null, title, playlistImportEntry.getUrl(), PlaylistCsvParser.INSTANCE.detectPlatform(playlistImportEntry.getUrl(), ((BrowserUiState) browserViewModel._uiState.getValue()).getCustomPlatforms()), playlistImportEntry.getDurationSeconds(), playlistImportEntry.getThumbnailUrl(), 1, null));
            }
            List tracks = (List) arrayList;
            Iterable iterablePlus = CollectionsKt.plus(tracks, ((BrowserUiState) BrowserViewModel.this._uiState.getValue()).getPlaylistTracks());
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterablePlus) {
                if (hashSet.add(((PlaylistTrack) obj).getUrl())) {
                    arrayList2.add(obj);
                }
            }
            List<PlaylistTrack> listTake = CollectionsKt.take(arrayList2, 400);
            BrowserViewModel.this.playlistStore.saveTracks(listTake);
            MutableStateFlow mutableStateFlow2 = BrowserViewModel.this._uiState;
            while (true) {
                Object value2 = mutableStateFlow2.getValue();
                List<PlaylistTrack> list = listTake;
                if (mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, list, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, "Imported " + tracks.size() + " tracks from \"" + imported.getTitle() + "\"", null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -33, 8185, null))) {
                    return Unit.INSTANCE;
                }
                listTake = list;
            }
        }
    }

    public static /* synthetic */ void downloadWholePlaylist$default(BrowserViewModel browserViewModel, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        browserViewModel.downloadWholePlaylist(z, str);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    public final void downloadWholePlaylist(boolean audioOnly, String playlistName) {
        String name;
        BrowserUiState state = (BrowserUiState) this._uiState.getValue();
        if (state.getPlaylistTracks().isEmpty()) {
            Toast.makeText(this.app, "Import or add playlist tracks first", 0).show();
            return;
        }
        RabbitMediaKind kind = audioOnly ? RabbitMediaKind.AUDIO : RabbitMediaKind.VIDEO;
        if (playlistName == null) {
            name = "Rabbit Playlist";
        } else {
            name = !StringsKt.isBlank(playlistName) ? playlistName : null;
            if (name == null) {
                name = "Rabbit Playlist";
            }
        }
        Iterable<PlaylistTrack> playlistTracks = state.getPlaylistTracks();
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(playlistTracks, 10));
        for (PlaylistTrack playlistTrack : playlistTracks) {
            arrayList.add(new PlaylistImportEntry(playlistTrack.getTitle(), playlistTrack.getUrl(), 0L, null, 12, null));
        }
        List entries = (List) arrayList;
        getMediaDownloadEngine().startPlaylist(name, entries, kind);
        Toast.makeText(this.app, "Downloading " + entries.size() + " tracks to Downloads/RabbitBrowser/Playlists/" + name, 1).show();
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$convertAndLaunchApp$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$convertAndLaunchApp$1", f = "BrowserViewModel.kt", i = {}, l = {1576}, m = "invokeSuspend", n = {}, nl = {1579}, s = {}, v = 2)
    static final class C00071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cleanUrl;
        final /* synthetic */ boolean $isolated;
        final /* synthetic */ String $name;
        int label;
        final /* synthetic */ BrowserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00071(String str, BrowserViewModel browserViewModel, String str2, boolean z, Continuation<? super C00071> continuation) {
            super(2, continuation);
            this.$name = str;
            this.this$0 = browserViewModel;
            this.$cleanUrl = str2;
            this.$isolated = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00071(this.$name, this.this$0, this.$cleanUrl, this.$isolated, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x021a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:16:0x0069  */
        /* JADX WARN: Code duplicated, block: B:29:0x008d  */
        /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
        /* JADX WARN: Code duplicated, block: B:46:0x0104  */
        /* JADX WARN: Code duplicated, block: B:47:0x0109  */
        /* JADX WARN: Code duplicated, block: B:49:0x010c  */
        /* JADX WARN: Code duplicated, block: B:53:0x0121  */
        /* JADX WARN: Code duplicated, block: B:59:0x0146  */
        /* JADX WARN: Code duplicated, block: B:64:0x0154  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:71:0x01c1  */
        /* JADX WARN: Code duplicated, block: B:72:0x01c7  */
        /* JADX WARN: Code duplicated, block: B:77:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:79:0x0217  */
        /* JADX WARN: Code duplicated, block: B:84:0x02e3 A[LOOP:2: B:66:0x0177->B:84:0x02e3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:85:0x02ed A[LOOP:1: B:51:0x011b->B:85:0x02ed, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:88:0x0305  */
        /* JADX WARN: Code duplicated, block: B:95:0x0139 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:0x02dd A[SYNTHETIC] */
        /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v9 java.lang.Object, still in use, count: 2, list:
              (r11v9 java.lang.Object) from 0x00c4: PHI (r11 I:??) = (r11v1 java.lang.Object), (r11v9 java.lang.Object) binds: [B:36:0x00c3, B:92:0x00c4] A[DONT_GENERATE, DONT_INLINE]
              (r11v9 java.lang.Object A[D('element\2' java.lang.Object)]) from 0x00b1: CHECK_CAST (com.universalbrowser.app.data.BrowserProfile) (r11v9 java.lang.Object A[D('element\2' java.lang.Object)])
            	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
            	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
            	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
            	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
            	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
            	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
            	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
            	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r105) {
            /*
                Method dump skipped, instruction units count: 794
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.universalbrowser.app.browser.BrowserViewModel.C00071.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void convertAndLaunchApp(String name, String url, boolean isolated) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        String cleanUrl = UrlUtils.toNavigableUrl$default(UrlUtils.INSTANCE, url, null, 2, null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00071(name, this, cleanUrl, isolated, null), 3, (Object) null);
    }

    public final void launchClonedApp(ClonedApp clone) {
        Object next;
        Object value;
        String strBuildContextId;
        Object value2;
        Intrinsics.checkNotNullParameter(clone, "clone");
        Iterator it = this.managedTabs.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ManagedTab) next).getCloneId(), clone.getId()));
        ManagedTab existing = (ManagedTab) next;
        if (existing != null) {
            int idx = this.managedTabs.indexOf(existing);
            if (idx != this.activeTabIndex) {
                this.activeTabIndex = idx;
                syncActiveTabToUi(true);
            }
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.STANDALONE_PWA, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, clone.getThemeColor(), null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, Integer.MAX_VALUE, 8191, null)));
            if (UrlUtils.INSTANCE.isHomeUrl(existing.getUrl()) && !UrlUtils.INSTANCE.isHomeUrl(clone.getUrl())) {
                existing.getSession().loadUri(clone.getUrl());
                return;
            }
            return;
        }
        String contextId = clone.getContextId();
        if (StringsKt.isBlank(contextId)) {
            if (clone.getUsesProfileLogin()) {
                strBuildContextId = resolveProfileContextId(clone.getProfileId());
            } else {
                strBuildContextId = ProfileSessionFactory.INSTANCE.buildContextId(clone.getProfileId(), StringsKt.take(clone.getId(), 8));
            }
            contextId = strBuildContextId;
        }
        String resolvedContext = contextId;
        ManagedTab created = createManagedTab(false, clone.getUrl(), clone.getProfileId(), resolvedContext, clone.getId(), clone.getName(), clone.getThemeColor(), clone.getIconUrl());
        this.managedTabs.add(created);
        this.activeTabIndex = CollectionsKt.getLastIndex(this.managedTabs);
        MutableStateFlow<BrowserUiState> mutableStateFlow2 = this._uiState;
        do {
            value = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.STANDALONE_PWA, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, clone.getThemeColor(), null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, Integer.MAX_VALUE, 8191, null)));
        syncActiveTabToUi(true);
        created.getSession().loadUri(clone.getUrl());
    }

    public final void removeClonedApp(String id) throws JSONException {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator it = ((BrowserUiState) this._uiState.getValue()).getClonedApps().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((ClonedApp) next).getId(), id));
        ClonedApp removedClone = (ClonedApp) next;
        Iterable iterableRemove = this.clonedAppStore.remove(id);
        Iterable iterable = this.managedTabs;
        Collection arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (Intrinsics.areEqual(((ManagedTab) obj).getCloneId(), id)) {
                arrayList.add(obj);
            }
        }
        for (ManagedTab managedTab : (List) arrayList) {
            int iIndexOf = this.managedTabs.indexOf(managedTab);
            if (iIndexOf >= 0) {
                this.managedTabs.remove(iIndexOf);
                try {
                    Result.Companion companion = Result.Companion;
                    BrowserViewModel browserViewModel = this;
                    managedTab.getSession().close();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
        }
        if (removedClone != null && !removedClone.getUsesProfileLogin() && !StringsKt.isBlank(removedClone.getContextId())) {
            try {
                Result.Companion companion3 = Result.Companion;
                this.app.getGeckoRuntime().getStorageController().clearDataForSessionContext(removedClone.getContextId());
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        if (this.managedTabs.isEmpty()) {
            this.managedTabs.add(createManagedTab$default(this, false, "universal://home", ((BrowserUiState) this._uiState.getValue()).getActiveProfileId(), resolveActiveProfileContextId(), null, null, null, null, 240, null));
        }
        this.activeTabIndex = RangesKt.coerceIn(this.activeTabIndex, 0, CollectionsKt.getLastIndex(this.managedTabs));
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        int i = 0;
        while (true) {
            Object value = mutableStateFlow.getValue();
            BrowserUiState browserUiState = (BrowserUiState) value;
            int i2 = 0;
            Collection arrayList2 = new ArrayList();
            for (Object obj2 : iterableRemove) {
                int i3 = i;
                int i4 = i2;
                if (Intrinsics.areEqual(((ClonedApp) obj2).getProfileId(), browserUiState.getActiveProfileId())) {
                    arrayList2.add(obj2);
                }
                i = i3;
                i2 = i4;
            }
            int i5 = i;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, (List) arrayList2, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -134217729, 8191, null))) {
                syncActiveTabToUi(true);
                return;
            }
            i = i5;
        }
    }

    public static /* synthetic */ void createProfile$default(BrowserViewModel browserViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "👤";
        }
        browserViewModel.createProfile(str, str2);
    }

    public final void createProfile(String name, String emoji) {
        Object value;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        List updated = ProfileStore.create$default(this.profileStore, name, emoji, null, 4, null);
        BrowserProfile created = (BrowserProfile) CollectionsKt.lastOrNull(updated);
        if (created == null) {
            return;
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, updated, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -536870913, 8191, null)));
        switchProfile(created.getId());
    }

    public final void switchProfile(String profileId) {
        Object next;
        Object obj;
        Object obj2;
        Object value;
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Iterator it = ((BrowserUiState) this._uiState.getValue()).getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((BrowserProfile) next).getId(), profileId));
        BrowserProfile profile = (BrowserProfile) next;
        if (profile == null) {
            return;
        }
        this.profileStore.setActiveId(profile.getId());
        int i = 0;
        Iterator<ManagedTab> it2 = this.managedTabs.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            ManagedTab managedTab = (ManagedTab) it2.next();
            if (!managedTab.getIsPrivate() && Intrinsics.areEqual(managedTab.getProfileId(), profile.getId()) && managedTab.getCloneId() == null) {
                break;
            } else {
                i++;
            }
        }
        int existingIdx = i;
        if (existingIdx >= 0) {
            this.activeTabIndex = existingIdx;
        } else {
            ManagedTab newTab = createManagedTab$default(this, false, "universal://home", profile.getId(), profile.getContextId(), null, null, null, null, 240, null);
            this.managedTabs.add(newTab);
            this.activeTabIndex = CollectionsKt.getLastIndex(this.managedTabs);
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(this.webAppStore.getAll(profile.getId()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        List profileApps = (List) obj;
        try {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(this.clonedAppStore.getAll(profile.getId()));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        List listEmptyList2 = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj2)) {
            obj2 = listEmptyList2;
        }
        List profileClones = (List) obj2;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, profileApps, null, null, null, null, 0, ActiveWorkspace.BROWSER, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, profileClones, null, null, profile.getId(), null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1090519041, -1207959553, 8191, null)));
        syncActiveTabToUi(true);
        syncTelemetryAndWidgets();
    }

    public final void deleteProfile(String profileId) throws JSONException {
        Object next;
        String contextId;
        List<BrowserProfile> listRemove;
        String nextActive;
        MutableStateFlow<BrowserUiState> mutableStateFlow;
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        if (Intrinsics.areEqual(profileId, "profile_main") || ((BrowserUiState) this._uiState.getValue()).getProfiles().size() <= 1) {
            return;
        }
        Iterator it = ((BrowserUiState) this._uiState.getValue()).getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((BrowserProfile) next).getId(), profileId));
        BrowserProfile browserProfile = (BrowserProfile) next;
        if (browserProfile == null || (contextId = browserProfile.getContextId()) == null) {
            contextId = profileId;
        }
        String targetContext = contextId;
        Iterable iterable = this.managedTabs;
        Collection arrayList = new ArrayList();
        Iterator it2 = iterable.iterator();
        while (true) {
            boolean z = false;
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            ManagedTab managedTab = (ManagedTab) next2;
            if (!managedTab.getIsPrivate() && Intrinsics.areEqual(managedTab.getProfileId(), profileId)) {
                z = true;
            }
            if (z) {
                arrayList.add(next2);
            }
        }
        for (ManagedTab managedTab2 : (List) arrayList) {
            int iIndexOf = this.managedTabs.indexOf(managedTab2);
            if (iIndexOf >= 0) {
                this.managedTabs.remove(iIndexOf);
                try {
                    Result.Companion companion = Result.Companion;
                    BrowserViewModel browserViewModel = this;
                    managedTab2.getSession().close();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
        }
        try {
            Result.Companion companion3 = Result.Companion;
            BrowserViewModel browserViewModel2 = this;
            StorageController storageController = browserViewModel2.app.getGeckoRuntime().getStorageController();
            Intrinsics.checkNotNullExpressionValue(storageController, "getStorageController(...)");
            storageController.clearDataForSessionContext(targetContext);
            Iterator it3 = browserViewModel2.webAppStore.getAll(profileId).iterator();
            while (it3.hasNext()) {
                storageController.clearDataForSessionContext(ProfileSessionFactory.INSTANCE.buildContextId(profileId, ((InstalledWebApp) it3.next()).getId()));
            }
            for (ClonedApp clonedApp : browserViewModel2.clonedAppStore.getAll(profileId)) {
                if (!clonedApp.getUsesProfileLogin() && !StringsKt.isBlank(clonedApp.getContextId())) {
                    storageController.clearDataForSessionContext(clonedApp.getContextId());
                }
            }
            Result.constructor-impl(Unit.INSTANCE);
            while (true) {
                Object value = mutableStateFlow.getValue();
                String nextActive2 = nextActive;
                if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, this.webAppStore.getAll(nextActive), null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, this.clonedAppStore.getAll(nextActive), null, listRemove, nextActive2, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -16777217, -1744830465, 8191, null))) {
                    syncActiveTabToUi(true);
                    syncTelemetryAndWidgets();
                    return;
                }
                nextActive = nextActive2;
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.webAppStore.clearProfile(profileId);
        this.clonedAppStore.clearProfile(profileId);
        listRemove = this.profileStore.remove(profileId);
        nextActive = this.profileStore.getActiveId();
        if (this.managedTabs.isEmpty()) {
            this.managedTabs.add(createManagedTab$default(this, false, "universal://home", nextActive, resolveProfileContextId(nextActive), null, null, null, null, 240, null));
        }
        this.activeTabIndex = RangesKt.coerceIn(this.activeTabIndex, 0, CollectionsKt.getLastIndex(this.managedTabs));
        mutableStateFlow = this._uiState;
    }

    public final void syncTelemetryAndWidgets() {
        Object next;
        BrowserUiState s = (BrowserUiState) this._uiState.getValue();
        Iterator it = s.getProfiles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((BrowserProfile) next).getId(), s.getActiveProfileId()));
        BrowserProfile activeProf = (BrowserProfile) next;
        boolean vpnUp = s.getWireGuardStatus().isUp() || (s.getProxyConfig().getEnabled() && !StringsKt.isBlank(s.getVpnVerifiedIp()));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), Dispatchers.getIO(), (CoroutineStart) null, new C00161(s, activeProf, vpnUp, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$syncTelemetryAndWidgets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$syncTelemetryAndWidgets$1", f = "BrowserViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {1810, 1811}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u241\\2", "$i$a$-runCatching-BrowserViewModel$syncTelemetryAndWidgets$1$2\\2\\1810\\0", "$this$launch", "$this$invokeSuspend_u24lambda_u242\\3", "$i$a$-runCatching-BrowserViewModel$syncTelemetryAndWidgets$1$3\\3\\1811\\0"}, nl = {1810, 1811}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 2)
    static final class C00161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrowserProfile $activeProf;
        final /* synthetic */ BrowserUiState $s;
        final /* synthetic */ boolean $vpnUp;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00161(BrowserUiState browserUiState, BrowserProfile browserProfile, boolean z, Continuation<? super C00161> continuation) {
            super(2, continuation);
            this.$s = browserUiState;
            this.$activeProf = browserProfile;
            this.$vpnUp = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00161 = BrowserViewModel.this.new C00161(this.$s, this.$activeProf, this.$vpnUp, continuation);
            c00161.L$0 = obj;
            return c00161;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00c5 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:37:0x00c6  */
        public final Object invokeSuspend(Object $result) {
            RabbitAppsVpnWidget rabbitAppsVpnWidget;
            UniversalBrowserApp universalBrowserApp;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            BrowserViewModel browserViewModel = BrowserViewModel.this;
                            final BrowserUiState browserUiState = this.$s;
                            final BrowserProfile browserProfile = this.$activeProf;
                            boolean z = this.$vpnUp;
                            try {
                                Result.Companion companion = Result.Companion;
                                RealTelemetryStore realTelemetryStore = RealTelemetryStore.INSTANCE;
                                UniversalBrowserApp universalBrowserApp2 = browserViewModel.app;
                                final boolean z2 = z;
                                realTelemetryStore.writeSnapshot(universalBrowserApp2, new Function1() { // from class: com.universalbrowser.app.browser.BrowserViewModel$syncTelemetryAndWidgets$1$$ExternalSyntheticLambda0
                                    public final Object invoke(Object obj) {
                                        return BrowserViewModel.C00161.invokeSuspend$lambda$0$0(browserUiState, browserProfile, z2, (TelemetrySnapshot) obj);
                                    }
                                });
                                Result.constructor-impl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th));
                            }
                            BrowserViewModel browserViewModel2 = BrowserViewModel.this;
                            Result.Companion companion3 = Result.Companion;
                            RabbitQuickWidget rabbitQuickWidget = new RabbitQuickWidget();
                            UniversalBrowserApp universalBrowserApp3 = browserViewModel2.app;
                            this.L$0 = $this$launch;
                            this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.I$0 = 0;
                            this.label = 1;
                            if (GlanceAppWidgetKt.updateAll(rabbitQuickWidget, universalBrowserApp3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.constructor-impl(Unit.INSTANCE);
                            BrowserViewModel browserViewModel3 = BrowserViewModel.this;
                            Result.Companion companion4 = Result.Companion;
                            rabbitAppsVpnWidget = new RabbitAppsVpnWidget();
                            universalBrowserApp = browserViewModel3.app;
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.I$0 = 0;
                            this.label = 2;
                            if (GlanceAppWidgetKt.updateAll(rabbitAppsVpnWidget, universalBrowserApp, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.constructor-impl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 1:
                            int i = this.I$0;
                            ResultKt.throwOnFailure($result);
                            Result.constructor-impl(Unit.INSTANCE);
                            BrowserViewModel browserViewModel4 = BrowserViewModel.this;
                            Result.Companion companion5 = Result.Companion;
                            rabbitAppsVpnWidget = new RabbitAppsVpnWidget();
                            universalBrowserApp = browserViewModel4.app;
                            this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.L$1 = SpillingKt.nullOutSpilledVariable($this$launch);
                            this.I$0 = 0;
                            this.label = 2;
                            if (GlanceAppWidgetKt.updateAll(rabbitAppsVpnWidget, universalBrowserApp, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Result.constructor-impl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        case 2:
                            int i2 = this.I$0;
                            ResultKt.throwOnFailure($result);
                            Result.constructor-impl(Unit.INSTANCE);
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th2) {
                    Result.Companion companion6 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            } catch (Throwable th3) {
                Result.Companion companion7 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TelemetrySnapshot invokeSuspend$lambda$0$0(BrowserUiState $s, BrowserProfile $activeProf, boolean $vpnUp, TelemetrySnapshot prev) {
            String name;
            int i;
            long totalTrackersBlocked = $s.getPrivacyStats().getTotalTrackersBlocked();
            double d = 1024;
            long estimatedDataSavedMb = (long) ($s.getPrivacyStats().getEstimatedDataSavedMb() * d * d);
            String activeProfileId = $s.getActiveProfileId();
            if ($activeProf == null || (name = $activeProf.getName()) == null) {
                name = "Main Profile";
            }
            String str = name;
            String vpnVerifiedIp = $s.getVpnVerifiedIp();
            String vpnVerifiedCountry = $s.getVpnVerifiedCountry();
            long vpnLatencyMs = $s.getVpnLatencyMs();
            Iterable<LiveDownloadTask> liveDownloads = $s.getLiveDownloads();
            if ((liveDownloads instanceof Collection) && ((Collection) liveDownloads).isEmpty()) {
                i = 0;
            } else {
                int i2 = 0;
                for (LiveDownloadTask liveDownloadTask : liveDownloads) {
                    liveDownloads = liveDownloads;
                    if ((liveDownloadTask.getStatus() == Status.SUCCESS || liveDownloadTask.getStatus() == Status.FAILED || liveDownloadTask.getStatus() == Status.CANCELLED) ? false : true) {
                        i2++;
                        if (i2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i = i2;
            }
            return prev.copy(totalTrackersBlocked, estimatedDataSavedMb, activeProfileId, str, $vpnUp, vpnVerifiedIp, vpnVerifiedCountry, vpnLatencyMs, i);
        }
    }

    public final void openEmbeddedNativeApp() {
        Object value;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.EMBEDDED_NATIVE_APP, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, -1, 8191, null)));
    }

    public static /* synthetic */ void returnToBrowser$default(BrowserViewModel browserViewModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        browserViewModel.returnToBrowser(str);
    }

    public final void returnToBrowser(String optionalUrl) {
        Object value;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.BROWSER, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, -1, 8191, null)));
        String str = optionalUrl;
        if (!(str == null || StringsKt.isBlank(str))) {
            loadInput(optionalUrl);
        }
    }

    public final void goBack() {
        if (((BrowserUiState) this._uiState.getValue()).getCanGoBack()) {
            getGeckoSession().goBack();
        }
    }

    public final void goForward() {
        if (((BrowserUiState) this._uiState.getValue()).getCanGoForward()) {
            getGeckoSession().goForward();
        }
    }

    public final void reloadOrStop() {
        if (UrlUtils.INSTANCE.isHomeUrl(((BrowserUiState) this._uiState.getValue()).getCurrentUrl())) {
            return;
        }
        if (((BrowserUiState) this._uiState.getValue()).isLoading()) {
            getGeckoSession().stop();
        } else {
            getGeckoSession().reload();
        }
    }

    public final void goHome() {
        Object value;
        ManagedTab tab = this.managedTabs.get(this.activeTabIndex);
        tab.setUrl("universal://home");
        tab.setTitle("New Tab");
        tab.setLoading(false);
        tab.setProgress(100);
        tab.getSession().stop();
        tab.getSession().loadUri("about:blank");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.BROWSER, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, -1, 8191, null)));
        syncActiveTabToUi$default(this, false, 1, null);
    }

    public final void toggleDesktopMode() {
        ManagedTab tab = this.managedTabs.get(this.activeTabIndex);
        boolean nextDesktop = !tab.getDesktopMode();
        tab.setDesktopMode(nextDesktop);
        tab.getSession().getSettings().setUserAgentMode(nextDesktop ? 1 : 0);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            boolean nextDesktop2 = nextDesktop;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, nextDesktop2, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1048577, -1, 8191, null))) {
                break;
            } else {
                nextDesktop = nextDesktop2;
            }
        }
        if (!UrlUtils.INSTANCE.isHomeUrl(tab.getUrl())) {
            tab.getSession().reload();
        }
    }

    public final void toggleBookmark() {
        List<Bookmark> listAdd;
        Object value;
        BrowserUiState state = (BrowserUiState) this._uiState.getValue();
        if (state.isCurrentPageBookmarked()) {
            listAdd = this.bookmarkStore.remove(state.getCurrentUrl());
        } else {
            listAdd = this.bookmarkStore.add(state.getPageTitle(), state.getCurrentUrl());
        }
        List<Bookmark> list = listAdd;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, list, !state.isCurrentPageBookmarked(), null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -6291457, -1, 8191, null)));
    }

    public final void removeBookmark(String url) {
        BrowserViewModel browserViewModel = this;
        Intrinsics.checkNotNullParameter(url, "url");
        List<Bookmark> listRemove = browserViewModel.bookmarkStore.remove(url);
        MutableStateFlow<BrowserUiState> mutableStateFlow = browserViewModel._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            BrowserUiState browserUiState = (BrowserUiState) value;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, listRemove, browserViewModel.bookmarkStore.isBookmarked(browserUiState.getCurrentUrl()), null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -6291457, -1, 8191, null))) {
                return;
            } else {
                browserViewModel = this;
            }
        }
    }

    public final void toggleBackgroundPlay(boolean enabled) throws JSONException {
        BrowserViewModel browserViewModel = this;
        AppearanceConfig next = AppearanceConfig.copy$default(((BrowserUiState) browserViewModel._uiState.getValue()).getAppearanceConfig(), null, null, null, false, false, false, enabled, false, false, 447, null);
        browserViewModel.appearanceStore.save(next);
        for (ManagedTab managedTab : browserViewModel.managedTabs) {
            try {
                Result.Companion companion = Result.Companion;
                managedTab.getSession().getSettings().setSuspendMediaWhenInactive(!enabled);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = browserViewModel._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            AppearanceConfig next2 = next;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, next2, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -9, 8191, null))) {
                pushCurrentExtensionConfig$default(browserViewModel, false, null, false, enabled, next2.getBlockShorts(), 7, null);
                return;
            } else {
                browserViewModel = this;
                next = next2;
            }
        }
    }

    public final void toggleBlockShorts(boolean enabled) throws JSONException {
        AppearanceConfig next;
        AppearanceConfig next2 = AppearanceConfig.copy$default(((BrowserUiState) this._uiState.getValue()).getAppearanceConfig(), null, null, null, false, false, false, false, enabled, false, 383, null);
        this.appearanceStore.save(next2);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            next = next2;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, next, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -9, 8191, null))) {
                break;
            } else {
                next2 = next;
            }
        }
        this.app.pushExtensionConfig(((BrowserUiState) this._uiState.getValue()).getShieldEnabled(), ((BrowserUiState) this._uiState.getValue()).getProxyConfig(), ((BrowserUiState) this._uiState.getValue()).getFingerprintProtection(), next.getBackgroundPlayEnabled(), enabled);
        if (!UrlUtils.INSTANCE.isHomeUrl(((BrowserUiState) this._uiState.getValue()).getCurrentUrl())) {
            getGeckoSession().reload();
        }
    }

    public final void cyclePlaybackSpeed() throws JSONException {
        List speeds = CollectionsKt.listOf(new Float[]{Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(3.0f)});
        float current = ((BrowserUiState) this._uiState.getValue()).getPlaybackSpeed();
        int idx = 0;
        Iterator it = speeds.iterator();
        while (true) {
            if (it.hasNext()) {
                if (Math.abs(((Number) it.next()).floatValue() - current) < 0.05f) {
                    break;
                } else {
                    idx++;
                }
            } else {
                idx = -1;
                break;
            }
        }
        float next = ((Number) speeds.get((idx + 1) % speeds.size())).floatValue();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            List speeds2 = speeds;
            float next2 = next;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, next, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -16385, 8191, null))) {
                this.app.sendMediaControl(next2, ((BrowserUiState) this._uiState.getValue()).isMediaLooping());
                return;
            } else {
                next = next2;
                speeds = speeds2;
            }
        }
    }

    public final void toggleMediaLoop() throws JSONException {
        boolean next = !((BrowserUiState) this._uiState.getValue()).isMediaLooping();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            boolean next2 = next;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, next, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -32769, 8191, null))) {
                this.app.sendMediaControl(((BrowserUiState) this._uiState.getValue()).getPlaybackSpeed(), next2);
                return;
            }
            next = next2;
        }
    }

    public final void toggleReaderMode() throws JSONException {
        boolean next = !((BrowserUiState) this._uiState.getValue()).isReaderMode();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            boolean next2 = next;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, next, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -65537, 8191, null))) {
                this.app.sendReaderMode(next2);
                return;
            }
            next = next2;
        }
    }

    public final void toggleSplitScreen() {
        Object value;
        BrowserUiState browserUiState;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, !browserUiState.isSplitScreen(), null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1048577, 8191, null)));
    }

    public final int importCsvFromUri(Uri uri) {
        Object obj;
        String text;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.Companion;
            InputStream inputStreamOpenInputStream = this.app.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                text = null;
            } else {
                Reader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            obj = Result.constructor-impl(text);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String text2 = (String) obj;
        if (text2 == null) {
            return 0;
        }
        return importCsvText$default(this, text2, false, 2, null);
    }

    public static /* synthetic */ int importCsvText$default(BrowserViewModel browserViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return browserViewModel.importCsvText(str, z);
    }

    public final int importCsvText(String rawText, boolean autoPlayFirst) {
        Object next;
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        BrowserUiState state = (BrowserUiState) this._uiState.getValue();
        Iterator it = state.getCustomPlatforms().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((CustomPlatformRule) next).getId(), state.getSelectedCustomPlatformId()));
        CustomPlatformRule activeCustom = (CustomPlatformRule) next;
        List<PlaylistTrack> csvOrLinks = PlaylistCsvParser.INSTANCE.parseCsvOrLinks(rawText, state.getSelectedTargetPlatform(), activeCustom, state.getCustomPlatforms());
        if (csvOrLinks.isEmpty()) {
            return 0;
        }
        List<PlaylistTrack> listPlus = CollectionsKt.plus(csvOrLinks, state.getPlaylistTracks());
        this.playlistStore.saveTracks(listPlus);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            List<PlaylistTrack> list = listPlus;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, list, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -33, 8191, null))) {
                break;
            }
            listPlus = list;
        }
        if (autoPlayFirst) {
            playPlaylistTrack(0);
        }
        return csvOrLinks.size();
    }

    public final void playPlaylistTrack(int index) {
        Object value;
        PlaylistTrack track = (PlaylistTrack) CollectionsKt.getOrNull(((BrowserUiState) this._uiState.getValue()).getPlaylistTracks(), index);
        if (track == null) {
            return;
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.BROWSER, null, null, 0, null, null, null, null, null, null, null, Integer.valueOf(index), false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1073741825, -513, 8191, null)));
        loadInput(track.getUrl());
    }

    public final void playNextPlaylistTrack() {
        List<PlaylistTrack> playlistTracks = ((BrowserUiState) this._uiState.getValue()).getPlaylistTracks();
        if (playlistTracks.isEmpty()) {
            return;
        }
        Integer activePlaylistIndex = ((BrowserUiState) this._uiState.getValue()).getActivePlaylistIndex();
        int next = ((activePlaylistIndex != null ? activePlaylistIndex.intValue() : -1) + 1) % playlistTracks.size();
        playPlaylistTrack(next);
    }

    public final void playPrevPlaylistTrack() {
        List<PlaylistTrack> playlistTracks = ((BrowserUiState) this._uiState.getValue()).getPlaylistTracks();
        if (playlistTracks.isEmpty()) {
            return;
        }
        Integer activePlaylistIndex = ((BrowserUiState) this._uiState.getValue()).getActivePlaylistIndex();
        int cur = activePlaylistIndex != null ? activePlaylistIndex.intValue() : 0;
        int prev = cur <= 0 ? CollectionsKt.getLastIndex(playlistTracks) : cur - 1;
        playPlaylistTrack(prev);
    }

    public final void removePlaylistTrack(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable playlistTracks = ((BrowserUiState) this._uiState.getValue()).getPlaylistTracks();
        Collection arrayList = new ArrayList();
        for (Object obj : playlistTracks) {
            if (!Intrinsics.areEqual(((PlaylistTrack) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        this.playlistStore.saveTracks(updated);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            List updated2 = updated;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, updated2, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -33, 8191, null))) {
                return;
            } else {
                updated = updated2;
            }
        }
    }

    public final void clearPlaylist() {
        Object value;
        this.playlistStore.saveTracks(CollectionsKt.emptyList());
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, CollectionsKt.emptyList(), null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -545, 8191, null)));
    }

    public static /* synthetic */ void setPlaylistTargetPlatform$default(BrowserViewModel browserViewModel, SocialPlatform socialPlatform, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        browserViewModel.setPlaylistTargetPlatform(socialPlatform, str);
    }

    public final void setPlaylistTargetPlatform(SocialPlatform platform, String customId) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.playlistStore.setTargetPlatform(platform);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, platform, customId, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -385, 8191, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void toggleAutoAddMode(boolean enabled) {
        Object value;
        this.playlistStore.setAutoAddMode(enabled);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, enabled, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1025, 8191, null)));
    }

    public final void addCustomPlatform(String name, String domainsCsv, String searchTemplate) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(domainsCsv, "domainsCsv");
        Intrinsics.checkNotNullParameter(searchTemplate, "searchTemplate");
        String cleanName = StringsKt.trim(name).toString();
        String cleanTemplate = StringsKt.trim(searchTemplate).toString();
        if (StringsKt.isBlank(cleanName) || StringsKt.isBlank(cleanTemplate)) {
            return;
        }
        Iterable iterableSplit$default = StringsKt.split$default(domainsCsv, new String[]{","}, false, 0, 6, (Object) null);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSplit$default, 10));
        Iterator it = iterableSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.trim((String) it.next()).toString());
        }
        Collection arrayList2 = new ArrayList();
        for (Object obj : (List) arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List domains = (List) arrayList2;
        CustomPlatformRule rule = new CustomPlatformRule(null, cleanName, domains, cleanTemplate, 1, null);
        List<CustomPlatformRule> listPlus = CollectionsKt.plus(CollectionsKt.listOf(rule), ((BrowserUiState) this._uiState.getValue()).getCustomPlatforms());
        this.playlistStore.saveCustomPlatforms(listPlus);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            List<CustomPlatformRule> list = listPlus;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, list, null, rule.getId(), null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -321, 8191, null))) {
                return;
            } else {
                listPlus = list;
            }
        }
    }

    public final void removeCustomPlatform(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable customPlatforms = ((BrowserUiState) this._uiState.getValue()).getCustomPlatforms();
        Collection arrayList = new ArrayList();
        for (Object obj : customPlatforms) {
            if (!Intrinsics.areEqual(((CustomPlatformRule) obj).getId(), id)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        this.playlistStore.saveCustomPlatforms(updated);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            BrowserUiState browserUiState = (BrowserUiState) value;
            List updated2 = updated;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, updated2, null, Intrinsics.areEqual(browserUiState.getSelectedCustomPlatformId(), id) ? null : browserUiState.getSelectedCustomPlatformId(), null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -321, 8191, null))) {
                return;
            } else {
                updated = updated2;
            }
        }
    }

    public final void toggleQuickPlaylistDock(boolean show) {
        Object value;
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, show, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -8193, 8191, null)));
    }

    public final String tapLikeAndAutoSort() throws JSONException {
        Object next;
        BrowserUiState state;
        int nextLikes;
        Iterable iterable;
        SmartPlaylist smartPlaylistCopy$default;
        Integer triggerLikes;
        BrowserUiState state2 = (BrowserUiState) this._uiState.getValue();
        String str = null;
        if (UrlUtils.INSTANCE.isHomeUrl(state2.getCurrentUrl())) {
            return null;
        }
        int nextLikes2 = state2.getCurrentVideoLikes() + 1;
        Iterator it = state2.getSmartPlaylists().iterator();
        do {
            if (it.hasNext()) {
                next = it.next();
                triggerLikes = ((SmartPlaylist) next).getTriggerLikes();
            } else {
                next = null;
                break;
            }
        } while (!(triggerLikes != null && triggerLikes.intValue() == nextLikes2));
        SmartPlaylist matched = (SmartPlaylist) next;
        if (matched == null) {
            int nextLikes3 = nextLikes2;
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            while (true) {
                Object value = mutableStateFlow.getValue();
                int nextLikes4 = nextLikes3;
                String str2 = str;
                if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, nextLikes4, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -4097, 8191, null))) {
                    return str2;
                }
                nextLikes3 = nextLikes4;
                str = str2;
            }
        } else {
            String pageTitle = state2.getPageTitle();
            if (StringsKt.isBlank(pageTitle)) {
                pageTitle = UrlUtils.INSTANCE.displayHost(state2.getCurrentUrl());
            }
            PlaylistTrack track = new PlaylistTrack(null, pageTitle, state2.getCurrentUrl(), PlaylistCsvParser.INSTANCE.detectPlatform(state2.getCurrentUrl(), state2.getCustomPlatforms()), 0L, null, 49, null);
            Iterable<SmartPlaylist> smartPlaylists = state2.getSmartPlaylists();
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(smartPlaylists, 10));
            for (SmartPlaylist smartPlaylist : smartPlaylists) {
                if (Intrinsics.areEqual(smartPlaylist.getId(), matched.getId())) {
                    List listListOf = CollectionsKt.listOf(track);
                    Iterable tracks = smartPlaylist.getTracks();
                    Collection arrayList2 = new ArrayList();
                    for (Object obj : tracks) {
                        BrowserUiState state3 = state2;
                        int nextLikes5 = nextLikes2;
                        Iterable iterable2 = smartPlaylists;
                        if (!Intrinsics.areEqual(((PlaylistTrack) obj).getUrl(), track.getUrl())) {
                            arrayList2.add(obj);
                        }
                        smartPlaylists = iterable2;
                        nextLikes2 = nextLikes5;
                        state2 = state3;
                    }
                    state = state2;
                    nextLikes = nextLikes2;
                    iterable = smartPlaylists;
                    smartPlaylistCopy$default = SmartPlaylist.copy$default(smartPlaylist, null, null, null, CollectionsKt.plus(listListOf, (List) arrayList2), 7, null);
                } else {
                    state = state2;
                    nextLikes = nextLikes2;
                    iterable = smartPlaylists;
                    smartPlaylistCopy$default = smartPlaylist;
                }
                arrayList.add(smartPlaylistCopy$default);
                smartPlaylists = iterable;
                nextLikes2 = nextLikes;
                state2 = state;
            }
            int nextLikes6 = nextLikes2;
            List updatedPlaylists = (List) arrayList;
            this.playlistStore.saveSmartPlaylists(updatedPlaylists);
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = this._uiState;
            while (true) {
                Object value2 = mutableStateFlow2.getValue();
                List updatedPlaylists2 = updatedPlaylists;
                int nextLikes7 = nextLikes6;
                if (mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, updatedPlaylists2, nextLikes6, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -6145, 8191, null))) {
                    return nextLikes7 + " Likes! Auto-added to " + matched.getName();
                }
                nextLikes6 = nextLikes7;
                updatedPlaylists = updatedPlaylists2;
            }
        }
    }

    public final String addCurrentVideoToSmartPlaylist(String playlistId) throws JSONException {
        Object next;
        BrowserUiState state;
        Iterable iterable;
        int i;
        SmartPlaylist smartPlaylistCopy$default;
        String str = playlistId;
        Intrinsics.checkNotNullParameter(str, "playlistId");
        BrowserUiState state2 = (BrowserUiState) this._uiState.getValue();
        if (UrlUtils.INSTANCE.isHomeUrl(state2.getCurrentUrl())) {
            return null;
        }
        Iterator it = state2.getSmartPlaylists().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SmartPlaylist) next).getId(), str));
        SmartPlaylist targetPl = (SmartPlaylist) next;
        if (targetPl == null) {
            return null;
        }
        String pageTitle = state2.getPageTitle();
        if (StringsKt.isBlank(pageTitle)) {
            pageTitle = UrlUtils.INSTANCE.displayHost(state2.getCurrentUrl());
        }
        PlaylistTrack track = new PlaylistTrack(null, pageTitle, state2.getCurrentUrl(), PlaylistCsvParser.INSTANCE.detectPlatform(state2.getCurrentUrl(), state2.getCustomPlatforms()), 0L, null, 49, null);
        Iterable<SmartPlaylist> smartPlaylists = state2.getSmartPlaylists();
        int i2 = 0;
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(smartPlaylists, 10));
        for (SmartPlaylist smartPlaylist : smartPlaylists) {
            if (Intrinsics.areEqual(smartPlaylist.getId(), str)) {
                List listListOf = CollectionsKt.listOf(track);
                Iterable tracks = smartPlaylist.getTracks();
                Collection arrayList2 = new ArrayList();
                for (Object obj : tracks) {
                    BrowserUiState state3 = state2;
                    Iterable iterable2 = smartPlaylists;
                    int i3 = i2;
                    if (!Intrinsics.areEqual(((PlaylistTrack) obj).getUrl(), track.getUrl())) {
                        arrayList2.add(obj);
                    }
                    state2 = state3;
                    smartPlaylists = iterable2;
                    i2 = i3;
                }
                state = state2;
                iterable = smartPlaylists;
                i = i2;
                smartPlaylistCopy$default = SmartPlaylist.copy$default(smartPlaylist, null, null, null, CollectionsKt.plus(listListOf, (List) arrayList2), 7, null);
            } else {
                state = state2;
                iterable = smartPlaylists;
                i = i2;
                smartPlaylistCopy$default = smartPlaylist;
            }
            arrayList.add(smartPlaylistCopy$default);
            str = playlistId;
            state2 = state;
            smartPlaylists = iterable;
            i2 = i;
        }
        List updatedPlaylists = (List) arrayList;
        this.playlistStore.saveSmartPlaylists(updatedPlaylists);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            List updatedPlaylists2 = updatedPlaylists;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, updatedPlaylists2, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -2049, 8191, null))) {
                return "Added to " + targetPl.getName();
            }
            updatedPlaylists = updatedPlaylists2;
        }
    }

    public final void createSmartPlaylist(String name, Integer triggerLikes) throws JSONException {
        Intrinsics.checkNotNullParameter(name, "name");
        String clean = StringsKt.trim(name).toString();
        if (StringsKt.isBlank(clean)) {
            return;
        }
        SmartPlaylist newPl = new SmartPlaylist(null, clean, triggerLikes, null, 9, null);
        List<SmartPlaylist> listPlus = CollectionsKt.plus(((BrowserUiState) this._uiState.getValue()).getSmartPlaylists(), newPl);
        this.playlistStore.saveSmartPlaylists(listPlus);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            List<SmartPlaylist> list = listPlus;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, list, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -2049, 8191, null))) {
                return;
            } else {
                listPlus = list;
            }
        }
    }

    public final void deleteSmartPlaylist(String playlistId) throws JSONException {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Iterable smartPlaylists = ((BrowserUiState) this._uiState.getValue()).getSmartPlaylists();
        Collection arrayList = new ArrayList();
        for (Object obj : smartPlaylists) {
            if (!Intrinsics.areEqual(((SmartPlaylist) obj).getId(), playlistId)) {
                arrayList.add(obj);
            }
        }
        List updated = (List) arrayList;
        this.playlistStore.saveSmartPlaylists(updated);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            List updated2 = updated;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, updated2, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -2049, 8191, null))) {
                return;
            } else {
                updated = updated2;
            }
        }
    }

    public final void playSmartPlaylist(String playlistId) {
        Object next;
        Object value;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Iterator it = ((BrowserUiState) this._uiState.getValue()).getSmartPlaylists().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SmartPlaylist) next).getId(), playlistId));
        SmartPlaylist pl = (SmartPlaylist) next;
        if (pl == null || pl.getTracks().isEmpty()) {
            return;
        }
        this.playlistStore.saveTracks(pl.getTracks());
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, pl.getTracks(), null, null, null, 0, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -545, 8191, null)));
        loadInput(((PlaylistTrack) CollectionsKt.first(pl.getTracks())).getUrl());
    }

    public final void exportSmartPlaylistCsv(String playlistId) {
        Object next;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Iterator it = ((BrowserUiState) this._uiState.getValue()).getSmartPlaylists().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((SmartPlaylist) next).getId(), playlistId));
        SmartPlaylist pl = (SmartPlaylist) next;
        if (pl == null) {
            return;
        }
        if (pl.getTracks().isEmpty()) {
            Toast.makeText(this.app, pl.getName() + " has no tracks to export", 0).show();
            return;
        }
        String strTrim = StringsKt.trim(new Regex("[^a-zA-Z0-9._-]").replace(pl.getName(), "_"), new char[]{'_'});
        if (StringsKt.isBlank(strTrim)) {
            strTrim = "smart_playlist";
        }
        String safeName = strTrim;
        String fileName = safeName + ".csv";
        StringBuilder sb = new StringBuilder();
        sb.append("Title,Platform,URL").append('\n');
        for (PlaylistTrack playlistTrack : pl.getTracks()) {
            sb.append(exportSmartPlaylistCsv$csvCell(playlistTrack.getTitle()));
            sb.append(',');
            sb.append(exportSmartPlaylistCsv$csvCell(playlistTrack.getDetectedPlatform()));
            sb.append(',');
            sb.append(exportSmartPlaylistCsv$csvCell(playlistTrack.getUrl())).append('\n');
        }
        String csvContent = sb.toString();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), Dispatchers.getIO(), (CoroutineStart) null, new C00101(fileName, csvContent, null), 2, (Object) null);
    }

    private static final String exportSmartPlaylistCsv$csvCell(String value) {
        String escaped = StringsKt.replace$default(value, "\"", "\"\"", false, 4, (Object) null);
        return "\"" + escaped + "\"";
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$exportSmartPlaylistCsv$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$exportSmartPlaylistCsv$1", f = "BrowserViewModel.kt", i = {0, 0}, l = {2169}, m = "invokeSuspend", n = {"$this$launch", "result"}, nl = {2175}, s = {"L$0", "L$1"}, v = 2)
    static final class C00101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $csvContent;
        final /* synthetic */ String $fileName;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00101(String str, String str2, Continuation<? super C00101> continuation) {
            super(2, continuation);
            this.$fileName = str;
            this.$csvContent = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00101 = BrowserViewModel.this.new C00101(this.$fileName, this.$csvContent, continuation);
            c00101.L$0 = obj;
            return c00101;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object result;
            String str;
            CoroutineScope $this$launch = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BrowserViewModel browserViewModel = BrowserViewModel.this;
                    String str2 = this.$fileName;
                    String str3 = this.$csvContent;
                    try {
                        Result.Companion companion = Result.Companion;
                        if (Build.VERSION.SDK_INT >= 29) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("_display_name", str2);
                            contentValues.put("mime_type", "text/csv");
                            contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
                            ContentResolver contentResolver = browserViewModel.app.getContentResolver();
                            Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                            if (uriInsert == null) {
                                throw new IllegalStateException("MediaStore insert returned null".toString());
                            }
                            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                            if (outputStreamOpenOutputStream != null) {
                                OutputStream outputStream = outputStreamOpenOutputStream;
                                try {
                                    byte[] bytes = str3.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                    outputStream.write(bytes);
                                    Unit unit = Unit.INSTANCE;
                                    CloseableKt.closeFinally(outputStream, (Throwable) null);
                                    str = "Exported to Downloads/" + str2;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(outputStream, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                throw new IllegalStateException("Unable to open output stream".toString());
                            }
                        } else {
                            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
                            if (externalStoragePublicDirectory == null && (externalStoragePublicDirectory = browserViewModel.app.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)) == null) {
                                externalStoragePublicDirectory = browserViewModel.app.getFilesDir();
                            }
                            if (!externalStoragePublicDirectory.exists()) {
                                externalStoragePublicDirectory.mkdirs();
                            }
                            File file = new File(externalStoragePublicDirectory, str2);
                            FilesKt.writeText(file, str3, Charsets.UTF_8);
                            str = "Exported to " + file.getAbsolutePath();
                        }
                        result = Result.constructor-impl(str);
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.Companion;
                        result = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable($this$launch);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(result);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getMain(), new C00021(result, BrowserViewModel.this, null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    Object obj = this.L$1;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object result2 = Unit.INSTANCE;
            return result2;
        }

        /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$exportSmartPlaylistCsv$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BrowserViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
        @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$exportSmartPlaylistCsv$1$1", f = "BrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class C00021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Object $result;
            int label;
            final /* synthetic */ BrowserViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00021(Object obj, BrowserViewModel browserViewModel, Continuation<? super C00021> continuation) {
                super(2, continuation);
                this.$result = obj;
                this.this$0 = browserViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00021(this.$result, this.this$0, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Object obj = this.$result;
                        Throwable th = Result.exceptionOrNull-impl(obj);
                        if (th != null) {
                            String localizedMessage = th.getLocalizedMessage();
                            if (localizedMessage == null) {
                                localizedMessage = "Unknown error";
                            }
                            obj = "Export failed: " + localizedMessage;
                        }
                        String msg = (String) obj;
                        Toast.makeText(this.this$0.app, msg, 1).show();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$scanLocalMusic$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$scanLocalMusic$1", f = "BrowserViewModel.kt", i = {}, l = {2181}, m = "invokeSuspend", n = {}, nl = {2184}, s = {}, v = 2)
    static final class C00131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00131(Continuation<? super C00131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BrowserViewModel.this.new C00131(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object objWithContext;
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BrowserViewModel$scanLocalMusic$1$found$1(BrowserViewModel.this, null), (Continuation) this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List found = (List) objWithContext;
            MutableStateFlow mutableStateFlow = BrowserViewModel.this._uiState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, found, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -2097153, 8191, null)));
            return Unit.INSTANCE;
        }
    }

    public final void scanLocalMusic() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00131(null), 3, (Object) null);
    }

    public final void playLocalAudio(final int index) {
        final LocalAudioTrack track = (LocalAudioTrack) CollectionsKt.getOrNull(((BrowserUiState) this._uiState.getValue()).getLocalAudioTracks(), index);
        if (track == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            final BrowserViewModel browserViewModel = this;
            MediaPlayer mediaPlayer = browserViewModel.localMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            final MediaPlayer mediaPlayer2 = new MediaPlayer();
            mediaPlayer2.setDataSource(browserViewModel.app, track.getContentUri());
            mediaPlayer2.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.universalbrowser.app.browser.BrowserViewModel$$ExternalSyntheticLambda3
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer3) {
                    BrowserViewModel.playLocalAudio$lambda$0$0$0(this.f$0, track, index, mediaPlayer3);
                }
            });
            mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.universalbrowser.app.browser.BrowserViewModel$$ExternalSyntheticLambda4
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer3) {
                    this.f$0.playNextLocalAudio();
                }
            });
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.universalbrowser.app.browser.BrowserViewModel$$ExternalSyntheticLambda5
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                    return BrowserViewModel.playLocalAudio$lambda$0$0$2(mediaPlayer2, browserViewModel, mediaPlayer3, i, i2);
                }
            });
            mediaPlayer2.prepareAsync();
            browserViewModel.localMediaPlayer = mediaPlayer2;
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playLocalAudio$lambda$0$0$0(BrowserViewModel $this_runCatching, LocalAudioTrack $track, int $index, MediaPlayer mp) {
        Object value;
        mp.start();
        Map<Long, Integer> mapIncrement = $this_runCatching.musicCountStore.increment($track.getId());
        MutableStateFlow<BrowserUiState> mutableStateFlow = $this_runCatching._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, Integer.valueOf($index), true, null, null, mapIncrement, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -79691777, 8191, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playLocalAudio$lambda$0$0$2(MediaPlayer $this_apply, BrowserViewModel $this_runCatching, MediaPlayer mp, int i, int i2) {
        Object value;
        try {
            Result.Companion companion = Result.Companion;
            mp.reset();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = $this_runCatching._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -8388609, 8191, null)));
        return true;
    }

    public final void togglePlayPauseLocalAudio() {
        Object value;
        Object value2;
        MediaPlayer mp = this.localMediaPlayer;
        if (mp == null) {
            BrowserViewModel browserViewModel = this;
            if (!((BrowserUiState) browserViewModel._uiState.getValue()).getLocalAudioTracks().isEmpty()) {
                browserViewModel.playLocalAudio(0);
                return;
            }
            return;
        }
        if (mp.isPlaying()) {
            mp.pause();
            MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
            do {
                value2 = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -8388609, 8191, null)));
            return;
        }
        mp.start();
        MutableStateFlow<BrowserUiState> mutableStateFlow2 = this._uiState;
        do {
            value = mutableStateFlow2.getValue();
        } while (!mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, true, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -8388609, 8191, null)));
    }

    public final void playNextLocalAudio() {
        List<LocalAudioTrack> localAudioTracks = ((BrowserUiState) this._uiState.getValue()).getLocalAudioTracks();
        if (localAudioTracks.isEmpty()) {
            return;
        }
        Integer currentAudioIndex = ((BrowserUiState) this._uiState.getValue()).getCurrentAudioIndex();
        int next = ((currentAudioIndex != null ? currentAudioIndex.intValue() : -1) + 1) % localAudioTracks.size();
        playLocalAudio(next);
    }

    public final void playPrevLocalAudio() {
        List<LocalAudioTrack> localAudioTracks = ((BrowserUiState) this._uiState.getValue()).getLocalAudioTracks();
        if (localAudioTracks.isEmpty()) {
            return;
        }
        Integer currentAudioIndex = ((BrowserUiState) this._uiState.getValue()).getCurrentAudioIndex();
        int cur = currentAudioIndex != null ? currentAudioIndex.intValue() : 0;
        int prev = cur <= 0 ? CollectionsKt.getLastIndex(localAudioTracks) : cur - 1;
        playLocalAudio(prev);
    }

    public final void setAudioTickTimer(Integer minutes) {
        Object value;
        Job job = this.audioTimerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (minutes != null && minutes.intValue() > 0) {
            this.audioTimerJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope((ViewModel) this), (CoroutineContext) null, (CoroutineStart) null, new C00142(minutes, this, null), 3, (Object) null);
            return;
        }
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -50331649, 8191, null)));
    }

    /* JADX INFO: renamed from: com.universalbrowser.app.browser.BrowserViewModel$setAudioTickTimer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.universalbrowser.app.browser.BrowserViewModel$setAudioTickTimer$2", f = "BrowserViewModel.kt", i = {0}, l = {2258}, m = "invokeSuspend", n = {"remaining"}, nl = {2259}, s = {"L$0"}, v = 2)
    static final class C00142 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $minutes;
        Object L$0;
        int label;
        final /* synthetic */ BrowserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00142(Integer num, BrowserViewModel browserViewModel, Continuation<? super C00142> continuation) {
            super(2, continuation);
            this.$minutes = num;
            this.this$0 = browserViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00142(this.$minutes, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0187  */
        /* JADX WARN: Code duplicated, block: B:15:0x0197 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x0198  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0198 -> B:17:0x019b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r94) {
            /*
                Method dump skipped, instruction units count: 862
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.universalbrowser.app.browser.BrowserViewModel.C00142.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static /* synthetic */ void openVlcWorkspace$default(BrowserViewModel browserViewModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = "VLC Media Player";
        }
        browserViewModel.openVlcWorkspace(str, str2);
    }

    public final void openVlcWorkspace(String url, String title) {
        Object value;
        BrowserUiState browserUiState;
        Object value2;
        Intrinsics.checkNotNullParameter(title, "title");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
            browserUiState = (BrowserUiState) value;
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default(browserUiState, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.VLC_PLAYER, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, url == null ? browserUiState.getVlcCurrentUrl() : url, title, false, 0.0f, false, false, -1073741825, -1, 7807, null)));
        String str = url;
        if (!(str == null || StringsKt.isBlank(str))) {
            getVlcEngine().playUrl(url, ((BrowserUiState) this._uiState.getValue()).getVlcLoop(), ((BrowserUiState) this._uiState.getValue()).getVlcSpeed());
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = this._uiState;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, BrowserUiState.copy$default((BrowserUiState) value2, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, true, 0.0f, false, false, -1, -1, 7679, null)));
        }
    }

    public final void playVlcUri(Uri uri, String title) {
        Uri uri2 = uri;
        Intrinsics.checkNotNullParameter(uri2, "uri");
        Intrinsics.checkNotNullParameter(title, "title");
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, ActiveWorkspace.VLC_PLAYER, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, uri2.toString(), title, true, 0.0f, false, false, -1073741825, -1, 7295, null))) {
                getVlcEngine().playUri(uri, ((BrowserUiState) this._uiState.getValue()).getVlcLoop(), ((BrowserUiState) this._uiState.getValue()).getVlcSpeed());
                return;
            }
            uri2 = uri;
        }
    }

    public final void toggleVlcPlayPause() {
        boolean playing = getVlcEngine().togglePlayPause();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, playing, 0.0f, false, false, -1, -1, 7679, null))) {
                return;
            } else {
                mutableStateFlow = mutableStateFlow2;
            }
        }
    }

    public final void stopVlc() {
        Object value;
        getVlcEngine().stop();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 7679, null)));
    }

    public final void cycleVlcSpeed() {
        List speeds = CollectionsKt.listOf(new Float[]{Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(3.0f)});
        float cur = ((BrowserUiState) this._uiState.getValue()).getVlcSpeed();
        int i = 0;
        Iterator it = speeds.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((Number) it.next()).floatValue() == cur) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        float next = ((Number) speeds.get((i + 1) % speeds.size())).floatValue();
        getVlcEngine().setRate(next);
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            MutableStateFlow<BrowserUiState> mutableStateFlow2 = mutableStateFlow;
            float next2 = next;
            if (mutableStateFlow2.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, next2, false, false, -1, -1, 7167, null))) {
                return;
            }
            mutableStateFlow = mutableStateFlow2;
            next = next2;
        }
    }

    public final void toggleVlcLoop() {
        boolean next;
        boolean next2 = !((BrowserUiState) this._uiState.getValue()).getVlcLoop();
        MutableStateFlow<BrowserUiState> mutableStateFlow = this._uiState;
        while (true) {
            Object value = mutableStateFlow.getValue();
            next = next2;
            if (mutableStateFlow.compareAndSet(value, BrowserUiState.copy$default((BrowserUiState) value, null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, next2, false, -1, -1, 6143, null))) {
                break;
            } else {
                next2 = next;
            }
        }
        String curUrl = ((BrowserUiState) this._uiState.getValue()).getVlcCurrentUrl();
        String str = curUrl;
        if (!(str == null || StringsKt.isBlank(str)) && ((BrowserUiState) this._uiState.getValue()).getVlcIsPlaying()) {
            getVlcEngine().playUrl(curUrl, next, ((BrowserUiState) this._uiState.getValue()).getVlcSpeed());
        }
    }

    public final void seekVlc(float percent) {
        getVlcEngine().seekPercent(percent);
    }

    protected void onCleared() {
        super.onCleared();
        Job job = this.sleepTimerJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.audioTimerJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Job job3 = this.vpnJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        Job job4 = this.blockedFlushJob;
        if (job4 != null) {
            Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        MediaPlayer mediaPlayer = this.localMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.localMediaPlayer = null;
        if (this.vlcEngineLazy.isInitialized()) {
            ((VlcMediaPlayerEngine) this.vlcEngineLazy.getValue()).release();
        }
        boolean keepPlaying = ((BrowserUiState) this._uiState.getValue()).isMediaPlaying() && ((BrowserUiState) this._uiState.getValue()).getAppearanceConfig().getBackgroundPlayEnabled();
        ManagedTab managedTab = (ManagedTab) CollectionsKt.getOrNull(this.managedTabs, this.activeTabIndex);
        GeckoSession activeSession = managedTab != null ? managedTab.getSession() : null;
        if (keepPlaying && activeSession != null && activeSession.isOpen()) {
            this.app.setBackgroundPlayingSession(activeSession);
            for (ManagedTab managedTab2 : this.managedTabs) {
                if (!Intrinsics.areEqual(managedTab2.getSession(), activeSession) && managedTab2.getSession().isOpen()) {
                    managedTab2.getSession().close();
                }
            }
        } else {
            MediaPlaybackService.INSTANCE.notifyStop(this.app);
            for (ManagedTab managedTab3 : this.managedTabs) {
                if (managedTab3.getSession().isOpen()) {
                    managedTab3.getSession().close();
                }
            }
        }
        this.managedTabs.clear();
    }
}
