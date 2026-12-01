package c.d.b.a.e.a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public interface ir extends tr2, zq, fa, fs, ks, qa, gl2, ns, c.d.b.a.a.v.n, ps, qs, so, rs {
    void A0(String str, f8<? super ir> f8Var);

    c.d.b.a.a.v.a.o B();

    void B0(wf1 wf1Var, zf1 zf1Var);

    boolean C();

    void C0(boolean z);

    ga2 D();

    boolean D0(boolean z, int i);

    void E();

    void F();

    boolean F0();

    void G(String str, f8<? super ir> f8Var);

    void G0(String str, String str2, String str3);

    void H(c.d.b.a.c.a aVar);

    void H0();

    void I(x4 x4Var);

    c.d.b.a.c.a I0();

    View J();

    void J0(int i);

    boolean L();

    us L0();

    boolean M();

    void P(z4 z4Var);

    WebViewClient S();

    void T(int i);

    void U(boolean z);

    void V(sm2 sm2Var);

    c.d.b.a.a.v.a.o W();

    z4 X();

    void a0(ws wsVar);

    WebView c0();

    boolean canGoBack();

    void destroy();

    void e0();

    es f();

    boolean f0();

    Context g0();

    @Override // c.d.b.a.e.a.ks, c.d.b.a.e.a.so
    Context getContext();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    void getLocationOnScreen(int[] iArr);

    int getMeasuredHeight();

    int getMeasuredWidth();

    ViewParent getParent();

    int getWidth();

    void goBack();

    Activity h();

    boolean i0();

    c.d.b.a.a.v.c j();

    void j0();

    void k0();

    h3 l();

    sm2 l0();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    void m0(String str, ma<f8<? super ir>> maVar);

    void measure(int i, int i2);

    void n0(boolean z);

    tm o();

    void o0(c.d.b.a.a.v.a.o oVar);

    void onPause();

    void onResume();

    void p0(boolean z);

    ws q();

    void q0();

    zf1 r();

    void s0(boolean z);

    @Override // c.d.b.a.e.a.so
    void setBackgroundColor(int i);

    void setOnClickListener(View.OnClickListener onClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    void t0(c.d.b.a.a.v.a.o oVar);

    void u(String str, qq qqVar);

    void u0();

    String v0();

    void w(es esVar);

    void w0(boolean z);

    wf1 x();

    void y0(Context context);
}
