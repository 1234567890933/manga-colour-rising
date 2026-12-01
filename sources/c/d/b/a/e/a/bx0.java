package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class bx0 implements us1<yy> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cx0 f3812a;

    public bx0(cx0 cx0Var) {
        this.f3812a = cx0Var;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        xr2 xr2VarH0 = b.v.c.H0(th, this.f3812a.f3997a.b().l);
        this.f3812a.f4000d.K0(new s40(xr2VarH0));
        hu0.c(xr2VarH0.f8422b, th, "DelayedBannerAd.onFailure");
    }

    @Override // c.d.b.a.e.a.us1
    public final /* bridge */ /* synthetic */ void b(yy yyVar) {
        yyVar.a();
    }
}
