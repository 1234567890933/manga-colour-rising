package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class xr extends FrameLayout implements ir {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ir f8419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jo f8420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f8421d;

    /* JADX WARN: Multi-variable type inference failed */
    public xr(ir irVar) {
        super(irVar.getContext());
        this.f8421d = new AtomicBoolean();
        this.f8419b = irVar;
        this.f8420c = new jo(((bs) irVar).f3784b.f8017c, this, this);
        addView((View) irVar);
    }

    @Override // c.d.b.a.e.a.so
    public final qq A(String str) {
        return this.f8419b.A(str);
    }

    @Override // c.d.b.a.e.a.ir
    public final void A0(String str, f8<? super ir> f8Var) {
        this.f8419b.A0(str, f8Var);
    }

    @Override // c.d.b.a.e.a.ir
    public final c.d.b.a.a.v.a.o B() {
        return this.f8419b.B();
    }

    @Override // c.d.b.a.e.a.ir
    public final void B0(wf1 wf1Var, zf1 zf1Var) {
        this.f8419b.B0(wf1Var, zf1Var);
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean C() {
        return this.f8419b.C();
    }

    @Override // c.d.b.a.e.a.ir
    public final void C0(boolean z) {
        this.f8419b.C0(z);
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.ps
    public final ga2 D() {
        return this.f8419b.D();
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean D0(boolean z, int i) {
        if (!this.f8421d.compareAndSet(false, true)) {
            return true;
        }
        if (((Boolean) ct2.j.f.a(w2.t0)).booleanValue()) {
            return false;
        }
        if (this.f8419b.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f8419b.getParent()).removeView((View) this.f8419b);
        }
        this.f8419b.D0(z, i);
        return true;
    }

    @Override // c.d.b.a.e.a.ir
    public final void E() {
        this.f8419b.E();
    }

    @Override // c.d.b.a.e.a.ns
    public final void E0(boolean z, int i, String str) {
        this.f8419b.E0(z, i, str);
    }

    @Override // c.d.b.a.e.a.ir
    public final void F() {
        this.f8419b.F();
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean F0() {
        return this.f8419b.F0();
    }

    @Override // c.d.b.a.e.a.ir
    public final void G(String str, f8<? super ir> f8Var) {
        this.f8419b.G(str, f8Var);
    }

    @Override // c.d.b.a.e.a.ir
    public final void G0(String str, String str2, String str3) {
        this.f8419b.G0(str, str2, null);
    }

    @Override // c.d.b.a.e.a.ir
    public final void H(c.d.b.a.c.a aVar) {
        this.f8419b.H(aVar);
    }

    @Override // c.d.b.a.e.a.ir
    public final void H0() {
        setBackgroundColor(0);
        this.f8419b.setBackgroundColor(0);
    }

    @Override // c.d.b.a.e.a.ir
    public final void I(x4 x4Var) {
        this.f8419b.I(x4Var);
    }

    @Override // c.d.b.a.e.a.ir
    public final c.d.b.a.c.a I0() {
        return this.f8419b.I0();
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.rs
    public final View J() {
        return this;
    }

    @Override // c.d.b.a.e.a.ir
    public final void J0(int i) {
        this.f8419b.J0(i);
    }

    @Override // c.d.b.a.e.a.qa
    public final void K(String str, String str2) {
        this.f8419b.K("window.inspectorInfo", str2);
    }

    @Override // c.d.b.a.e.a.so
    public final void K0(boolean z, long j) {
        this.f8419b.K0(z, j);
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean L() {
        return this.f8421d.get();
    }

    @Override // c.d.b.a.e.a.ir
    public final us L0() {
        return ((bs) this.f8419b).n;
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean M() {
        return this.f8419b.M();
    }

    @Override // c.d.b.a.e.a.so
    public final void N(boolean z) {
        this.f8419b.N(false);
    }

    @Override // c.d.b.a.e.a.ns
    public final void N0(boolean z, int i) {
        this.f8419b.N0(z, i);
    }

    @Override // c.d.b.a.e.a.so
    public final int O() {
        return this.f8419b.O();
    }

    @Override // c.d.b.a.e.a.ir
    public final void P(z4 z4Var) {
        this.f8419b.P(z4Var);
    }

    @Override // c.d.b.a.e.a.so
    public final void Q() {
        this.f8419b.Q();
    }

    @Override // c.d.b.a.e.a.so
    public final void R(int i) {
        this.f8419b.R(i);
    }

    @Override // c.d.b.a.e.a.ir
    public final WebViewClient S() {
        return this.f8419b.S();
    }

    @Override // c.d.b.a.e.a.ir
    public final void T(int i) {
        this.f8419b.T(i);
    }

    @Override // c.d.b.a.e.a.ir
    public final void U(boolean z) {
        this.f8419b.U(z);
    }

    @Override // c.d.b.a.e.a.ir
    public final void V(sm2 sm2Var) {
        this.f8419b.V(sm2Var);
    }

    @Override // c.d.b.a.e.a.ir
    public final c.d.b.a.a.v.a.o W() {
        return this.f8419b.W();
    }

    @Override // c.d.b.a.e.a.ir
    public final z4 X() {
        return this.f8419b.X();
    }

    @Override // c.d.b.a.e.a.gl2
    public final void Y(fl2 fl2Var) {
        this.f8419b.Y(fl2Var);
    }

    @Override // c.d.b.a.e.a.ns
    public final void Z(boolean z, int i, String str, String str2) {
        this.f8419b.Z(z, i, str, str2);
    }

    @Override // c.d.b.a.a.v.n
    public final void a() {
        this.f8419b.a();
    }

    @Override // c.d.b.a.e.a.ir
    public final void a0(ws wsVar) {
        this.f8419b.a0(wsVar);
    }

    @Override // c.d.b.a.e.a.ns
    public final void b(c.d.b.a.a.v.b.g0 g0Var, uu0 uu0Var, xm0 xm0Var, mk1 mk1Var, String str, String str2, int i) {
        this.f8419b.b(g0Var, uu0Var, xm0Var, mk1Var, str, str2, i);
    }

    @Override // c.d.b.a.e.a.so
    public final void b0(int i) {
        jo joVar = this.f8420c;
        Objects.requireNonNull(joVar);
        b.v.c.e("setPlayerBackgroundColor must be called from the UI thread.");
        io ioVar = joVar.f5457d;
        if (ioVar != null) {
            ioVar.f5236c.setBackgroundColor(i);
        }
    }

    @Override // c.d.b.a.e.a.fa
    public final void c(String str, Map<String, ?> map) {
        this.f8419b.c(str, map);
    }

    @Override // c.d.b.a.e.a.ir
    public final WebView c0() {
        return (WebView) this.f8419b;
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean canGoBack() {
        return this.f8419b.canGoBack();
    }

    @Override // c.d.b.a.e.a.so
    public final jo d() {
        return this.f8420c;
    }

    @Override // c.d.b.a.e.a.so
    public final int d0() {
        return this.f8419b.d0();
    }

    @Override // c.d.b.a.e.a.ir
    public final void destroy() {
        final c.d.b.a.c.a aVarI0 = I0();
        if (aVarI0 == null) {
            this.f8419b.destroy();
            return;
        }
        op1 op1Var = c.d.b.a.a.v.b.g1.i;
        op1Var.post(new Runnable(aVarI0) { // from class: c.d.b.a.e.a.vr

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final c.d.b.a.c.a f8008b;

            {
                this.f8008b = aVarI0;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c.d.b.a.a.v.u.B.v.D(this.f8008b);
            }
        });
        final ir irVar = this.f8419b;
        irVar.getClass();
        op1Var.postDelayed(new Runnable(irVar) { // from class: c.d.b.a.e.a.wr

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ir f8225b;

            {
                this.f8225b = irVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f8225b.destroy();
            }
        }, ((Integer) ct2.j.f.a(w2.P2)).intValue());
    }

    @Override // c.d.b.a.a.v.n
    public final void e() {
        this.f8419b.e();
    }

    @Override // c.d.b.a.e.a.ir
    public final void e0() {
        TextView textView = new TextView(getContext());
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        textView.setText(c.d.b.a.a.v.b.g1.a());
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final es f() {
        return this.f8419b.f();
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean f0() {
        return this.f8419b.f0();
    }

    @Override // c.d.b.a.e.a.qa
    public final void g(String str) {
        ((bs) this.f8419b).Q0(str);
    }

    @Override // c.d.b.a.e.a.ir
    public final Context g0() {
        return this.f8419b.g0();
    }

    @Override // c.d.b.a.e.a.ir
    public final void goBack() {
        this.f8419b.goBack();
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.ks, c.d.b.a.e.a.so
    public final Activity h() {
        return this.f8419b.h();
    }

    @Override // c.d.b.a.e.a.fa
    public final void h0(String str, JSONObject jSONObject) {
        this.f8419b.h0(str, jSONObject);
    }

    @Override // c.d.b.a.e.a.so
    public final g3 i() {
        return this.f8419b.i();
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean i0() {
        return this.f8419b.i0();
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final c.d.b.a.a.v.c j() {
        return this.f8419b.j();
    }

    @Override // c.d.b.a.e.a.ir
    public final void j0() {
        this.f8419b.j0();
    }

    @Override // c.d.b.a.e.a.so
    public final void k() {
        this.f8419b.k();
    }

    @Override // c.d.b.a.e.a.ir
    public final void k0() {
        this.f8419b.k0();
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final h3 l() {
        return this.f8419b.l();
    }

    @Override // c.d.b.a.e.a.ir
    public final sm2 l0() {
        return this.f8419b.l0();
    }

    @Override // c.d.b.a.e.a.ir
    public final void loadData(String str, String str2, String str3) {
        this.f8419b.loadData(str, "text/html", "UTF-8");
    }

    @Override // c.d.b.a.e.a.ir
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f8419b.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
    }

    @Override // c.d.b.a.e.a.ir
    public final void loadUrl(String str) {
        this.f8419b.loadUrl(str);
    }

    @Override // c.d.b.a.e.a.so
    public final String m() {
        return this.f8419b.m();
    }

    @Override // c.d.b.a.e.a.ir
    public final void m0(String str, ma<f8<? super ir>> maVar) {
        this.f8419b.m0(str, maVar);
    }

    @Override // c.d.b.a.e.a.so
    public final int n() {
        return this.f8419b.n();
    }

    @Override // c.d.b.a.e.a.ir
    public final void n0(boolean z) {
        this.f8419b.n0(z);
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.qs, c.d.b.a.e.a.so
    public final tm o() {
        return this.f8419b.o();
    }

    @Override // c.d.b.a.e.a.ir
    public final void o0(c.d.b.a.a.v.a.o oVar) {
        this.f8419b.o0(oVar);
    }

    @Override // c.d.b.a.e.a.ir
    public final void onPause() {
        ao aoVar;
        jo joVar = this.f8420c;
        Objects.requireNonNull(joVar);
        b.v.c.e("onPause must be called from the UI thread.");
        io ioVar = joVar.f5457d;
        if (ioVar != null && (aoVar = ioVar.g) != null) {
            aoVar.k();
        }
        this.f8419b.onPause();
    }

    @Override // c.d.b.a.e.a.ir
    public final void onResume() {
        this.f8419b.onResume();
    }

    @Override // c.d.b.a.e.a.so
    public final String p() {
        return this.f8419b.p();
    }

    @Override // c.d.b.a.e.a.ir
    public final void p0(boolean z) {
        this.f8419b.p0(z);
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final ws q() {
        return this.f8419b.q();
    }

    @Override // c.d.b.a.e.a.ir
    public final void q0() {
        this.f8419b.q0();
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.fs
    public final zf1 r() {
        return this.f8419b.r();
    }

    @Override // c.d.b.a.e.a.so
    public final void r0(int i) {
        this.f8419b.r0(i);
    }

    @Override // c.d.b.a.e.a.so
    public final int s() {
        return ((Boolean) ct2.j.f.a(w2.R1)).booleanValue() ? this.f8419b.getMeasuredHeight() : getMeasuredHeight();
    }

    @Override // c.d.b.a.e.a.ir
    public final void s0(boolean z) {
        this.f8419b.s0(z);
    }

    @Override // android.view.View, c.d.b.a.e.a.ir
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8419b.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, c.d.b.a.e.a.ir
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f8419b.setOnTouchListener(onTouchListener);
    }

    @Override // c.d.b.a.e.a.ir
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f8419b.setWebChromeClient(webChromeClient);
    }

    @Override // c.d.b.a.e.a.ir
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.f8419b.setWebViewClient(webViewClient);
    }

    @Override // c.d.b.a.e.a.qa
    public final void t(String str, JSONObject jSONObject) {
        ((bs) this.f8419b).K(str, jSONObject.toString());
    }

    @Override // c.d.b.a.e.a.ir
    public final void t0(c.d.b.a.a.v.a.o oVar) {
        this.f8419b.t0(oVar);
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final void u(String str, qq qqVar) {
        this.f8419b.u(str, qqVar);
    }

    @Override // c.d.b.a.e.a.ir
    public final void u0() {
        jo joVar = this.f8420c;
        Objects.requireNonNull(joVar);
        b.v.c.e("onDestroy must be called from the UI thread.");
        io ioVar = joVar.f5457d;
        if (ioVar != null) {
            ioVar.f5238e.a();
            ao aoVar = ioVar.g;
            if (aoVar != null) {
                aoVar.i();
            }
            ioVar.d();
            joVar.f5456c.removeView(joVar.f5457d);
            joVar.f5457d = null;
        }
        this.f8419b.u0();
    }

    @Override // c.d.b.a.e.a.so
    public final int v() {
        return ((Boolean) ct2.j.f.a(w2.R1)).booleanValue() ? this.f8419b.getMeasuredWidth() : getMeasuredWidth();
    }

    @Override // c.d.b.a.e.a.ir
    public final String v0() {
        return this.f8419b.v0();
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final void w(es esVar) {
        this.f8419b.w(esVar);
    }

    @Override // c.d.b.a.e.a.ir
    public final void w0(boolean z) {
        this.f8419b.w0(z);
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.zq
    public final wf1 x() {
        return this.f8419b.x();
    }

    @Override // c.d.b.a.e.a.so
    public final void y(int i) {
        this.f8419b.y(i);
    }

    @Override // c.d.b.a.e.a.ir
    public final void y0(Context context) {
        this.f8419b.y0(context);
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        ir irVar = this.f8419b;
        if (irVar != null) {
            irVar.z();
        }
    }

    @Override // c.d.b.a.e.a.ns
    public final void z0(c.d.b.a.a.v.a.f fVar) {
        this.f8419b.z0(fVar);
    }
}
