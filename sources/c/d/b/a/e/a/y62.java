package c.d.b.a.e.a;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y62 implements Map.Entry, Comparable<y62> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f8506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b72 f8508d;

    public y62(b72 b72Var, Comparable comparable, Object obj) {
        this.f8508d = b72Var;
        this.f8506b = comparable;
        this.f8507c = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(y62 y62Var) {
        return this.f8506b.compareTo(y62Var.f8506b);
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
        Comparable comparable = this.f8506b;
        Object key = entry.getKey();
        if (comparable == null) {
            zEquals = key == null;
        } else {
            zEquals = comparable.equals(key);
        }
        if (zEquals) {
            Object obj2 = this.f8507c;
            Object value = entry.getValue();
            if (obj2 == null) {
                zEquals2 = value == null;
            } else {
                zEquals2 = obj2.equals(value);
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getKey() {
        return this.f8506b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f8507c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f8506b;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f8507c;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        b72 b72Var = this.f8508d;
        int i = b72.h;
        b72Var.g();
        Object obj2 = this.f8507c;
        this.f8507c = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f8506b);
        String strValueOf2 = String.valueOf(this.f8507c);
        return c.a.a.a.a.g(new StringBuilder(strValueOf.length() + 1 + strValueOf2.length()), strValueOf, "=", strValueOf2);
    }
}
