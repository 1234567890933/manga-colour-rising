package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class o92<T> implements q92<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w92<T> f6433a;

    public static <T> void b(w92<T> w92Var, w92<T> w92Var2) {
        o92 o92Var = (o92) w92Var;
        if (o92Var.f6433a != null) {
            throw new IllegalStateException();
        }
        o92Var.f6433a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final T a() {
        w92<T> w92Var = this.f6433a;
        if (w92Var != null) {
            return w92Var.a();
        }
        throw new IllegalStateException();
    }
}
