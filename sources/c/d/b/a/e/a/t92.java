package c.d.b.a.e.a;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t92<K, V> extends n92<K, V, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7438b = 0;

    static {
        r92.b(Collections.emptyMap());
    }

    public /* synthetic */ t92(Map map) {
        super(map);
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Map<K, V> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(wh1.X0(this.f6214a.size()));
        for (Map.Entry<K, w92<V>> entry : this.f6214a.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().a());
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }
}
