package b.c.a.b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c<K, V> f1118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c<K, V> f1119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakHashMap<f<K, V>, Boolean> f1120d = new WeakHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1121e = 0;

    public static class a<K, V> extends e<K, V> {
        public a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // b.c.a.b.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f1125e;
        }

        @Override // b.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f1124d;
        }
    }

    /* JADX INFO: renamed from: b.c.a.b.b$b, reason: collision with other inner class name */
    public static class C0018b<K, V> extends e<K, V> {
        public C0018b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // b.c.a.b.b.e
        public c<K, V> b(c<K, V> cVar) {
            return cVar.f1124d;
        }

        @Override // b.c.a.b.b.e
        public c<K, V> c(c<K, V> cVar) {
            return cVar.f1125e;
        }
    }

    public static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f1122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V f1123c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c<K, V> f1124d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c<K, V> f1125e;

        public c(K k, V v) {
            this.f1122b = k;
            this.f1123c = v;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f1122b.equals(cVar.f1122b) && this.f1123c.equals(cVar.f1123c);
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f1122b;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f1123c;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f1122b.hashCode() ^ this.f1123c.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f1122b + "=" + this.f1123c;
        }
    }

    public class d implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f1126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1127c = true;

        public d() {
        }

        @Override // b.c.a.b.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVar2 = this.f1126b;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f1125e;
                this.f1126b = cVar3;
                this.f1127c = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f1127c) {
                return b.this.f1118b != null;
            }
            c<K, V> cVar = this.f1126b;
            return (cVar == null || cVar.f1124d == null) ? false : true;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar;
            if (this.f1127c) {
                this.f1127c = false;
                cVar = b.this.f1118b;
            } else {
                c<K, V> cVar2 = this.f1126b;
                cVar = cVar2 != null ? cVar2.f1124d : null;
            }
            this.f1126b = cVar;
            return cVar;
        }
    }

    public static abstract class e<K, V> implements Iterator<Map.Entry<K, V>>, f<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public c<K, V> f1129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c<K, V> f1130c;

        public e(c<K, V> cVar, c<K, V> cVar2) {
            this.f1129b = cVar2;
            this.f1130c = cVar;
        }

        @Override // b.c.a.b.b.f
        public void a(c<K, V> cVar) {
            c<K, V> cVarC = null;
            if (this.f1129b == cVar && cVar == this.f1130c) {
                this.f1130c = null;
                this.f1129b = null;
            }
            c<K, V> cVar2 = this.f1129b;
            if (cVar2 == cVar) {
                this.f1129b = b(cVar2);
            }
            c<K, V> cVar3 = this.f1130c;
            if (cVar3 == cVar) {
                c<K, V> cVar4 = this.f1129b;
                if (cVar3 != cVar4 && cVar4 != null) {
                    cVarC = c(cVar3);
                }
                this.f1130c = cVarC;
            }
        }

        public abstract c<K, V> b(c<K, V> cVar);

        public abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1130c != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            c<K, V> cVar = this.f1130c;
            c<K, V> cVar2 = this.f1129b;
            this.f1130c = (cVar == cVar2 || cVar2 == null) ? null : c(cVar);
            return cVar;
        }
    }

    public interface f<K, V> {
        void a(c<K, V> cVar);
    }

    public c<K, V> d(K k) {
        c<K, V> cVar = this.f1118b;
        while (cVar != null && !cVar.f1122b.equals(k)) {
            cVar = cVar.f1124d;
        }
        return cVar;
    }

    public boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f1121e != bVar.f1121e) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (true) {
            eVar = (e) it;
            if (!eVar.hasNext()) {
                break;
            }
            e eVar2 = (e) it2;
            if (!eVar2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) eVar.next();
            Object next = eVar2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (eVar.hasNext() || ((e) it2).hasNext()) ? false : true;
    }

    public b<K, V>.d g() {
        b<K, V>.d dVar = new d();
        this.f1120d.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) eVar.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f1118b, this.f1119c);
        this.f1120d.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public c<K, V> j(K k, V v) {
        c<K, V> cVar = new c<>(k, v);
        this.f1121e++;
        c<K, V> cVar2 = this.f1119c;
        if (cVar2 == null) {
            this.f1118b = cVar;
        } else {
            cVar2.f1124d = cVar;
            cVar.f1125e = cVar2;
        }
        this.f1119c = cVar;
        return cVar;
    }

    public V k(K k, V v) {
        c<K, V> cVarD = d(k);
        if (cVarD != null) {
            return cVarD.f1123c;
        }
        j(k, v);
        return null;
    }

    public V m(K k) {
        c<K, V> cVarD = d(k);
        if (cVarD == null) {
            return null;
        }
        this.f1121e--;
        if (!this.f1120d.isEmpty()) {
            Iterator<f<K, V>> it = this.f1120d.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarD);
            }
        }
        c<K, V> cVar = cVarD.f1125e;
        c<K, V> cVar2 = cVarD.f1124d;
        if (cVar != null) {
            cVar.f1124d = cVar2;
        } else {
            this.f1118b = cVar2;
        }
        c<K, V> cVar3 = cVarD.f1124d;
        if (cVar3 != null) {
            cVar3.f1125e = cVar;
        } else {
            this.f1119c = cVar;
        }
        cVarD.f1124d = null;
        cVarD.f1125e = null;
        return cVarD.f1123c;
    }

    public String toString() {
        StringBuilder sbJ = c.a.a.a.a.j("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sbJ.append("]");
                return sbJ.toString();
            }
            sbJ.append(((Map.Entry) eVar.next()).toString());
            if (eVar.hasNext()) {
                sbJ.append(", ");
            }
        }
    }
}
