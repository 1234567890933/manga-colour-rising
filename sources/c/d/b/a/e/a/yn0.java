package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class yn0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x8 f8586a;

    public yn0(x8 x8Var) {
        this.f8586a = x8Var;
    }

    public final void a(long j) {
        xn0 xn0Var = new xn0("creation");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "nativeObjectNotCreated";
        e(xn0Var);
    }

    public final void b(long j, int i) {
        xn0 xn0Var = new xn0("interstitial");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onAdFailedToLoad";
        xn0Var.f8403d = Integer.valueOf(i);
        e(xn0Var);
    }

    public final void c(long j, int i) {
        xn0 xn0Var = new xn0("rewarded");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onRewardedAdFailedToLoad";
        xn0Var.f8403d = Integer.valueOf(i);
        e(xn0Var);
    }

    public final void d(long j, int i) {
        xn0 xn0Var = new xn0("rewarded");
        xn0Var.f8400a = Long.valueOf(j);
        xn0Var.f8402c = "onRewardedAdFailedToShow";
        xn0Var.f8403d = Integer.valueOf(i);
        e(xn0Var);
    }

    public final void e(xn0 xn0Var) {
        String strA = xn0.a(xn0Var);
        String strValueOf = String.valueOf(strA);
        b.v.c.w0(strValueOf.length() != 0 ? "Dispatching AFMA event on publisher webview: ".concat(strValueOf) : new String("Dispatching AFMA event on publisher webview: "));
        this.f8586a.t(strA);
    }
}
