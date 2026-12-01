package c.d.b.a.f.b;

import c.d.b.a.e.a.wh1;

/* JADX INFO: loaded from: classes.dex */
public final class l3<V> {
    public static final Object g = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j3<V> f9553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f9554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f9555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f9556e = new Object();
    public volatile V f = null;

    /* JADX WARN: Multi-variable type inference failed */
    public l3(String str, Object obj, Object obj2, j3 j3Var, h3 h3Var) {
        this.f9552a = str;
        this.f9554c = obj;
        this.f9555d = obj2;
        this.f9553b = j3Var;
    }

    public final V a(V v) {
        Object obj = g;
        synchronized (this.f9556e) {
        }
        if (v != null) {
            return v;
        }
        if (wh1.f8157b == null) {
            return this.f9554c;
        }
        synchronized (obj) {
            if (ka.a()) {
                return this.f == null ? this.f9554c : this.f;
            }
            try {
                for (l3<?> l3Var : r.f9689a) {
                    if (ka.a()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    V v2 = null;
                    try {
                        j3<?> j3Var = l3Var.f9553b;
                        if (j3Var != null) {
                            v2 = (V) j3Var.zza();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (obj) {
                        l3Var.f = v2;
                    }
                }
            } catch (SecurityException unused2) {
            }
            j3<V> j3Var2 = this.f9553b;
            if (j3Var2 == null) {
                return this.f9554c;
            }
            try {
                return j3Var2.zza();
            } catch (IllegalStateException unused3) {
                return this.f9554c;
            } catch (SecurityException unused4) {
                return this.f9554c;
            }
        }
    }
}
