package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class qf1 implements c31<mj0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sf1 f6865a;

    public qf1(sf1 sf1Var) {
        this.f6865a = sf1Var;
    }

    @Override // c.d.b.a.e.a.c31
    public final /* synthetic */ void b(mj0 mj0Var) {
        mj0 mj0Var2 = mj0Var;
        synchronized (this.f6865a) {
            this.f6865a.f7268e = mj0Var2;
            mj0Var2.a();
        }
    }

    @Override // c.d.b.a.e.a.c31
    public final void zza() {
        synchronized (this.f6865a) {
            this.f6865a.f7268e = null;
        }
    }
}
