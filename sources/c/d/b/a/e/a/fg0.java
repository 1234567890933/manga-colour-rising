package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fg0 implements k50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ke0 f4546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pe0 f4547c;

    public fg0(ke0 ke0Var, pe0 pe0Var) {
        this.f4546b = ke0Var;
        this.f4547c = pe0Var;
    }

    @Override // c.d.b.a.e.a.k50
    public final void i() {
        if (this.f4546b.k() == null) {
            return;
        }
        ir irVarJ = this.f4546b.j();
        ir irVarI = this.f4546b.i();
        if (irVarJ == null) {
            irVarJ = irVarI != null ? irVarI : null;
        }
        if (!this.f4547c.c() || irVarJ == null) {
            return;
        }
        irVarJ.c("onSdkImpression", new b.f.a());
    }
}
