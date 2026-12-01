package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Collections;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class t11 extends s implements f70 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f7395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mc1 f7396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m21 f7398e;
    public hs2 f;

    @GuardedBy("this")
    public final lg1 g;

    @GuardedBy("this")
    public yy h;

    public t11(Context context, hs2 hs2Var, String str, mc1 mc1Var, m21 m21Var) {
        this.f7395b = context;
        this.f7396c = mc1Var;
        this.f = hs2Var;
        this.f7397d = str;
        this.f7398e = m21Var;
        this.g = mc1Var.i;
        mc1Var.h.E0(this, mc1Var.f6024b);
    }

    @Override // c.d.b.a.e.a.t
    public final g A() {
        return this.f7398e.a();
    }

    @Override // c.d.b.a.e.a.t
    public final void B3(qi qiVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void D1(String str) {
    }

    public final synchronized void D3(hs2 hs2Var) {
        lg1 lg1Var = this.g;
        lg1Var.f5846b = hs2Var;
        lg1Var.p = this.f.o;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void E2(hs2 hs2Var) {
        b.v.c.e("setAdSize must be called on the main UI thread.");
        this.g.f5846b = hs2Var;
        this.f = hs2Var;
        yy yyVar = this.h;
        if (yyVar != null) {
            yyVar.d(this.f7396c.f, hs2Var);
        }
    }

    public final synchronized boolean E3(ds2 ds2Var) {
        b.v.c.e("loadAd must be called on the main UI thread.");
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        if (!c.d.b.a.a.v.b.g1.h(this.f7395b) || ds2Var.t != null) {
            hu0.i(this.f7395b, ds2Var.g);
            return this.f7396c.b(ds2Var, this.f7397d, null, new s11(this));
        }
        b.v.c.n1("Failed to load the ad because app ID is missing.");
        m21 m21Var = this.f7398e;
        if (m21Var != null) {
            m21Var.Q(b.v.c.d1(4, null, null));
        }
        return false;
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
        b.v.c.e("getVideoController must be called from the main thread.");
        yy yyVar = this.h;
        if (yyVar == null) {
            return null;
        }
        return yyVar.e();
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean Q() {
        return this.f7396c.a();
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized boolean T(ds2 ds2Var) {
        D3(this.f);
        return E3(ds2Var);
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void T0(d2 d2Var) {
        b.v.c.e("setVideoOptions must be called on the main UI thread.");
        this.g.f5848d = d2Var;
    }

    @Override // c.d.b.a.e.a.t
    public final void U2(g gVar) {
        b.v.c.e("setAdListener must be called on the main UI thread.");
        this.f7398e.f5963b.set(gVar);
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
        b.v.c.e("destroy must be called on the main UI thread.");
        return new c.d.b.a.c.b(this.f7396c.f);
    }

    @Override // c.d.b.a.e.a.t
    public final void a1(os2 os2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void b() {
        b.v.c.e("destroy must be called on the main UI thread.");
        yy yyVar = this.h;
        if (yyVar != null) {
            yyVar.b();
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void d() {
        b.v.c.e("pause must be called on the main UI thread.");
        yy yyVar = this.h;
        if (yyVar != null) {
            yyVar.f8274c.M0(null);
        }
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void f1(boolean z) {
        b.v.c.e("setManualImpressionsEnabled must be called from the main thread.");
        this.g.f5849e = z;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void g() {
        b.v.c.e("resume must be called on the main UI thread.");
        yy yyVar = this.h;
        if (yyVar != null) {
            yyVar.f8274c.N0(null);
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
    public final void k() {
    }

    @Override // c.d.b.a.e.a.t
    public final void l2(String str) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void m() {
        b.v.c.e("recordManualImpression must be called on the main UI thread.");
        yy yyVar = this.h;
        if (yyVar != null) {
            yyVar.i();
        }
    }

    @Override // c.d.b.a.e.a.t
    public final void m0(boolean z) {
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void n2(c0 c0Var) {
        b.v.c.e("setCorrelationIdProvider must be called on the main UI thread");
        this.g.r = c0Var;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized x0 o() {
        if (!((Boolean) ct2.j.f.a(w2.i4)).booleanValue()) {
            return null;
        }
        yy yyVar = this.h;
        if (yyVar == null) {
            return null;
        }
        return yyVar.f;
    }

    @Override // c.d.b.a.e.a.t
    public final void o0(v0 v0Var) {
        b.v.c.e("setPaidEventListener must be called on the main UI thread.");
        this.f7398e.f5965d.set(v0Var);
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized hs2 p() {
        b.v.c.e("getAdSize must be called on the main UI thread.");
        yy yyVar = this.h;
        if (yyVar != null) {
            return b.v.c.I0(this.f7395b, Collections.singletonList(yyVar.f()));
        }
        return this.g.f5846b;
    }

    @Override // c.d.b.a.e.a.t
    public final void p1(w wVar) {
        b.v.c.e("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String q() {
        return this.f7397d;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String r() {
        k40 k40Var;
        yy yyVar = this.h;
        if (yyVar == null || (k40Var = yyVar.f) == null) {
            return null;
        }
        return k40Var.f5547b;
    }

    @Override // c.d.b.a.e.a.t
    public final void r2(d dVar) {
        b.v.c.e("setAdListener must be called on the main UI thread.");
        q21 q21Var = this.f7396c.f6027e;
        synchronized (q21Var) {
            q21Var.f6799b = dVar;
        }
    }

    @Override // c.d.b.a.e.a.t
    public final void s3(y yVar) {
        b.v.c.e("setAppEventListener must be called on the main UI thread.");
        m21 m21Var = this.f7398e;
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
        m21 m21Var = this.f7398e;
        synchronized (m21Var) {
            yVar = m21Var.f5964c.get();
        }
        return yVar;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized void y0(o3 o3Var) {
        b.v.c.e("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f7396c.g = o3Var;
    }

    @Override // c.d.b.a.e.a.t
    public final synchronized String z() {
        k40 k40Var;
        yy yyVar = this.h;
        if (yyVar == null || (k40Var = yyVar.f) == null) {
            return null;
        }
        return k40Var.f5547b;
    }

    @Override // c.d.b.a.e.a.f70
    public final synchronized void zza() {
        if (!this.f7396c.c()) {
            this.f7396c.h.M0(60);
            return;
        }
        hs2 hs2VarI0 = this.g.f5846b;
        yy yyVar = this.h;
        if (yyVar != null && yyVar.g() != null && this.g.p) {
            hs2VarI0 = b.v.c.I0(this.f7395b, Collections.singletonList(this.h.g()));
        }
        D3(hs2VarI0);
        try {
            E3(this.g.f5845a);
        } catch (RemoteException unused) {
            b.v.c.t1("Failed to refresh the banner ad.");
        }
    }
}
