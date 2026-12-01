package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ji1 implements us1<zh1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ni1 f5415a;

    public ji1(ni1 ni1Var) {
        this.f5415a = ni1Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        synchronized (this.f5415a) {
            this.f5415a.f6273c.l(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // c.d.b.a.e.a.us1
    public final void b(zh1 zh1Var) {
        zh1 zh1Var2 = zh1Var;
        synchronized (this.f5415a) {
            zh1Var2.f8759a = ((qc1) this.f5415a.f.f7661a).f6849a.b();
            ni1 ni1Var = this.f5415a;
            if (ni1Var.i != 2) {
                ((sh1) ni1Var.f6275e).a(ni1Var.f6272b.a(), zh1Var2);
            }
            ni1 ni1Var2 = this.f5415a;
            if (ni1Var2.i == 1) {
                ni1Var2.a(ni1Var2.f6272b);
            }
            ni1 ni1Var3 = this.f5415a;
            ni1Var3.i = 1;
            ni1Var3.f6273c.k((zh1<AdT>) zh1Var2);
        }
    }
}
