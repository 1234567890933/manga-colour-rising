package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class gc1 extends s implements c.d.b.a.a.v.a.r, sm2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ct f4739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4740c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4742e;
    public final ac1 f;
    public final yb1 g;

    @GuardedBy("this")
    public wx i;

    @GuardedBy("this")
    public ry j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AtomicBoolean f4741d = new AtomicBoolean();

    @GuardedBy("this")
    public long h = -1;

    public gc1(ct ctVar, Context context, String str, ac1 ac1Var, yb1 yb1Var) {
        this.f4739b = ctVar;
        this.f4740c = context;
        this.f4742e = str;
        this.f = ac1Var;
        this.g = yb1Var;
        yb1Var.g.set(this);
    }

    @Override // c.d.b.a.e.a.t
    public final g A() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void B3(qi qiVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void D1(String str) {
    }

    public final synchronized void D3(int i) {
        if (this.f4741d.compareAndSet(false, true)) {
            this.g.c();
            wx wxVar = this.i;
            if (wxVar != null) {
                c.d.b.a.a.v.u.B.f.c(wxVar);
            }
            if (this.j != null) {
                long jC = -1;
                if (this.h != -1) {
                    jC = c.d.b.a.a.v.u.B.j.c() - this.h;
                }
                this.j.l.a(jC, i);
            }
            b();
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void E2(hs2 hs2Var) {
        b.v.c.e("setAdSize must be called on the main UI thread.");
    }

    @Override // c.d.b.a.e.a.t
    public final void F2(f0 f0Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final void H1(ds2 ds2Var, j jVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void J2(wg wgVar, String str) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized a1 O() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean Q() {
        return this.f.a();
    }

    @Override // c.d.b.a.a.v.a.r
    public final void R2() {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean T(ds2 ds2Var) {
        b.v.c.e("loadAd must be called on the main UI thread.");
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (c.d.b.a.a.v.b.g1.h(this.f4740c) && ds2Var.t == null) {
            b.v.c.n1("Failed to load the ad because app ID is missing.");
            this.g.Q(b.v.c.d1(4, null, null));
            return false;
        }
        synchronized (this) {
            if (this.f.a()) {
                return false;
            }
            this.f4741d = new AtomicBoolean();
            return this.f.b(ds2Var, this.f4742e, new ec1(), new fc1(this));
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void T0(d2 d2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final void U2(g gVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void V2(ug ugVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void X0(c.d.b.a.c.a aVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final boolean Y1() {
        return false;
    }

    @Override // c.d.b.a.e.a.t
    public final c.d.b.a.c.a a() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void a1(os2 os2Var) {
        this.f.g.i = os2Var;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void b() {
        b.v.c.e("destroy must be called on the main UI thread.");
        ry ryVar = this.j;
        if (ryVar != null) {
            ryVar.b();
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void d() {
        b.v.c.e("pause must be called on the main UI thread.");
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void f1(boolean z) {
    }

    @Override // c.d.b.a.a.v.a.r
    public final void f3(int i) {
        int i2;
        int i3 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i3 == 0) {
            D3(2);
            return;
        }
        if (i3 == 1) {
            i2 = 4;
        } else if (i3 == 2) {
            D3(3);
            return;
        } else if (i3 != 3) {
            return;
        } else {
            i2 = 6;
        }
        D3(i2);
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void g() {
        b.v.c.e("resume must be called on the main UI thread.");
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void h0() {
        if (this.j == null) {
            return;
        }
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        this.h = uVar.j.c();
        int i = this.j.j;
        if (i <= 0) {
            return;
        }
        wx wxVar = new wx(this.f4739b.g(), uVar.j);
        this.i = wxVar;
        wxVar.b(i, new Runnable(this) { // from class: c.d.b.a.e.a.dc1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final gc1 f4079b;

            {
                this.f4079b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                gc1 gc1Var = this.f4079b;
                gc1Var.f4739b.f().execute(new Runnable(gc1Var) { // from class: c.d.b.a.e.a.cc1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final gc1 f3866b;

                    {
                        this.f3866b = gc1Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3866b.D3(5);
                    }
                });
            }
        });
    }

    @Override // c.d.b.a.e.a.t
    public final void h2(e1 e1Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final Bundle j() {
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void k() {
    }

    @Override // c.d.b.a.e.a.t
    public final void l2(String str) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void m() {
    }

    @Override // c.d.b.a.e.a.t
    public final void m0(boolean z) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void n2(c0 c0Var) {
    }

    @Override // c.d.b.a.a.v.a.r
    public final void n3() {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized x0 o() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void o0(v0 v0Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized hs2 p() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void p1(w wVar) {
    }

    @Override // c.d.b.a.a.v.a.r
    public final synchronized void p2() {
        ry ryVar = this.j;
        if (ryVar != null) {
            ryVar.l.a(c.d.b.a.a.v.u.B.j.c() - this.h, 1);
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String q() {
        return this.f4742e;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String r() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void r2(d dVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void s3(y yVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void x2(xm2 xm2Var) {
        this.g.f8528c.set(xm2Var);
    }

    @Override // c.d.b.a.e.a.t
    public final y y() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void y0(o3 o3Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String z() {
        return null;
    }

    @Override // c.d.b.a.e.a.sm2
    public final void zza() {
        D3(3);
    }
}
