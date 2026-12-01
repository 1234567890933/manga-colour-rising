package b.c.a.b;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {
    public HashMap<K, b.c<K, V>> f = new HashMap<>();

    public boolean contains(K k) {
        return this.f.containsKey(k);
    }

    @Override // b.c.a.b.b
    public b.c<K, V> d(K k) {
        return this.f.get(k);
    }

    @Override // b.c.a.b.b
    public V k(K k, V v) {
        b.c<K, V> cVar = this.f.get(k);
        if (cVar != null) {
            return cVar.f1123c;
        }
        this.f.put(k, j(k, v));
        return null;
    }

    @Override // b.c.a.b.b
    public V m(K k) {
        V v = (V) super.m(k);
        this.f.remove(k);
        return v;
    }
}
