package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class o11 extends s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f6389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f6390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mg1 f6391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final yy f6392e;
    public final ViewGroup f;

    public o11(Context context, g gVar, mg1 mg1Var, yy yyVar) {
        this.f6389b = context;
        this.f6390c = gVar;
        this.f6391d = mg1Var;
        this.f6392e = yyVar;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        frameLayout.addView(((bz) yyVar).j, c.d.b.a.a.v.u.B.f3186e.j());
        frameLayout.setMinimumHeight(p().f5075d);
        frameLayout.setMinimumWidth(p().g);
        this.f = frameLayout;
    }

    @Override // c.d.b.a.e.a.t
    public final g A() {
        return this.f6390c;
    }

    @Override // c.d.b.a.e.a.t
    public final void B3(qi qiVar) {
    }

    @Override // c.d.b.a.e.a.t
    public final void D1(String str) {
    }

    @Override // c.d.b.a.e.a.t
    public final void E2(hs2 hs2Var) {
        b.v.c.e("setAdSize must be called on the main UI thread.");
        yy yyVar = this.f6392e;
        if (yyVar != null) {
            yyVar.d(this.f, hs2Var);
        }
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
    public final a1 O() {
        return this.f6392e.e();
    }

    @Override // c.d.b.a.e.a.t
    public final boolean Q() {
        return false;
    }

    @Override // c.d.b.a.e.a.t
    public final boolean T(ds2 ds2Var) {
        b.v.c.s1("loadAd is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    @Override // c.d.b.a.e.a.t
    public final void T0(d2 d2Var) {
        b.v.c.s1("setVideoOptions is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // c.d.b.a.e.a.t
    public final void U2(g gVar) {
        b.v.c.s1("setAdListener is not supported in Ad Manager AdView returned by AdLoader.");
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
        return new c.d.b.a.c.b(this.f);
    }

    @Override // c.d.b.a.e.a.t
    public final void a1(os2 os2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final void b() {
        b.v.c.e("destroy must be called on the main UI thread.");
        this.f6392e.b();
    }

    @Override // c.d.b.a.e.a.t
    public final void d() {
        b.v.c.e("destroy must be called on the main UI thread.");
        this.f6392e.f8274c.M0(null);
    }

    @Override // c.d.b.a.e.a.t
    public final void f1(boolean z) {
        b.v.c.s1("setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // c.d.b.a.e.a.t
    public final void g() {
        b.v.c.e("destroy must be called on the main UI thread.");
        this.f6392e.f8274c.N0(null);
    }

    @Override // c.d.b.a.e.a.t
    public final void h2(e1 e1Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final Bundle j() {
        b.v.c.s1("getAdMetadata is not supported in Ad Manager AdView returned by AdLoader.");
        return new Bundle();
    }

    @Override // c.d.b.a.e.a.t
    public final void k() {
    }

    @Override // c.d.b.a.e.a.t
    public final void l2(String str) {
    }

    @Override // c.d.b.a.e.a.t
    public final void m() {
        this.f6392e.i();
    }

    @Override // c.d.b.a.e.a.t
    public final void m0(boolean z) {
    }

    @Override // c.d.b.a.e.a.t
    public final void n2(c0 c0Var) {
        b.v.c.s1("setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // c.d.b.a.e.a.t
    public final x0 o() {
        return this.f6392e.f;
    }

    @Override // c.d.b.a.e.a.t
    public final void o0(v0 v0Var) {
        b.v.c.s1("setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // c.d.b.a.e.a.t
    public final hs2 p() {
        b.v.c.e("getAdSize must be called on the main UI thread.");
        return b.v.c.I0(this.f6389b, Collections.singletonList(this.f6392e.f()));
    }

    @Override // c.d.b.a.e.a.t
    public final void p1(w wVar) {
        b.v.c.s1("setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // c.d.b.a.e.a.t
    public final String q() {
        return this.f6391d.f;
    }

    @Override // c.d.b.a.e.a.t
    public final String r() {
        k40 k40Var = this.f6392e.f;
        if (k40Var != null) {
            return k40Var.f5547b;
        }
        return null;
    }

    @Override // c.d.b.a.e.a.t
    public final void r2(d dVar) {
        b.v.c.s1("setAdClickListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // c.d.b.a.e.a.t
    public final void s3(y yVar) {
        m21 m21Var = this.f6391d.f6044c;
        if (m21Var != null) {
            m21Var.f5964c.set(yVar);
            m21Var.h.set(true);
            m21Var.n();
        }
    }

    @Override // c.d.b.a.e.a.t
    public final void x2(xm2 xm2Var) {
    }

    @Override // c.d.b.a.e.a.t
    public final y y() {
        return this.f6391d.n;
    }

    @Override // c.d.b.a.e.a.t
    public final void y0(o3 o3Var) {
        b.v.c.s1("setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // c.d.b.a.e.a.t
    public final String z() {
        k40 k40Var = this.f6392e.f;
        if (k40Var != null) {
            return k40Var.f5547b;
        }
        return null;
    }
}
