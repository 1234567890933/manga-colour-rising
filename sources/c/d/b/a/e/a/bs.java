package c.d.b.a.e.a;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class bs extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, ir {
    public static final /* synthetic */ int b0 = 0;

    @GuardedBy("this")
    public boolean A;

    @GuardedBy("this")
    public boolean B;

    @GuardedBy("this")
    public z4 C;

    @GuardedBy("this")
    public x4 D;

    @GuardedBy("this")
    public sm2 E;

    @GuardedBy("this")
    public int F;

    @GuardedBy("this")
    public int G;
    public g3 H;
    public final g3 I;
    public g3 J;
    public final h3 K;
    public int L;
    public int M;
    public int N;

    @GuardedBy("this")
    public c.d.b.a.a.v.a.o O;

    @GuardedBy("this")
    public boolean P;
    public final c.d.b.a.a.v.b.s0 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public Map<String, qq> V;
    public final WindowManager W;
    public final yn2 a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final vs f3784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ga2 f3785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r3 f3786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final tm f3787e;
    public final c.d.b.a.a.v.n f;
    public final c.d.b.a.a.v.c g;
    public final DisplayMetrics h;
    public final float i;
    public wf1 j;
    public zf1 k;
    public boolean l;
    public boolean m;
    public pr n;

    @GuardedBy("this")
    public c.d.b.a.a.v.a.o o;

    @GuardedBy("this")
    public c.d.b.a.c.a p;

    @GuardedBy("this")
    public ws q;

    @GuardedBy("this")
    public final String r;

    @GuardedBy("this")
    public boolean s;

    @GuardedBy("this")
    public boolean t;

    @GuardedBy("this")
    public boolean u;

    @GuardedBy("this")
    public boolean v;

    @GuardedBy("this")
    public Boolean w;

    @GuardedBy("this")
    public boolean x;

    @GuardedBy("this")
    public final String y;

    @GuardedBy("this")
    public es z;

    public bs(vs vsVar, ws wsVar, String str, boolean z, ga2 ga2Var, r3 r3Var, tm tmVar, c.d.b.a.a.v.n nVar, c.d.b.a.a.v.c cVar, yn2 yn2Var, wf1 wf1Var, zf1 zf1Var) {
        zf1 zf1Var2;
        String str2;
        super(vsVar);
        this.l = false;
        this.m = false;
        this.x = true;
        this.y = "";
        this.R = -1;
        this.S = -1;
        this.T = -1;
        this.U = -1;
        this.f3784b = vsVar;
        this.q = wsVar;
        this.r = str;
        this.u = z;
        this.f3785c = ga2Var;
        this.f3786d = r3Var;
        this.f3787e = tmVar;
        this.f = nVar;
        this.g = cVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.W = windowManager;
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        DisplayMetrics displayMetricsK = c.d.b.a.a.v.b.g1.K(windowManager);
        this.h = displayMetricsK;
        this.i = displayMetricsK.density;
        this.a0 = yn2Var;
        this.j = wf1Var;
        this.k = zf1Var;
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException e2) {
            b.v.c.p1("Unable to enable Javascript.", e2);
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMixedContentMode(2);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        settings.setUserAgentString(uVar.f3184c.B(vsVar, tmVar.f7519b));
        uVar.f3186e.a(getContext(), settings);
        setDownloadListener(this);
        U0();
        addJavascriptInterface(new js(this, new gs(this)), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        this.Q = new c.d.b.a.a.v.b.s0(this.f3784b.f8015a, this, this);
        Y0();
        j3 j3Var = new j3(true, this.r);
        h3 h3Var = new h3(j3Var);
        this.K = h3Var;
        synchronized (j3Var.f5309c) {
        }
        if (((Boolean) ct2.j.f.a(w2.d1)).booleanValue() && (zf1Var2 = this.k) != null && (str2 = zf1Var2.f8746b) != null) {
            h3Var.f4914b.c("gqi", str2);
        }
        g3 g3VarD = j3.d();
        this.I = g3VarD;
        h3Var.f4913a.put("native:view_create", g3VarD);
        this.J = null;
        this.H = null;
        uVar.f3186e.c(vsVar);
        uVar.g.i.incrementAndGet();
    }

    @Override // c.d.b.a.e.a.so
    public final synchronized qq A(String str) {
        Map<String, qq> map = this.V;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // c.d.b.a.e.a.ir
    public final void A0(String str, f8<? super ir> f8Var) {
        pr prVar = this.n;
        if (prVar != null) {
            synchronized (prVar.f6748e) {
                List<f8<? super ir>> list = prVar.f6747d.get(str);
                if (list != null) {
                    list.remove(f8Var);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized c.d.b.a.a.v.a.o B() {
        return this.o;
    }

    @Override // c.d.b.a.e.a.ir
    public final void B0(wf1 wf1Var, zf1 zf1Var) {
        this.j = wf1Var;
        this.k = zf1Var;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized boolean C() {
        return this.F > 0;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void C0(boolean z) {
        boolean z2 = this.u;
        this.u = z;
        U0();
        if (z != z2) {
            if (!((Boolean) ct2.j.f.a(w2.I)).booleanValue() || !this.q.d()) {
                try {
                    h0("onStateChanged", new JSONObject().put("state", true != z ? "default" : "expanded"));
                } catch (JSONException e2) {
                    b.v.c.p1("Error occurred while dispatching state change.", e2);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.ps
    public final ga2 D() {
        return this.f3785c;
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean D0(final boolean z, final int i) {
        destroy();
        this.a0.b(new xn2(z, i) { // from class: c.d.b.a.e.a.yr

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final boolean f8616a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f8617b;

            {
                this.f8616a = z;
                this.f8617b = i;
            }

            /*  JADX ERROR: Type inference failed with stack overflow
                jadx.core.utils.exceptions.JadxOverflowException
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                */
            @Override // c.d.b.a.e.a.xn2
            public final void a(c.d.b.a.e.a.lp2 r6) {
                /*
                    r5 = this;
                    boolean r0 = r5.f8616a
                    int r1 = r5.f8617b
                    int r2 = c.d.b.a.e.a.bs.b0
                    c.d.b.a.e.a.rr2 r2 = c.d.b.a.e.a.sr2.w()
                    MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r2.f7626c
                    c.d.b.a.e.a.sr2 r3 = (c.d.b.a.e.a.sr2) r3
                    boolean r3 = r3.v()
                    r4 = 0
                    if (r3 == r0) goto L25
                    boolean r3 = r2.f7627d
                    if (r3 == 0) goto L1e
                    r2.g()
                    r2.f7627d = r4
                L1e:
                    MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r2.f7626c
                    c.d.b.a.e.a.sr2 r3 = (c.d.b.a.e.a.sr2) r3
                    c.d.b.a.e.a.sr2.y(r3, r0)
                L25:
                    boolean r0 = r2.f7627d
                    if (r0 == 0) goto L2e
                    r2.g()
                    r2.f7627d = r4
                L2e:
                    MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r2.f7626c
                    c.d.b.a.e.a.sr2 r0 = (c.d.b.a.e.a.sr2) r0
                    c.d.b.a.e.a.sr2.z(r0, r1)
                    c.d.b.a.e.a.x42 r0 = r2.i()
                    c.d.b.a.e.a.sr2 r0 = (c.d.b.a.e.a.sr2) r0
                    boolean r1 = r6.f7627d
                    if (r1 == 0) goto L44
                    r6.g()
                    r6.f7627d = r4
                L44:
                    MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r6 = r6.f7626c
                    c.d.b.a.e.a.np2 r6 = (c.d.b.a.e.a.np2) r6
                    c.d.b.a.e.a.np2.H(r6, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.yr.a(c.d.b.a.e.a.lp2):void");
            }
        });
        this.a0.a(zn2.ANDROID_WEBVIEW_CRASH);
        return true;
    }

    @Override // c.d.b.a.e.a.ir
    public final void E() {
        if (this.J == null) {
            j3 j3Var = this.K.f4914b;
            g3 g3VarD = j3.d();
            this.J = g3VarD;
            this.K.f4913a.put("native:view_load", g3VarD);
        }
    }

    @Override // c.d.b.a.e.a.ns
    public final void E0(boolean z, int i, String str) {
        pr prVar = this.n;
        boolean zM = prVar.f6745b.M();
        tr2 tr2Var = (!zM || prVar.f6745b.q().d()) ? prVar.f : null;
        or orVar = zM ? null : new or(prVar.f6745b, prVar.g);
        j7 j7Var = prVar.j;
        l7 l7Var = prVar.k;
        c.d.b.a.a.v.a.y yVar = prVar.q;
        ir irVar = prVar.f6745b;
        prVar.t(new AdOverlayInfoParcel(tr2Var, orVar, j7Var, l7Var, yVar, irVar, z, i, str, irVar.o()));
    }

    @Override // c.d.b.a.e.a.ir
    public final void F() {
        if (this.H == null) {
            b.v.c.A0(this.K.f4914b, this.I, "aes2");
            j3 j3Var = this.K.f4914b;
            g3 g3VarD = j3.d();
            this.H = g3VarD;
            this.K.f4913a.put("native:view_show", g3VarD);
        }
        HashMap map = new HashMap(1);
        map.put("version", this.f3787e.f7519b);
        c("onshow", map);
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized boolean F0() {
        return this.x;
    }

    @Override // c.d.b.a.e.a.ir
    public final void G(String str, f8<? super ir> f8Var) {
        pr prVar = this.n;
        if (prVar != null) {
            prVar.v(str, f8Var);
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void G0(String str, String str2, String str3) {
        String str4;
        if (f0()) {
            b.v.c.t1("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        String[] strArr = new String[1];
        String str5 = (String) ct2.j.f.a(w2.H);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", str5);
            jSONObject.put("sdk", "Google Mobile Ads");
            jSONObject.put("sdkVersion", "12.4.51-000");
            str4 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
        } catch (JSONException e2) {
            b.v.c.w1("Unable to build MRAID_ENV", e2);
            str4 = null;
        }
        strArr[0] = str4;
        super.loadDataWithBaseURL(str, os.a(str2, strArr), "text/html", "UTF-8", null);
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void H(c.d.b.a.c.a aVar) {
        this.p = aVar;
    }

    @Override // c.d.b.a.e.a.ir
    public final void H0() {
        setBackgroundColor(0);
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void I(x4 x4Var) {
        this.D = x4Var;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized c.d.b.a.c.a I0() {
        return this.p;
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.rs
    public final View J() {
        return this;
    }

    @Override // c.d.b.a.e.a.ir
    public final void J0(int i) {
        if (i == 0) {
            b.v.c.A0(this.K.f4914b, this.I, "aebb2");
        }
        b.v.c.A0(this.K.f4914b, this.I, "aeh2");
        this.K.f4914b.c("close_type", String.valueOf(i));
        HashMap map = new HashMap(2);
        map.put("closetype", String.valueOf(i));
        map.put("version", this.f3787e.f7519b);
        c("onhide", map);
    }

    @Override // c.d.b.a.e.a.qa
    public final void K(String str, String str2) {
        Q0(c.a.a.a.a.h(new StringBuilder(str.length() + 3 + String.valueOf(str2).length()), str, "(", str2, ");"));
    }

    @Override // c.d.b.a.e.a.so
    public final void K0(boolean z, long j) {
        HashMap map = new HashMap(2);
        map.put("success", true != z ? "0" : "1");
        map.put("duration", Long.toString(j));
        c("onCacheAccessComplete", map);
    }

    @Override // c.d.b.a.e.a.ir
    public final boolean L() {
        return false;
    }

    @Override // c.d.b.a.e.a.ir
    public final /* bridge */ /* synthetic */ us L0() {
        return this.n;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized boolean M() {
        return this.u;
    }

    @Override // c.d.b.a.e.a.so
    public final void N(boolean z) {
        this.n.l = false;
    }

    @Override // c.d.b.a.e.a.ns
    public final void N0(boolean z, int i) {
        pr prVar = this.n;
        tr2 tr2Var = (!prVar.f6745b.M() || prVar.f6745b.q().d()) ? prVar.f : null;
        c.d.b.a.a.v.a.r rVar = prVar.g;
        c.d.b.a.a.v.a.y yVar = prVar.q;
        ir irVar = prVar.f6745b;
        prVar.t(new AdOverlayInfoParcel(tr2Var, rVar, yVar, irVar, z, i, irVar.o()));
    }

    @Override // c.d.b.a.e.a.so
    public final int O() {
        return this.N;
    }

    public final boolean O0() {
        int i;
        int i2;
        if (!this.n.k() && !this.n.m()) {
            return false;
        }
        ct2 ct2Var = ct2.j;
        im imVar = ct2Var.f3976a;
        DisplayMetrics displayMetrics = this.h;
        int iRound = Math.round(displayMetrics.widthPixels / displayMetrics.density);
        im imVar2 = ct2Var.f3976a;
        DisplayMetrics displayMetrics2 = this.h;
        int iRound2 = Math.round(displayMetrics2.heightPixels / displayMetrics2.density);
        Activity activity = this.f3784b.f8015a;
        if (activity == null || activity.getWindow() == null) {
            i = iRound;
            i2 = iRound2;
        } else {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            int[] iArrO = c.d.b.a.a.v.b.g1.o(activity);
            im imVar3 = ct2Var.f3976a;
            i = im.i(this.h, iArrO[0]);
            im imVar4 = ct2Var.f3976a;
            i2 = im.i(this.h, iArrO[1]);
        }
        int i3 = this.S;
        if (i3 == iRound && this.R == iRound2 && this.T == i && this.U == i2) {
            return false;
        }
        boolean z = (i3 == iRound && this.R == iRound2) ? false : true;
        this.S = iRound;
        this.R = iRound2;
        this.T = i;
        this.U = i2;
        try {
            h0("onScreenInfoChanged", new JSONObject().put("width", iRound).put("height", iRound2).put("maxSizeWidth", i).put("maxSizeHeight", i2).put("density", this.h.density).put("rotation", this.W.getDefaultDisplay().getRotation()));
        } catch (JSONException e2) {
            b.v.c.p1("Error occurred while obtaining screen information.", e2);
        }
        return z;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void P(z4 z4Var) {
        this.C = z4Var;
    }

    public final synchronized void P0(String str) {
        if (f0()) {
            b.v.c.t1("#004 The webview is destroyed. Ignoring action.");
        } else {
            loadUrl(str);
        }
    }

    @Override // c.d.b.a.e.a.so
    public final synchronized void Q() {
        x4 x4Var = this.D;
        if (x4Var != null) {
            final fi0 fi0Var = (fi0) x4Var;
            c.d.b.a.a.v.b.g1.i.post(new Runnable(fi0Var) { // from class: c.d.b.a.e.a.di0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final fi0 f4114b;

                {
                    this.f4114b = fi0Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f4114b.b();
                    } catch (RemoteException e2) {
                        b.v.c.z1("#007 Could not call remote method.", e2);
                    }
                }
            });
        }
    }

    public final void Q0(String str) {
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        synchronized (this) {
            bool = this.w;
        }
        if (bool == null) {
            synchronized (this) {
                am amVar = c.d.b.a.a.v.u.B.g;
                synchronized (amVar.f3523a) {
                    bool3 = amVar.h;
                }
                this.w = bool3;
                if (bool3 == null) {
                    try {
                        evaluateJavascript("(function(){})()", null);
                        R0(Boolean.TRUE);
                    } catch (IllegalStateException unused) {
                        R0(Boolean.FALSE);
                    }
                }
            }
        }
        synchronized (this) {
            bool2 = this.w;
        }
        if (!bool2.booleanValue()) {
            String strValueOf = String.valueOf(str);
            P0(strValueOf.length() != 0 ? "javascript:".concat(strValueOf) : new String("javascript:"));
        } else {
            synchronized (this) {
                if (f0()) {
                    b.v.c.t1("#004 The webview is destroyed. Ignoring action.");
                } else {
                    evaluateJavascript(str, null);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.so
    public final void R(int i) {
        this.N = i;
    }

    public final void R0(Boolean bool) {
        synchronized (this) {
            this.w = bool;
        }
        am amVar = c.d.b.a.a.v.u.B.g;
        synchronized (amVar.f3523a) {
            amVar.h = bool;
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final WebViewClient S() {
        return this.n;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void T(int i) {
        c.d.b.a.a.v.a.o oVar = this.o;
        if (oVar != null) {
            oVar.J3(i);
        }
    }

    public final synchronized void T0(String str) {
        try {
            super.loadUrl("about:blank");
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError | UnsatisfiedLinkError e2) {
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "AdWebViewImpl.loadUrlUnsafe");
            b.v.c.w1("Could not call loadUrl. ", e2);
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final void U(boolean z) {
        this.n.y = z;
    }

    public final synchronized void U0() {
        if (!this.u && !this.q.d()) {
            b.v.c.h1("Enabling hardware acceleration on an AdView.");
            V0();
            return;
        }
        b.v.c.h1("Enabling hardware acceleration on an overlay.");
        V0();
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void V(sm2 sm2Var) {
        this.E = sm2Var;
    }

    public final synchronized void V0() {
        if (this.v) {
            setLayerType(0, null);
        }
        this.v = false;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized c.d.b.a.a.v.a.o W() {
        return this.O;
    }

    public final synchronized void W0() {
        if (this.P) {
            return;
        }
        this.P = true;
        c.d.b.a.a.v.u.B.g.i.decrementAndGet();
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized z4 X() {
        return this.C;
    }

    public final synchronized void X0() {
        Map<String, qq> map = this.V;
        if (map != null) {
            Iterator<qq> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().g();
            }
        }
        this.V = null;
    }

    @Override // c.d.b.a.e.a.gl2
    public final void Y(fl2 fl2Var) {
        boolean z;
        synchronized (this) {
            z = fl2Var.j;
            this.A = z;
        }
        Z0(z);
    }

    public final void Y0() {
        h3 h3Var = this.K;
        if (h3Var == null) {
            return;
        }
        j3 j3Var = h3Var.f4914b;
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        if (uVar.g.a() != null) {
            uVar.g.a().f8670a.offer(j3Var);
        }
    }

    @Override // c.d.b.a.e.a.ns
    public final void Z(boolean z, int i, String str, String str2) {
        pr prVar = this.n;
        boolean zM = prVar.f6745b.M();
        tr2 tr2Var = (!zM || prVar.f6745b.q().d()) ? prVar.f : null;
        or orVar = zM ? null : new or(prVar.f6745b, prVar.g);
        j7 j7Var = prVar.j;
        l7 l7Var = prVar.k;
        c.d.b.a.a.v.a.y yVar = prVar.q;
        ir irVar = prVar.f6745b;
        prVar.t(new AdOverlayInfoParcel(tr2Var, orVar, j7Var, l7Var, yVar, irVar, z, i, str, str2, irVar.o()));
    }

    public final void Z0(boolean z) {
        HashMap map = new HashMap();
        map.put("isVisible", true != z ? "0" : "1");
        c("onAdVisibilityChanged", map);
    }

    @Override // c.d.b.a.a.v.n
    public final synchronized void a() {
        c.d.b.a.a.v.n nVar = this.f;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void a0(ws wsVar) {
        this.q = wsVar;
        requestLayout();
    }

    @Override // c.d.b.a.e.a.ns
    public final void b(c.d.b.a.a.v.b.g0 g0Var, uu0 uu0Var, xm0 xm0Var, mk1 mk1Var, String str, String str2, int i) {
        pr prVar = this.n;
        ir irVar = prVar.f6745b;
        prVar.t(new AdOverlayInfoParcel(irVar, irVar.o(), g0Var, uu0Var, xm0Var, mk1Var, str, str2, i));
    }

    @Override // c.d.b.a.e.a.so
    public final void b0(int i) {
    }

    @Override // c.d.b.a.e.a.fa
    public final void c(String str, Map<String, ?> map) {
        try {
            h0(str, c.d.b.a.a.v.u.B.f3184c.C(map));
        } catch (JSONException unused) {
            b.v.c.t1("Could not convert parameters to JSON.");
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final WebView c0() {
        return this;
    }

    @Override // c.d.b.a.e.a.so
    public final jo d() {
        return null;
    }

    @Override // c.d.b.a.e.a.so
    public final int d0() {
        return this.M;
    }

    @Override // android.webkit.WebView, c.d.b.a.e.a.ir
    public final synchronized void destroy() {
        Y0();
        c.d.b.a.a.v.b.s0 s0Var = this.Q;
        s0Var.f3122e = false;
        s0Var.b();
        c.d.b.a.a.v.a.o oVar = this.o;
        if (oVar != null) {
            oVar.a();
            this.o.l();
            this.o = null;
        }
        this.p = null;
        this.n.y();
        this.E = null;
        if (this.t) {
            return;
        }
        jq jqVar = c.d.b.a.a.v.u.B.z;
        jq.g(this);
        X0();
        this.t = true;
        b.v.c.w0("Initiating WebView self destruct sequence in 3...");
        b.v.c.w0("Loading blank page in WebView, 2...");
        T0("about:blank");
    }

    @Override // c.d.b.a.a.v.n
    public final synchronized void e() {
        c.d.b.a.a.v.n nVar = this.f;
        if (nVar != null) {
            nVar.e();
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final void e0() {
        b.v.c.w0("Cannot add text view to inner AdWebView");
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public final synchronized void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!f0()) {
            super.evaluateJavascript(str, valueCallback);
            return;
        }
        b.v.c.z1("#004 The webview is destroyed. Ignoring action.", null);
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final synchronized es f() {
        return this.z;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized boolean f0() {
        return this.t;
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                try {
                    if (!this.t) {
                        this.n.y();
                        jq jqVar = c.d.b.a.a.v.u.B.z;
                        jq.g(this);
                        X0();
                        W0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            super.finalize();
        } catch (Throwable th2) {
            super.finalize();
            throw th2;
        }
    }

    @Override // c.d.b.a.e.a.qa
    public final void g(String str) {
        Q0(str);
    }

    @Override // c.d.b.a.e.a.ir
    public final Context g0() {
        return this.f3784b.f8017c;
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.ks, c.d.b.a.e.a.so
    public final Activity h() {
        return this.f3784b.f8015a;
    }

    @Override // c.d.b.a.e.a.fa
    public final void h0(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String string = jSONObject.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(string);
        sb.append(");");
        String strValueOf = String.valueOf(sb.toString());
        b.v.c.h1(strValueOf.length() != 0 ? "Dispatching AFMA event: ".concat(strValueOf) : new String("Dispatching AFMA event: "));
        Q0(sb.toString());
    }

    @Override // c.d.b.a.e.a.so
    public final g3 i() {
        return this.I;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized boolean i0() {
        return this.s;
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final c.d.b.a.a.v.c j() {
        return this.g;
    }

    @Override // c.d.b.a.e.a.ir
    public final void j0() {
        b.v.c.A0(this.K.f4914b, this.I, "aeh2");
        HashMap map = new HashMap(1);
        map.put("version", this.f3787e.f7519b);
        c("onhide", map);
    }

    @Override // c.d.b.a.e.a.so
    public final void k() {
        c.d.b.a.a.v.a.o oVarB = B();
        if (oVarB != null) {
            oVarB.m.f3023c = true;
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final void k0() {
        c.d.b.a.a.v.b.s0 s0Var = this.Q;
        s0Var.f3122e = true;
        if (s0Var.f3121d) {
            s0Var.a();
        }
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final h3 l() {
        return this.K;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized sm2 l0() {
        return this.E;
    }

    @Override // android.webkit.WebView, c.d.b.a.e.a.ir
    public final synchronized void loadData(String str, String str2, String str3) {
        if (f0()) {
            b.v.c.t1("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadData(str, str2, str3);
        }
    }

    @Override // android.webkit.WebView, c.d.b.a.e.a.ir
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (f0()) {
            b.v.c.t1("#004 The webview is destroyed. Ignoring action.");
        } else {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    @Override // android.webkit.WebView, c.d.b.a.e.a.ir
    public final synchronized void loadUrl(String str) {
        if (f0()) {
            b.v.c.t1("#004 The webview is destroyed. Ignoring action.");
            return;
        }
        try {
            super.loadUrl(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError e2) {
            am amVar = c.d.b.a.a.v.u.B.g;
            ih.c(amVar.f3527e, amVar.f).a(e2, "AdWebViewImpl.loadUrl");
            b.v.c.w1("Could not call loadUrl. ", e2);
        }
    }

    @Override // c.d.b.a.e.a.so
    public final synchronized String m() {
        return this.y;
    }

    @Override // c.d.b.a.e.a.ir
    public final void m0(String str, ma<f8<? super ir>> maVar) {
        pr prVar = this.n;
        if (prVar != null) {
            synchronized (prVar.f6748e) {
                List<f8<? super ir>> list = prVar.f6747d.get(str);
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (f8<? super ir> f8Var : list) {
                        if ((f8Var instanceof oa) && ((oa) f8Var).f6434a.equals(maVar.f6008a)) {
                            arrayList.add(f8Var);
                        }
                    }
                    list.removeAll(arrayList);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.so
    public final synchronized int n() {
        return this.L;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[Catch: all -> 0x001b, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0007, B:9:0x000d, B:11:0x0014, B:10:0x0010), top: B:19:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0019 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:8:0x000b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:9:0x000d A[Catch: all -> 0x001b, TryCatch #0 {, blocks: (B:5:0x0004, B:6:0x0007, B:9:0x000d, B:11:0x0014, B:10:0x0010), top: B:19:0x0004 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x0019, please report this as an issue */
    @Override // c.d.b.a.e.a.ir
    public final synchronized void n0(boolean z) {
        c.d.b.a.a.v.a.o oVar;
        c.d.b.a.a.v.a.k kVar;
        int i = 0;
        if (!z) {
            oVar = this.o;
            if (oVar != null) {
                if (z) {
                    kVar = oVar.m;
                } else {
                    kVar = oVar.m;
                    i = -16777216;
                }
                kVar.setBackgroundColor(i);
                return;
            }
            return;
        }
        setBackgroundColor(0);
        oVar = this.o;
        if (oVar != null) {
            if (z) {
                kVar = oVar.m;
            } else {
                kVar = oVar.m;
                i = -16777216;
            }
            kVar.setBackgroundColor(i);
            return;
        }
        return;
        throw th;
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.qs, c.d.b.a.e.a.so
    public final tm o() {
        return this.f3787e;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void o0(c.d.b.a.a.v.a.o oVar) {
        this.O = oVar;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = true;
        if (!f0()) {
            c.d.b.a.a.v.b.s0 s0Var = this.Q;
            s0Var.f3121d = true;
            if (s0Var.f3122e) {
                s0Var.a();
            }
        }
        boolean z2 = this.A;
        pr prVar = this.n;
        if (prVar == null || !prVar.m()) {
            z = z2;
        } else {
            if (!this.B) {
                synchronized (this.n.f6748e) {
                }
                synchronized (this.n.f6748e) {
                }
                this.B = true;
            }
            O0();
        }
        Z0(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        pr prVar;
        synchronized (this) {
            if (!f0()) {
                c.d.b.a.a.v.b.s0 s0Var = this.Q;
                s0Var.f3121d = false;
                s0Var.b();
            }
            super.onDetachedFromWindow();
            if (this.B && (prVar = this.n) != null && prVar.m() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                synchronized (this.n.f6748e) {
                }
                synchronized (this.n.f6748e) {
                }
                this.B = false;
            }
        }
        Z0(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            c.d.b.a.a.v.b.g1.k(getContext(), intent);
        } catch (ActivityNotFoundException unused) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51 + String.valueOf(str4).length());
            sb.append("Couldn't find an Activity to view url/mimetype: ");
            sb.append(str);
            sb.append(" / ");
            sb.append(str4);
            b.v.c.h1(sb.toString());
        }
    }

    @Override // android.webkit.WebView, android.view.View
    @TargetApi(21)
    public final void onDraw(Canvas canvas) {
        if (f0()) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue > 0.0f && !canScrollVertically(-1)) {
                return false;
            }
            if (axisValue < 0.0f && !canScrollVertically(1)) {
                return false;
            }
            if (axisValue2 > 0.0f && !canScrollHorizontally(-1)) {
                return false;
            }
            if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean zO0 = O0();
        c.d.b.a.a.v.a.o oVarB = B();
        if (oVarB != null && zO0 && oVarB.n) {
            oVarB.n = false;
            oVarB.f3033e.F();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0084 A[Catch: all -> 0x01e5, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x000d, B:10:0x0013, B:12:0x0017, B:23:0x002d, B:31:0x003a, B:33:0x004c, B:36:0x0051, B:38:0x0058, B:42:0x0062, B:45:0x0067, B:48:0x0079, B:54:0x008a, B:52:0x0084, B:62:0x009f, B:64:0x00b1, B:66:0x00bc, B:67:0x00bf, B:69:0x00d1, B:71:0x00d9, B:70:0x00d5, B:74:0x00de, B:77:0x00e3, B:79:0x00e9, B:82:0x00f4, B:91:0x0118, B:93:0x011e, B:98:0x0126, B:100:0x0138, B:102:0x0146, B:111:0x015b, B:113:0x01a8, B:114:0x01ab, B:116:0x01b2, B:121:0x01bf, B:123:0x01c5, B:124:0x01c8, B:126:0x01cc, B:127:0x01d5, B:130:0x01e0), top: B:136:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final synchronized void onMeasure(int i, int i2) {
        int i3 = 0;
        if (f0()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.u) {
            ws wsVar = this.q;
            int i4 = wsVar.f8226a;
            if (!(i4 == 0)) {
                if (i4 == 5) {
                    super.onMeasure(i, i2);
                    return;
                }
                if (i4 == 4) {
                    if (((Boolean) ct2.j.f.a(w2.Q1)).booleanValue()) {
                        super.onMeasure(i, i2);
                        return;
                    }
                    es esVarF = f();
                    float fM = esVarF != null ? esVarF.m() : 0.0f;
                    if (fM == 0.0f) {
                        super.onMeasure(i, i2);
                        return;
                    }
                    int size = View.MeasureSpec.getSize(i);
                    int size2 = View.MeasureSpec.getSize(i2);
                    int i5 = (int) (size2 * fM);
                    int i6 = (int) (size / fM);
                    if (size2 != 0) {
                        if (size == 0) {
                            i3 = size;
                        } else if (i5 != 0) {
                            i6 = (int) (i5 / fM);
                            i3 = i5;
                        }
                    } else if (i6 != 0) {
                        i5 = (int) (i6 * fM);
                        i3 = size;
                        size2 = i6;
                    } else {
                        size2 = 0;
                        if (size == 0) {
                            i3 = size;
                        } else if (i5 != 0) {
                            i6 = (int) (i5 / fM);
                            i3 = i5;
                        }
                    }
                    setMeasuredDimension(Math.min(i5, i3), Math.min(i6, size2));
                    return;
                }
                if (i4 == 2) {
                    if (((Boolean) ct2.j.f.a(w2.T1)).booleanValue()) {
                        super.onMeasure(i, i2);
                        return;
                    }
                    zr zrVar = new zr(this);
                    pr prVar = this.n;
                    if (prVar != null) {
                        prVar.v("/contentHeight", zrVar);
                    }
                    Q0("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                    float f = this.h.density;
                    int size3 = View.MeasureSpec.getSize(i);
                    int i7 = this.G;
                    setMeasuredDimension(size3, i7 != -1 ? (int) (i7 * f) : View.MeasureSpec.getSize(i2));
                    return;
                }
                if (wsVar.d()) {
                    DisplayMetrics displayMetrics = this.h;
                    setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                    return;
                }
                int mode = View.MeasureSpec.getMode(i);
                int size4 = View.MeasureSpec.getSize(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                int size5 = View.MeasureSpec.getSize(i2);
                int i8 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size4 : Integer.MAX_VALUE;
                int i9 = (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) ? size5 : Integer.MAX_VALUE;
                ws wsVar2 = this.q;
                boolean z = wsVar2.f8228c > i8 || wsVar2.f8227b > i9;
                if (((Boolean) ct2.j.f.a(w2.Z2)).booleanValue()) {
                    ws wsVar3 = this.q;
                    int i10 = wsVar3.f8228c;
                    float f2 = this.i;
                    boolean z2 = ((float) i10) / f2 <= ((float) i8) / f2 && ((float) wsVar3.f8227b) / f2 <= ((float) i9) / f2;
                    if (true == z) {
                        z = z2;
                    }
                }
                if (!z) {
                    if (getVisibility() != 8) {
                        setVisibility(0);
                    }
                    if (!this.m) {
                        this.a0.a(zn2.BANNER_SIZE_VALID);
                        this.m = true;
                    }
                    ws wsVar4 = this.q;
                    setMeasuredDimension(wsVar4.f8228c, wsVar4.f8227b);
                    return;
                }
                ws wsVar5 = this.q;
                int i11 = wsVar5.f8228c;
                float f3 = this.i;
                int i12 = wsVar5.f8227b;
                StringBuilder sb = new StringBuilder(103);
                sb.append("Not enough space to show ad. Needs ");
                sb.append((int) (i11 / f3));
                sb.append("x");
                sb.append((int) (i12 / f3));
                sb.append(" dp, but only has ");
                sb.append((int) (size4 / f3));
                sb.append("x");
                sb.append((int) (size5 / f3));
                sb.append(" dp.");
                b.v.c.t1(sb.toString());
                if (getVisibility() != 8) {
                    setVisibility(4);
                }
                setMeasuredDimension(0, 0);
                if (this.l) {
                    return;
                }
                this.a0.a(zn2.BANNER_SIZE_INVALID);
                this.l = true;
                return;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.webkit.WebView, c.d.b.a.e.a.ir
    public final void onPause() {
        if (f0()) {
            return;
        }
        try {
            super.onPause();
        } catch (Exception e2) {
            b.v.c.p1("Could not pause webview.", e2);
        }
    }

    @Override // android.webkit.WebView, c.d.b.a.e.a.ir
    public final void onResume() {
        if (f0()) {
            return;
        }
        try {
            super.onResume();
        } catch (Exception e2) {
            b.v.c.p1("Could not resume webview.", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0022  */
    /* JADX WARN: Code duplicated, block: B:23:0x0026  */
    /* JADX WARN: Code duplicated, block: B:26:0x002f  */
    /* JADX WARN: Code duplicated, block: B:32:0x004c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0052  */
    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ga2 ga2Var;
        r3 r3Var;
        boolean z;
        if (this.n.m()) {
            pr prVar = this.n;
            synchronized (prVar.f6748e) {
                z = prVar.p;
            }
            if (z) {
                ga2Var = this.f3785c;
                if (ga2Var != null) {
                    ga2Var.f4733b.g(motionEvent);
                }
                r3Var = this.f3786d;
                if (r3Var != null) {
                    if (motionEvent.getAction() != 1 && motionEvent.getEventTime() > r3Var.f7000a.getEventTime()) {
                        r3Var.f7000a = MotionEvent.obtain(motionEvent);
                    } else if (motionEvent.getAction() == 0 && motionEvent.getEventTime() > r3Var.f7001b.getEventTime()) {
                        r3Var.f7001b = MotionEvent.obtain(motionEvent);
                    }
                }
            } else {
                synchronized (this) {
                    z4 z4Var = this.C;
                    if (z4Var != null) {
                        z4Var.a(motionEvent);
                    }
                }
            }
        } else {
            ga2Var = this.f3785c;
            if (ga2Var != null) {
                ga2Var.f4733b.g(motionEvent);
            }
            r3Var = this.f3786d;
            if (r3Var != null) {
                if (motionEvent.getAction() != 1) {
                    if (motionEvent.getAction() == 0) {
                        r3Var.f7001b = MotionEvent.obtain(motionEvent);
                    }
                } else if (motionEvent.getAction() == 0) {
                    r3Var.f7001b = MotionEvent.obtain(motionEvent);
                }
            }
        }
        if (f0()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // c.d.b.a.e.a.so
    public final synchronized String p() {
        zf1 zf1Var = this.k;
        if (zf1Var == null) {
            return null;
        }
        return zf1Var.f8746b;
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void p0(boolean z) {
        c.d.b.a.a.v.a.o oVar = this.o;
        if (oVar != null) {
            oVar.I3(this.n.k(), z);
        } else {
            this.s = z;
        }
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final synchronized ws q() {
        return this.q;
    }

    @Override // c.d.b.a.e.a.ir
    public final void q0() {
        HashMap map = new HashMap(3);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        map.put("app_muted", String.valueOf(uVar.h.b()));
        map.put("app_volume", String.valueOf(uVar.h.a()));
        map.put("device_volume", String.valueOf(c.d.b.a.a.v.b.e.c(getContext())));
        c("volume", map);
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.fs
    public final zf1 r() {
        return this.k;
    }

    @Override // c.d.b.a.e.a.so
    public final synchronized void r0(int i) {
        this.L = i;
    }

    @Override // c.d.b.a.e.a.so
    public final int s() {
        return getMeasuredHeight();
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void s0(boolean z) {
        this.x = z;
    }

    @Override // android.view.View, c.d.b.a.e.a.ir
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        new WeakReference(onClickListener);
        super.setOnClickListener(onClickListener);
    }

    @Override // android.webkit.WebView, c.d.b.a.e.a.ir
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof pr) {
            this.n = (pr) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (f0()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception e2) {
            b.v.c.p1("Could not stop loading webview.", e2);
        }
    }

    @Override // c.d.b.a.e.a.qa
    public final void t(String str, JSONObject jSONObject) {
        K(str, jSONObject.toString());
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void t0(c.d.b.a.a.v.a.o oVar) {
        this.o = oVar;
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final synchronized void u(String str, qq qqVar) {
        if (this.V == null) {
            this.V = new HashMap();
        }
        this.V.put(str, qqVar);
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void u0() {
        b.v.c.w0("Destroying WebView!");
        W0();
        c.d.b.a.a.v.b.g1.i.post(new as(this));
    }

    @Override // c.d.b.a.e.a.so
    public final int v() {
        return getMeasuredWidth();
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized String v0() {
        return this.r;
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.so
    public final synchronized void w(es esVar) {
        if (this.z != null) {
            b.v.c.n1("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.z = esVar;
        }
    }

    @Override // c.d.b.a.e.a.ir
    public final synchronized void w0(boolean z) {
        c.d.b.a.a.v.a.o oVar;
        int i = this.F + (true != z ? -1 : 1);
        this.F = i;
        if (i > 0 || (oVar = this.o) == null) {
            return;
        }
        oVar.F3();
    }

    @Override // c.d.b.a.e.a.ir, c.d.b.a.e.a.zq
    public final wf1 x() {
        return this.j;
    }

    @Override // c.d.b.a.e.a.so
    public final void y(int i) {
        this.M = i;
    }

    @Override // c.d.b.a.e.a.ir
    public final void y0(Context context) {
        this.f3784b.setBaseContext(context);
        this.Q.f3119b = this.f3784b.f8015a;
    }

    @Override // c.d.b.a.e.a.tr2
    public final void z() {
        pr prVar = this.n;
        if (prVar != null) {
            prVar.z();
        }
    }

    @Override // c.d.b.a.e.a.ns
    public final void z0(c.d.b.a.a.v.a.f fVar) {
        this.n.s(fVar);
    }
}
