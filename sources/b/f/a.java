package b.f;

import b.f.g.b;
import b.f.g.c;
import b.f.g.e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends h<K, V> implements Map<K, V> {
    public g<K, V> i;

    /* JADX INFO: renamed from: b.f.a$a, reason: collision with other inner class name */
    public class C0019a extends g<K, V> {
        public C0019a() {
        }

        @Override // b.f.g
        public void a() {
            a.this.clear();
        }

        @Override // b.f.g
        public Object b(int i, int i2) {
            return a.this.f1179c[(i << 1) + i2];
        }

        @Override // b.f.g
        public Map<K, V> c() {
            return a.this;
        }

        @Override // b.f.g
        public int d() {
            return a.this.f1180d;
        }

        @Override // b.f.g
        public int e(Object obj) {
            return a.this.e(obj);
        }

        @Override // b.f.g
        public int f(Object obj) {
            return a.this.g(obj);
        }

        @Override // b.f.g
        public void g(K k, V v) {
            a.this.put(k, v);
        }

        @Override // b.f.g
        public void h(int i) {
            a.this.j(i);
        }

        @Override // b.f.g
        public V i(int i, V v) {
            return a.this.k(i, v);
        }
    }

    public a() {
    }

    public a(int i) {
        super(i);
    }

    public a(h hVar) {
        if (hVar != null) {
            i(hVar);
        }
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V> gVarM = m();
        if (gVarM.f1163a == null) {
            gVarM.f1163a = gVarM.new b();
        }
        return gVarM.f1163a;
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        g<K, V> gVarM = m();
        if (gVarM.f1164b == null) {
            gVarM.f1164b = gVarM.new c();
        }
        return gVarM.f1164b;
    }

    public final g<K, V> m() {
        if (this.i == null) {
            this.i = new C0019a();
        }
        return this.i;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f1180d);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection<V> values() {
        g<K, V> gVarM = m();
        if (gVarM.f1165c == null) {
            gVarM.f1165c = gVarM.new e();
        }
        return gVarM.f1165c;
    }
}
