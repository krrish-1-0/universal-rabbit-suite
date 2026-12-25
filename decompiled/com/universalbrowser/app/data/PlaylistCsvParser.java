package com.universalbrowser.app.data;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PlaylistStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¨\u0006\u0017"}, d2 = {"Lcom/universalbrowser/app/data/PlaylistCsvParser;", "", "<init>", "()V", "detectPlatform", "", "urlOrHint", "customRules", "", "Lcom/universalbrowser/app/data/CustomPlatformRule;", "parseCsvOrLinks", "Lcom/universalbrowser/app/data/PlaylistTrack;", "rawText", "targetPlatform", "Lcom/universalbrowser/app/data/SocialPlatform;", "activeCustomRule", "normalizeSpotifyUri", "raw", "isHeaderRow", "", "cols", "splitCsvLine", "line", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlaylistCsvParser {
    public static final int $stable = 0;
    public static final PlaylistCsvParser INSTANCE = new PlaylistCsvParser();

    private PlaylistCsvParser() {
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0081  */
    public final String detectPlatform(String urlOrHint, List<CustomPlatformRule> customRules) {
        boolean z;
        CustomPlatformRule rule;
        boolean z2;
        Intrinsics.checkNotNullParameter(urlOrHint, "urlOrHint");
        Intrinsics.checkNotNullParameter(customRules, "customRules");
        String lower = urlOrHint.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        Iterator<CustomPlatformRule> it = customRules.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                if (StringsKt.contains$default(lower, "music.youtube.com", false, 2, (Object) null)) {
                    return "YouTube Music";
                }
                if (StringsKt.contains$default(lower, "youtube.com", false, 2, (Object) null) || StringsKt.contains$default(lower, "youtu.be", false, 2, (Object) null)) {
                    return "YouTube";
                }
                if (StringsKt.contains$default(lower, "spotify.com", false, 2, (Object) null) || StringsKt.startsWith$default(lower, "spotify:", false, 2, (Object) null)) {
                    return "Spotify";
                }
                if (StringsKt.contains$default(lower, "soundcloud.com", false, 2, (Object) null)) {
                    return "SoundCloud";
                }
                if (StringsKt.contains$default(lower, "music.apple.com", false, 2, (Object) null)) {
                    return "Apple Music";
                }
                if (StringsKt.contains$default(lower, "instagram.com", false, 2, (Object) null)) {
                    return "Instagram";
                }
                if (StringsKt.contains$default(lower, "tiktok.com", false, 2, (Object) null)) {
                    return "TikTok";
                }
                return (StringsKt.contains$default(lower, "x.com", false, 2, (Object) null) || StringsKt.contains$default(lower, "twitter.com", false, 2, (Object) null)) ? "X / Twitter" : "Web Link";
            }
            rule = it.next();
            Iterable<String> domains = rule.getDomains();
            if (!(domains instanceof Collection) || !((Collection) domains).isEmpty()) {
                for (String str : domains) {
                    if (StringsKt.isBlank(str)) {
                        z2 = false;
                    } else {
                        String lowerCase = StringsKt.trim(str).toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (StringsKt.contains$default(lower, lowerCase, false, 2, (Object) null)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        z = true;
                        break;
                    }
                }
            }
        } while (!z);
        return rule.getName();
    }

    public final List<PlaylistTrack> parseCsvOrLinks(String rawText, SocialPlatform targetPlatform, CustomPlatformRule activeCustomRule, List<CustomPlatformRule> customRules) {
        List lines;
        Iterable iterable;
        Object next;
        String searchTemplate;
        String strReplace$default;
        String name;
        Object next2;
        String str;
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        Intrinsics.checkNotNullParameter(targetPlatform, "targetPlatform");
        Intrinsics.checkNotNullParameter(customRules, "customRules");
        List lines2 = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(rawText), new Function1() { // from class: com.universalbrowser.app.data.PlaylistCsvParser$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return PlaylistCsvParser.parseCsvOrLinks$lambda$0((String) obj);
            }
        }), new Function1() { // from class: com.universalbrowser.app.data.PlaylistCsvParser$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PlaylistCsvParser.parseCsvOrLinks$lambda$1((String) obj));
            }
        }));
        if (lines2.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List result = new ArrayList();
        List list = lines2;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            List<String> listSplitCsvLine = INSTANCE.splitCsvLine((String) obj);
            if (i == 0 && INSTANCE.isHeaderRow(listSplitCsvLine)) {
                lines = lines2;
                iterable = list;
            } else {
                Iterator it = listSplitCsvLine.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        lines = lines2;
                        iterable = list;
                        next = null;
                        break;
                    }
                    next = it.next();
                    String str2 = (String) next;
                    lines = lines2;
                    iterable = list;
                    if (StringsKt.startsWith(str2, "http://", true) || StringsKt.startsWith(str2, "https://", true) || StringsKt.startsWith(str2, "spotify:", true)) {
                        break;
                    }
                    lines2 = lines;
                    list = iterable;
                }
                String str3 = (String) next;
                if (str3 != null) {
                    String strNormalizeSpotifyUri = INSTANCE.normalizeSpotifyUri(str3);
                    Iterator it2 = listSplitCsvLine.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        str = (String) next2;
                    } while (!((Intrinsics.areEqual(str, str3) || StringsKt.isBlank(str)) ? false : true));
                    String str4 = (String) next2;
                    result.add(new PlaylistTrack(null, str4 == null ? strNormalizeSpotifyUri : str4, strNormalizeSpotifyUri, INSTANCE.detectPlatform(strNormalizeSpotifyUri, customRules), 0L, null, 49, null));
                } else {
                    String string = StringsKt.trim(CollectionsKt.joinToString$default(listSplitCsvLine, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)).toString();
                    if (!StringsKt.isBlank(string)) {
                        if (activeCustomRule == null || (searchTemplate = activeCustomRule.getSearchTemplate()) == null) {
                            searchTemplate = targetPlatform.getSearchTemplate();
                        }
                        String str5 = searchTemplate;
                        String strEncode = Uri.encode(string);
                        if (StringsKt.contains$default(str5, "%s", false, 2, (Object) null)) {
                            Intrinsics.checkNotNull(strEncode);
                            strReplace$default = StringsKt.replace$default(str5, "%s", strEncode, false, 4, (Object) null);
                        } else {
                            strReplace$default = str5 + strEncode;
                        }
                        result.add(new PlaylistTrack(null, string, strReplace$default, (activeCustomRule == null || (name = activeCustomRule.getName()) == null) ? targetPlatform == SocialPlatform.AUTO ? "YouTube" : targetPlatform.getDisplayName() : name, 0L, null, 49, null));
                    }
                }
            }
            i = i2;
            lines2 = lines;
            list = iterable;
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String parseCsvOrLinks$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim(it).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseCsvOrLinks$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    private final String normalizeSpotifyUri(String raw) {
        if (!StringsKt.startsWith(raw, "spotify:", true)) {
            return raw;
        }
        List parts = StringsKt.split$default(raw, new String[]{":"}, false, 0, 6, (Object) null);
        if (parts.size() >= 3) {
            return "https://open.spotify.com/" + parts.get(1) + "/" + parts.get(2);
        }
        return "https://open.spotify.com";
    }

    private final boolean isHeaderRow(List<String> cols) {
        String joined = CollectionsKt.joinToString$default(cols, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(joined, "toLowerCase(...)");
        if (StringsKt.contains$default(joined, "title", false, 2, (Object) null) || StringsKt.contains$default(joined, "track", false, 2, (Object) null) || StringsKt.contains$default(joined, "name", false, 2, (Object) null)) {
            return StringsKt.contains$default(joined, "url", false, 2, (Object) null) || StringsKt.contains$default(joined, "link", false, 2, (Object) null) || StringsKt.contains$default(joined, "artist", false, 2, (Object) null);
        }
        return false;
    }

    private final List<String> splitCsvLine(String line) {
        List out = new ArrayList();
        StringBuilder sb = new StringBuilder();
        boolean inQuotes = false;
        int length = line.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char ch = line.charAt(i);
            if (ch == '\"') {
                boolean inQuotes2 = inQuotes ? false : true;
                Unit unit = Unit.INSTANCE;
                inQuotes = inQuotes2;
            } else if (ch == ',' && !inQuotes) {
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                out.add(StringsKt.trim(string).toString());
                StringsKt.clear(sb);
            } else {
                sb.append(ch);
            }
            i++;
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        out.add(StringsKt.trim(string2).toString());
        Collection arrayList = new ArrayList();
        for (Object obj : out) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return (List) arrayList;
    }
}
