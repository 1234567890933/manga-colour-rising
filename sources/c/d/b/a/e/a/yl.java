package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class yl extends c.d.b.a.a.v.b.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ am f8576b;

    public yl(am amVar) {
        this.f8576b = amVar;
    }

    @Override // c.d.b.a.a.v.b.z
    public final void a() {
        am amVar = this.f8576b;
        x2 x2Var = new x2(amVar.f3527e, amVar.f.f7519b);
        synchronized (this.f8576b.f3523a) {
            try {
                a3 a3Var = c.d.b.a.a.v.u.B.l;
                a3.a(this.f8576b.g, x2Var);
            } catch (IllegalArgumentException e2) {
                b.v.c.w1("Cannot config CSI reporter.", e2);
            }
        }
    }
}
