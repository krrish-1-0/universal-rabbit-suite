package com.universalbrowser.app.data;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProxyConfig.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u0005J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u001d2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001bJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003JO\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010)\u001a\u00020\u00032\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010+\u001a\u00020\bHÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006."}, d2 = {"Lcom/universalbrowser/app/data/ProxyConfig;", "", "enabled", "", "type", "", "host", "port", "", "username", "password", "targetDomains", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Z", "getType", "()Ljava/lang/String;", "getHost", "getPort", "()I", "getUsername", "getPassword", "getTargetDomains", "normalizedType", "geckoProxyType", "parsedTargetDomains", "", "toJson", "Lorg/json/JSONObject;", "toGeckoProxyPayload", "failoverNodes", "Lcom/universalbrowser/app/data/FreeProxyNode;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProxyConfig {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean enabled;
    private final String host;
    private final String password;
    private final int port;
    private final String targetDomains;
    private final String type;
    private final String username;

    public ProxyConfig() {
        this(false, null, null, 0, null, null, null, 127, null);
    }

    public static /* synthetic */ ProxyConfig copy$default(ProxyConfig proxyConfig, boolean z, String str, String str2, int i, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = proxyConfig.enabled;
        }
        if ((i2 & 2) != 0) {
            str = proxyConfig.type;
        }
        if ((i2 & 4) != 0) {
            str2 = proxyConfig.host;
        }
        if ((i2 & 8) != 0) {
            i = proxyConfig.port;
        }
        if ((i2 & 16) != 0) {
            str3 = proxyConfig.username;
        }
        if ((i2 & 32) != 0) {
            str4 = proxyConfig.password;
        }
        if ((i2 & 64) != 0) {
            str5 = proxyConfig.targetDomains;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        String str9 = str2;
        return proxyConfig.copy(z, str, str9, i, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTargetDomains() {
        return this.targetDomains;
    }

    public final ProxyConfig copy(boolean enabled, String type, String host, int port, String username, String password, String targetDomains) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(targetDomains, "targetDomains");
        return new ProxyConfig(enabled, type, host, port, username, password, targetDomains);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProxyConfig)) {
            return false;
        }
        ProxyConfig proxyConfig = (ProxyConfig) other;
        return this.enabled == proxyConfig.enabled && Intrinsics.areEqual(this.type, proxyConfig.type) && Intrinsics.areEqual(this.host, proxyConfig.host) && this.port == proxyConfig.port && Intrinsics.areEqual(this.username, proxyConfig.username) && Intrinsics.areEqual(this.password, proxyConfig.password) && Intrinsics.areEqual(this.targetDomains, proxyConfig.targetDomains);
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.enabled) * 31) + this.type.hashCode()) * 31) + this.host.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.username.hashCode()) * 31) + this.password.hashCode()) * 31) + this.targetDomains.hashCode();
    }

    public String toString() {
        return "ProxyConfig(enabled=" + this.enabled + ", type=" + this.type + ", host=" + this.host + ", port=" + this.port + ", username=" + this.username + ", password=" + this.password + ", targetDomains=" + this.targetDomains + ")";
    }

    public ProxyConfig(boolean enabled, String type, String host, int port, String username, String password, String targetDomains) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(targetDomains, "targetDomains");
        this.enabled = enabled;
        this.type = type;
        this.host = host;
        this.port = port;
        this.username = username;
        this.password = password;
        this.targetDomains = targetDomains;
    }

    public /* synthetic */ ProxyConfig(boolean z, String str, String str2, int i, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "http" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? 8080 : i, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getType() {
        return this.type;
    }

    public final String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getTargetDomains() {
        return this.targetDomains;
    }

    public final String normalizedType() {
        return INSTANCE.normalizeType(this.type);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x002b A[ORIG_RETURN, RETURN] */
    public final String geckoProxyType() {
        switch (normalizedType()) {
            case "socks4":
                return "socks4";
            case "socks5":
                return "socks";
            case "https":
                return "https";
            default:
                return "http";
        }
    }

    public final List<String> parsedTargetDomains() {
        Iterable iterableSplit$default = StringsKt.split$default(this.targetDomains, new String[]{","}, false, 0, 6, (Object) null);
        Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSplit$default, 10));
        Iterator it = iterableSplit$default.iterator();
        while (it.hasNext()) {
            String lowerCase = StringsKt.trim((String) it.next()).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        Collection arrayList2 = new ArrayList();
        for (Object obj : (List) arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return (List) arrayList2;
    }

    public final JSONObject toJson() throws JSONException {
        JSONArray domainsArray = new JSONArray();
        Iterator it = parsedTargetDomains().iterator();
        while (it.hasNext()) {
            domainsArray.put((String) it.next());
        }
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        if (this.enabled) {
            if (StringsKt.trim(this.host).toString().length() > 0) {
                int i = this.port;
                if (1 <= i && i < 65536) {
                    z = true;
                }
            }
        }
        JSONObject jSONObjectPut = jSONObject.put("enabled", z).put("type", normalizedType()).put("host", StringsKt.trim(this.host).toString()).put("port", this.port).put("username", this.username).put("password", this.password).put("targetDomains", StringsKt.trim(this.targetDomains).toString()).put("domains", domainsArray);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ JSONObject toGeckoProxyPayload$default(ProxyConfig proxyConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return proxyConfig.toGeckoProxyPayload(list);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d2  */
    public final JSONObject toGeckoProxyPayload(List<FreeProxyNode> failoverNodes) throws JSONException {
        boolean isActive;
        Intrinsics.checkNotNullParameter(failoverNodes, "failoverNodes");
        JSONArray domainsArray = new JSONArray();
        Iterator it = parsedTargetDomains().iterator();
        while (it.hasNext()) {
            domainsArray.put((String) it.next());
        }
        JSONArray failoverArray = new JSONArray();
        Iterator<FreeProxyNode> it2 = failoverNodes.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            FreeProxyNode node = it2.next();
            String h = StringsKt.trim(node.getHost()).toString();
            if (h.length() > 0) {
                int port = node.getPort();
                isActive = 1 <= port && port < 65536;
                if (isActive) {
                    String nType = Intrinsics.areEqual(INSTANCE.normalizeType(node.getType()), "socks5") ? "socks" : INSTANCE.normalizeType(node.getType());
                    failoverArray.put(new JSONObject().put("type", nType).put("host", h).put("port", node.getPort()));
                }
            }
        }
        if (this.enabled) {
            if (StringsKt.trim(this.host).toString().length() > 0) {
                int i = this.port;
                isActive = 1 <= i && i < 65536;
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("enabled", isActive).put("type", isActive ? geckoProxyType() : "direct").put("host", StringsKt.trim(this.host).toString()).put("port", this.port).put("username", this.username).put("password", this.password).put("targetDomains", StringsKt.trim(this.targetDomains).toString()).put("domains", domainsArray).put("failoverNodes", failoverArray);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: compiled from: ProxyConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¨\u0006\u0007"}, d2 = {"Lcom/universalbrowser/app/data/ProxyConfig$Companion;", "", "<init>", "()V", "normalizeType", "", "raw", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
        
            if (r0.equals("socks4") == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
        
            if (r0.equals("socks4a") == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
        
            return "socks4";
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String normalizeType(String raw) {
            String lowerCase;
            String string;
            if (raw == null || (string = StringsKt.trim(raw).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase != null) {
                switch (lowerCase.hashCode()) {
                    case -2038694884:
                        break;
                    case -2038694846:
                        if (lowerCase.equals("socks5h")) {
                            return "socks5";
                        }
                        break;
                    case -897048347:
                        break;
                    case -897048346:
                        if (lowerCase.equals("socks5")) {
                            return "socks5";
                        }
                        break;
                    case 99617003:
                        if (lowerCase.equals("https")) {
                            return "https";
                        }
                        break;
                    case 109610287:
                        if (lowerCase.equals("socks")) {
                            return "socks5";
                        }
                        break;
                }
            }
            return "http";
        }
    }
}
