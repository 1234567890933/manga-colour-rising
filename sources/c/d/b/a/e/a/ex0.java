package c.d.b.a.e.a;

import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class ex0 extends dd implements a60 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public ed f4434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public h01 f4435c;

    @Override // c.d.b.a.e.a.ed
    public final synchronized void D2(String str, String str2) {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.D2(str, str2);
        }
    }

    public final synchronized void E3(ed edVar) {
        this.f4434b = edVar;
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void H2(wi wiVar) {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.H2(wiVar);
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void K0(xr2 xr2Var) {
        h01 h01Var = this.f4435c;
        if (h01Var != null) {
            synchronized (h01Var) {
                h01Var.f4892a = true;
                h01Var.b(xr2Var);
            }
        }
    }

    @Override // c.d.b.a.e.a.a60
    public final synchronized void P1(h01 h01Var) {
        this.f4435c = h01Var;
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void Q0(z5 z5Var, String str) {
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void Z0(aj ajVar) {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.Z0(ajVar);
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void c() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.c();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void d() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.d();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void e0(int i) {
        h01 h01Var = this.f4435c;
        if (h01Var != null) {
            h01Var.a(i);
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void f() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.f();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void h() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.h();
        }
        h01 h01Var = this.f4435c;
        if (h01Var != null) {
            synchronized (h01Var) {
                h01Var.f4894c.a(null);
            }
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void i() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.i();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void i2(int i) {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.i2(i);
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void j() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.j();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void l() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.l();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void o() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.o();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void p() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.p();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void q() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.q();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void q2(String str) {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.q2(str);
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void t3(xr2 xr2Var) {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.t3(xr2Var);
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void u() {
        ed edVar = this.f4434b;
        if (edVar != null) {
            edVar.u();
        }
    }

    @Override // c.d.b.a.e.a.ed
    public final synchronized void u3(int i, String str) {
        h01 h01Var = this.f4435c;
        if (h01Var != null) {
            synchronized (h01Var) {
                if (!h01Var.f4892a) {
                    h01Var.f4892a = true;
                    if (str == null) {
                        str = i01.c(h01Var.f4893b.f5729a, i);
                    }
                    h01Var.b(new xr2(i, str, "undefined", null, null));
                }
            }
        }
    }
}
