package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p92<T> implements w92, m92 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f6633c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile w92<T> f6634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f6635b = f6633c;

    public p92(w92<T> w92Var) {
        this.f6634a = w92Var;
    }

    public static <P extends w92<T>, T> w92<T> b(P p) {
        return p instanceof p92 ? p : new p92(p);
    }

    public static <P extends w92<T>, T> m92<T> c(P p) {
        if (p instanceof m92) {
            return (m92) p;
        }
        Objects.requireNonNull(p);
        return new p92(p);
    }

    @Override // c.d.b.a.e.a.w92
    public final T a() {
        T tA = (T) this.f6635b;
        Object obj = f6633c;
        if (tA == obj) {
            synchronized (this) {
                tA = (T) this.f6635b;
                if (tA == obj) {
                    tA = this.f6634a.a();
                    Object obj2 = this.f6635b;
                    if (obj2 != obj && obj2 != tA) {
                        String strValueOf = String.valueOf(obj2);
                        String strValueOf2 = String.valueOf(tA);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 118 + strValueOf2.length());
                        sb.append("Scoped provider was invoked recursively returning different results: ");
                        sb.append(strValueOf);
                        sb.append(" & ");
                        sb.append(strValueOf2);
                        sb.append(". This is likely due to a circular dependency.");
                        throw new IllegalStateException(sb.toString());
                    }
                    this.f6635b = tA;
                    this.f6634a = null;
                }
            }
        }
        return tA;
    }
}
