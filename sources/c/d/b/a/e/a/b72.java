package c.d.b.a.e.a;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class b72<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public static final /* synthetic */ int h = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3651b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3654e;
    public volatile a72 f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<y62> f3652c = Collections.emptyList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<K, V> f3653d = Collections.emptyMap();
    public Map<K, V> g = Collections.emptyMap();

    public void a() {
        if (this.f3654e) {
            return;
        }
        this.f3653d = this.f3653d.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f3653d);
        this.g = this.g.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.g);
        this.f3654e = true;
    }

    public final int b() {
        return this.f3652c.size();
    }

    public final Map.Entry<K, V> c(int i) {
        return this.f3652c.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        g();
        if (!this.f3652c.isEmpty()) {
            this.f3652c.clear();
        }
        if (this.f3653d.isEmpty()) {
            return;
        }
        this.f3653d.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f3653d.containsKey(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        g();
        int iF = f(k);
        if (iF >= 0) {
            y62 y62Var = this.f3652c.get(iF);
            y62Var.f8508d.g();
            V v2 = (V) y62Var.f8507c;
            y62Var.f8507c = v;
            return v2;
        }
        g();
        if (this.f3652c.isEmpty() && !(this.f3652c instanceof ArrayList)) {
            this.f3652c = new ArrayList(this.f3651b);
        }
        int i = -(iF + 1);
        if (i >= this.f3651b) {
            return h().put(k, v);
        }
        int size = this.f3652c.size();
        int i2 = this.f3651b;
        if (size == i2) {
            y62 y62VarRemove = this.f3652c.remove(i2 - 1);
            h().put(y62VarRemove.f8506b, y62VarRemove.f8507c);
        }
        this.f3652c.add(i, new y62(this, k, v));
        return null;
    }

    public final V e(int i) {
        g();
        V v = (V) this.f3652c.remove(i).f8507c;
        if (!this.f3653d.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = h().entrySet().iterator();
            List<y62> list = this.f3652c;
            Map.Entry<K, V> next = it.next();
            list.add(new y62(this, next.getKey(), next.getValue()));
            it.remove();
        }
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f == null) {
            this.f = new a72(this);
        }
        return this.f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b72)) {
            return super.equals(obj);
        }
        b72 b72Var = (b72) obj;
        int size = size();
        if (size != b72Var.size()) {
            return false;
        }
        int iB = b();
        if (iB != b72Var.b()) {
            return ((AbstractSet) entrySet()).equals(b72Var.entrySet());
        }
        for (int i = 0; i < iB; i++) {
            if (!c(i).equals(b72Var.c(i))) {
                return false;
            }
        }
        if (iB != size) {
            return this.f3653d.equals(b72Var.f3653d);
        }
        return true;
    }

    public final int f(K k) {
        int size = this.f3652c.size() - 1;
        int i = 0;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.f3652c.get(size).f8506b);
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.f3652c.get(i2).f8506b);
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

    public final void g() {
        if (this.f3654e) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? (V) this.f3652c.get(iF).f8507c : this.f3653d.get(comparable);
    }

    public final SortedMap<K, V> h() {
        g();
        if (this.f3653d.isEmpty() && !(this.f3653d instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f3653d = treeMap;
            this.g = treeMap.descendingMap();
        }
        return (SortedMap) this.f3653d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iB = b();
        int iHashCode = 0;
        for (int i = 0; i < iB; i++) {
            iHashCode += this.f3652c.get(i).hashCode();
        }
        return this.f3653d.size() > 0 ? this.f3653d.hashCode() + iHashCode : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return e(iF);
        }
        if (this.f3653d.isEmpty()) {
            return null;
        }
        return this.f3653d.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f3653d.size() + this.f3652c.size();
    }
}
