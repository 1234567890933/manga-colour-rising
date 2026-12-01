package c.d.b.a.e.a;

import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class bf1 extends ln1 implements e60, u40, r40, g50, b70, md1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final nh1 f3696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<ln1> f3697c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<hj> f3698d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<ej> f3699e = new AtomicReference<>();
    public final AtomicReference<qi> f = new AtomicReference<>();
    public final AtomicReference<ij> g = new AtomicReference<>();
    public final AtomicReference<ni> h = new AtomicReference<>();
    public final AtomicReference<v0> i = new AtomicReference<>();
    public bf1 j = null;

    public bf1(nh1 nh1Var) {
        this.f3696b = nh1Var;
    }

    @Override // c.d.b.a.e.a.u40
    public final void Q(final xr2 xr2Var) {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.Q(xr2Var);
            return;
        }
        final int i = xr2Var.f8422b;
        hu0.d(this.f3698d, new ed1(xr2Var) { // from class: c.d.b.a.e.a.se1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xr2 f7261a;

            {
                this.f7261a = xr2Var;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((hj) obj).s(this.f7261a);
            }
        });
        hu0.d(this.f3698d, new ed1(i) { // from class: c.d.b.a.e.a.te1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f7473a;

            {
                this.f7473a = i;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((hj) obj).G(this.f7473a);
            }
        });
        hu0.d(this.f, new ed1(i) { // from class: c.d.b.a.e.a.ve1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f7907a;

            {
                this.f7907a = i;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((qi) obj).c0(this.f7907a);
            }
        });
    }

    @Override // c.d.b.a.e.a.md1
    public final void a(md1 md1Var) {
        this.j = (bf1) md1Var;
    }

    @Override // c.d.b.a.e.a.r40
    public final void b() {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.b();
            return;
        }
        hu0.d(this.f3699e, we1.f8134a);
        hu0.d(this.f, xe1.f8350a);
        hu0.d(this.f3699e, ye1.f8543a);
    }

    @Override // c.d.b.a.e.a.g50
    public final void b0(final xr2 xr2Var) {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.b0(xr2Var);
        } else {
            hu0.d(this.f3699e, new ed1(xr2Var) { // from class: c.d.b.a.e.a.ne1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final xr2 f6251a;

                {
                    this.f6251a = xr2Var;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((ej) obj).b0(this.f6251a);
                }
            });
            hu0.d(this.f3699e, new ed1(xr2Var) { // from class: c.d.b.a.e.a.oe1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final xr2 f6459a;

                {
                    this.f6459a = xr2Var;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((ej) obj).x3(this.f6459a.f8422b);
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void c() {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.c();
        } else {
            hu0.d(this.f, ge1.f4756a);
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void e() {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.e();
            return;
        }
        this.f3696b.a();
        hu0.d(this.f3699e, ze1.f8738a);
        hu0.d(this.f, af1.f3472a);
    }

    @Override // c.d.b.a.e.a.r40
    public final void f() {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.f();
        } else {
            hu0.d(this.f, me1.f6030a);
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void g() {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.g();
        } else {
            hu0.d(this.f, he1.f4972a);
        }
    }

    @Override // c.d.b.a.e.a.b70
    public final void k(final js2 js2Var) {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.k(js2Var);
        } else {
            hu0.d(this.i, new ed1(js2Var) { // from class: c.d.b.a.e.a.re1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final js2 f7080a;

                {
                    this.f7080a = js2Var;
                }

                @Override // c.d.b.a.e.a.ed1
                public final void a(Object obj) {
                    ((v0) obj).i1(this.f7080a);
                }
            });
        }
    }

    @Override // c.d.b.a.e.a.e60
    public final void m() {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.m();
        } else {
            hu0.d(this.f3698d, fe1.f4534a);
            hu0.d(this.f, qe1.f6855a);
        }
    }

    @Override // c.d.b.a.e.a.ln1
    public final void n() {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.n();
        } else {
            hu0.d(this.f3697c, pe1.f6654a);
        }
    }

    @Override // c.d.b.a.e.a.r40
    public final void y(final mi miVar, final String str, final String str2) {
        bf1 bf1Var = this.j;
        if (bf1Var != null) {
            bf1Var.y(miVar, str, str2);
            return;
        }
        hu0.d(this.f3699e, new ed1(miVar) { // from class: c.d.b.a.e.a.ie1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final mi f5166a;

            {
                this.f5166a = miVar;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                mi miVar2 = this.f5166a;
                ((ej) obj).G2(new mj(((ki) miVar2).f5644b, ((ki) miVar2).f5645c));
            }
        });
        hu0.d(this.g, new ed1(miVar, str, str2) { // from class: c.d.b.a.e.a.je1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final mi f5382a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f5383b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f5384c;

            {
                this.f5382a = miVar;
                this.f5383b = str;
                this.f5384c = str2;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                mi miVar2 = this.f5382a;
                String str3 = this.f5383b;
                String str4 = this.f5384c;
                ij ijVar = (ij) obj;
                mj mjVar = new mj(((ki) miVar2).f5644b, ((ki) miVar2).f5645c);
                Parcel parcelX = ijVar.X();
                vc2.d(parcelX, mjVar);
                parcelX.writeString(str3);
                parcelX.writeString(str4);
                ijVar.J1(2, parcelX);
            }
        });
        hu0.d(this.f, new ed1(miVar) { // from class: c.d.b.a.e.a.ke1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final mi f5617a;

            {
                this.f5617a = miVar;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                ((qi) obj).L0(this.f5617a);
            }
        });
        hu0.d(this.h, new ed1(miVar, str, str2) { // from class: c.d.b.a.e.a.le1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final mi f5830a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f5831b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f5832c;

            {
                this.f5830a = miVar;
                this.f5831b = str;
                this.f5832c = str2;
            }

            @Override // c.d.b.a.e.a.ed1
            public final void a(Object obj) {
                mi miVar2 = this.f5830a;
                String str3 = this.f5831b;
                String str4 = this.f5832c;
                ni niVar = (ni) obj;
                Parcel parcelX = niVar.X();
                vc2.d(parcelX, miVar2);
                parcelX.writeString(str3);
                parcelX.writeString(str4);
                niVar.J1(2, parcelX);
            }
        });
    }
}
