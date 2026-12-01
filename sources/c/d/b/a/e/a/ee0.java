package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ee0 implements gl2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ fe0 f4310c;

    public ee0(fe0 fe0Var, String str) {
        this.f4310c = fe0Var;
        this.f4309b = str;
    }

    @Override // c.d.b.a.e.a.gl2
    public final void Y(fl2 fl2Var) {
        if (fl2Var.j) {
            this.f4310c.C.put(this.f4309b, Boolean.TRUE);
            fe0 fe0Var = this.f4310c;
            fe0Var.m(fe0Var.t.T1(), this.f4310c.t.h(), this.f4310c.t.j(), true);
        }
    }
}
