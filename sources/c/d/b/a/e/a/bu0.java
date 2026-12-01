package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class bu0 implements ck1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yt0 f3801b;

    public bu0(yt0 yt0Var) {
        this.f3801b = yt0Var;
    }

    @Override // c.d.b.a.e.a.ck1
    public final void a(vj1 vj1Var, String str) {
        if (((Boolean) ct2.j.f.a(w2.I3)).booleanValue() && vj1.RENDERER == vj1Var && this.f3801b.a() != 0) {
            this.f3801b.b(c.d.b.a.a.v.u.B.j.c() - this.f3801b.a());
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void p(vj1 vj1Var, String str) {
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x002c */
    @Override // c.d.b.a.e.a.ck1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vj1 vj1Var, String str) {
        if (((Boolean) ct2.j.f.a(w2.I3)).booleanValue() && vj1.RENDERER == vj1Var) {
            yt0 yt0Var = this.f3801b;
            long jC = c.d.b.a.a.v.u.B.j.c();
            synchronized (yt0Var) {
                synchronized (yt0Var.g) {
                    try {
                        yt0Var.f8633c = jC;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ck1
    public final void v(vj1 vj1Var, String str, Throwable th) {
        if (((Boolean) ct2.j.f.a(w2.I3)).booleanValue() && vj1.RENDERER == vj1Var && this.f3801b.a() != 0) {
            this.f3801b.b(c.d.b.a.a.v.u.B.j.c() - this.f3801b.a());
        }
    }
}
