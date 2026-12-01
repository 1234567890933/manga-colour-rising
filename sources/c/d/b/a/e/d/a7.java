package c.d.b.a.e.d;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
public final class a7<K, V> implements Comparable<a7>, Map.Entry<K, V> {

    /* JADX INFO: Incorrect field signature: TK; */
    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f8889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V f8890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t6 f8891d;

    /* JADX WARN: Multi-variable type inference failed */
    public a7(t6 t6Var, K k, V v) {
        this.f8891d = t6Var;
        this.f8889b = k;
        this.f8890c = v;
    }

    public a7(t6 t6Var, Map.Entry<K, V> entry) {
        Comparable comparable = (Comparable) entry.getKey();
        V value = entry.getValue();
        this.f8891d = t6Var;
        this.f8889b = comparable;
        this.f8890c = value;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(a7 a7Var) {
        return this.f8889b.compareTo(a7Var.f8889b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Comparable comparable = this.f8889b;
        Object key = entry.getKey();
        if (comparable == null) {
            zEquals = key == null;
        } else {
            zEquals = comparable.equals(key);
        }
        if (zEquals) {
            V v = this.f8890c;
            Object value = entry.getValue();
            if (v == null) {
                zEquals2 = value == null;
            } else {
                zEquals2 = v.equals(value);
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f8889b;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f8890c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f8889b;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.f8890c;
        return iHashCode ^ (v != null ? v.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        t6 t6Var = this.f8891d;
        int i = t6.h;
        t6Var.h();
        V v2 = this.f8890c;
        this.f8890c = v;
        return v2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f8889b);
        String strValueOf2 = String.valueOf(this.f8890c);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 1);
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
