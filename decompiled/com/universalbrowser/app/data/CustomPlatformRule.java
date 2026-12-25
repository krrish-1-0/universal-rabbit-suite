package com.universalbrowser.app.data;

import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlaylistStore.kt */
/* JADX INFO: loaded from: C:\Users\kapta\.gemini\antigravity\brain\2aa6a7ce-6400-4cd8-9b07-70ab925544c9\scratch\apk_inspect\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/universalbrowser/app/data/CustomPlatformRule;", "", "id", "", "name", "domains", "", "searchTemplate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getDomains", "()Ljava/util/List;", "getSearchTemplate", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomPlatformRule {
    public static final int $stable = 8;
    private final List<String> domains;
    private final String id;
    private final String name;
    private final String searchTemplate;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomPlatformRule copy$default(CustomPlatformRule customPlatformRule, String str, String str2, List list, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customPlatformRule.id;
        }
        if ((i & 2) != 0) {
            str2 = customPlatformRule.name;
        }
        if ((i & 4) != 0) {
            list = customPlatformRule.domains;
        }
        if ((i & 8) != 0) {
            str3 = customPlatformRule.searchTemplate;
        }
        return customPlatformRule.copy(str, str2, list, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component3() {
        return this.domains;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSearchTemplate() {
        return this.searchTemplate;
    }

    public final CustomPlatformRule copy(String id, String name, List<String> domains, String searchTemplate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(searchTemplate, "searchTemplate");
        return new CustomPlatformRule(id, name, domains, searchTemplate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomPlatformRule)) {
            return false;
        }
        CustomPlatformRule customPlatformRule = (CustomPlatformRule) other;
        return Intrinsics.areEqual(this.id, customPlatformRule.id) && Intrinsics.areEqual(this.name, customPlatformRule.name) && Intrinsics.areEqual(this.domains, customPlatformRule.domains) && Intrinsics.areEqual(this.searchTemplate, customPlatformRule.searchTemplate);
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.domains.hashCode()) * 31) + this.searchTemplate.hashCode();
    }

    public String toString() {
        return "CustomPlatformRule(id=" + this.id + ", name=" + this.name + ", domains=" + this.domains + ", searchTemplate=" + this.searchTemplate + ")";
    }

    public CustomPlatformRule(String id, String name, List<String> list, String searchTemplate) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "domains");
        Intrinsics.checkNotNullParameter(searchTemplate, "searchTemplate");
        this.id = id;
        this.name = name;
        this.domains = list;
        this.searchTemplate = searchTemplate;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CustomPlatformRule(String str, String str2, List list, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, str2, list, str3);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getDomains() {
        return this.domains;
    }

    public final String getSearchTemplate() {
        return this.searchTemplate;
    }
}
