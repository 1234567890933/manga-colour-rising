package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class v92<T> implements w92<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f7876c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile w92<T> f7877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f7878b = f7876c;

    public v92(w92<T> w92Var) {
        this.f7877a = w92Var;
    }

    public static <P extends w92<T>, T> w92<T> b(P p) {
        return ((p instanceof v92) || (p instanceof p92)) ? p : new v92(p);
    }

    @Override // c.d.b.a.e.a.w92
    public final T a() {
        T t = (T) this.f7878b;
        if (t != f7876c) {
            return t;
        }
        w92<T> w92Var = this.f7877a;
        if (w92Var == null) {
            return (T) this.f7878b;
        }
        T tA = w92Var.a();
        this.f7878b = tA;
        this.f7877a = null;
        return tA;
    }
}
