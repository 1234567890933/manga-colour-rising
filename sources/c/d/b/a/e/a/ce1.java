package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ce1 implements us1<hb0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c31 f3874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dc0 f3875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ de1 f3876c;

    public ce1(de1 de1Var, c31 c31Var, dc0 dc0Var) {
        this.f3876c = de1Var;
        this.f3874a = c31Var;
        this.f3875b = dc0Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        final xr2 xr2VarH0 = b.v.c.H0(th, this.f3875b.b().l);
        synchronized (this.f3876c) {
            this.f3876c.h = null;
            this.f3875b.a().K0(new s40(xr2VarH0));
            if (((Boolean) ct2.j.f.a(w2.H4)).booleanValue()) {
                this.f3876c.f4088b.execute(new Runnable(this, xr2VarH0) { // from class: c.d.b.a.e.a.ae1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ce1 f3465b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final xr2 f3466c;

                    {
                        this.f3465b = this;
                        this.f3466c = xr2VarH0;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ce1 ce1Var = this.f3465b;
                        ce1Var.f3876c.f4090d.Q(this.f3466c);
                    }
                });
                this.f3876c.f4088b.execute(new Runnable(this, xr2VarH0) { // from class: c.d.b.a.e.a.be1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ce1 f3692b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final xr2 f3693c;

                    {
                        this.f3692b = this;
                        this.f3693c = xr2VarH0;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ce1 ce1Var = this.f3692b;
                        ce1Var.f3876c.f4091e.Q(this.f3693c);
                    }
                });
            }
            hu0.c(xr2VarH0.f8422b, th, "InterstitialAdLoader.onFailure");
            this.f3874a.zza();
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(hb0 hb0Var) {
        hb0 hb0Var2 = hb0Var;
        synchronized (this.f3876c) {
            this.f3876c.h = null;
            o2<Boolean> o2Var = w2.H4;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                n70 n70Var = hb0Var2.g.f6618b;
                de1 de1Var = this.f3876c;
                m21 m21Var = de1Var.f4090d;
                p70 p70Var = n70Var.f6207a;
                p70Var.f6619c = m21Var;
                p70Var.f = de1Var.f4091e;
            }
            this.f3874a.b(hb0Var2);
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                this.f3876c.f4088b.execute(new Runnable(this) { // from class: c.d.b.a.e.a.yd1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ce1 f8539b;

                    {
                        this.f8539b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8539b.f3876c.f4090d.m();
                    }
                });
                this.f3876c.f4088b.execute(new Runnable(this) { // from class: c.d.b.a.e.a.zd1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ce1 f8734b;

                    {
                        this.f8734b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f8734b.f3876c.f4091e.m();
                    }
                });
            }
        }
    }
}
