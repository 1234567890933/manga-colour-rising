package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class w21 implements c31<x00> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x21 f8081a;

    public w21(x21 x21Var) {
        this.f8081a = x21Var;
    }

    @Override // c.d.b.a.e.a.c31
    public final void b(x00 x00Var) {
        synchronized (this.f8081a) {
            this.f8081a.f8289c = x00Var.f;
            x00Var.a();
        }
    }

    @Override // c.d.b.a.e.a.c31
    public final void zza() {
        synchronized (this.f8081a) {
        }
    }
}
