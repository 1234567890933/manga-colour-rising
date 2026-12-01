package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class eb1 extends s implements c.d.b.a.a.v.a.b, sm2, p60 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ct f4291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewGroup f4293d;
    public final String f;
    public final xa1 g;
    public final yb1 h;
    public final tm i;
    public wx k;

    @GuardedBy("this")
    public jy l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicBoolean f4294e = new AtomicBoolean();
    public long j = -1;

    public eb1(ct ctVar, Context context, String str, xa1 xa1Var, yb1 yb1Var, tm tmVar) {
        this.f4293d = new FrameLayout(context);
        this.f4291b = ctVar;
        this.f4292c = context;
        this.f = str;
        this.g = xa1Var;
        this.h = yb1Var;
        yb1Var.f.set(this);
        this.i = tmVar;
    }

    public static hs2 D3(eb1 eb1Var) {
        return b.v.c.I0(eb1Var.f4292c, Collections.singletonList(eb1Var.l.f8273b.q.get(0)));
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

    @Override // c.d.b.a.e.a.t
    public final synchronized void E2(hs2 hs2Var) {
        b.v.c.e("setAdSize must be called on the main UI thread.");
    }

    public final synchronized void E3(int i) {
        ym2 ym2Var;
        if (this.f4294e.compareAndSet(false, true)) {
            jy jyVar = this.l;
            if (jyVar != null && (ym2Var = jyVar.p) != null) {
                this.h.f8529d.set(ym2Var);
            }
            this.h.c();
            this.f4293d.removeAllViews();
            wx wxVar = this.k;
            if (wxVar != null) {
                c.d.b.a.a.v.u.B.f.c(wxVar);
            }
            if (this.l != null) {
                long jC = -1;
                if (this.j != -1) {
                    jC = c.d.b.a.a.v.u.B.j.c() - this.j;
                }
                this.l.o.a(jC, i);
            }
            b();
        }
    }

    @Override // c.d.b.a.e.a.p60
    public final void F() {
        if (this.l == null) {
            return;
        }
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        this.j = uVar.j.c();
        int i = this.l.l;
        if (i <= 0) {
            return;
        }
        wx wxVar = new wx(this.f4291b.g(), uVar.j);
        this.k = wxVar;
        wxVar.b(i, new Runnable(this) { // from class: c.d.b.a.e.a.bb1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final eb1 f3672b;

            {
                this.f3672b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                eb1 eb1Var = this.f3672b;
                Objects.requireNonNull(eb1Var);
                im imVar = ct2.j.f3976a;
                if (im.h()) {
                    eb1Var.E3(5);
                } else {
                    eb1Var.f4291b.f().execute(new Runnable(eb1Var) { // from class: c.d.b.a.e.a.ab1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final eb1 f3448b;

                        {
                            this.f3448b = eb1Var;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3448b.E3(5);
                        }
                    });
                }
            }
        });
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
        return this.g.a();
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean T(ds2 ds2Var) {
        b.v.c.e("loadAd must be called on the main UI thread.");
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (c.d.b.a.a.v.b.g1.h(this.f4292c) && ds2Var.t == null) {
            b.v.c.n1("Failed to load the ad because app ID is missing.");
            this.h.Q(b.v.c.d1(4, null, null));
            return false;
        }
        synchronized (this) {
            if (this.g.a()) {
                return false;
            }
            this.f4294e = new AtomicBoolean();
            return this.g.b(ds2Var, this.f, new cb1(), new db1(this));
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
        b.v.c.e("getAdFrame must be called on the main UI thread.");
        return new c.d.b.a.c.b(this.f4293d);
    }

    @Override // c.d.b.a.e.a.t
    public final void a1(os2 os2Var) {
        this.g.g.i = os2Var;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void b() {
        b.v.c.e("destroy must be called on the main UI thread.");
        jy jyVar = this.l;
        if (jyVar != null) {
            jyVar.b();
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void d() {
        b.v.c.e("pause must be called on the main UI thread.");
    }

    @Override // c.d.b.a.a.v.a.b
    public final void e() {
        E3(4);
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void f1(boolean z) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void g() {
        b.v.c.e("resume must be called on the main UI thread.");
    }

    @Override // c.d.b.a.e.a.t
    public final void h2(e1 e1Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final Bundle j() {
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.t
    public final void k() {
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

    @Override // c.d.b.a.e.a.t
    public final synchronized x0 o() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void o0(v0 v0Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized hs2 p() {
        b.v.c.e("getAdSize must be called on the main UI thread.");
        jy jyVar = this.l;
        if (jyVar == null) {
            return null;
        }
        return b.v.c.I0(this.f4292c, Collections.singletonList(jyVar.f8273b.q.get(0)));
    }

    @Override // c.d.b.a.e.a.t
    public final void p1(w wVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String q() {
        return this.f;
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
        this.h.f8528c.set(xm2Var);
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
        E3(3);
    }
}
