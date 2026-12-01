package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class m5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b5 f9590c;

    public m5(b5 b5Var, ba baVar) {
        this.f9590c = b5Var;
        this.f9589b = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9590c.f9305b.R();
        m9 m9Var = this.f9590c.f9305b;
        ba baVar = this.f9589b;
        if (c.d.b.a.e.d.v8.a() && m9Var.j.g.j(r.J0)) {
            m9Var.n().b();
            m9Var.P();
            b.v.c.f(baVar.f9317b);
            d dVarB = d.b(baVar.x);
            d dVarA = m9Var.a(baVar.f9317b);
            m9Var.l().n.c("Setting consent, package, consent", baVar.f9317b, dVarB);
            m9Var.s(baVar.f9317b, dVarB);
            if (dVarB.f(dVarA)) {
                m9Var.p(baVar);
            }
        }
    }
}
