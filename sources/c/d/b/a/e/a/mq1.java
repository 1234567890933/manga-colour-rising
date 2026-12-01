package c.d.b.a.e.a;

import java.io.Serializable;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class mq1<K, V> implements Map<K, V>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient oq1<Map.Entry<K, V>> f6125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient oq1<K> f6126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient hq1<V> f6127d;

    public static <K, V> mq1<K, V> a(K k, V v) {
        wh1.S(k, v);
        return yq1.d(1, new Object[]{k, v});
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final oq1<Map.Entry<K, V>> entrySet() {
        oq1<Map.Entry<K, V>> oq1Var = this.f6125b;
        if (oq1Var != null) {
            return oq1Var;
        }
        yq1 yq1Var = (yq1) this;
        uq1 uq1Var = new uq1(yq1Var, yq1Var.f, yq1Var.g);
        this.f6125b = uq1Var;
        return uq1Var;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final hq1<V> values() {
        hq1<V> hq1Var = this.f6127d;
        if (hq1Var != null) {
            return hq1Var;
        }
        yq1 yq1Var = (yq1) this;
        wq1 wq1Var = new wq1(yq1Var.f, 1, yq1Var.g);
        this.f6127d = wq1Var;
        return wq1Var;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@NullableDecl Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(@NullableDecl Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(@NullableDecl Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return wh1.k(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((yq1) this).size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        oq1<K> oq1Var = this.f6126c;
        if (oq1Var != null) {
            return oq1Var;
        }
        yq1 yq1Var = (yq1) this;
        vq1 vq1Var = new vq1(yq1Var, new wq1(yq1Var.f, 0, yq1Var.g));
        this.f6126c = vq1Var;
        return vq1Var;
    }

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = ((yq1) this).size();
        wh1.m0(size, "size");
        StringBuilder sb = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }
}
