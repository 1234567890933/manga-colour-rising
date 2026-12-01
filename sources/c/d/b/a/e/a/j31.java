package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class j31 implements us1<x00> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c31 f5314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zc0 f5315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k31 f5316c;

    public j31(k31 k31Var, c31 c31Var, zc0 zc0Var) {
        this.f5316c = k31Var;
        this.f5314a = c31Var;
        this.f5315b = zc0Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        final xr2 xr2VarH0 = b.v.c.H0(th, this.f5315b.a().l);
        this.f5315b.b().K0(new s40(xr2VarH0));
        this.f5316c.f5536b.f().execute(new Runnable(this, xr2VarH0) { // from class: c.d.b.a.e.a.i31

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final j31 f5117b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final xr2 f5118c;

            {
                this.f5117b = this;
                this.f5118c = xr2VarH0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                j31 j31Var = this.f5117b;
                j31Var.f5316c.f5538d.f3402c.Q(this.f5118c);
            }
        });
        hu0.c(xr2VarH0.f8422b, th, "NativeAdLoader.onFailure");
        this.f5314a.zza();
    }

    @Override // c.d.b.a.e.a.us1
    public final void b(x00 x00Var) {
        x00 x00Var2 = x00Var;
        synchronized (this.f5316c) {
            x00Var2.g.f6618b.f6207a.f6619c = this.f5316c.f5538d.f3401b;
            this.f5314a.b(x00Var2);
            this.f5316c.f5536b.f().execute(new Runnable(this) { // from class: c.d.b.a.e.a.h31

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final j31 f4916b;

                {
                    this.f4916b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f4916b.f5316c.f5538d.f3401b.m();
                }
            });
        }
    }
}
