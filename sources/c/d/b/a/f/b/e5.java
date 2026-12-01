package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class e5 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b5 f9375c;

    public e5(b5 b5Var, ba baVar) {
        this.f9375c = b5Var;
        this.f9374b = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f9375c.f9305b.R();
        m9 m9Var = this.f9375c.f9305b;
        ba baVar = this.f9374b;
        m9Var.n().b();
        m9Var.P();
        b.v.c.f(baVar.f9317b);
        m9Var.G(baVar);
    }
}
