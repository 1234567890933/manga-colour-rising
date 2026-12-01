package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class u21 extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hs2 f7610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f7611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final de1 f7612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7613e;
    public final m21 f;
    public final bf1 g;

    @GuardedBy("this")
    public hb0 h;

    @GuardedBy("this")
    public boolean i = ((Boolean) ct2.j.f.a(w2.p0)).booleanValue();

    public u21(Context context, hs2 hs2Var, String str, de1 de1Var, m21 m21Var, bf1 bf1Var) {
        this.f7610b = hs2Var;
        this.f7613e = str;
        this.f7611c = context;
        this.f7612d = de1Var;
        this.f = m21Var;
        this.g = bf1Var;
    }

    @Override // c.d.b.a.e.a.t
    public final g A() {
        return this.f.a();
    }

    @Override // c.d.b.a.e.a.t
    public final void B3(qi qiVar) {
        this.g.f.set(qiVar);
    }

    @Override // c.d.b.a.e.a.t
    public final void D1(String str) {
    }

    public final synchronized boolean D3() {
        hb0 hb0Var;
        hb0Var = this.h;
        return (hb0Var == null || hb0Var.m.f6991c.get()) ? false : true;
    }

    @Override // c.d.b.a.e.a.t
    public final void E2(hs2 hs2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final void F2(f0 f0Var) {
        this.f.f.set(f0Var);
    }

    @Override // c.d.b.a.e.a.t
    public final void H1(ds2 ds2Var, j jVar) {
        this.f.f5966e.set(jVar);
        T(ds2Var);
    }

    @Override // c.d.b.a.e.a.t
    public final void J2(wg wgVar, String str) {
    }

    @Override // c.d.b.a.e.a.t
    public final a1 O() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean Q() {
        return this.f7612d.a();
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean T(ds2 ds2Var) {
        b.v.c.e("loadAd must be called on the main UI thread.");
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (c.d.b.a.a.v.b.g1.h(this.f7611c) && ds2Var.t == null) {
            b.v.c.n1("Failed to load the ad because app ID is missing.");
            m21 m21Var = this.f;
            if (m21Var != null) {
                m21Var.Q(b.v.c.d1(4, null, null));
            }
            return false;
        }
        if (D3()) {
            return false;
        }
        hu0.i(this.f7611c, ds2Var.g);
        this.h = null;
        return this.f7612d.b(ds2Var, this.f7613e, new wd1(this.f7610b), new t21(this));
    }

    @Override // c.d.b.a.e.a.t
    public final void T0(d2 d2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final void U2(g gVar) {
        b.v.c.e("setAdListener must be called on the main UI thread.");
        this.f.f5963b.set(gVar);
    }

    @Override // c.d.b.a.e.a.t
    public final void V2(ug ugVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void X0(c.d.b.a.c.a aVar) {
        if (this.h != null) {
            this.h.c(this.i, (Activity) c.d.b.a.c.b.J1(aVar));
        } else {
            b.v.c.t1("Interstitial can not be shown before loaded.");
            hu0.d(this.f.f, new b21(b.v.c.d1(9, null, null)));
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean Y1() {
        b.v.c.e("isLoaded must be called on the main UI thread.");
        return D3();
    }

    @Override // c.d.b.a.e.a.t
    public final c.d.b.a.c.a a() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void a1(os2 os2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void b() {
        b.v.c.e("destroy must be called on the main UI thread.");
        hb0 hb0Var = this.h;
        if (hb0Var != null) {
            hb0Var.f8274c.O0(null);
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void d() {
        b.v.c.e("pause must be called on the main UI thread.");
        hb0 hb0Var = this.h;
        if (hb0Var != null) {
            hb0Var.f8274c.M0(null);
        }
    }

    @Override // c.d.b.a.e.a.t
    public final void f1(boolean z) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void g() {
        b.v.c.e("resume must be called on the main UI thread.");
        hb0 hb0Var = this.h;
        if (hb0Var != null) {
            hb0Var.f8274c.N0(null);
        }
    }

    @Override // c.d.b.a.e.a.t
    public final void h2(e1 e1Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final Bundle j() {
        b.v.c.e("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void k() {
        b.v.c.e("showInterstitial must be called on the main UI thread.");
        hb0 hb0Var = this.h;
        if (hb0Var == null) {
            return;
        }
        hb0Var.c(this.i, null);
    }

    @Override // c.d.b.a.e.a.t
    public final void l2(String str) {
    }

    @Override // c.d.b.a.e.a.t
    public final void m() {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void m0(boolean z) {
        b.v.c.e("setImmersiveMode must be called on the main UI thread.");
        this.i = z;
    }

    @Override // c.d.b.a.e.a.t
    public final void n2(c0 c0Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized x0 o() {
        if (!((Boolean) ct2.j.f.a(w2.i4)).booleanValue()) {
            return null;
        }
        hb0 hb0Var = this.h;
        if (hb0Var == null) {
            return null;
        }
        return hb0Var.f;
    }

    @Override // c.d.b.a.e.a.t
    public final void o0(v0 v0Var) {
        b.v.c.e("setPaidEventListener must be called on the main UI thread.");
        this.f.f5965d.set(v0Var);
    }

    @Override // c.d.b.a.e.a.t
    public final hs2 p() {
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void p1(w wVar) {
        b.v.c.e("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String q() {
        return this.f7613e;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String r() {
        k40 k40Var;
        hb0 hb0Var = this.h;
        if (hb0Var == null || (k40Var = hb0Var.f) == null) {
            return null;
        }
        return k40Var.f5547b;
    }

    @Override // c.d.b.a.e.a.t
    public final void r2(d dVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void s3(y yVar) {
        b.v.c.e("setAppEventListener must be called on the main UI thread.");
        m21 m21Var = this.f;
        m21Var.f5964c.set(yVar);
        m21Var.h.set(true);
        m21Var.n();
    }

    @Override // c.d.b.a.e.a.t
    public final void x2(xm2 xm2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final y y() {
        y yVar;
        m21 m21Var = this.f;
        synchronized (m21Var) {
            yVar = m21Var.f5964c.get();
        }
        return yVar;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void y0(o3 o3Var) {
        b.v.c.e("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f7612d.f = o3Var;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String z() {
        k40 k40Var;
        hb0 hb0Var = this.h;
        if (hb0Var == null || (k40Var = hb0Var.f) == null) {
            return null;
        }
        return k40Var.f5547b;
    }
}
