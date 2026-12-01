package c.d.b.a.e.a;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class n92<K, V, V2> implements q92<Map<K, V2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<K, w92<V>> f6214a;

    public n92(Map<K, w92<V>> map) {
        this.f6214a = Collections.unmodifiableMap(map);
    }
}
