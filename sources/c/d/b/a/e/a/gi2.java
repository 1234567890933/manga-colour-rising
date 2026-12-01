package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class gi2 implements di2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ii2 f4787c;

    public gi2(ii2 ii2Var, int i) {
        this.f4787c = ii2Var;
        this.f4786b = i;
    }

    @Override // c.d.b.a.e.a.di2
    public final void f(xd2 xd2Var, Object obj) {
        ii2 ii2Var = this.f4787c;
        int i = this.f4786b;
        if (ii2Var.h == null) {
            for (int i2 = 0; i2 <= 0; i2++) {
                xd2Var.g(i2, ii2Var.f5201d);
            }
            int i3 = ii2Var.g;
            if (i3 == -1) {
                ii2Var.g = 1;
            } else {
                hi2 hi2Var = i3 != 1 ? new hi2() : null;
                ii2Var.h = hi2Var;
            }
            ii2Var.h = hi2Var;
        }
        if (ii2Var.h != null) {
            return;
        }
        ii2Var.f5200c.remove(ii2Var.f5199b[i]);
        if (i == 0) {
            ii2Var.f = xd2Var;
        }
        if (ii2Var.f5200c.isEmpty()) {
            ii2Var.f5202e.f(ii2Var.f, null);
        }
    }
}
