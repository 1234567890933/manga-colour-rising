package c.d.b.a.e.a;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class oi0 extends z6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final fe0 f6487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ke0 f6488d;

    public oi0(String str, fe0 fe0Var, ke0 ke0Var) {
        this.f6486b = str;
        this.f6487c = fe0Var;
        this.f6488d = ke0Var;
    }

    public final void D3(l0 l0Var) {
        fe0 fe0Var = this.f6487c;
        synchronized (fe0Var) {
            fe0Var.k.t(l0Var);
        }
    }

    public final void E3(j0 j0Var) {
        fe0 fe0Var = this.f6487c;
        synchronized (fe0Var) {
            fe0Var.k.h(j0Var);
        }
    }

    public final void F3() {
        fe0 fe0Var = this.f6487c;
        synchronized (fe0Var) {
            fe0Var.k.g();
        }
    }

    public final void G3() {
        final fe0 fe0Var = this.f6487c;
        synchronized (fe0Var) {
            eg0 eg0Var = fe0Var.t;
            if (eg0Var == null) {
                b.v.c.h1("Ad should be associated with an ad view before calling recordCustomClickGesture()");
            } else {
                final boolean z = eg0Var instanceof df0;
                fe0Var.i.execute(new Runnable(fe0Var, z) { // from class: c.d.b.a.e.a.de0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final fe0 f4085b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final boolean f4086c;

                    {
                        this.f4085b = fe0Var;
                        this.f4086c = z;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        fe0 fe0Var2 = this.f4085b;
                        fe0Var2.k.s(fe0Var2.t.T1(), fe0Var2.t.h(), fe0Var2.t.j(), this.f4086c);
                    }
                });
            }
        }
    }

    public final boolean H3() {
        boolean zF;
        fe0 fe0Var = this.f6487c;
        synchronized (fe0Var) {
            zF = fe0Var.k.f();
        }
        return zF;
    }

    public final void I3(v0 v0Var) {
        fe0 fe0Var = this.f6487c;
        synchronized (fe0Var) {
            fe0Var.B.f6597b.set(v0Var);
        }
    }

    public final void J3(w6 w6Var) {
        fe0 fe0Var = this.f6487c;
        synchronized (fe0Var) {
            fe0Var.k.o(w6Var);
        }
    }

    public final boolean Q() {
        return (this.f6488d.a().isEmpty() || this.f6488d.b() == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.a7
    public final String c() {
        return this.f6488d.u();
    }

    @Override // c.d.b.a.e.a.a7
    public final List<?> d() {
        return this.f6488d.v();
    }

    @Override // c.d.b.a.e.a.a7
    public final l5 f() {
        l5 l5Var;
        ke0 ke0Var = this.f6488d;
        synchronized (ke0Var) {
            l5Var = ke0Var.o;
        }
        return l5Var;
    }

    @Override // c.d.b.a.e.a.a7
    public final String g() {
        return this.f6488d.c();
    }

    @Override // c.d.b.a.e.a.a7
    public final String h() {
        String strQ;
        ke0 ke0Var = this.f6488d;
        synchronized (ke0Var) {
            strQ = ke0Var.q("advertiser");
        }
        return strQ;
    }

    @Override // c.d.b.a.e.a.a7
    public final String i() {
        return this.f6488d.e();
    }

    @Override // c.d.b.a.e.a.a7
    public final double j() {
        double d2;
        ke0 ke0Var = this.f6488d;
        synchronized (ke0Var) {
            d2 = ke0Var.n;
        }
        return d2;
    }

    @Override // c.d.b.a.e.a.a7
    public final String k() {
        String strQ;
        ke0 ke0Var = this.f6488d;
        synchronized (ke0Var) {
            strQ = ke0Var.q("store");
        }
        return strQ;
    }

    @Override // c.d.b.a.e.a.a7
    public final f5 l() {
        return this.f6488d.t();
    }

    @Override // c.d.b.a.e.a.a7
    public final String m() {
        String strQ;
        ke0 ke0Var = this.f6488d;
        synchronized (ke0Var) {
            strQ = ke0Var.q("price");
        }
        return strQ;
    }

    @Override // c.d.b.a.e.a.a7
    public final void n() {
        this.f6487c.b();
    }

    @Override // c.d.b.a.e.a.a7
    public final a1 p() {
        return this.f6488d.s();
    }

    @Override // c.d.b.a.e.a.a7
    public final c.d.b.a.c.a q() {
        return new c.d.b.a.c.b(this.f6487c);
    }

    @Override // c.d.b.a.e.a.a7
    public final List<?> v() {
        return Q() ? this.f6488d.a() : Collections.emptyList();
    }

    @Override // c.d.b.a.e.a.a7
    public final j5 x() {
        return this.f6487c.A.a();
    }

    @Override // c.d.b.a.e.a.a7
    public final c.d.b.a.c.a y() {
        return this.f6488d.g();
    }
}
