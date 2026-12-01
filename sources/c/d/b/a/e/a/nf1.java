package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class nf1 implements c31<mj0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ of1 f6255a;

    public nf1(of1 of1Var) {
        this.f6255a = of1Var;
    }

    @Override // c.d.b.a.e.a.c31
    public final /* synthetic */ void b(mj0 mj0Var) {
        mj0 mj0Var2 = mj0Var;
        synchronized (this.f6255a) {
            this.f6255a.g = mj0Var2;
            mj0Var2.a();
        }
    }

    @Override // c.d.b.a.e.a.c31
    public final void zza() {
        synchronized (this.f6255a) {
            this.f6255a.g = null;
        }
    }
}
