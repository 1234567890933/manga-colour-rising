package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class jb1 implements us1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c31 f5359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kb1 f5360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lb1 f5361c;

    public jb1(lb1 lb1Var, c31 c31Var, kb1 kb1Var) {
        this.f5361c = lb1Var;
        this.f5359a = c31Var;
        this.f5360b = kb1Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        iy iyVar = (iy) this.f5361c.f5809e.b();
        final xr2 xr2VarH0 = iyVar == null ? b.v.c.H0(th, null) : b.v.c.H0(th, iyVar.b().l);
        synchronized (this.f5361c) {
            lb1 lb1Var = this.f5361c;
            lb1Var.h = null;
            if (iyVar != null) {
                iyVar.a().K0(new s40(xr2VarH0));
                if (((Boolean) ct2.j.f.a(w2.G4)).booleanValue()) {
                    this.f5361c.f5806b.execute(new Runnable(this, xr2VarH0) { // from class: c.d.b.a.e.a.ib1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final jb1 f5153b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final xr2 f5154c;

                        {
                            this.f5153b = this;
                            this.f5154c = xr2VarH0;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            jb1 jb1Var = this.f5153b;
                            jb1Var.f5361c.f5808d.Q(this.f5154c);
                        }
                    });
                }
            } else {
                lb1Var.f5808d.Q(xr2VarH0);
                ((iy) this.f5361c.d(this.f5360b).d()).b().f.K0(k80.f5575a);
            }
            hu0.c(xr2VarH0.f8422b, th, "AppOpenAdLoader.onFailure");
            this.f5359a.zza();
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(Object obj) {
        x00 x00Var = (x00) obj;
        synchronized (this.f5361c) {
            this.f5361c.h = null;
            if (((Boolean) ct2.j.f.a(w2.G4)).booleanValue()) {
                x00Var.g.f6618b.f6207a.f6621e = this.f5361c.f5808d;
            }
            this.f5359a.b(x00Var);
        }
    }
}
