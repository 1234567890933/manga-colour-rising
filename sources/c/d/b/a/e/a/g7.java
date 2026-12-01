package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.d.b.a.a.t.e.b f4711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.t.e.a f4712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.d.b.a.a.t.e f4713c;

    public g7(c.d.b.a.a.t.e.b bVar, c.d.b.a.a.t.e.a aVar) {
        this.f4711a = bVar;
        this.f4712b = aVar;
    }

    public static c.d.b.a.a.t.e a(g7 g7Var, z5 z5Var) {
        c.d.b.a.a.t.e b6Var;
        synchronized (g7Var) {
            b6Var = g7Var.f4713c;
            if (b6Var == null) {
                b6Var = new b6(z5Var);
                g7Var.f4713c = b6Var;
            }
        }
        return b6Var;
    }
}
