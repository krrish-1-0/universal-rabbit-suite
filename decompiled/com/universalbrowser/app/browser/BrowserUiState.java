package com.universalbrowser.app.browser;

import com.universalbrowser.app.DetectedMediaItem;
import com.universalbrowser.app.core.vpn.WireGuardStatus;
import com.universalbrowser.app.data.AppearanceConfig;
import com.universalbrowser.app.data.Bookmark;
import com.universalbrowser.app.data.BrowserProfile;
import com.universalbrowser.app.data.ClonedApp;
import com.universalbrowser.app.data.CustomPlatformRule;
import com.universalbrowser.app.data.DownloadRecord;
import com.universalbrowser.app.data.FreeProxyNode;
import com.universalbrowser.app.data.HistoryItem;
import com.universalbrowser.app.data.InstalledWebApp;
import com.universalbrowser.app.data.LocalAudioTrack;
import com.universalbrowser.app.data.PlaylistTrack;
import com.universalbrowser.app.data.PrivacyStats;
import com.universalbrowser.app.data.ProxyConfig;
import com.universalbrowser.app.data.SearchEngine;
import com.universalbrowser.app.data.SmartPlaylist;
import com.universalbrowser.app.data.SocialPlatform;
import com.universalbrowser.app.util.LiveDownloadTask;
import com.universalbrowser.app.util.MediaDownloadTask;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserViewModel.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes15.dex */
@Metadata(d1 = {"\u0000ç\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b±\u0001\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018\u0012\b\b\u0002\u0010 \u001a\u00020\b\u0012\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0018\u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0018\u0012\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0018\u0012\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0018\u0012\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0018\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\b\b\u0002\u0010,\u001a\u00020\u0006\u0012\b\b\u0002\u0010-\u001a\u00020.\u0012\b\b\u0002\u0010/\u001a\u000200\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u00102\u001a\u00020\u0006\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00105\u001a\u000206\u0012\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0018\u0012\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u0018\u0012\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0018\u0012\b\b\u0002\u0010=\u001a\u00020>\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010A\u001a\u00020\b\u0012\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u0018\u0012\b\b\u0002\u0010D\u001a\u00020\u0006\u0012\b\b\u0002\u0010E\u001a\u00020\b\u0012\b\b\u0002\u0010F\u001a\u00020G\u0012\b\b\u0002\u0010H\u001a\u00020\b\u0012\b\b\u0002\u0010I\u001a\u00020\b\u0012\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u0018\u0012\b\b\u0002\u0010L\u001a\u00020\b\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010N\u001a\u00020\b\u0012\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u0018\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010R\u001a\u00020\b\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0006\u0012\u0014\b\u0002\u0010U\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u00060V\u0012\u000e\b\u0002\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u0018\u0012\u000e\b\u0002\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u0018\u0012\u000e\b\u0002\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0\u0018\u0012\b\b\u0002\u0010^\u001a\u00020\u0003\u0012\b\b\u0002\u0010_\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\u0018\u0012\b\b\u0002\u0010b\u001a\u00020\b\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010d\u001a\u00020e\u0012\b\b\u0002\u0010f\u001a\u00020\u0003\u0012\b\b\u0002\u0010g\u001a\u00020\u0003\u0012\b\b\u0002\u0010h\u001a\u00020W\u0012\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010j\u001a\u00020\u0003\u0012\b\b\u0002\u0010k\u001a\u00020\b\u0012\b\b\u0002\u0010l\u001a\u00020G\u0012\b\b\u0002\u0010m\u001a\u00020\b\u0012\b\b\u0002\u0010n\u001a\u00020\b¢\u0006\u0004\bo\u0010pJ\n\u0010Ã\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Ä\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010Å\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ç\u0001\u001a\u00020\bHÆ\u0003J\n\u0010È\u0001\u001a\u00020\bHÆ\u0003J\n\u0010É\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ê\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ë\u0001\u001a\u00020\bHÆ\u0003J\u0011\u0010Ì\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010zJ\n\u0010Í\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Î\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ï\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ð\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ñ\u0001\u001a\u00020\bHÆ\u0003J\n\u0010Ò\u0001\u001a\u00020\u0015HÆ\u0003J\n\u0010Ó\u0001\u001a\u00020\u0006HÆ\u0003J\u0010\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018HÆ\u0003J\n\u0010Õ\u0001\u001a\u00020\u001aHÆ\u0003J\n\u0010Ö\u0001\u001a\u00020\u001cHÆ\u0003J\n\u0010×\u0001\u001a\u00020\bHÆ\u0003J\u0010\u0010Ø\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018HÆ\u0003J\n\u0010Ù\u0001\u001a\u00020\bHÆ\u0003J\u0010\u0010Ú\u0001\u001a\b\u0012\u0004\u0012\u00020\"0\u0018HÆ\u0003J\u0010\u0010Û\u0001\u001a\b\u0012\u0004\u0012\u00020$0\u0018HÆ\u0003J\u0010\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020&0\u0018HÆ\u0003J\u0010\u0010Ý\u0001\u001a\b\u0012\u0004\u0012\u00020(0\u0018HÆ\u0003J\u0010\u0010Þ\u0001\u001a\b\u0012\u0004\u0012\u00020*0\u0018HÆ\u0003J\n\u0010ß\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010à\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010á\u0001\u001a\u00020.HÆ\u0003J\n\u0010â\u0001\u001a\u000200HÆ\u0003J\f\u0010ã\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010ä\u0001\u001a\u00020\u0006HÆ\u0003J\f\u0010å\u0001\u001a\u0004\u0018\u000104HÆ\u0003J\n\u0010æ\u0001\u001a\u000206HÆ\u0003J\u0010\u0010ç\u0001\u001a\b\u0012\u0004\u0012\u0002080\u0018HÆ\u0003J\u0010\u0010è\u0001\u001a\b\u0012\u0004\u0012\u00020:0\u0018HÆ\u0003J\u0010\u0010é\u0001\u001a\b\u0012\u0004\u0012\u00020<0\u0018HÆ\u0003J\n\u0010ê\u0001\u001a\u00020>HÆ\u0003J\f\u0010ë\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010ì\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010zJ\n\u0010í\u0001\u001a\u00020\bHÆ\u0003J\u0010\u0010î\u0001\u001a\b\u0012\u0004\u0012\u00020C0\u0018HÆ\u0003J\n\u0010ï\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010ð\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ñ\u0001\u001a\u00020GHÆ\u0003J\n\u0010ò\u0001\u001a\u00020\bHÆ\u0003J\n\u0010ó\u0001\u001a\u00020\bHÆ\u0003J\u0010\u0010ô\u0001\u001a\b\u0012\u0004\u0012\u00020K0\u0018HÆ\u0003J\n\u0010õ\u0001\u001a\u00020\bHÆ\u0003J\f\u0010ö\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010÷\u0001\u001a\u00020\bHÆ\u0003J\u0010\u0010ø\u0001\u001a\b\u0012\u0004\u0012\u00020P0\u0018HÆ\u0003J\u0011\u0010ù\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010zJ\n\u0010ú\u0001\u001a\u00020\bHÆ\u0003J\u0011\u0010û\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010zJ\u0011\u0010ü\u0001\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010zJ\u0016\u0010ý\u0001\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u00060VHÆ\u0003J\u0010\u0010þ\u0001\u001a\b\u0012\u0004\u0012\u00020Y0\u0018HÆ\u0003J\u0010\u0010ÿ\u0001\u001a\b\u0012\u0004\u0012\u00020[0\u0018HÆ\u0003J\u0010\u0010\u0080\u0002\u001a\b\u0012\u0004\u0012\u00020]0\u0018HÆ\u0003J\n\u0010\u0081\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0082\u0002\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0083\u0002\u001a\b\u0012\u0004\u0012\u00020a0\u0018HÆ\u0003J\n\u0010\u0084\u0002\u001a\u00020\bHÆ\u0003J\f\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0086\u0002\u001a\u00020eHÆ\u0003J\n\u0010\u0087\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0088\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0089\u0002\u001a\u00020WHÆ\u0003J\f\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u008b\u0002\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008c\u0002\u001a\u00020\bHÆ\u0003J\n\u0010\u008d\u0002\u001a\u00020GHÆ\u0003J\n\u0010\u008e\u0002\u001a\u00020\bHÆ\u0003J\n\u0010\u008f\u0002\u001a\u00020\bHÆ\u0003J\u009a\u0007\u0010\u0090\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00062\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00182\b\b\u0002\u0010 \u001a\u00020\b2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00182\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00182\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00182\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00182\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00182\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00062\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00102\u001a\u00020\u00062\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\b\b\u0002\u00105\u001a\u0002062\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002080\u00182\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00182\u000e\b\u0002\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u00182\b\b\u0002\u0010=\u001a\u00020>2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010A\u001a\u00020\b2\u000e\b\u0002\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u00182\b\b\u0002\u0010D\u001a\u00020\u00062\b\b\u0002\u0010E\u001a\u00020\b2\b\b\u0002\u0010F\u001a\u00020G2\b\b\u0002\u0010H\u001a\u00020\b2\b\b\u0002\u0010I\u001a\u00020\b2\u000e\b\u0002\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u00182\b\b\u0002\u0010L\u001a\u00020\b2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010N\u001a\u00020\b2\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u00182\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010R\u001a\u00020\b2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010U\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u00060V2\u000e\b\u0002\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u00182\u000e\b\u0002\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u00182\u000e\b\u0002\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0\u00182\b\b\u0002\u0010^\u001a\u00020\u00032\b\b\u0002\u0010_\u001a\u00020\u00032\u000e\b\u0002\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\u00182\b\b\u0002\u0010b\u001a\u00020\b2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010d\u001a\u00020e2\b\b\u0002\u0010f\u001a\u00020\u00032\b\b\u0002\u0010g\u001a\u00020\u00032\b\b\u0002\u0010h\u001a\u00020W2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010j\u001a\u00020\u00032\b\b\u0002\u0010k\u001a\u00020\b2\b\b\u0002\u0010l\u001a\u00020G2\b\b\u0002\u0010m\u001a\u00020\b2\b\b\u0002\u0010n\u001a\u00020\bHÆ\u0001¢\u0006\u0003\u0010\u0091\u0002J\u0016\u0010\u0092\u0002\u001a\u00020\b2\t\u0010\u0093\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010\u0094\u0002\u001a\u00020\u0006HÖ\u0081\u0004J\u000b\u0010\u0095\u0002\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bt\u0010uR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010vR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bw\u0010vR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bx\u0010vR\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010vR\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010vR\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010vR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010{\u001a\u0004\by\u0010zR\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b|\u0010vR\u0011\u0010\u0010\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b}\u0010vR\u0011\u0010\u0011\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b~\u0010vR\u0011\u0010\u0012\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010vR\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010vR\u0013\u0010\u0014\u001a\u00020\u0015¢\u0006\n\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0012\u0010\u0016\u001a\u00020\u0006¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010uR\u0019\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0013\u0010\u0019\u001a\u00020\u001a¢\u0006\n\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0013\u0010\u001b\u001a\u00020\u001c¢\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0012\u0010\u001d\u001a\u00020\b¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010vR\u0019\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u008a\u0001\u0010\u0084\u0001R\u0011\u0010 \u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010vR\u0019\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u008b\u0001\u0010\u0084\u0001R\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u008c\u0001\u0010\u0084\u0001R\u0019\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u008d\u0001\u0010\u0084\u0001R\u0019\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u0084\u0001R\u0019\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u008f\u0001\u0010\u0084\u0001R\u0012\u0010+\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010rR\u0012\u0010,\u001a\u00020\u0006¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010uR\u0013\u0010-\u001a\u00020.¢\u0006\n\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0013\u0010/\u001a\u000200¢\u0006\n\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0014\u00101\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010rR\u0012\u00102\u001a\u00020\u0006¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010uR\u0015\u00103\u001a\u0004\u0018\u000104¢\u0006\n\n\u0000\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0013\u00105\u001a\u000206¢\u0006\n\n\u0000\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0019\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u009c\u0001\u0010\u0084\u0001R\u0019\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u009d\u0001\u0010\u0084\u0001R\u0019\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0018¢\u0006\n\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u0084\u0001R\u0013\u0010=\u001a\u00020>¢\u0006\n\n\u0000\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0014\u0010?\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b¡\u0001\u0010rR\u0016\u0010@\u001a\u0004\u0018\u00010\u0006¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\b¢\u0001\u0010zR\u0012\u0010A\u001a\u00020\b¢\u0006\t\n\u0000\u001a\u0005\b£\u0001\u0010vR\u0019\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\u0018¢\u0006\n\n\u0000\u001a\u0006\b¤\u0001\u0010\u0084\u0001R\u0012\u0010D\u001a\u00020\u0006¢\u0006\t\n\u0000\u001a\u0005\b¥\u0001\u0010uR\u0012\u0010E\u001a\u00020\b¢\u0006\t\n\u0000\u001a\u0005\b¦\u0001\u0010vR\u0013\u0010F\u001a\u00020G¢\u0006\n\n\u0000\u001a\u0006\b§\u0001\u0010¨\u0001R\u0011\u0010H\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bH\u0010vR\u0011\u0010I\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bI\u0010vR\u0019\u0010J\u001a\b\u0012\u0004\u0012\u00020K0\u0018¢\u0006\n\n\u0000\u001a\u0006\b©\u0001\u0010\u0084\u0001R\u0011\u0010L\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bL\u0010vR\u0014\u0010M\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\bª\u0001\u0010rR\u0011\u0010N\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bN\u0010vR\u0019\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u0018¢\u0006\n\n\u0000\u001a\u0006\b«\u0001\u0010\u0084\u0001R\u0016\u0010Q\u001a\u0004\u0018\u00010\u0006¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\b¬\u0001\u0010zR\u0011\u0010R\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bR\u0010vR\u0016\u0010S\u001a\u0004\u0018\u00010\u0006¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\b\u00ad\u0001\u0010zR\u0016\u0010T\u001a\u0004\u0018\u00010\u0006¢\u0006\u000b\n\u0002\u0010{\u001a\u0005\b®\u0001\u0010zR\u001f\u0010U\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u00060V¢\u0006\n\n\u0000\u001a\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010X\u001a\b\u0012\u0004\u0012\u00020Y0\u0018¢\u0006\n\n\u0000\u001a\u0006\b±\u0001\u0010\u0084\u0001R\u0019\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u0018¢\u0006\n\n\u0000\u001a\u0006\b²\u0001\u0010\u0084\u0001R\u0019\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0\u0018¢\u0006\n\n\u0000\u001a\u0006\b³\u0001\u0010\u0084\u0001R\u0012\u0010^\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010rR\u0012\u0010_\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bµ\u0001\u0010rR\u0019\u0010`\u001a\b\u0012\u0004\u0012\u00020a0\u0018¢\u0006\n\n\u0000\u001a\u0006\b¶\u0001\u0010\u0084\u0001R\u0011\u0010b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bb\u0010vR\u0014\u0010c\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b·\u0001\u0010rR\u0013\u0010d\u001a\u00020e¢\u0006\n\n\u0000\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0012\u0010f\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\bº\u0001\u0010rR\u0012\u0010g\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b»\u0001\u0010rR\u0013\u0010h\u001a\u00020W¢\u0006\n\n\u0000\u001a\u0006\b¼\u0001\u0010½\u0001R\u0014\u0010i\u001a\u0004\u0018\u00010\u0003¢\u0006\t\n\u0000\u001a\u0005\b¾\u0001\u0010rR\u0012\u0010j\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b¿\u0001\u0010rR\u0012\u0010k\u001a\u00020\b¢\u0006\t\n\u0000\u001a\u0005\bÀ\u0001\u0010vR\u0013\u0010l\u001a\u00020G¢\u0006\n\n\u0000\u001a\u0006\bÁ\u0001\u0010¨\u0001R\u0012\u0010m\u001a\u00020\b¢\u0006\t\n\u0000\u001a\u0005\bÂ\u0001\u0010vR\u0011\u0010n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bn\u0010v¨\u0006\u0096\u0002"}, d2 = {"Lcom/universalbrowser/app/browser/BrowserUiState;", "", "currentUrl", "", "pageTitle", "progress", "", "isLoading", "", "canGoBack", "canGoForward", "isSecure", "isFullscreenVideo", "isMediaPlaying", "sleepTimerMinutesRemaining", "shieldEnabled", "httpsOnlyEnabled", "fingerprintProtection", "scriptsBlocked", "isPrivateMode", "proxyConfig", "Lcom/universalbrowser/app/data/ProxyConfig;", "blockedTrackersCount", "recentBlockedHosts", "", "privacyStats", "Lcom/universalbrowser/app/data/PrivacyStats;", "searchEngine", "Lcom/universalbrowser/app/data/SearchEngine;", "desktopMode", "bookmarks", "Lcom/universalbrowser/app/data/Bookmark;", "isCurrentPageBookmarked", "history", "Lcom/universalbrowser/app/data/HistoryItem;", "installedWebApps", "Lcom/universalbrowser/app/data/InstalledWebApp;", "downloads", "Lcom/universalbrowser/app/data/DownloadRecord;", "liveDownloads", "Lcom/universalbrowser/app/util/LiveDownloadTask;", "tabs", "Lcom/universalbrowser/app/browser/TabUiSummary;", "activeTabId", "sessionVersion", "workspace", "Lcom/universalbrowser/app/browser/ActiveWorkspace;", "activeSuiteApp", "Lcom/universalbrowser/app/browser/SuiteApp;", "findInPageQuery", "findMatchesCount", "pendingDialog", "Lcom/universalbrowser/app/browser/PendingDialog;", "appearanceConfig", "Lcom/universalbrowser/app/data/AppearanceConfig;", "detectedMedia", "Lcom/universalbrowser/app/DetectedMediaItem;", "playlistTracks", "Lcom/universalbrowser/app/data/PlaylistTrack;", "customPlatforms", "Lcom/universalbrowser/app/data/CustomPlatformRule;", "selectedTargetPlatform", "Lcom/universalbrowser/app/data/SocialPlatform;", "selectedCustomPlatformId", "activePlaylistIndex", "autoAddMode", "smartPlaylists", "Lcom/universalbrowser/app/data/SmartPlaylist;", "currentVideoLikes", "showQuickPlaylistDock", "playbackSpeed", "", "isMediaLooping", "isReaderMode", "freeProxyNodes", "Lcom/universalbrowser/app/data/FreeProxyNode;", "isFetchingFreeProxies", "proxyStatusMessage", "isSplitScreen", "localAudioTracks", "Lcom/universalbrowser/app/data/LocalAudioTrack;", "currentAudioIndex", "isLocalAudioPlaying", "audioTimerTargetMinutes", "audioTimerSecondsRemaining", "audioPlayCounts", "", "", "clonedApps", "Lcom/universalbrowser/app/data/ClonedApp;", "cloneTabs", "Lcom/universalbrowser/app/browser/CloneTabSummary;", "profiles", "Lcom/universalbrowser/app/data/BrowserProfile;", "activeProfileId", "appThemeColor", "mediaDownloads", "Lcom/universalbrowser/app/util/MediaDownloadTask;", "isImportingPlaylist", "playlistImportMessage", "wireGuardStatus", "Lcom/universalbrowser/app/core/vpn/WireGuardStatus;", "vpnVerifiedIp", "vpnVerifiedCountry", "vpnLatencyMs", "vlcCurrentUrl", "vlcCurrentTitle", "vlcIsPlaying", "vlcSpeed", "vlcLoop", "isExtractingYouTube", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZZZZZZLjava/lang/Integer;ZZZZZLcom/universalbrowser/app/data/ProxyConfig;ILjava/util/List;Lcom/universalbrowser/app/data/PrivacyStats;Lcom/universalbrowser/app/data/SearchEngine;ZLjava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ILcom/universalbrowser/app/browser/ActiveWorkspace;Lcom/universalbrowser/app/browser/SuiteApp;Ljava/lang/String;ILcom/universalbrowser/app/browser/PendingDialog;Lcom/universalbrowser/app/data/AppearanceConfig;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/universalbrowser/app/data/SocialPlatform;Ljava/lang/String;Ljava/lang/Integer;ZLjava/util/List;IZFZZLjava/util/List;ZLjava/lang/String;ZLjava/util/List;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Lcom/universalbrowser/app/core/vpn/WireGuardStatus;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZFZZ)V", "getCurrentUrl", "()Ljava/lang/String;", "getPageTitle", "getProgress", "()I", "()Z", "getCanGoBack", "getCanGoForward", "getSleepTimerMinutesRemaining", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShieldEnabled", "getHttpsOnlyEnabled", "getFingerprintProtection", "getScriptsBlocked", "getProxyConfig", "()Lcom/universalbrowser/app/data/ProxyConfig;", "getBlockedTrackersCount", "getRecentBlockedHosts", "()Ljava/util/List;", "getPrivacyStats", "()Lcom/universalbrowser/app/data/PrivacyStats;", "getSearchEngine", "()Lcom/universalbrowser/app/data/SearchEngine;", "getDesktopMode", "getBookmarks", "getHistory", "getInstalledWebApps", "getDownloads", "getLiveDownloads", "getTabs", "getActiveTabId", "getSessionVersion", "getWorkspace", "()Lcom/universalbrowser/app/browser/ActiveWorkspace;", "getActiveSuiteApp", "()Lcom/universalbrowser/app/browser/SuiteApp;", "getFindInPageQuery", "getFindMatchesCount", "getPendingDialog", "()Lcom/universalbrowser/app/browser/PendingDialog;", "getAppearanceConfig", "()Lcom/universalbrowser/app/data/AppearanceConfig;", "getDetectedMedia", "getPlaylistTracks", "getCustomPlatforms", "getSelectedTargetPlatform", "()Lcom/universalbrowser/app/data/SocialPlatform;", "getSelectedCustomPlatformId", "getActivePlaylistIndex", "getAutoAddMode", "getSmartPlaylists", "getCurrentVideoLikes", "getShowQuickPlaylistDock", "getPlaybackSpeed", "()F", "getFreeProxyNodes", "getProxyStatusMessage", "getLocalAudioTracks", "getCurrentAudioIndex", "getAudioTimerTargetMinutes", "getAudioTimerSecondsRemaining", "getAudioPlayCounts", "()Ljava/util/Map;", "getClonedApps", "getCloneTabs", "getProfiles", "getActiveProfileId", "getAppThemeColor", "getMediaDownloads", "getPlaylistImportMessage", "getWireGuardStatus", "()Lcom/universalbrowser/app/core/vpn/WireGuardStatus;", "getVpnVerifiedIp", "getVpnVerifiedCountry", "getVpnLatencyMs", "()J", "getVlcCurrentUrl", "getVlcCurrentTitle", "getVlcIsPlaying", "getVlcSpeed", "getVlcLoop", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "component52", "component53", "component54", "component55", "component56", "component57", "component58", "component59", "component60", "component61", "component62", "component63", "component64", "component65", "component66", "component67", "component68", "component69", "component70", "component71", "component72", "component73", "component74", "component75", "component76", "component77", "copy", "(Ljava/lang/String;Ljava/lang/String;IZZZZZZLjava/lang/Integer;ZZZZZLcom/universalbrowser/app/data/ProxyConfig;ILjava/util/List;Lcom/universalbrowser/app/data/PrivacyStats;Lcom/universalbrowser/app/data/SearchEngine;ZLjava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ILcom/universalbrowser/app/browser/ActiveWorkspace;Lcom/universalbrowser/app/browser/SuiteApp;Ljava/lang/String;ILcom/universalbrowser/app/browser/PendingDialog;Lcom/universalbrowser/app/data/AppearanceConfig;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/universalbrowser/app/data/SocialPlatform;Ljava/lang/String;Ljava/lang/Integer;ZLjava/util/List;IZFZZLjava/util/List;ZLjava/lang/String;ZLjava/util/List;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Lcom/universalbrowser/app/core/vpn/WireGuardStatus;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZFZZ)Lcom/universalbrowser/app/browser/BrowserUiState;", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BrowserUiState {
    public static final int $stable = 8;
    private final Integer activePlaylistIndex;
    private final String activeProfileId;
    private final SuiteApp activeSuiteApp;
    private final String activeTabId;
    private final String appThemeColor;
    private final AppearanceConfig appearanceConfig;
    private final Map<Long, Integer> audioPlayCounts;
    private final Integer audioTimerSecondsRemaining;
    private final Integer audioTimerTargetMinutes;
    private final boolean autoAddMode;
    private final int blockedTrackersCount;
    private final List<Bookmark> bookmarks;
    private final boolean canGoBack;
    private final boolean canGoForward;
    private final List<CloneTabSummary> cloneTabs;
    private final List<ClonedApp> clonedApps;
    private final Integer currentAudioIndex;
    private final String currentUrl;
    private final int currentVideoLikes;
    private final List<CustomPlatformRule> customPlatforms;
    private final boolean desktopMode;
    private final List<DetectedMediaItem> detectedMedia;
    private final List<DownloadRecord> downloads;
    private final String findInPageQuery;
    private final int findMatchesCount;
    private final boolean fingerprintProtection;
    private final List<FreeProxyNode> freeProxyNodes;
    private final List<HistoryItem> history;
    private final boolean httpsOnlyEnabled;
    private final List<InstalledWebApp> installedWebApps;
    private final boolean isCurrentPageBookmarked;
    private final boolean isExtractingYouTube;
    private final boolean isFetchingFreeProxies;
    private final boolean isFullscreenVideo;
    private final boolean isImportingPlaylist;
    private final boolean isLoading;
    private final boolean isLocalAudioPlaying;
    private final boolean isMediaLooping;
    private final boolean isMediaPlaying;
    private final boolean isPrivateMode;
    private final boolean isReaderMode;
    private final boolean isSecure;
    private final boolean isSplitScreen;
    private final List<LiveDownloadTask> liveDownloads;
    private final List<LocalAudioTrack> localAudioTracks;
    private final List<MediaDownloadTask> mediaDownloads;
    private final String pageTitle;
    private final PendingDialog pendingDialog;
    private final float playbackSpeed;
    private final String playlistImportMessage;
    private final List<PlaylistTrack> playlistTracks;
    private final PrivacyStats privacyStats;
    private final List<BrowserProfile> profiles;
    private final int progress;
    private final ProxyConfig proxyConfig;
    private final String proxyStatusMessage;
    private final List<String> recentBlockedHosts;
    private final boolean scriptsBlocked;
    private final SearchEngine searchEngine;
    private final String selectedCustomPlatformId;
    private final SocialPlatform selectedTargetPlatform;
    private final int sessionVersion;
    private final boolean shieldEnabled;
    private final boolean showQuickPlaylistDock;
    private final Integer sleepTimerMinutesRemaining;
    private final List<SmartPlaylist> smartPlaylists;
    private final List<TabUiSummary> tabs;
    private final String vlcCurrentTitle;
    private final String vlcCurrentUrl;
    private final boolean vlcIsPlaying;
    private final boolean vlcLoop;
    private final float vlcSpeed;
    private final long vpnLatencyMs;
    private final String vpnVerifiedCountry;
    private final String vpnVerifiedIp;
    private final WireGuardStatus wireGuardStatus;
    private final ActiveWorkspace workspace;

    public BrowserUiState() {
        this(null, null, 0, false, false, false, false, false, false, null, false, false, false, false, false, null, 0, null, null, null, false, null, false, null, null, null, null, null, null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, false, null, 0, false, 0.0f, false, false, null, false, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0L, null, null, false, 0.0f, false, false, -1, -1, 8191, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BrowserUiState copy$default(BrowserUiState browserUiState, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Integer num, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, ProxyConfig proxyConfig, int i2, List list, PrivacyStats privacyStats, SearchEngine searchEngine, boolean z12, List list2, boolean z13, List list3, List list4, List list5, List list6, List list7, String str3, int i3, ActiveWorkspace activeWorkspace, SuiteApp suiteApp, String str4, int i4, PendingDialog pendingDialog, AppearanceConfig appearanceConfig, List list8, List list9, List list10, SocialPlatform socialPlatform, String str5, Integer num2, boolean z14, List list11, int i5, boolean z15, float f, boolean z16, boolean z17, List list12, boolean z18, String str6, boolean z19, List list13, Integer num3, boolean z20, Integer num4, Integer num5, Map map, List list14, List list15, List list16, String str7, String str8, List list17, boolean z21, String str9, WireGuardStatus wireGuardStatus, String str10, String str11, long j, String str12, String str13, boolean z22, float f2, boolean z23, boolean z24, int i6, int i7, int i8, Object obj) {
        String str14 = (i6 & 1) != 0 ? browserUiState.currentUrl : str;
        String str15 = (i6 & 2) != 0 ? browserUiState.pageTitle : str2;
        int i9 = (i6 & 4) != 0 ? browserUiState.progress : i;
        boolean z25 = (i6 & 8) != 0 ? browserUiState.isLoading : z;
        boolean z26 = (i6 & 16) != 0 ? browserUiState.canGoBack : z2;
        boolean z27 = (i6 & 32) != 0 ? browserUiState.canGoForward : z3;
        boolean z28 = (i6 & 64) != 0 ? browserUiState.isSecure : z4;
        boolean z29 = (i6 & 128) != 0 ? browserUiState.isFullscreenVideo : z5;
        boolean z30 = (i6 & 256) != 0 ? browserUiState.isMediaPlaying : z6;
        Integer num6 = (i6 & 512) != 0 ? browserUiState.sleepTimerMinutesRemaining : num;
        boolean z31 = (i6 & 1024) != 0 ? browserUiState.shieldEnabled : z7;
        boolean z32 = (i6 & 2048) != 0 ? browserUiState.httpsOnlyEnabled : z8;
        String str16 = str14;
        boolean z33 = (i6 & 4096) != 0 ? browserUiState.fingerprintProtection : z9;
        boolean z34 = (i6 & 8192) != 0 ? browserUiState.scriptsBlocked : z10;
        boolean z35 = (i6 & 16384) != 0 ? browserUiState.isPrivateMode : z11;
        ProxyConfig proxyConfig2 = (i6 & 32768) != 0 ? browserUiState.proxyConfig : proxyConfig;
        int i10 = (i6 & 65536) != 0 ? browserUiState.blockedTrackersCount : i2;
        List list18 = (i6 & 131072) != 0 ? browserUiState.recentBlockedHosts : list;
        PrivacyStats privacyStats2 = (i6 & 262144) != 0 ? browserUiState.privacyStats : privacyStats;
        SearchEngine searchEngine2 = (i6 & 524288) != 0 ? browserUiState.searchEngine : searchEngine;
        boolean z36 = (i6 & 1048576) != 0 ? browserUiState.desktopMode : z12;
        List list19 = (i6 & 2097152) != 0 ? browserUiState.bookmarks : list2;
        boolean z37 = (i6 & 4194304) != 0 ? browserUiState.isCurrentPageBookmarked : z13;
        List list20 = (i6 & 8388608) != 0 ? browserUiState.history : list3;
        List list21 = (i6 & 16777216) != 0 ? browserUiState.installedWebApps : list4;
        List list22 = (i6 & 33554432) != 0 ? browserUiState.downloads : list5;
        List list23 = (i6 & 67108864) != 0 ? browserUiState.liveDownloads : list6;
        List list24 = (i6 & 134217728) != 0 ? browserUiState.tabs : list7;
        String str17 = (i6 & 268435456) != 0 ? browserUiState.activeTabId : str3;
        int i11 = (i6 & 536870912) != 0 ? browserUiState.sessionVersion : i3;
        ActiveWorkspace activeWorkspace2 = (i6 & 1073741824) != 0 ? browserUiState.workspace : activeWorkspace;
        SuiteApp suiteApp2 = (i6 & Integer.MIN_VALUE) != 0 ? browserUiState.activeSuiteApp : suiteApp;
        String str18 = (i7 & 1) != 0 ? browserUiState.findInPageQuery : str4;
        int i12 = (i7 & 2) != 0 ? browserUiState.findMatchesCount : i4;
        PendingDialog pendingDialog2 = (i7 & 4) != 0 ? browserUiState.pendingDialog : pendingDialog;
        AppearanceConfig appearanceConfig2 = (i7 & 8) != 0 ? browserUiState.appearanceConfig : appearanceConfig;
        List list25 = (i7 & 16) != 0 ? browserUiState.detectedMedia : list8;
        List list26 = (i7 & 32) != 0 ? browserUiState.playlistTracks : list9;
        List list27 = (i7 & 64) != 0 ? browserUiState.customPlatforms : list10;
        SocialPlatform socialPlatform2 = (i7 & 128) != 0 ? browserUiState.selectedTargetPlatform : socialPlatform;
        String str19 = (i7 & 256) != 0 ? browserUiState.selectedCustomPlatformId : str5;
        Integer num7 = (i7 & 512) != 0 ? browserUiState.activePlaylistIndex : num2;
        boolean z38 = (i7 & 1024) != 0 ? browserUiState.autoAddMode : z14;
        List list28 = (i7 & 2048) != 0 ? browserUiState.smartPlaylists : list11;
        int i13 = (i7 & 4096) != 0 ? browserUiState.currentVideoLikes : i5;
        boolean z39 = (i7 & 8192) != 0 ? browserUiState.showQuickPlaylistDock : z15;
        float f3 = (i7 & 16384) != 0 ? browserUiState.playbackSpeed : f;
        boolean z40 = (i7 & 32768) != 0 ? browserUiState.isMediaLooping : z16;
        boolean z41 = (i7 & 65536) != 0 ? browserUiState.isReaderMode : z17;
        List list29 = (i7 & 131072) != 0 ? browserUiState.freeProxyNodes : list12;
        boolean z42 = (i7 & 262144) != 0 ? browserUiState.isFetchingFreeProxies : z18;
        String str20 = (i7 & 524288) != 0 ? browserUiState.proxyStatusMessage : str6;
        boolean z43 = (i7 & 1048576) != 0 ? browserUiState.isSplitScreen : z19;
        List list30 = (i7 & 2097152) != 0 ? browserUiState.localAudioTracks : list13;
        Integer num8 = (i7 & 4194304) != 0 ? browserUiState.currentAudioIndex : num3;
        boolean z44 = (i7 & 8388608) != 0 ? browserUiState.isLocalAudioPlaying : z20;
        Integer num9 = (i7 & 16777216) != 0 ? browserUiState.audioTimerTargetMinutes : num4;
        Integer num10 = (i7 & 33554432) != 0 ? browserUiState.audioTimerSecondsRemaining : num5;
        Map map2 = (i7 & 67108864) != 0 ? browserUiState.audioPlayCounts : map;
        List list31 = (i7 & 134217728) != 0 ? browserUiState.clonedApps : list14;
        List list32 = (i7 & 268435456) != 0 ? browserUiState.cloneTabs : list15;
        List list33 = (i7 & 536870912) != 0 ? browserUiState.profiles : list16;
        String str21 = (i7 & 1073741824) != 0 ? browserUiState.activeProfileId : str7;
        String str22 = (i7 & Integer.MIN_VALUE) != 0 ? browserUiState.appThemeColor : str8;
        String str23 = str21;
        List list34 = (i8 & 1) != 0 ? browserUiState.mediaDownloads : list17;
        boolean z45 = (i8 & 2) != 0 ? browserUiState.isImportingPlaylist : z21;
        String str24 = (i8 & 4) != 0 ? browserUiState.playlistImportMessage : str9;
        WireGuardStatus wireGuardStatus2 = (i8 & 8) != 0 ? browserUiState.wireGuardStatus : wireGuardStatus;
        String str25 = (i8 & 16) != 0 ? browserUiState.vpnVerifiedIp : str10;
        String str26 = (i8 & 32) != 0 ? browserUiState.vpnVerifiedCountry : str11;
        String str27 = str22;
        long j2 = (i8 & 64) != 0 ? browserUiState.vpnLatencyMs : j;
        String str28 = (i8 & 128) != 0 ? browserUiState.vlcCurrentUrl : str12;
        return browserUiState.copy(str16, str15, i9, z25, z26, z27, z28, z29, z30, num6, z31, z32, z33, z34, z35, proxyConfig2, i10, list18, privacyStats2, searchEngine2, z36, list19, z37, list20, list21, list22, list23, list24, str17, i11, activeWorkspace2, suiteApp2, str18, i12, pendingDialog2, appearanceConfig2, list25, list26, list27, socialPlatform2, str19, num7, z38, list28, i13, z39, f3, z40, z41, list29, z42, str20, z43, list30, num8, z44, num9, num10, map2, list31, list32, list33, str23, str27, list34, z45, str24, wireGuardStatus2, str25, str26, j2, str28, (i8 & 256) != 0 ? browserUiState.vlcCurrentTitle : str13, (i8 & 512) != 0 ? browserUiState.vlcIsPlaying : z22, (i8 & 1024) != 0 ? browserUiState.vlcSpeed : f2, (i8 & 2048) != 0 ? browserUiState.vlcLoop : z23, (i8 & 4096) != 0 ? browserUiState.isExtractingYouTube : z24);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getSleepTimerMinutesRemaining() {
        return this.sleepTimerMinutesRemaining;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShieldEnabled() {
        return this.shieldEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHttpsOnlyEnabled() {
        return this.httpsOnlyEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getFingerprintProtection() {
        return this.fingerprintProtection;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getScriptsBlocked() {
        return this.scriptsBlocked;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getIsPrivateMode() {
        return this.isPrivateMode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ProxyConfig getProxyConfig() {
        return this.proxyConfig;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getBlockedTrackersCount() {
        return this.blockedTrackersCount;
    }

    public final List<String> component18() {
        return this.recentBlockedHosts;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final PrivacyStats getPrivacyStats() {
        return this.privacyStats;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final SearchEngine getSearchEngine() {
        return this.searchEngine;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getDesktopMode() {
        return this.desktopMode;
    }

    public final List<Bookmark> component22() {
        return this.bookmarks;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getIsCurrentPageBookmarked() {
        return this.isCurrentPageBookmarked;
    }

    public final List<HistoryItem> component24() {
        return this.history;
    }

    public final List<InstalledWebApp> component25() {
        return this.installedWebApps;
    }

    public final List<DownloadRecord> component26() {
        return this.downloads;
    }

    public final List<LiveDownloadTask> component27() {
        return this.liveDownloads;
    }

    public final List<TabUiSummary> component28() {
        return this.tabs;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getActiveTabId() {
        return this.activeTabId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getSessionVersion() {
        return this.sessionVersion;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final ActiveWorkspace getWorkspace() {
        return this.workspace;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final SuiteApp getActiveSuiteApp() {
        return this.activeSuiteApp;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getFindInPageQuery() {
        return this.findInPageQuery;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final int getFindMatchesCount() {
        return this.findMatchesCount;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final PendingDialog getPendingDialog() {
        return this.pendingDialog;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final AppearanceConfig getAppearanceConfig() {
        return this.appearanceConfig;
    }

    public final List<DetectedMediaItem> component37() {
        return this.detectedMedia;
    }

    public final List<PlaylistTrack> component38() {
        return this.playlistTracks;
    }

    public final List<CustomPlatformRule> component39() {
        return this.customPlatforms;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final SocialPlatform getSelectedTargetPlatform() {
        return this.selectedTargetPlatform;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getSelectedCustomPlatformId() {
        return this.selectedCustomPlatformId;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final Integer getActivePlaylistIndex() {
        return this.activePlaylistIndex;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final boolean getAutoAddMode() {
        return this.autoAddMode;
    }

    public final List<SmartPlaylist> component44() {
        return this.smartPlaylists;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final int getCurrentVideoLikes() {
        return this.currentVideoLikes;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final boolean getShowQuickPlaylistDock() {
        return this.showQuickPlaylistDock;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final boolean getIsMediaLooping() {
        return this.isMediaLooping;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final boolean getIsReaderMode() {
        return this.isReaderMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    public final List<FreeProxyNode> component50() {
        return this.freeProxyNodes;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final boolean getIsFetchingFreeProxies() {
        return this.isFetchingFreeProxies;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getProxyStatusMessage() {
        return this.proxyStatusMessage;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final boolean getIsSplitScreen() {
        return this.isSplitScreen;
    }

    public final List<LocalAudioTrack> component54() {
        return this.localAudioTracks;
    }

    /* JADX INFO: renamed from: component55, reason: from getter */
    public final Integer getCurrentAudioIndex() {
        return this.currentAudioIndex;
    }

    /* JADX INFO: renamed from: component56, reason: from getter */
    public final boolean getIsLocalAudioPlaying() {
        return this.isLocalAudioPlaying;
    }

    /* JADX INFO: renamed from: component57, reason: from getter */
    public final Integer getAudioTimerTargetMinutes() {
        return this.audioTimerTargetMinutes;
    }

    /* JADX INFO: renamed from: component58, reason: from getter */
    public final Integer getAudioTimerSecondsRemaining() {
        return this.audioTimerSecondsRemaining;
    }

    public final Map<Long, Integer> component59() {
        return this.audioPlayCounts;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCanGoForward() {
        return this.canGoForward;
    }

    public final List<ClonedApp> component60() {
        return this.clonedApps;
    }

    public final List<CloneTabSummary> component61() {
        return this.cloneTabs;
    }

    public final List<BrowserProfile> component62() {
        return this.profiles;
    }

    /* JADX INFO: renamed from: component63, reason: from getter */
    public final String getActiveProfileId() {
        return this.activeProfileId;
    }

    /* JADX INFO: renamed from: component64, reason: from getter */
    public final String getAppThemeColor() {
        return this.appThemeColor;
    }

    public final List<MediaDownloadTask> component65() {
        return this.mediaDownloads;
    }

    /* JADX INFO: renamed from: component66, reason: from getter */
    public final boolean getIsImportingPlaylist() {
        return this.isImportingPlaylist;
    }

    /* JADX INFO: renamed from: component67, reason: from getter */
    public final String getPlaylistImportMessage() {
        return this.playlistImportMessage;
    }

    /* JADX INFO: renamed from: component68, reason: from getter */
    public final WireGuardStatus getWireGuardStatus() {
        return this.wireGuardStatus;
    }

    /* JADX INFO: renamed from: component69, reason: from getter */
    public final String getVpnVerifiedIp() {
        return this.vpnVerifiedIp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsSecure() {
        return this.isSecure;
    }

    /* JADX INFO: renamed from: component70, reason: from getter */
    public final String getVpnVerifiedCountry() {
        return this.vpnVerifiedCountry;
    }

    /* JADX INFO: renamed from: component71, reason: from getter */
    public final long getVpnLatencyMs() {
        return this.vpnLatencyMs;
    }

    /* JADX INFO: renamed from: component72, reason: from getter */
    public final String getVlcCurrentUrl() {
        return this.vlcCurrentUrl;
    }

    /* JADX INFO: renamed from: component73, reason: from getter */
    public final String getVlcCurrentTitle() {
        return this.vlcCurrentTitle;
    }

    /* JADX INFO: renamed from: component74, reason: from getter */
    public final boolean getVlcIsPlaying() {
        return this.vlcIsPlaying;
    }

    /* JADX INFO: renamed from: component75, reason: from getter */
    public final float getVlcSpeed() {
        return this.vlcSpeed;
    }

    /* JADX INFO: renamed from: component76, reason: from getter */
    public final boolean getVlcLoop() {
        return this.vlcLoop;
    }

    /* JADX INFO: renamed from: component77, reason: from getter */
    public final boolean getIsExtractingYouTube() {
        return this.isExtractingYouTube;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsFullscreenVideo() {
        return this.isFullscreenVideo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsMediaPlaying() {
        return this.isMediaPlaying;
    }

    public final BrowserUiState copy(String currentUrl, String pageTitle, int progress, boolean isLoading, boolean canGoBack, boolean canGoForward, boolean isSecure, boolean isFullscreenVideo, boolean isMediaPlaying, Integer sleepTimerMinutesRemaining, boolean shieldEnabled, boolean httpsOnlyEnabled, boolean fingerprintProtection, boolean scriptsBlocked, boolean isPrivateMode, ProxyConfig proxyConfig, int blockedTrackersCount, List<String> recentBlockedHosts, PrivacyStats privacyStats, SearchEngine searchEngine, boolean desktopMode, List<Bookmark> bookmarks, boolean isCurrentPageBookmarked, List<HistoryItem> history, List<InstalledWebApp> installedWebApps, List<DownloadRecord> downloads, List<LiveDownloadTask> liveDownloads, List<TabUiSummary> tabs, String activeTabId, int sessionVersion, ActiveWorkspace workspace, SuiteApp activeSuiteApp, String findInPageQuery, int findMatchesCount, PendingDialog pendingDialog, AppearanceConfig appearanceConfig, List<DetectedMediaItem> detectedMedia, List<PlaylistTrack> playlistTracks, List<CustomPlatformRule> customPlatforms, SocialPlatform selectedTargetPlatform, String selectedCustomPlatformId, Integer activePlaylistIndex, boolean autoAddMode, List<SmartPlaylist> smartPlaylists, int currentVideoLikes, boolean showQuickPlaylistDock, float playbackSpeed, boolean isMediaLooping, boolean isReaderMode, List<FreeProxyNode> freeProxyNodes, boolean isFetchingFreeProxies, String proxyStatusMessage, boolean isSplitScreen, List<LocalAudioTrack> localAudioTracks, Integer currentAudioIndex, boolean isLocalAudioPlaying, Integer audioTimerTargetMinutes, Integer audioTimerSecondsRemaining, Map<Long, Integer> audioPlayCounts, List<ClonedApp> clonedApps, List<CloneTabSummary> cloneTabs, List<BrowserProfile> profiles, String activeProfileId, String appThemeColor, List<MediaDownloadTask> mediaDownloads, boolean isImportingPlaylist, String playlistImportMessage, WireGuardStatus wireGuardStatus, String vpnVerifiedIp, String vpnVerifiedCountry, long vpnLatencyMs, String vlcCurrentUrl, String vlcCurrentTitle, boolean vlcIsPlaying, float vlcSpeed, boolean vlcLoop, boolean isExtractingYouTube) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(proxyConfig, "proxyConfig");
        Intrinsics.checkNotNullParameter(recentBlockedHosts, "recentBlockedHosts");
        Intrinsics.checkNotNullParameter(privacyStats, "privacyStats");
        Intrinsics.checkNotNullParameter(searchEngine, "searchEngine");
        Intrinsics.checkNotNullParameter(bookmarks, "bookmarks");
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(installedWebApps, "installedWebApps");
        Intrinsics.checkNotNullParameter(downloads, "downloads");
        Intrinsics.checkNotNullParameter(liveDownloads, "liveDownloads");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(activeTabId, "activeTabId");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(activeSuiteApp, "activeSuiteApp");
        Intrinsics.checkNotNullParameter(appearanceConfig, "appearanceConfig");
        Intrinsics.checkNotNullParameter(detectedMedia, "detectedMedia");
        Intrinsics.checkNotNullParameter(playlistTracks, "playlistTracks");
        Intrinsics.checkNotNullParameter(customPlatforms, "customPlatforms");
        Intrinsics.checkNotNullParameter(selectedTargetPlatform, "selectedTargetPlatform");
        Intrinsics.checkNotNullParameter(smartPlaylists, "smartPlaylists");
        Intrinsics.checkNotNullParameter(freeProxyNodes, "freeProxyNodes");
        Intrinsics.checkNotNullParameter(localAudioTracks, "localAudioTracks");
        Intrinsics.checkNotNullParameter(audioPlayCounts, "audioPlayCounts");
        Intrinsics.checkNotNullParameter(clonedApps, "clonedApps");
        Intrinsics.checkNotNullParameter(cloneTabs, "cloneTabs");
        Intrinsics.checkNotNullParameter(profiles, "profiles");
        Intrinsics.checkNotNullParameter(activeProfileId, "activeProfileId");
        Intrinsics.checkNotNullParameter(appThemeColor, "appThemeColor");
        Intrinsics.checkNotNullParameter(mediaDownloads, "mediaDownloads");
        Intrinsics.checkNotNullParameter(wireGuardStatus, "wireGuardStatus");
        Intrinsics.checkNotNullParameter(vpnVerifiedIp, "vpnVerifiedIp");
        Intrinsics.checkNotNullParameter(vpnVerifiedCountry, "vpnVerifiedCountry");
        Intrinsics.checkNotNullParameter(vlcCurrentTitle, "vlcCurrentTitle");
        return new BrowserUiState(currentUrl, pageTitle, progress, isLoading, canGoBack, canGoForward, isSecure, isFullscreenVideo, isMediaPlaying, sleepTimerMinutesRemaining, shieldEnabled, httpsOnlyEnabled, fingerprintProtection, scriptsBlocked, isPrivateMode, proxyConfig, blockedTrackersCount, recentBlockedHosts, privacyStats, searchEngine, desktopMode, bookmarks, isCurrentPageBookmarked, history, installedWebApps, downloads, liveDownloads, tabs, activeTabId, sessionVersion, workspace, activeSuiteApp, findInPageQuery, findMatchesCount, pendingDialog, appearanceConfig, detectedMedia, playlistTracks, customPlatforms, selectedTargetPlatform, selectedCustomPlatformId, activePlaylistIndex, autoAddMode, smartPlaylists, currentVideoLikes, showQuickPlaylistDock, playbackSpeed, isMediaLooping, isReaderMode, freeProxyNodes, isFetchingFreeProxies, proxyStatusMessage, isSplitScreen, localAudioTracks, currentAudioIndex, isLocalAudioPlaying, audioTimerTargetMinutes, audioTimerSecondsRemaining, audioPlayCounts, clonedApps, cloneTabs, profiles, activeProfileId, appThemeColor, mediaDownloads, isImportingPlaylist, playlistImportMessage, wireGuardStatus, vpnVerifiedIp, vpnVerifiedCountry, vpnLatencyMs, vlcCurrentUrl, vlcCurrentTitle, vlcIsPlaying, vlcSpeed, vlcLoop, isExtractingYouTube);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserUiState)) {
            return false;
        }
        BrowserUiState browserUiState = (BrowserUiState) other;
        return Intrinsics.areEqual(this.currentUrl, browserUiState.currentUrl) && Intrinsics.areEqual(this.pageTitle, browserUiState.pageTitle) && this.progress == browserUiState.progress && this.isLoading == browserUiState.isLoading && this.canGoBack == browserUiState.canGoBack && this.canGoForward == browserUiState.canGoForward && this.isSecure == browserUiState.isSecure && this.isFullscreenVideo == browserUiState.isFullscreenVideo && this.isMediaPlaying == browserUiState.isMediaPlaying && Intrinsics.areEqual(this.sleepTimerMinutesRemaining, browserUiState.sleepTimerMinutesRemaining) && this.shieldEnabled == browserUiState.shieldEnabled && this.httpsOnlyEnabled == browserUiState.httpsOnlyEnabled && this.fingerprintProtection == browserUiState.fingerprintProtection && this.scriptsBlocked == browserUiState.scriptsBlocked && this.isPrivateMode == browserUiState.isPrivateMode && Intrinsics.areEqual(this.proxyConfig, browserUiState.proxyConfig) && this.blockedTrackersCount == browserUiState.blockedTrackersCount && Intrinsics.areEqual(this.recentBlockedHosts, browserUiState.recentBlockedHosts) && Intrinsics.areEqual(this.privacyStats, browserUiState.privacyStats) && this.searchEngine == browserUiState.searchEngine && this.desktopMode == browserUiState.desktopMode && Intrinsics.areEqual(this.bookmarks, browserUiState.bookmarks) && this.isCurrentPageBookmarked == browserUiState.isCurrentPageBookmarked && Intrinsics.areEqual(this.history, browserUiState.history) && Intrinsics.areEqual(this.installedWebApps, browserUiState.installedWebApps) && Intrinsics.areEqual(this.downloads, browserUiState.downloads) && Intrinsics.areEqual(this.liveDownloads, browserUiState.liveDownloads) && Intrinsics.areEqual(this.tabs, browserUiState.tabs) && Intrinsics.areEqual(this.activeTabId, browserUiState.activeTabId) && this.sessionVersion == browserUiState.sessionVersion && this.workspace == browserUiState.workspace && this.activeSuiteApp == browserUiState.activeSuiteApp && Intrinsics.areEqual(this.findInPageQuery, browserUiState.findInPageQuery) && this.findMatchesCount == browserUiState.findMatchesCount && Intrinsics.areEqual(this.pendingDialog, browserUiState.pendingDialog) && Intrinsics.areEqual(this.appearanceConfig, browserUiState.appearanceConfig) && Intrinsics.areEqual(this.detectedMedia, browserUiState.detectedMedia) && Intrinsics.areEqual(this.playlistTracks, browserUiState.playlistTracks) && Intrinsics.areEqual(this.customPlatforms, browserUiState.customPlatforms) && this.selectedTargetPlatform == browserUiState.selectedTargetPlatform && Intrinsics.areEqual(this.selectedCustomPlatformId, browserUiState.selectedCustomPlatformId) && Intrinsics.areEqual(this.activePlaylistIndex, browserUiState.activePlaylistIndex) && this.autoAddMode == browserUiState.autoAddMode && Intrinsics.areEqual(this.smartPlaylists, browserUiState.smartPlaylists) && this.currentVideoLikes == browserUiState.currentVideoLikes && this.showQuickPlaylistDock == browserUiState.showQuickPlaylistDock && Float.compare(this.playbackSpeed, browserUiState.playbackSpeed) == 0 && this.isMediaLooping == browserUiState.isMediaLooping && this.isReaderMode == browserUiState.isReaderMode && Intrinsics.areEqual(this.freeProxyNodes, browserUiState.freeProxyNodes) && this.isFetchingFreeProxies == browserUiState.isFetchingFreeProxies && Intrinsics.areEqual(this.proxyStatusMessage, browserUiState.proxyStatusMessage) && this.isSplitScreen == browserUiState.isSplitScreen && Intrinsics.areEqual(this.localAudioTracks, browserUiState.localAudioTracks) && Intrinsics.areEqual(this.currentAudioIndex, browserUiState.currentAudioIndex) && this.isLocalAudioPlaying == browserUiState.isLocalAudioPlaying && Intrinsics.areEqual(this.audioTimerTargetMinutes, browserUiState.audioTimerTargetMinutes) && Intrinsics.areEqual(this.audioTimerSecondsRemaining, browserUiState.audioTimerSecondsRemaining) && Intrinsics.areEqual(this.audioPlayCounts, browserUiState.audioPlayCounts) && Intrinsics.areEqual(this.clonedApps, browserUiState.clonedApps) && Intrinsics.areEqual(this.cloneTabs, browserUiState.cloneTabs) && Intrinsics.areEqual(this.profiles, browserUiState.profiles) && Intrinsics.areEqual(this.activeProfileId, browserUiState.activeProfileId) && Intrinsics.areEqual(this.appThemeColor, browserUiState.appThemeColor) && Intrinsics.areEqual(this.mediaDownloads, browserUiState.mediaDownloads) && this.isImportingPlaylist == browserUiState.isImportingPlaylist && Intrinsics.areEqual(this.playlistImportMessage, browserUiState.playlistImportMessage) && Intrinsics.areEqual(this.wireGuardStatus, browserUiState.wireGuardStatus) && Intrinsics.areEqual(this.vpnVerifiedIp, browserUiState.vpnVerifiedIp) && Intrinsics.areEqual(this.vpnVerifiedCountry, browserUiState.vpnVerifiedCountry) && this.vpnLatencyMs == browserUiState.vpnLatencyMs && Intrinsics.areEqual(this.vlcCurrentUrl, browserUiState.vlcCurrentUrl) && Intrinsics.areEqual(this.vlcCurrentTitle, browserUiState.vlcCurrentTitle) && this.vlcIsPlaying == browserUiState.vlcIsPlaying && Float.compare(this.vlcSpeed, browserUiState.vlcSpeed) == 0 && this.vlcLoop == browserUiState.vlcLoop && this.isExtractingYouTube == browserUiState.isExtractingYouTube;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.currentUrl.hashCode() * 31) + this.pageTitle.hashCode()) * 31) + Integer.hashCode(this.progress)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.canGoBack)) * 31) + Boolean.hashCode(this.canGoForward)) * 31) + Boolean.hashCode(this.isSecure)) * 31) + Boolean.hashCode(this.isFullscreenVideo)) * 31) + Boolean.hashCode(this.isMediaPlaying)) * 31) + (this.sleepTimerMinutesRemaining == null ? 0 : this.sleepTimerMinutesRemaining.hashCode())) * 31) + Boolean.hashCode(this.shieldEnabled)) * 31) + Boolean.hashCode(this.httpsOnlyEnabled)) * 31) + Boolean.hashCode(this.fingerprintProtection)) * 31) + Boolean.hashCode(this.scriptsBlocked)) * 31) + Boolean.hashCode(this.isPrivateMode)) * 31) + this.proxyConfig.hashCode()) * 31) + Integer.hashCode(this.blockedTrackersCount)) * 31) + this.recentBlockedHosts.hashCode()) * 31) + this.privacyStats.hashCode()) * 31) + this.searchEngine.hashCode()) * 31) + Boolean.hashCode(this.desktopMode)) * 31) + this.bookmarks.hashCode()) * 31) + Boolean.hashCode(this.isCurrentPageBookmarked)) * 31) + this.history.hashCode()) * 31) + this.installedWebApps.hashCode()) * 31) + this.downloads.hashCode()) * 31) + this.liveDownloads.hashCode()) * 31) + this.tabs.hashCode()) * 31) + this.activeTabId.hashCode()) * 31) + Integer.hashCode(this.sessionVersion)) * 31) + this.workspace.hashCode()) * 31) + this.activeSuiteApp.hashCode()) * 31) + (this.findInPageQuery == null ? 0 : this.findInPageQuery.hashCode())) * 31) + Integer.hashCode(this.findMatchesCount)) * 31) + (this.pendingDialog == null ? 0 : this.pendingDialog.hashCode())) * 31) + this.appearanceConfig.hashCode()) * 31) + this.detectedMedia.hashCode()) * 31) + this.playlistTracks.hashCode()) * 31) + this.customPlatforms.hashCode()) * 31) + this.selectedTargetPlatform.hashCode()) * 31) + (this.selectedCustomPlatformId == null ? 0 : this.selectedCustomPlatformId.hashCode())) * 31) + (this.activePlaylistIndex == null ? 0 : this.activePlaylistIndex.hashCode())) * 31) + Boolean.hashCode(this.autoAddMode)) * 31) + this.smartPlaylists.hashCode()) * 31) + Integer.hashCode(this.currentVideoLikes)) * 31) + Boolean.hashCode(this.showQuickPlaylistDock)) * 31) + Float.hashCode(this.playbackSpeed)) * 31) + Boolean.hashCode(this.isMediaLooping)) * 31) + Boolean.hashCode(this.isReaderMode)) * 31) + this.freeProxyNodes.hashCode()) * 31) + Boolean.hashCode(this.isFetchingFreeProxies)) * 31) + (this.proxyStatusMessage == null ? 0 : this.proxyStatusMessage.hashCode())) * 31) + Boolean.hashCode(this.isSplitScreen)) * 31) + this.localAudioTracks.hashCode()) * 31) + (this.currentAudioIndex == null ? 0 : this.currentAudioIndex.hashCode())) * 31) + Boolean.hashCode(this.isLocalAudioPlaying)) * 31) + (this.audioTimerTargetMinutes == null ? 0 : this.audioTimerTargetMinutes.hashCode())) * 31) + (this.audioTimerSecondsRemaining == null ? 0 : this.audioTimerSecondsRemaining.hashCode())) * 31) + this.audioPlayCounts.hashCode()) * 31) + this.clonedApps.hashCode()) * 31) + this.cloneTabs.hashCode()) * 31) + this.profiles.hashCode()) * 31) + this.activeProfileId.hashCode()) * 31) + this.appThemeColor.hashCode()) * 31) + this.mediaDownloads.hashCode()) * 31) + Boolean.hashCode(this.isImportingPlaylist)) * 31) + (this.playlistImportMessage == null ? 0 : this.playlistImportMessage.hashCode())) * 31) + this.wireGuardStatus.hashCode()) * 31) + this.vpnVerifiedIp.hashCode()) * 31) + this.vpnVerifiedCountry.hashCode()) * 31) + Long.hashCode(this.vpnLatencyMs)) * 31) + (this.vlcCurrentUrl != null ? this.vlcCurrentUrl.hashCode() : 0)) * 31) + this.vlcCurrentTitle.hashCode()) * 31) + Boolean.hashCode(this.vlcIsPlaying)) * 31) + Float.hashCode(this.vlcSpeed)) * 31) + Boolean.hashCode(this.vlcLoop)) * 31) + Boolean.hashCode(this.isExtractingYouTube);
    }

    public String toString() {
        return "BrowserUiState(currentUrl=" + this.currentUrl + ", pageTitle=" + this.pageTitle + ", progress=" + this.progress + ", isLoading=" + this.isLoading + ", canGoBack=" + this.canGoBack + ", canGoForward=" + this.canGoForward + ", isSecure=" + this.isSecure + ", isFullscreenVideo=" + this.isFullscreenVideo + ", isMediaPlaying=" + this.isMediaPlaying + ", sleepTimerMinutesRemaining=" + this.sleepTimerMinutesRemaining + ", shieldEnabled=" + this.shieldEnabled + ", httpsOnlyEnabled=" + this.httpsOnlyEnabled + ", fingerprintProtection=" + this.fingerprintProtection + ", scriptsBlocked=" + this.scriptsBlocked + ", isPrivateMode=" + this.isPrivateMode + ", proxyConfig=" + this.proxyConfig + ", blockedTrackersCount=" + this.blockedTrackersCount + ", recentBlockedHosts=" + this.recentBlockedHosts + ", privacyStats=" + this.privacyStats + ", searchEngine=" + this.searchEngine + ", desktopMode=" + this.desktopMode + ", bookmarks=" + this.bookmarks + ", isCurrentPageBookmarked=" + this.isCurrentPageBookmarked + ", history=" + this.history + ", installedWebApps=" + this.installedWebApps + ", downloads=" + this.downloads + ", liveDownloads=" + this.liveDownloads + ", tabs=" + this.tabs + ", activeTabId=" + this.activeTabId + ", sessionVersion=" + this.sessionVersion + ", workspace=" + this.workspace + ", activeSuiteApp=" + this.activeSuiteApp + ", findInPageQuery=" + this.findInPageQuery + ", findMatchesCount=" + this.findMatchesCount + ", pendingDialog=" + this.pendingDialog + ", appearanceConfig=" + this.appearanceConfig + ", detectedMedia=" + this.detectedMedia + ", playlistTracks=" + this.playlistTracks + ", customPlatforms=" + this.customPlatforms + ", selectedTargetPlatform=" + this.selectedTargetPlatform + ", selectedCustomPlatformId=" + this.selectedCustomPlatformId + ", activePlaylistIndex=" + this.activePlaylistIndex + ", autoAddMode=" + this.autoAddMode + ", smartPlaylists=" + this.smartPlaylists + ", currentVideoLikes=" + this.currentVideoLikes + ", showQuickPlaylistDock=" + this.showQuickPlaylistDock + ", playbackSpeed=" + this.playbackSpeed + ", isMediaLooping=" + this.isMediaLooping + ", isReaderMode=" + this.isReaderMode + ", freeProxyNodes=" + this.freeProxyNodes + ", isFetchingFreeProxies=" + this.isFetchingFreeProxies + ", proxyStatusMessage=" + this.proxyStatusMessage + ", isSplitScreen=" + this.isSplitScreen + ", localAudioTracks=" + this.localAudioTracks + ", currentAudioIndex=" + this.currentAudioIndex + ", isLocalAudioPlaying=" + this.isLocalAudioPlaying + ", audioTimerTargetMinutes=" + this.audioTimerTargetMinutes + ", audioTimerSecondsRemaining=" + this.audioTimerSecondsRemaining + ", audioPlayCounts=" + this.audioPlayCounts + ", clonedApps=" + this.clonedApps + ", cloneTabs=" + this.cloneTabs + ", profiles=" + this.profiles + ", activeProfileId=" + this.activeProfileId + ", appThemeColor=" + this.appThemeColor + ", mediaDownloads=" + this.mediaDownloads + ", isImportingPlaylist=" + this.isImportingPlaylist + ", playlistImportMessage=" + this.playlistImportMessage + ", wireGuardStatus=" + this.wireGuardStatus + ", vpnVerifiedIp=" + this.vpnVerifiedIp + ", vpnVerifiedCountry=" + this.vpnVerifiedCountry + ", vpnLatencyMs=" + this.vpnLatencyMs + ", vlcCurrentUrl=" + this.vlcCurrentUrl + ", vlcCurrentTitle=" + this.vlcCurrentTitle + ", vlcIsPlaying=" + this.vlcIsPlaying + ", vlcSpeed=" + this.vlcSpeed + ", vlcLoop=" + this.vlcLoop + ", isExtractingYouTube=" + this.isExtractingYouTube + ")";
    }

    public BrowserUiState(String currentUrl, String pageTitle, int progress, boolean isLoading, boolean canGoBack, boolean canGoForward, boolean isSecure, boolean isFullscreenVideo, boolean isMediaPlaying, Integer sleepTimerMinutesRemaining, boolean shieldEnabled, boolean httpsOnlyEnabled, boolean fingerprintProtection, boolean scriptsBlocked, boolean isPrivateMode, ProxyConfig proxyConfig, int blockedTrackersCount, List<String> list, PrivacyStats privacyStats, SearchEngine searchEngine, boolean desktopMode, List<Bookmark> list2, boolean isCurrentPageBookmarked, List<HistoryItem> list3, List<InstalledWebApp> list4, List<DownloadRecord> list5, List<LiveDownloadTask> list6, List<TabUiSummary> list7, String activeTabId, int sessionVersion, ActiveWorkspace workspace, SuiteApp activeSuiteApp, String findInPageQuery, int findMatchesCount, PendingDialog pendingDialog, AppearanceConfig appearanceConfig, List<DetectedMediaItem> list8, List<PlaylistTrack> list9, List<CustomPlatformRule> list10, SocialPlatform selectedTargetPlatform, String selectedCustomPlatformId, Integer activePlaylistIndex, boolean autoAddMode, List<SmartPlaylist> list11, int currentVideoLikes, boolean showQuickPlaylistDock, float playbackSpeed, boolean isMediaLooping, boolean isReaderMode, List<FreeProxyNode> list12, boolean isFetchingFreeProxies, String proxyStatusMessage, boolean isSplitScreen, List<LocalAudioTrack> list13, Integer currentAudioIndex, boolean isLocalAudioPlaying, Integer audioTimerTargetMinutes, Integer audioTimerSecondsRemaining, Map<Long, Integer> map, List<ClonedApp> list14, List<CloneTabSummary> list15, List<BrowserProfile> list16, String activeProfileId, String appThemeColor, List<MediaDownloadTask> list17, boolean isImportingPlaylist, String playlistImportMessage, WireGuardStatus wireGuardStatus, String vpnVerifiedIp, String vpnVerifiedCountry, long vpnLatencyMs, String vlcCurrentUrl, String vlcCurrentTitle, boolean vlcIsPlaying, float vlcSpeed, boolean vlcLoop, boolean isExtractingYouTube) {
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(proxyConfig, "proxyConfig");
        Intrinsics.checkNotNullParameter(list, "recentBlockedHosts");
        Intrinsics.checkNotNullParameter(privacyStats, "privacyStats");
        Intrinsics.checkNotNullParameter(searchEngine, "searchEngine");
        Intrinsics.checkNotNullParameter(list2, "bookmarks");
        Intrinsics.checkNotNullParameter(list3, "history");
        Intrinsics.checkNotNullParameter(list4, "installedWebApps");
        Intrinsics.checkNotNullParameter(list5, "downloads");
        Intrinsics.checkNotNullParameter(list6, "liveDownloads");
        Intrinsics.checkNotNullParameter(list7, "tabs");
        Intrinsics.checkNotNullParameter(activeTabId, "activeTabId");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(activeSuiteApp, "activeSuiteApp");
        Intrinsics.checkNotNullParameter(appearanceConfig, "appearanceConfig");
        Intrinsics.checkNotNullParameter(list8, "detectedMedia");
        Intrinsics.checkNotNullParameter(list9, "playlistTracks");
        Intrinsics.checkNotNullParameter(list10, "customPlatforms");
        Intrinsics.checkNotNullParameter(selectedTargetPlatform, "selectedTargetPlatform");
        Intrinsics.checkNotNullParameter(list11, "smartPlaylists");
        Intrinsics.checkNotNullParameter(list12, "freeProxyNodes");
        Intrinsics.checkNotNullParameter(list13, "localAudioTracks");
        Intrinsics.checkNotNullParameter(map, "audioPlayCounts");
        Intrinsics.checkNotNullParameter(list14, "clonedApps");
        Intrinsics.checkNotNullParameter(list15, "cloneTabs");
        Intrinsics.checkNotNullParameter(list16, "profiles");
        Intrinsics.checkNotNullParameter(activeProfileId, "activeProfileId");
        Intrinsics.checkNotNullParameter(appThemeColor, "appThemeColor");
        Intrinsics.checkNotNullParameter(list17, "mediaDownloads");
        Intrinsics.checkNotNullParameter(wireGuardStatus, "wireGuardStatus");
        Intrinsics.checkNotNullParameter(vpnVerifiedIp, "vpnVerifiedIp");
        Intrinsics.checkNotNullParameter(vpnVerifiedCountry, "vpnVerifiedCountry");
        Intrinsics.checkNotNullParameter(vlcCurrentTitle, "vlcCurrentTitle");
        this.currentUrl = currentUrl;
        this.pageTitle = pageTitle;
        this.progress = progress;
        this.isLoading = isLoading;
        this.canGoBack = canGoBack;
        this.canGoForward = canGoForward;
        this.isSecure = isSecure;
        this.isFullscreenVideo = isFullscreenVideo;
        this.isMediaPlaying = isMediaPlaying;
        this.sleepTimerMinutesRemaining = sleepTimerMinutesRemaining;
        this.shieldEnabled = shieldEnabled;
        this.httpsOnlyEnabled = httpsOnlyEnabled;
        this.fingerprintProtection = fingerprintProtection;
        this.scriptsBlocked = scriptsBlocked;
        this.isPrivateMode = isPrivateMode;
        this.proxyConfig = proxyConfig;
        this.blockedTrackersCount = blockedTrackersCount;
        this.recentBlockedHosts = list;
        this.privacyStats = privacyStats;
        this.searchEngine = searchEngine;
        this.desktopMode = desktopMode;
        this.bookmarks = list2;
        this.isCurrentPageBookmarked = isCurrentPageBookmarked;
        this.history = list3;
        this.installedWebApps = list4;
        this.downloads = list5;
        this.liveDownloads = list6;
        this.tabs = list7;
        this.activeTabId = activeTabId;
        this.sessionVersion = sessionVersion;
        this.workspace = workspace;
        this.activeSuiteApp = activeSuiteApp;
        this.findInPageQuery = findInPageQuery;
        this.findMatchesCount = findMatchesCount;
        this.pendingDialog = pendingDialog;
        this.appearanceConfig = appearanceConfig;
        this.detectedMedia = list8;
        this.playlistTracks = list9;
        this.customPlatforms = list10;
        this.selectedTargetPlatform = selectedTargetPlatform;
        this.selectedCustomPlatformId = selectedCustomPlatformId;
        this.activePlaylistIndex = activePlaylistIndex;
        this.autoAddMode = autoAddMode;
        this.smartPlaylists = list11;
        this.currentVideoLikes = currentVideoLikes;
        this.showQuickPlaylistDock = showQuickPlaylistDock;
        this.playbackSpeed = playbackSpeed;
        this.isMediaLooping = isMediaLooping;
        this.isReaderMode = isReaderMode;
        this.freeProxyNodes = list12;
        this.isFetchingFreeProxies = isFetchingFreeProxies;
        this.proxyStatusMessage = proxyStatusMessage;
        this.isSplitScreen = isSplitScreen;
        this.localAudioTracks = list13;
        this.currentAudioIndex = currentAudioIndex;
        this.isLocalAudioPlaying = isLocalAudioPlaying;
        this.audioTimerTargetMinutes = audioTimerTargetMinutes;
        this.audioTimerSecondsRemaining = audioTimerSecondsRemaining;
        this.audioPlayCounts = map;
        this.clonedApps = list14;
        this.cloneTabs = list15;
        this.profiles = list16;
        this.activeProfileId = activeProfileId;
        this.appThemeColor = appThemeColor;
        this.mediaDownloads = list17;
        this.isImportingPlaylist = isImportingPlaylist;
        this.playlistImportMessage = playlistImportMessage;
        this.wireGuardStatus = wireGuardStatus;
        this.vpnVerifiedIp = vpnVerifiedIp;
        this.vpnVerifiedCountry = vpnVerifiedCountry;
        this.vpnLatencyMs = vpnLatencyMs;
        this.vlcCurrentUrl = vlcCurrentUrl;
        this.vlcCurrentTitle = vlcCurrentTitle;
        this.vlcIsPlaying = vlcIsPlaying;
        this.vlcSpeed = vlcSpeed;
        this.vlcLoop = vlcLoop;
        this.isExtractingYouTube = isExtractingYouTube;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BrowserUiState(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Integer num, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, ProxyConfig proxyConfig, int i2, List list, PrivacyStats privacyStats, SearchEngine searchEngine, boolean z12, List list2, boolean z13, List list3, List list4, List list5, List list6, List list7, String str3, int i3, ActiveWorkspace activeWorkspace, SuiteApp suiteApp, String str4, int i4, PendingDialog pendingDialog, AppearanceConfig appearanceConfig, List list8, List list9, List list10, SocialPlatform socialPlatform, String str5, Integer num2, boolean z14, List list11, int i5, boolean z15, float f, boolean z16, boolean z17, List list12, boolean z18, String str6, boolean z19, List list13, Integer num3, boolean z20, Integer num4, Integer num5, Map map, List list14, List list15, List list16, String str7, String str8, List list17, boolean z21, String str9, WireGuardStatus wireGuardStatus, String str10, String str11, long j, String str12, String str13, boolean z22, float f2, boolean z23, boolean z24, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        String str14 = (i6 & 1) != 0 ? "universal://home" : str;
        String str15 = (i6 & 2) != 0 ? "New Tab" : str2;
        int i9 = (i6 & 4) != 0 ? 0 : i;
        boolean z25 = (i6 & 8) != 0 ? false : z;
        boolean z26 = (i6 & 16) != 0 ? false : z2;
        boolean z27 = (i6 & 32) != 0 ? false : z3;
        boolean z28 = (i6 & 64) != 0 ? true : z4;
        boolean z29 = (i6 & 128) != 0 ? false : z5;
        boolean z30 = (i6 & 256) != 0 ? false : z6;
        Integer num6 = (i6 & 512) != 0 ? null : num;
        boolean z31 = (i6 & 1024) != 0 ? true : z7;
        boolean z32 = (i6 & 2048) != 0 ? true : z8;
        boolean z33 = (i6 & 4096) != 0 ? true : z9;
        String str16 = str14;
        boolean z34 = (i6 & 8192) != 0 ? false : z10;
        boolean z35 = (i6 & 16384) != 0 ? false : z11;
        ProxyConfig proxyConfig2 = (i6 & 32768) != 0 ? new ProxyConfig(false, null, null, 0, null, null, null, 127, null) : proxyConfig;
        int i10 = (i6 & 65536) != 0 ? 0 : i2;
        List listEmptyList = (i6 & 131072) != 0 ? CollectionsKt.emptyList() : list;
        PrivacyStats privacyStats2 = (i6 & 262144) != 0 ? new PrivacyStats(0L, 0L, 3, null) : privacyStats;
        SearchEngine searchEngine2 = (i6 & 524288) != 0 ? SearchEngine.GOOGLE : searchEngine;
        boolean z36 = (i6 & 1048576) != 0 ? false : z12;
        List listEmptyList2 = (i6 & 2097152) != 0 ? CollectionsKt.emptyList() : list2;
        boolean z37 = (i6 & 4194304) != 0 ? false : z13;
        List listEmptyList3 = (i6 & 8388608) != 0 ? CollectionsKt.emptyList() : list3;
        List listEmptyList4 = (i6 & 16777216) != 0 ? CollectionsKt.emptyList() : list4;
        List listEmptyList5 = (i6 & 33554432) != 0 ? CollectionsKt.emptyList() : list5;
        List listEmptyList6 = (i6 & 67108864) != 0 ? CollectionsKt.emptyList() : list6;
        List listEmptyList7 = (i6 & 134217728) != 0 ? CollectionsKt.emptyList() : list7;
        String str17 = (i6 & 268435456) != 0 ? "" : str3;
        int i11 = (i6 & 536870912) != 0 ? 0 : i3;
        ActiveWorkspace activeWorkspace2 = (i6 & 1073741824) != 0 ? ActiveWorkspace.BROWSER : activeWorkspace;
        SuiteApp suiteApp2 = (i6 & Integer.MIN_VALUE) != 0 ? SuiteApp.BROWSER : suiteApp;
        String str18 = (i7 & 1) != 0 ? null : str4;
        int i12 = (i7 & 2) != 0 ? 0 : i4;
        PendingDialog pendingDialog2 = (i7 & 4) != 0 ? null : pendingDialog;
        AppearanceConfig appearanceConfig2 = (i7 & 8) != 0 ? new AppearanceConfig(null, null, null, false, false, false, false, false, false, 511, null) : appearanceConfig;
        List listEmptyList8 = (i7 & 16) != 0 ? CollectionsKt.emptyList() : list8;
        List listEmptyList9 = (i7 & 32) != 0 ? CollectionsKt.emptyList() : list9;
        List listEmptyList10 = (i7 & 64) != 0 ? CollectionsKt.emptyList() : list10;
        SuiteApp suiteApp3 = suiteApp2;
        SocialPlatform socialPlatform2 = (i7 & 128) != 0 ? SocialPlatform.AUTO : socialPlatform;
        boolean z38 = z25;
        boolean z39 = z26;
        boolean z40 = z27;
        boolean z41 = z28;
        boolean z42 = z29;
        boolean z43 = z30;
        Integer num7 = num6;
        int i13 = i9;
        this(str16, str15, i13, z38, z39, z40, z41, z42, z43, num7, z31, z32, z33, z34, z35, proxyConfig2, i10, listEmptyList, privacyStats2, searchEngine2, z36, listEmptyList2, z37, listEmptyList3, listEmptyList4, listEmptyList5, listEmptyList6, listEmptyList7, str17, i11, activeWorkspace2, suiteApp3, str18, i12, pendingDialog2, appearanceConfig2, listEmptyList8, listEmptyList9, listEmptyList10, socialPlatform2, (i7 & 256) != 0 ? null : str5, (i7 & 512) != 0 ? null : num2, (i7 & 1024) != 0 ? true : z14, (i7 & 2048) != 0 ? CollectionsKt.emptyList() : list11, (i7 & 4096) != 0 ? 0 : i5, (i7 & 8192) != 0 ? false : z15, (i7 & 16384) != 0 ? 1.0f : f, (i7 & 32768) != 0 ? false : z16, (i7 & 65536) != 0 ? false : z17, (i7 & 131072) != 0 ? CollectionsKt.emptyList() : list12, (i7 & 262144) != 0 ? false : z18, (i7 & 524288) != 0 ? null : str6, (i7 & 1048576) != 0 ? false : z19, (i7 & 2097152) != 0 ? CollectionsKt.emptyList() : list13, (i7 & 4194304) != 0 ? null : num3, (i7 & 8388608) != 0 ? false : z20, (i7 & 16777216) != 0 ? null : num4, (i7 & 33554432) != 0 ? null : num5, (i7 & 67108864) != 0 ? MapsKt.emptyMap() : map, (i7 & 134217728) != 0 ? CollectionsKt.emptyList() : list14, (i7 & 268435456) != 0 ? CollectionsKt.emptyList() : list15, (i7 & 536870912) != 0 ? CollectionsKt.emptyList() : list16, (i7 & 1073741824) != 0 ? "profile_main" : str7, (i7 & Integer.MIN_VALUE) != 0 ? "#38BDF8" : str8, (i8 & 1) != 0 ? CollectionsKt.emptyList() : list17, (i8 & 2) != 0 ? false : z21, (i8 & 4) != 0 ? null : str9, (i8 & 8) != 0 ? new WireGuardStatus(false, 0L, 0L, null, null, 0L, null, 127, null) : wireGuardStatus, (i8 & 16) != 0 ? "" : str10, (i8 & 32) == 0 ? str11 : "", (i8 & 64) != 0 ? 0L : j, (i8 & 128) != 0 ? null : str12, (i8 & 256) != 0 ? "VLC Media Player" : str13, (i8 & 512) != 0 ? false : z22, (i8 & 1024) != 0 ? 1.0f : f2, (i8 & 2048) != 0 ? false : z23, (i8 & 4096) != 0 ? false : z24);
    }

    public final String getCurrentUrl() {
        return this.currentUrl;
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final boolean getCanGoBack() {
        return this.canGoBack;
    }

    public final boolean getCanGoForward() {
        return this.canGoForward;
    }

    public final boolean isSecure() {
        return this.isSecure;
    }

    public final boolean isFullscreenVideo() {
        return this.isFullscreenVideo;
    }

    public final boolean isMediaPlaying() {
        return this.isMediaPlaying;
    }

    public final Integer getSleepTimerMinutesRemaining() {
        return this.sleepTimerMinutesRemaining;
    }

    public final boolean getShieldEnabled() {
        return this.shieldEnabled;
    }

    public final boolean getHttpsOnlyEnabled() {
        return this.httpsOnlyEnabled;
    }

    public final boolean getFingerprintProtection() {
        return this.fingerprintProtection;
    }

    public final boolean getScriptsBlocked() {
        return this.scriptsBlocked;
    }

    public final boolean isPrivateMode() {
        return this.isPrivateMode;
    }

    public final ProxyConfig getProxyConfig() {
        return this.proxyConfig;
    }

    public final int getBlockedTrackersCount() {
        return this.blockedTrackersCount;
    }

    public final List<String> getRecentBlockedHosts() {
        return this.recentBlockedHosts;
    }

    public final PrivacyStats getPrivacyStats() {
        return this.privacyStats;
    }

    public final SearchEngine getSearchEngine() {
        return this.searchEngine;
    }

    public final boolean getDesktopMode() {
        return this.desktopMode;
    }

    public final List<Bookmark> getBookmarks() {
        return this.bookmarks;
    }

    public final boolean isCurrentPageBookmarked() {
        return this.isCurrentPageBookmarked;
    }

    public final List<HistoryItem> getHistory() {
        return this.history;
    }

    public final List<InstalledWebApp> getInstalledWebApps() {
        return this.installedWebApps;
    }

    public final List<DownloadRecord> getDownloads() {
        return this.downloads;
    }

    public final List<LiveDownloadTask> getLiveDownloads() {
        return this.liveDownloads;
    }

    public final List<TabUiSummary> getTabs() {
        return this.tabs;
    }

    public final String getActiveTabId() {
        return this.activeTabId;
    }

    public final int getSessionVersion() {
        return this.sessionVersion;
    }

    public final ActiveWorkspace getWorkspace() {
        return this.workspace;
    }

    public final SuiteApp getActiveSuiteApp() {
        return this.activeSuiteApp;
    }

    public final String getFindInPageQuery() {
        return this.findInPageQuery;
    }

    public final int getFindMatchesCount() {
        return this.findMatchesCount;
    }

    public final PendingDialog getPendingDialog() {
        return this.pendingDialog;
    }

    public final AppearanceConfig getAppearanceConfig() {
        return this.appearanceConfig;
    }

    public final List<DetectedMediaItem> getDetectedMedia() {
        return this.detectedMedia;
    }

    public final List<PlaylistTrack> getPlaylistTracks() {
        return this.playlistTracks;
    }

    public final List<CustomPlatformRule> getCustomPlatforms() {
        return this.customPlatforms;
    }

    public final SocialPlatform getSelectedTargetPlatform() {
        return this.selectedTargetPlatform;
    }

    public final String getSelectedCustomPlatformId() {
        return this.selectedCustomPlatformId;
    }

    public final Integer getActivePlaylistIndex() {
        return this.activePlaylistIndex;
    }

    public final boolean getAutoAddMode() {
        return this.autoAddMode;
    }

    public final List<SmartPlaylist> getSmartPlaylists() {
        return this.smartPlaylists;
    }

    public final int getCurrentVideoLikes() {
        return this.currentVideoLikes;
    }

    public final boolean getShowQuickPlaylistDock() {
        return this.showQuickPlaylistDock;
    }

    public final float getPlaybackSpeed() {
        return this.playbackSpeed;
    }

    public final boolean isMediaLooping() {
        return this.isMediaLooping;
    }

    public final boolean isReaderMode() {
        return this.isReaderMode;
    }

    public final List<FreeProxyNode> getFreeProxyNodes() {
        return this.freeProxyNodes;
    }

    public final boolean isFetchingFreeProxies() {
        return this.isFetchingFreeProxies;
    }

    public final String getProxyStatusMessage() {
        return this.proxyStatusMessage;
    }

    public final boolean isSplitScreen() {
        return this.isSplitScreen;
    }

    public final List<LocalAudioTrack> getLocalAudioTracks() {
        return this.localAudioTracks;
    }

    public final Integer getCurrentAudioIndex() {
        return this.currentAudioIndex;
    }

    public final boolean isLocalAudioPlaying() {
        return this.isLocalAudioPlaying;
    }

    public final Integer getAudioTimerTargetMinutes() {
        return this.audioTimerTargetMinutes;
    }

    public final Integer getAudioTimerSecondsRemaining() {
        return this.audioTimerSecondsRemaining;
    }

    public final Map<Long, Integer> getAudioPlayCounts() {
        return this.audioPlayCounts;
    }

    public final List<ClonedApp> getClonedApps() {
        return this.clonedApps;
    }

    public final List<CloneTabSummary> getCloneTabs() {
        return this.cloneTabs;
    }

    public final List<BrowserProfile> getProfiles() {
        return this.profiles;
    }

    public final String getActiveProfileId() {
        return this.activeProfileId;
    }

    public final String getAppThemeColor() {
        return this.appThemeColor;
    }

    public final List<MediaDownloadTask> getMediaDownloads() {
        return this.mediaDownloads;
    }

    public final boolean isImportingPlaylist() {
        return this.isImportingPlaylist;
    }

    public final String getPlaylistImportMessage() {
        return this.playlistImportMessage;
    }

    public final WireGuardStatus getWireGuardStatus() {
        return this.wireGuardStatus;
    }

    public final String getVpnVerifiedIp() {
        return this.vpnVerifiedIp;
    }

    public final String getVpnVerifiedCountry() {
        return this.vpnVerifiedCountry;
    }

    public final long getVpnLatencyMs() {
        return this.vpnLatencyMs;
    }

    public final String getVlcCurrentUrl() {
        return this.vlcCurrentUrl;
    }

    public final String getVlcCurrentTitle() {
        return this.vlcCurrentTitle;
    }

    public final boolean getVlcIsPlaying() {
        return this.vlcIsPlaying;
    }

    public final float getVlcSpeed() {
        return this.vlcSpeed;
    }

    public final boolean getVlcLoop() {
        return this.vlcLoop;
    }

    public final boolean isExtractingYouTube() {
        return this.isExtractingYouTube;
    }
}
