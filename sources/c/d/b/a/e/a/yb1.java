package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class yb1 implements u40, p60, md1, c.d.b.a.a.v.a.r, b70 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nh1 f8527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<xm2> f8528c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<ym2> f8529d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<an2> f8530e = new AtomicReference<>();
    public final AtomicReference<p60> f = new AtomicReference<>();
    public final AtomicReference<c.d.b.a.a.v.a.r> g = new AtomicReference<>();
    public final AtomicReference<v0> h = new AtomicReference<>();
    public yb1 i = null;

    public yb1(nh1 nh1Var) {
        this.f8527b = nh1Var;
    }

    @Override // c.d.b.a.e.a.p60
    public final void F() {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.F();
        } else {
            hu0.d(this.f, ub1.f7657a);
        }
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(final xr2 xr2Var) {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.Q(xr2Var);
        } else {
            hu0.d(this.f8528c, new ed1(xr2Var) { // from class: c.d.b.a.e.a.qb1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final xr2 f6842a;

                {
                    this.f6842a = xr2Var;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((xm2) obj).a0(this.f6842a);
                }
            });
            hu0.d(this.f8528c, new ed1(xr2Var) { // from class: c.d.b.a.e.a.rb1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final xr2 f7053a;

                {
                    this.f7053a = xr2Var;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((xm2) obj).L(this.f7053a.f8422b);
                }
            });
        }
    }

    @Override // c.d.b.a.a.v.a.r
    public final void R2() {
    }

    @Override // c.d.b.a.e.a.md1
    public final void a(md1 md1Var) {
        this.i = (yb1) md1Var;
    }

    public final void b(final vm2 vm2Var) {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.b(vm2Var);
        } else {
            hu0.d(this.f8528c, new ed1(vm2Var) { // from class: c.d.b.a.e.a.pb1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final vm2 f6646a;

                {
                    this.f6646a = vm2Var;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((xm2) obj).U1(this.f6646a);
                }
            });
        }
    }

    public final void c() {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.c();
            return;
        }
        this.f8527b.a();
        hu0.d(this.f8529d, sb1.f7243a);
        hu0.d(this.f8530e, tb1.f7448a);
    }

    @Override // c.d.b.a.a.v.a.r
    public final void f3(final int i) {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.f3(i);
        } else {
            hu0.d(this.g, new ed1(i) { // from class: c.d.b.a.e.a.nb1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final int f6228a;

                {
                    this.f6228a = i;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((c.d.b.a.a.v.a.r) obj).f3(this.f6228a);
                }
            });
        }
    }

    @Override // c.d.b.a.a.v.a.r
    public final void h0() {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.h0();
            return;
        }
        hu0.d(this.g, vb1.f7888a);
        hu0.d(this.f8530e, wb1.f8123a);
        hu0.d(this.f8530e, xb1.f8338a);
    }

    @Override // c.d.b.a.e.a.b70
    public final void k(final js2 js2Var) {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.k(js2Var);
        } else {
            hu0.d(this.h, new ed1(js2Var) { // from class: c.d.b.a.e.a.mb1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final js2 f6017a;

                {
                    this.f6017a = js2Var;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((v0) obj).i1(this.f6017a);
                }
            });
        }
    }

    @Override // c.d.b.a.a.v.a.r
    public final void n3() {
    }

    @Override // c.d.b.a.a.v.a.r
    public final void p2() {
        yb1 yb1Var = this.i;
        if (yb1Var != null) {
            yb1Var.p2();
        } else {
            hu0.d(this.g, ob1.f6442a);
        }
    }
}
