package c.d.e.a0;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class s<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> i = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Comparator<? super K> f10514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e<K, V> f10515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10517e;
    public final e<K, V> f;
    public s<K, V>.b g;
    public s<K, V>.c h;

    public class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public class b extends AbstractSet<Map.Entry<K, V>> {

        public class a extends s<K, V>.d<Map.Entry<K, V>> {
            public a(b bVar) {
                super();
            }

            @Override // java.util.Iterator
            public Object next() {
                return a();
            }
        }

        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && s.this.b((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            e<K, V> eVarB;
            if (!(obj instanceof Map.Entry) || (eVarB = s.this.b((Map.Entry) obj)) == null) {
                return false;
            }
            s.this.e(eVarB, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s.this.f10516d;
        }
    }

    public final class c extends AbstractSet<K> {

        public class a extends s<K, V>.d<K> {
            public a(c cVar) {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().g;
            }
        }

        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            s.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return s.this.c(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a(this);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            s sVar = s.this;
            e<K, V> eVarC = sVar.c(obj);
            if (eVarC != null) {
                sVar.e(eVarC, true);
            }
            return eVarC != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return s.this.f10516d;
        }
    }

    public abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e<K, V> f10520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e<K, V> f10521c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f10522d;

        public d() {
            this.f10520b = s.this.f.f10527e;
            this.f10522d = s.this.f10517e;
        }

        public final e<K, V> a() {
            e<K, V> eVar = this.f10520b;
            s sVar = s.this;
            if (eVar == sVar.f) {
                throw new NoSuchElementException();
            }
            if (sVar.f10517e != this.f10522d) {
                throw new ConcurrentModificationException();
            }
            this.f10520b = eVar.f10527e;
            this.f10521c = eVar;
            return eVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f10520b != s.this.f;
        }

        @Override // java.util.Iterator
        public final void remove() {
            e<K, V> eVar = this.f10521c;
            if (eVar == null) {
                throw new IllegalStateException();
            }
            s.this.e(eVar, true);
            this.f10521c = null;
            this.f10522d = s.this.f10517e;
        }
    }

    public static final class e<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e<K, V> f10524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public e<K, V> f10525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e<K, V> f10526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public e<K, V> f10527e;
        public e<K, V> f;
        public final K g;
        public V h;
        public int i;

        public e() {
            this.g = null;
            this.f = this;
            this.f10527e = this;
        }

        public e(e<K, V> eVar, K k, e<K, V> eVar2, e<K, V> eVar3) {
            this.f10524b = eVar;
            this.g = k;
            this.i = 1;
            this.f10527e = eVar2;
            this.f = eVar3;
            eVar3.f10527e = this;
            eVar2.f = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.g;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.h;
            Object value = entry.getValue();
            if (v == null) {
                if (value != null) {
                    return false;
                }
            } else if (!v.equals(value)) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.g;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.h;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.h;
            this.h = v;
            return v2;
        }

        public String toString() {
            return this.g + "=" + this.h;
        }
    }

    public s() {
        Comparator<Comparable> comparator = i;
        this.f10516d = 0;
        this.f10517e = 0;
        this.f = new e<>();
        this.f10514b = comparator;
    }

    public e<K, V> a(K k, boolean z) {
        int iCompareTo;
        e<K, V> eVar;
        Comparator<Comparable> comparator = i;
        Comparator<? super K> comparator2 = this.f10514b;
        e<K, V> eVar2 = this.f10515c;
        if (eVar2 != null) {
            Comparable comparable = comparator2 == comparator ? (Comparable) k : null;
            while (true) {
                K k2 = eVar2.g;
                iCompareTo = comparable != null ? comparable.compareTo(k2) : comparator2.compare(k, k2);
                if (iCompareTo == 0) {
                    return eVar2;
                }
                e<K, V> eVar3 = iCompareTo < 0 ? eVar2.f10525c : eVar2.f10526d;
                if (eVar3 == null) {
                    break;
                }
                eVar2 = eVar3;
            }
        } else {
            iCompareTo = 0;
        }
        if (!z) {
            return null;
        }
        e<K, V> eVar4 = this.f;
        if (eVar2 != null) {
            eVar = new e<>(eVar2, k, eVar4, eVar4.f);
            if (iCompareTo < 0) {
                eVar2.f10525c = eVar;
            } else {
                eVar2.f10526d = eVar;
            }
            d(eVar2, true);
        } else {
            if (comparator2 == comparator && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            eVar = new e<>(eVar2, k, eVar4, eVar4.f);
            this.f10515c = eVar;
        }
        this.f10516d++;
        this.f10517e++;
        return eVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public e<K, V> b(Map.Entry<?, ?> entry) {
        boolean z;
        e<K, V> eVarC = c(entry.getKey());
        if (eVarC != null) {
            V v = eVarC.h;
            Object value = entry.getValue();
            z = v == value || (v != null && v.equals(value));
        }
        if (z) {
            return eVarC;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e<K, V> c(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return a(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f10515c = null;
        this.f10516d = 0;
        this.f10517e++;
        e<K, V> eVar = this.f;
        eVar.f = eVar;
        eVar.f10527e = eVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return c(obj) != null;
    }

    public final void d(e<K, V> eVar, boolean z) {
        while (eVar != null) {
            e<K, V> eVar2 = eVar.f10525c;
            e<K, V> eVar3 = eVar.f10526d;
            int i2 = eVar2 != null ? eVar2.i : 0;
            int i3 = eVar3 != null ? eVar3.i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                e<K, V> eVar4 = eVar3.f10525c;
                e<K, V> eVar5 = eVar3.f10526d;
                int i5 = (eVar4 != null ? eVar4.i : 0) - (eVar5 != null ? eVar5.i : 0);
                if (i5 != -1 && (i5 != 0 || z)) {
                    h(eVar3);
                }
                g(eVar);
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                e<K, V> eVar6 = eVar2.f10525c;
                e<K, V> eVar7 = eVar2.f10526d;
                int i6 = (eVar6 != null ? eVar6.i : 0) - (eVar7 != null ? eVar7.i : 0);
                if (i6 != 1 && (i6 != 0 || z)) {
                    g(eVar2);
                }
                h(eVar);
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                eVar.i = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                eVar.i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            eVar = eVar.f10524b;
        }
    }

    public void e(e<K, V> eVar, boolean z) {
        e<K, V> eVar2;
        e<K, V> eVar3;
        int i2;
        if (z) {
            e<K, V> eVar4 = eVar.f;
            eVar4.f10527e = eVar.f10527e;
            eVar.f10527e.f = eVar4;
        }
        e<K, V> eVar5 = eVar.f10525c;
        e<K, V> eVar6 = eVar.f10526d;
        e<K, V> eVar7 = eVar.f10524b;
        int i3 = 0;
        if (eVar5 == null || eVar6 == null) {
            if (eVar5 != null) {
                f(eVar, eVar5);
                eVar.f10525c = null;
            } else if (eVar6 != null) {
                f(eVar, eVar6);
                eVar.f10526d = null;
            } else {
                f(eVar, null);
            }
            d(eVar7, false);
            this.f10516d--;
            this.f10517e++;
            return;
        }
        if (eVar5.i > eVar6.i) {
            do {
                eVar3 = eVar5;
                eVar5 = eVar5.f10526d;
            } while (eVar5 != null);
        } else {
            do {
                eVar2 = eVar6;
                eVar6 = eVar6.f10525c;
            } while (eVar6 != null);
            eVar3 = eVar2;
        }
        e(eVar3, false);
        e<K, V> eVar8 = eVar.f10525c;
        if (eVar8 != null) {
            i2 = eVar8.i;
            eVar3.f10525c = eVar8;
            eVar8.f10524b = eVar3;
            eVar.f10525c = null;
        } else {
            i2 = 0;
        }
        e<K, V> eVar9 = eVar.f10526d;
        if (eVar9 != null) {
            i3 = eVar9.i;
            eVar3.f10526d = eVar9;
            eVar9.f10524b = eVar3;
            eVar.f10526d = null;
        }
        eVar3.i = Math.max(i2, i3) + 1;
        f(eVar, eVar3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        s<K, V>.b bVar = this.g;
        if (bVar != null) {
            return bVar;
        }
        s<K, V>.b bVar2 = new b();
        this.g = bVar2;
        return bVar2;
    }

    public final void f(e<K, V> eVar, e<K, V> eVar2) {
        e<K, V> eVar3 = eVar.f10524b;
        eVar.f10524b = null;
        if (eVar2 != null) {
            eVar2.f10524b = eVar3;
        }
        if (eVar3 == null) {
            this.f10515c = eVar2;
        } else if (eVar3.f10525c == eVar) {
            eVar3.f10525c = eVar2;
        } else {
            eVar3.f10526d = eVar2;
        }
    }

    public final void g(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f10525c;
        e<K, V> eVar3 = eVar.f10526d;
        e<K, V> eVar4 = eVar3.f10525c;
        e<K, V> eVar5 = eVar3.f10526d;
        eVar.f10526d = eVar4;
        if (eVar4 != null) {
            eVar4.f10524b = eVar;
        }
        f(eVar, eVar3);
        eVar3.f10525c = eVar;
        eVar.f10524b = eVar3;
        int iMax = Math.max(eVar2 != null ? eVar2.i : 0, eVar4 != null ? eVar4.i : 0) + 1;
        eVar.i = iMax;
        eVar3.i = Math.max(iMax, eVar5 != null ? eVar5.i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        e<K, V> eVarC = c(obj);
        if (eVarC != null) {
            return eVarC.h;
        }
        return null;
    }

    public final void h(e<K, V> eVar) {
        e<K, V> eVar2 = eVar.f10525c;
        e<K, V> eVar3 = eVar.f10526d;
        e<K, V> eVar4 = eVar2.f10525c;
        e<K, V> eVar5 = eVar2.f10526d;
        eVar.f10525c = eVar5;
        if (eVar5 != null) {
            eVar5.f10524b = eVar;
        }
        f(eVar, eVar2);
        eVar2.f10526d = eVar;
        eVar.f10524b = eVar2;
        int iMax = Math.max(eVar3 != null ? eVar3.i : 0, eVar5 != null ? eVar5.i : 0) + 1;
        eVar.i = iMax;
        eVar2.i = Math.max(iMax, eVar4 != null ? eVar4.i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        s<K, V>.c cVar = this.h;
        if (cVar != null) {
            return cVar;
        }
        s<K, V>.c cVar2 = new c();
        this.h = cVar2;
        return cVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Objects.requireNonNull(k, "key == null");
        e<K, V> eVarA = a(k, true);
        V v2 = eVarA.h;
        eVarA.h = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e<K, V> eVarC = c(obj);
        if (eVarC != null) {
            e(eVarC, true);
        }
        if (eVarC != null) {
            return eVarC.h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f10516d;
    }
}
