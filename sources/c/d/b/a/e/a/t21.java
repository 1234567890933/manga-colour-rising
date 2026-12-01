package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class t21 implements c31<hb0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u21 f7405a;

    public t21(u21 u21Var) {
        this.f7405a = u21Var;
    }

    @Override // c.d.b.a.e.a.c31
    public final /* synthetic */ void b(hb0 hb0Var) {
        hb0 hb0Var2 = hb0Var;
        synchronized (this.f7405a) {
            this.f7405a.h = hb0Var2;
            hb0Var2.a();
        }
    }

    @Override // c.d.b.a.e.a.c31
    public final void zza() {
        synchronized (this.f7405a) {
            this.f7405a.h = null;
        }
    }
}
