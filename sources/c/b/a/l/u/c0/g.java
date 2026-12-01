package c.b.a.l.u.c0;

import c.b.a.l.u.c0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g<K extends l, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f2405a = new a<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<K, a<K, V>> f2406b = new HashMap();

    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f2407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<V> f2408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a<K, V> f2409c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public a<K, V> f2410d;

        public a() {
            this(null);
        }

        public a(K k) {
            this.f2410d = this;
            this.f2409c = this;
            this.f2407a = k;
        }

        public V a() {
            List<V> list = this.f2408b;
            int size = list != null ? list.size() : 0;
            if (size > 0) {
                return this.f2408b.remove(size - 1);
            }
            return null;
        }
    }

    public V a(K k) {
        a<K, V> aVar = this.f2406b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            this.f2406b.put(k, aVar);
        } else {
            k.a();
        }
        a<K, V> aVar2 = aVar.f2410d;
        aVar2.f2409c = aVar.f2409c;
        aVar.f2409c.f2410d = aVar2;
        a<K, V> aVar3 = this.f2405a;
        aVar.f2410d = aVar3;
        a<K, V> aVar4 = aVar3.f2409c;
        aVar.f2409c = aVar4;
        aVar4.f2410d = aVar;
        aVar.f2410d.f2409c = aVar;
        return aVar.a();
    }

    public void b(K k, V v) {
        a<K, V> aVar = this.f2406b.get(k);
        if (aVar == null) {
            aVar = new a<>(k);
            a<K, V> aVar2 = aVar.f2410d;
            aVar2.f2409c = aVar.f2409c;
            aVar.f2409c.f2410d = aVar2;
            a<K, V> aVar3 = this.f2405a;
            aVar.f2410d = aVar3.f2410d;
            aVar.f2409c = aVar3;
            aVar3.f2410d = aVar;
            aVar.f2410d.f2409c = aVar;
            this.f2406b.put(k, aVar);
        } else {
            k.a();
        }
        if (aVar.f2408b == null) {
            aVar.f2408b = new ArrayList();
        }
        aVar.f2408b.add(v);
    }

    public V c() {
        a aVar = this.f2405a;
        while (true) {
            aVar = aVar.f2410d;
            if (aVar.equals(this.f2405a)) {
                return null;
            }
            V v = (V) aVar.a();
            if (v != null) {
                return v;
            }
            a<K, V> aVar2 = aVar.f2410d;
            aVar2.f2409c = aVar.f2409c;
            aVar.f2409c.f2410d = aVar2;
            this.f2406b.remove(aVar.f2407a);
            ((l) aVar.f2407a).a();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        boolean z = false;
        for (a aVar = this.f2405a.f2409c; !aVar.equals(this.f2405a); aVar = aVar.f2409c) {
            z = true;
            sb.append('{');
            sb.append(aVar.f2407a);
            sb.append(':');
            List<V> list = aVar.f2408b;
            sb.append(list != null ? list.size() : 0);
            sb.append("}, ");
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
