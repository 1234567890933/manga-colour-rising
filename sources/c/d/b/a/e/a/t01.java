package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class t01<AdT> implements hv0<AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o3 f7389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dt1 f7390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bk1 f7391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d11 f7392d;

    public t01(bk1 bk1Var, dt1 dt1Var, o3 o3Var, d11 d11Var) {
        this.f7391c = bk1Var;
        this.f7390b = dt1Var;
        this.f7389a = o3Var;
        this.f7392d = d11Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var;
        return (this.f7389a == null || (bg1Var = wf1Var.r) == null || bg1Var.f3706a == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<AdT> b(hg1 hg1Var, wf1 wf1Var) {
        dn dnVar = new dn();
        z01 z01Var = new z01();
        s01 s01Var = new s01(this, dnVar, hg1Var, wf1Var, z01Var);
        synchronized (z01Var) {
            z01Var.f8667a = s01Var;
        }
        bg1 bg1Var = wf1Var.r;
        final k3 k3Var = new k3(z01Var, bg1Var.f3707b, bg1Var.f3706a);
        bk1 bk1Var = this.f7391c;
        sj1 sj1VarC1 = wh1.c1(new hj1(this, k3Var) { // from class: c.d.b.a.e.a.r01

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final t01 f6987a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final k3 f6988b;

            {
                this.f6987a = this;
                this.f6988b = k3Var;
            }

            @Override // c.d.b.a.e.a.hj1
            public final void zza() {
                t01 t01Var = this.f6987a;
                t01Var.f7389a.W1(this.f6988b);
            }
        }, this.f7390b, vj1.CUSTOM_RENDER_SYN, bk1Var);
        return sj1VarC1.f.a(vj1.CUSTOM_RENDER_ACK, sj1VarC1.f()).c(dnVar).f();
    }
}
