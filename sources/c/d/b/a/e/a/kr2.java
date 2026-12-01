package c.d.b.a.e.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class kr2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f5710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<sn2> f5711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5712e;

    public kr2(int i, byte[] bArr, Map map, List list, boolean z) {
        this.f5708a = i;
        this.f5709b = bArr;
        this.f5710c = map;
        this.f5711d = list == null ? null : Collections.unmodifiableList(list);
        this.f5712e = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    public kr2(int i, byte[] bArr, boolean z, long j, List<sn2> list) {
        ?? treeMap;
        if (list == null) {
            treeMap = 0;
        } else if (list.isEmpty()) {
            treeMap = Collections.emptyMap();
        } else {
            treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            for (sn2 sn2Var : list) {
                treeMap.put(sn2Var.f7331a, sn2Var.f7332b);
            }
        }
        this(i, bArr, (Map) treeMap, list, z);
    }

    public static List<sn2> a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new sn2(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }
}
