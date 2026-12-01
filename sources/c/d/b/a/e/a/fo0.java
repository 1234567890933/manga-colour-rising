package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fo0 extends gj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ho0 f4609b;

    public fo0(ho0 ho0Var) {
        this.f4609b = ho0Var;
    }

    @Override // c.d.b.a.e.a.hj
    public final void G(int i) {
        ho0 ho0Var = this.f4609b;
        ho0Var.f5046b.c(ho0Var.f5045a, i);
    }

    @Override // c.d.b.a.e.a.hj
    public final void c() {
        ho0 ho0Var = this.f4609b;
        yn0 yn0Var = ho0Var.f5046b;
        long j = ho0Var.f5045a;
        Objects.requireNonNull(yn0Var);
        xn0 xn0Var = new xn0("rewarded");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onRewardedAdLoaded";
        yn0Var.e(xn0Var);
    }

    @Override // c.d.b.a.e.a.hj
    public final void s(xr2 xr2Var) {
        ho0 ho0Var = this.f4609b;
        ho0Var.f5046b.c(ho0Var.f5045a, xr2Var.f8422b);
    }
}
