package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class go0 extends dj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ho0 f4826b;

    public go0(ho0 ho0Var) {
        this.f4826b = ho0Var;
    }

    @Override // c.d.b.a.e.a.ej
    public final void G2(aj ajVar) {
        ho0 ho0Var = this.f4826b;
        yn0 yn0Var = ho0Var.f5046b;
        long j = ho0Var.f5045a;
        Objects.requireNonNull(yn0Var);
        xn0 xn0Var = new xn0("rewarded");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onUserEarnedReward";
        xn0Var.f8404e = ajVar.c();
        xn0Var.f = Integer.valueOf(ajVar.d());
        yn0Var.e(xn0Var);
    }

    @Override // c.d.b.a.e.a.ej
    public final void b0(xr2 xr2Var) {
        ho0 ho0Var = this.f4826b;
        ho0Var.f5046b.d(ho0Var.f5045a, xr2Var.f8422b);
    }

    @Override // c.d.b.a.e.a.ej
    public final void c() {
        ho0 ho0Var = this.f4826b;
        yn0 yn0Var = ho0Var.f5046b;
        long j = ho0Var.f5045a;
        Objects.requireNonNull(yn0Var);
        xn0 xn0Var = new xn0("rewarded");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onRewardedAdOpened";
        yn0Var.e(xn0Var);
    }

    @Override // c.d.b.a.e.a.ej
    public final void d() {
        ho0 ho0Var = this.f4826b;
        yn0 yn0Var = ho0Var.f5046b;
        long j = ho0Var.f5045a;
        Objects.requireNonNull(yn0Var);
        xn0 xn0Var = new xn0("rewarded");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onRewardedAdClosed";
        yn0Var.e(xn0Var);
    }

    @Override // c.d.b.a.e.a.ej
    public final void h() {
    }

    @Override // c.d.b.a.e.a.ej
    public final void x3(int i) {
        ho0 ho0Var = this.f4826b;
        ho0Var.f5046b.d(ho0Var.f5045a, i);
    }
}
