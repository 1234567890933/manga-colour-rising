package c.d.b.a.e.d;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class t6<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public static final /* synthetic */ int h = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9182b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9185e;
    public volatile c7 f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<a7> f9183c = Collections.emptyList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<K, V> f9184d = Collections.emptyMap();
    public Map<K, V> g = Collections.emptyMap();

    public t6(int i, v6 v6Var) {
        this.f9182b = i;
    }

    public final int a(K k) {
        int size = this.f9183c.size() - 1;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.f9183c.get(size).f8889b);
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.f9183c.get(i2).f8889b);
            if (iCompareTo2 < 0) {
                size = i2 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        h();
        int iA = a(k);
        if (iA >= 0) {
            a7 a7Var = this.f9183c.get(iA);
            a7Var.f8891d.h();
            V v2 = a7Var.f8890c;
            a7Var.f8890c = v;
            return v2;
        }
        h();
        if (this.f9183c.isEmpty() && !(this.f9183c instanceof ArrayList)) {
            this.f9183c = new ArrayList(this.f9182b);
        }
        int i = -(iA + 1);
        if (i >= this.f9182b) {
            return i().put(k, v);
        }
        int size = this.f9183c.size();
        int i2 = this.f9182b;
        if (size == i2) {
            a7 a7VarRemove = this.f9183c.remove(i2 - 1);
            i().put(a7VarRemove.f8889b, a7VarRemove.f8890c);
        }
        this.f9183c.add(i, new a7(this, k, v));
        return null;
    }

    public void c() {
        if (this.f9185e) {
            return;
        }
        this.f9184d = this.f9184d.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f9184d);
        this.g = this.g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.g);
        this.f9185e = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        if (!this.f9183c.isEmpty()) {
            this.f9183c.clear();
        }
        if (this.f9184d.isEmpty()) {
            return;
        }
        this.f9184d.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f9184d.containsKey(comparable);
    }

    public final Map.Entry<K, V> d(int i) {
        return this.f9183c.get(i);
    }

    public final int e() {
        return this.f9183c.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.f == null) {
            this.f = new c7(this, null);
        }
        return this.f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6)) {
            return super.equals(obj);
        }
        t6 t6Var = (t6) obj;
        int size = size();
        if (size != t6Var.size()) {
            return false;
        }
        int iE = e();
        if (iE != t6Var.e()) {
            return entrySet().equals(t6Var.entrySet());
        }
        for (int i = 0; i < iE; i++) {
            if (!d(i).equals(t6Var.d(i))) {
                return false;
            }
        }
        if (iE != size) {
            return this.f9184d.equals(t6Var.f9184d);
        }
        return true;
    }

    public final V f(int i) {
        h();
        V v = this.f9183c.remove(i).f8890c;
        if (!this.f9184d.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = i().entrySet().iterator();
            this.f9183c.add(new a7(this, it.next()));
            it.remove();
        }
        return v;
    }

    public final Iterable<Map.Entry<K, V>> g() {
        return this.f9184d.isEmpty() ? (Iterable<Map.Entry<K, V>>) w6.f9224b : this.f9184d.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? this.f9183c.get(iA).f8890c : this.f9184d.get(comparable);
    }

    public final void h() {
        if (this.f9185e) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iE = e();
        int iHashCode = 0;
        for (int i = 0; i < iE; i++) {
            iHashCode += this.f9183c.get(i).hashCode();
        }
        return this.f9184d.size() > 0 ? iHashCode + this.f9184d.hashCode() : iHashCode;
    }

    public final SortedMap<K, V> i() {
        h();
        if (this.f9184d.isEmpty() && !(this.f9184d instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f9184d = treeMap;
            this.g = treeMap.descendingMap();
        }
        return (SortedMap) this.f9184d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        h();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return f(iA);
        }
        if (this.f9184d.isEmpty()) {
            return null;
        }
        return this.f9184d.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f9184d.size() + this.f9183c.size();
    }
}
