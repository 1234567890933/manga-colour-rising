package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fc1 implements c31<ry> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gc1 f4526a;

    public fc1(gc1 gc1Var) {
        this.f4526a = gc1Var;
    }

    @Override // c.d.b.a.e.a.c31
    public final void b(ry ryVar) {
        ry ryVar2 = ryVar;
        synchronized (this.f4526a) {
            ry ryVar3 = this.f4526a.j;
            if (ryVar3 != null) {
                ryVar3.b();
            }
            gc1 gc1Var = this.f4526a;
            gc1Var.j = ryVar2;
            ir irVar = ryVar2.i;
            if (irVar != null) {
                irVar.V(gc1Var);
            }
            yb1 yb1Var = this.f4526a.g;
            gc1 gc1Var2 = this.f4526a;
            yb1Var.b(new sy(ryVar2, gc1Var2, gc1Var2.g));
            ryVar2.a();
        }
    }

    @Override // c.d.b.a.e.a.c31
    public final void zza() {
        synchronized (this.f4526a) {
            this.f4526a.j = null;
        }
    }
}
