package c.d.b.a.e.a;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class wt0 implements e60, u40 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f8240d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f8241e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.a.v.b.v0 f8242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fu0 f8243c;

    public wt0(fu0 fu0Var, c.d.b.a.a.v.b.v0 v0Var) {
        this.f8243c = fu0Var;
        this.f8242b = v0Var;
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(xr2 xr2Var) {
        a(false);
    }

    public final void a(boolean z) {
        int i;
        int iIntValue;
        o2<Boolean> o2Var = w2.I3;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue() && !this.f8242b.C()) {
            Object obj = f8240d;
            synchronized (obj) {
                i = f8241e;
                iIntValue = ((Integer) ct2Var.f.a(w2.J3)).intValue();
            }
            if (i >= iIntValue) {
                return;
            }
            fu0 fu0Var = this.f8243c;
            ct1<Bundle> ct1VarA = fu0Var.f4645b.a();
            eu0 eu0Var = new eu0(fu0Var, z);
            ((ij1) ct1VarA).d(new vs1(ct1VarA, eu0Var), zm.f);
            synchronized (obj) {
                f8241e++;
            }
        }
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        a(true);
    }
}
