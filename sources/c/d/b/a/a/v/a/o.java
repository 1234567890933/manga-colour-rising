package c.d.b.a.a.v.a;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import c.d.b.a.a.v.b.g1;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.dv0;
import c.d.b.a.e.a.ir;
import c.d.b.a.e.a.j7;
import c.d.b.a.e.a.l7;
import c.d.b.a.e.a.ng;
import c.d.b.a.e.a.o2;
import c.d.b.a.e.a.op1;
import c.d.b.a.e.a.pr;
import c.d.b.a.e.a.ss;
import c.d.b.a.e.a.tm;
import c.d.b.a.e.a.tr2;
import c.d.b.a.e.a.ur;
import c.d.b.a.e.a.us;
import c.d.b.a.e.a.w2;
import c.d.b.a.e.a.ws;
import c.d.b.a.e.a.yn2;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o extends ng implements b {
    public static final int y = Color.argb(0, 0, 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Activity f3031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AdOverlayInfoParcel f3032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ir f3033e;
    public l f;
    public t g;
    public FrameLayout i;
    public WebChromeClient.CustomViewCallback j;
    public k m;
    public Runnable q;
    public Runnable r;
    public boolean s;
    public boolean t;
    public boolean h = false;
    public boolean k = false;
    public boolean l = false;
    public boolean n = false;
    public int x = 1;
    public final Object o = new Object();
    public final Object p = new Object();
    public boolean u = false;
    public boolean v = false;
    public boolean w = true;

    public o(Activity activity) {
        this.f3031c = activity;
    }

    public final void D3() {
        ir irVar;
        r rVar;
        if (this.v) {
            return;
        }
        this.v = true;
        o2<Boolean> o2Var = w2.D2;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            synchronized (this.p) {
                if (!this.f3033e.C() || this.s) {
                    E3();
                } else {
                    Runnable runnable = new Runnable(this) { // from class: c.d.b.a.a.v.a.i

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final o f3021b;

                        {
                            this.f3021b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3021b.E3();
                        }
                    };
                    this.r = runnable;
                    g1.i.postDelayed(runnable, ((Long) ct2Var.f.a(w2.D0)).longValue());
                }
            }
        } else {
            E3();
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
        if (adOverlayInfoParcel != null && (rVar = adOverlayInfoParcel.f10634d) != null) {
            rVar.f3(this.x);
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f3032d;
        if (adOverlayInfoParcel2 == null || (irVar = adOverlayInfoParcel2.f10635e) == null) {
            return;
        }
        c.d.b.a.c.a aVarI0 = irVar.I0();
        View viewJ = this.f3032d.f10635e.J();
        if (aVarI0 == null || viewJ == null) {
            return;
        }
        c.d.b.a.a.v.u.B.v.g0(aVarI0, viewJ);
    }

    public final void E3() {
        ir irVar = this.f3033e;
        if (irVar == null) {
            return;
        }
        this.m.removeView(irVar.J());
        l lVar = this.f;
        if (lVar != null) {
            this.f3033e.y0(lVar.f3027d);
            this.f3033e.C0(false);
            ViewGroup viewGroup = this.f.f3026c;
            View viewJ = this.f3033e.J();
            l lVar2 = this.f;
            viewGroup.addView(viewJ, lVar2.f3024a, lVar2.f3025b);
            this.f = null;
        } else if (this.f3031c.getApplicationContext() != null) {
            this.f3033e.y0(this.f3031c.getApplicationContext());
        }
        this.f3033e = null;
    }

    public final void F3() {
        if (((Boolean) ct2.j.f.a(w2.D2)).booleanValue()) {
            synchronized (this.p) {
                this.s = true;
                Runnable runnable = this.r;
                if (runnable != null) {
                    op1 op1Var = g1.i;
                    op1Var.removeCallbacks(runnable);
                    op1Var.post(this.r);
                }
            }
            return;
        }
        synchronized (this.o) {
            this.s = true;
            Runnable runnable2 = this.q;
            if (runnable2 != null) {
                op1 op1Var2 = g1.i;
                op1Var2.removeCallbacks(runnable2);
                op1Var2.post(this.q);
            }
        }
    }

    public final void G3(Configuration configuration) {
        c.d.b.a.a.v.l lVar;
        int i;
        c.d.b.a.a.v.l lVar2;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = (adOverlayInfoParcel == null || (lVar2 = adOverlayInfoParcel.p) == null || !lVar2.f3166c) ? false : true;
        boolean zO = c.d.b.a.a.v.u.B.f3186e.o(this.f3031c, configuration);
        if ((!this.l || z3) && !zO) {
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.f3032d;
            if (adOverlayInfoParcel2 != null && (lVar = adOverlayInfoParcel2.p) != null && lVar.h) {
                z2 = true;
            }
        } else {
            z = false;
        }
        Window window = this.f3031c.getWindow();
        if (((Boolean) ct2.j.f.a(w2.G0)).booleanValue()) {
            View decorView = window.getDecorView();
            if (z) {
                i = z2 ? 5894 : 5380;
            } else {
                i = 256;
            }
            decorView.setSystemUiVisibility(i);
            return;
        }
        if (!z) {
            window.addFlags(2048);
            window.clearFlags(1024);
            return;
        }
        window.addFlags(1024);
        window.clearFlags(2048);
        if (z2) {
            window.getDecorView().setSystemUiVisibility(4098);
        }
    }

    @Override // c.d.b.a.e.a.og
    public final void H(c.d.b.a.c.a aVar) {
        G3((Configuration) c.d.b.a.c.b.J1(aVar));
    }

    public final void H3(boolean z) {
        int iIntValue = ((Integer) ct2.j.f.a(w2.H2)).intValue();
        s sVar = new s();
        sVar.f3037d = 50;
        sVar.f3034a = true != z ? 0 : iIntValue;
        sVar.f3035b = true != z ? iIntValue : 0;
        sVar.f3036c = iIntValue;
        this.g = new t(this.f3031c, sVar, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(true != z ? 9 : 11);
        I3(z, this.f3032d.h);
        this.m.addView(this.g, layoutParams);
    }

    public final void I3(boolean z, boolean z2) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        c.d.b.a.a.v.l lVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        c.d.b.a.a.v.l lVar2;
        o2<Boolean> o2Var = w2.E0;
        ct2 ct2Var = ct2.j;
        boolean z3 = true;
        boolean z4 = ((Boolean) ct2Var.f.a(o2Var)).booleanValue() && (adOverlayInfoParcel2 = this.f3032d) != null && (lVar2 = adOverlayInfoParcel2.p) != null && lVar2.i;
        boolean z5 = ((Boolean) ct2Var.f.a(w2.F0)).booleanValue() && (adOverlayInfoParcel = this.f3032d) != null && (lVar = adOverlayInfoParcel.p) != null && lVar.j;
        if (z && z2 && z4 && !z5) {
            ir irVar = this.f3033e;
            try {
                JSONObject jSONObjectPut = new JSONObject().put("message", "Custom close has been disabled for interstitial ads in this ad slot.").put("action", "useCustomClose");
                if (irVar != null) {
                    irVar.h0("onError", jSONObjectPut);
                }
            } catch (JSONException e2) {
                b.v.c.p1("Error occurred while dispatching error event.", e2);
            }
        }
        t tVar = this.g;
        if (tVar != null) {
            if (!z5 && (!z2 || z4)) {
                z3 = false;
            }
            tVar.f3038b.setVisibility(z3 ? 8 : 0);
        }
    }

    public final void J3(int i) {
        int i2 = this.f3031c.getApplicationInfo().targetSdkVersion;
        o2<Integer> o2Var = w2.x3;
        ct2 ct2Var = ct2.j;
        if (i2 >= ((Integer) ct2Var.f.a(o2Var)).intValue()) {
            if (this.f3031c.getApplicationInfo().targetSdkVersion <= ((Integer) ct2Var.f.a(w2.y3)).intValue()) {
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= ((Integer) ct2Var.f.a(w2.z3)).intValue()) {
                    if (i3 <= ((Integer) ct2Var.f.a(w2.A3)).intValue()) {
                        return;
                    }
                }
            }
        }
        try {
            this.f3031c.setRequestedOrientation(i);
        } catch (Throwable th) {
            c.d.b.a.a.v.u.B.g.d(th, "AdOverlay.setRequestedOrientation");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    public final void K3(boolean z) throws j {
        k kVar;
        int i;
        if (!this.t) {
            this.f3031c.requestWindowFeature(1);
        }
        Window window = this.f3031c.getWindow();
        if (window == null) {
            throw new j("Invalid activity, no window available.");
        }
        ir irVar = this.f3032d.f10635e;
        us usVarL0 = irVar != null ? irVar.L0() : null;
        boolean z2 = false;
        boolean z3 = usVarL0 != null && ((pr) usVarL0).k();
        this.n = false;
        if (z3) {
            int i2 = this.f3032d.k;
            if (i2 == 6) {
                if (this.f3031c.getResources().getConfiguration().orientation == 1) {
                    z2 = true;
                }
                this.n = z2;
            } else if (i2 == 7) {
                if (this.f3031c.getResources().getConfiguration().orientation == 2) {
                    z2 = true;
                }
                this.n = z2;
            }
        }
        StringBuilder sb = new StringBuilder(46);
        sb.append("Delay onShow to next orientation change: ");
        sb.append(z2);
        b.v.c.h1(sb.toString());
        J3(this.f3032d.k);
        window.setFlags(16777216, 16777216);
        b.v.c.h1("Hardware acceleration on the AdActivity window enabled.");
        if (this.l) {
            kVar = this.m;
            i = y;
        } else {
            kVar = this.m;
            i = -16777216;
        }
        kVar.setBackgroundColor(i);
        this.f3031c.setContentView(this.m);
        this.t = true;
        if (z) {
            try {
                ur urVar = c.d.b.a.a.v.u.B.f3185d;
                Activity activity = this.f3031c;
                ir irVar2 = this.f3032d.f10635e;
                ws wsVarQ = irVar2 != null ? irVar2.q() : null;
                ir irVar3 = this.f3032d.f10635e;
                String strV0 = irVar3 != null ? irVar3.v0() : null;
                AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
                tm tmVar = adOverlayInfoParcel.n;
                ir irVar4 = adOverlayInfoParcel.f10635e;
                ir irVarA = ur.a(activity, wsVarQ, strV0, true, z3, null, null, tmVar, null, null, irVar4 != null ? irVar4.j() : null, new yn2(), null, null);
                this.f3033e = irVarA;
                us usVarL1 = irVarA.L0();
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f3032d;
                j7 j7Var = adOverlayInfoParcel2.q;
                l7 l7Var = adOverlayInfoParcel2.f;
                y yVar = adOverlayInfoParcel2.j;
                ir irVar5 = adOverlayInfoParcel2.f10635e;
                ((pr) usVarL1).b(null, j7Var, null, l7Var, yVar, true, null, irVar5 != null ? ((pr) irVar5.L0()).s : null, null, null, null, null, null, null, null);
                ((pr) this.f3033e.L0()).h = new ss(this) { // from class: c.d.b.a.a.v.a.g

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final o f3019b;

                    {
                        this.f3019b = this;
                    }

                    @Override // c.d.b.a.e.a.ss
                    public final void a(boolean z4) {
                        ir irVar6 = this.f3019b.f3033e;
                        if (irVar6 != null) {
                            irVar6.F();
                        }
                    }
                };
                AdOverlayInfoParcel adOverlayInfoParcel3 = this.f3032d;
                String str = adOverlayInfoParcel3.m;
                if (str != null) {
                    this.f3033e.loadUrl(str);
                } else {
                    String str2 = adOverlayInfoParcel3.i;
                    if (str2 == null) {
                        throw new j("No URL or HTML to display in ad overlay.");
                    }
                    this.f3033e.loadDataWithBaseURL(adOverlayInfoParcel3.g, str2, "text/html", "UTF-8", null);
                }
                ir irVar6 = this.f3032d.f10635e;
                if (irVar6 != null) {
                    irVar6.o0(this);
                }
            } catch (Exception e2) {
                b.v.c.p1("Error obtaining webview.", e2);
                throw new j("Could not obtain webview for the overlay.");
            }
        } else {
            ir irVar7 = this.f3032d.f10635e;
            this.f3033e = irVar7;
            irVar7.y0(this.f3031c);
        }
        this.f3033e.t0(this);
        ir irVar8 = this.f3032d.f10635e;
        if (irVar8 != null) {
            c.d.b.a.c.a aVarI0 = irVar8.I0();
            k kVar2 = this.m;
            if (aVarI0 != null && kVar2 != null) {
                c.d.b.a.a.v.u.B.v.g0(aVarI0, kVar2);
            }
        }
        if (this.f3032d.l != 5) {
            ViewParent parent = this.f3033e.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this.f3033e.J());
            }
            if (this.l) {
                this.f3033e.H0();
            }
            this.m.addView(this.f3033e.J(), -1, -1);
        }
        if (!z && !this.n) {
            this.f3033e.F();
        }
        AdOverlayInfoParcel adOverlayInfoParcel4 = this.f3032d;
        if (adOverlayInfoParcel4.l == 5) {
            dv0.D3(this.f3031c, this, adOverlayInfoParcel4.v, adOverlayInfoParcel4.s, adOverlayInfoParcel4.t, adOverlayInfoParcel4.u, adOverlayInfoParcel4.r, adOverlayInfoParcel4.w);
            return;
        }
        H3(z3);
        if (this.f3033e.i0()) {
            I3(z3, true);
        }
    }

    public final void L3() {
        if (!this.f3031c.isFinishing() || this.u) {
            return;
        }
        this.u = true;
        ir irVar = this.f3033e;
        if (irVar != null) {
            int i = this.x;
            if (i == 0) {
                throw null;
            }
            irVar.J0(i - 1);
            o2<Boolean> o2Var = w2.D2;
            ct2 ct2Var = ct2.j;
            if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                synchronized (this.o) {
                    try {
                        if (!this.s && this.f3033e.C()) {
                            Runnable runnable = new Runnable(this) { // from class: c.d.b.a.a.v.a.h

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public final o f3020b;

                                {
                                    this.f3020b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f3020b.D3();
                                }
                            };
                            this.q = runnable;
                            g1.i.postDelayed(runnable, ((Long) ct2Var.f.a(w2.D0)).longValue());
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        D3();
    }

    @Override // c.d.b.a.e.a.og
    public final void S1(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.k);
    }

    @Override // c.d.b.a.e.a.og
    public final void Z1(int i, int i2, Intent intent) {
    }

    public final void a() {
        this.x = 3;
        this.f3031c.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
        if (adOverlayInfoParcel == null || adOverlayInfoParcel.l != 5) {
            return;
        }
        this.f3031c.overridePendingTransition(0, 0);
    }

    @Override // c.d.b.a.e.a.og
    public void a3(Bundle bundle) {
        tr2 tr2Var;
        this.f3031c.requestWindowFeature(1);
        this.k = bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false);
        try {
            AdOverlayInfoParcel adOverlayInfoParcelT = AdOverlayInfoParcel.t(this.f3031c.getIntent());
            this.f3032d = adOverlayInfoParcelT;
            if (adOverlayInfoParcelT == null) {
                throw new j("Could not get info for ad overlay.");
            }
            if (adOverlayInfoParcelT.n.f7521d > 7500000) {
                this.x = 4;
            }
            if (this.f3031c.getIntent() != null) {
                this.w = this.f3031c.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
            c.d.b.a.a.v.l lVar = adOverlayInfoParcel.p;
            if (lVar != null) {
                boolean z = lVar.f3165b;
                this.l = z;
                if (z) {
                    if (adOverlayInfoParcel.l != 5 && lVar.g != -1) {
                        new n(this).b();
                    }
                }
            } else if (adOverlayInfoParcel.l == 5) {
                this.l = true;
                if (adOverlayInfoParcel.l != 5) {
                    new n(this).b();
                }
            } else {
                this.l = false;
            }
            if (bundle == null) {
                r rVar = this.f3032d.f10634d;
                if (rVar != null && this.w) {
                    rVar.h0();
                }
                AdOverlayInfoParcel adOverlayInfoParcel2 = this.f3032d;
                if (adOverlayInfoParcel2.l != 1 && (tr2Var = adOverlayInfoParcel2.f10633c) != null) {
                    tr2Var.z();
                }
            }
            Activity activity = this.f3031c;
            AdOverlayInfoParcel adOverlayInfoParcel3 = this.f3032d;
            k kVar = new k(activity, adOverlayInfoParcel3.o, adOverlayInfoParcel3.n.f7519b, adOverlayInfoParcel3.x);
            this.m = kVar;
            kVar.setId(1000);
            c.d.b.a.a.v.u.B.f3186e.q(this.f3031c);
            AdOverlayInfoParcel adOverlayInfoParcel4 = this.f3032d;
            int i = adOverlayInfoParcel4.l;
            if (i == 1) {
                K3(false);
                return;
            }
            if (i == 2) {
                this.f = new l(adOverlayInfoParcel4.f10635e);
                K3(false);
            } else if (i == 3) {
                K3(true);
            } else {
                if (i != 5) {
                    throw new j("Could not determine ad overlay type.");
                }
                K3(false);
            }
        } catch (j e2) {
            b.v.c.t1(e2.getMessage());
            this.x = 4;
            this.f3031c.finish();
        }
    }

    public final void b() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
        if (adOverlayInfoParcel != null && this.h) {
            J3(adOverlayInfoParcel.k);
        }
        if (this.i != null) {
            this.f3031c.setContentView(this.m);
            this.t = true;
            this.i.removeAllViews();
            this.i = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.j;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.j = null;
        }
        this.h = false;
    }

    @Override // c.d.b.a.e.a.og
    public final void c() {
        this.x = 1;
    }

    @Override // c.d.b.a.e.a.og
    public final void d() {
        r rVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
        if (adOverlayInfoParcel == null || (rVar = adOverlayInfoParcel.f10634d) == null) {
            return;
        }
        rVar.p2();
    }

    @Override // c.d.b.a.a.v.a.b
    public final void e() {
        this.x = 2;
        this.f3031c.finish();
    }

    @Override // c.d.b.a.e.a.og
    public final boolean g() {
        this.x = 1;
        if (this.f3033e == null) {
            return true;
        }
        if (((Boolean) ct2.j.f.a(w2.g5)).booleanValue() && this.f3033e.canGoBack()) {
            this.f3033e.goBack();
            return false;
        }
        boolean zF0 = this.f3033e.F0();
        if (!zF0) {
            this.f3033e.c("onbackblocked", Collections.emptyMap());
        }
        return zF0;
    }

    @Override // c.d.b.a.e.a.og
    public final void h() {
        if (((Boolean) ct2.j.f.a(w2.F2)).booleanValue()) {
            ir irVar = this.f3033e;
            if (irVar == null || irVar.f0()) {
                b.v.c.t1("The webview does not exist. Ignoring action.");
            } else {
                this.f3033e.onResume();
            }
        }
    }

    @Override // c.d.b.a.e.a.og
    public final void i() {
    }

    @Override // c.d.b.a.e.a.og
    public final void j() {
        r rVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
        if (adOverlayInfoParcel != null && (rVar = adOverlayInfoParcel.f10634d) != null) {
            rVar.R2();
        }
        G3(this.f3031c.getResources().getConfiguration());
        if (((Boolean) ct2.j.f.a(w2.F2)).booleanValue()) {
            return;
        }
        ir irVar = this.f3033e;
        if (irVar == null || irVar.f0()) {
            b.v.c.t1("The webview does not exist. Ignoring action.");
        } else {
            this.f3033e.onResume();
        }
    }

    @Override // c.d.b.a.e.a.og
    public final void k() {
        r rVar;
        b();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f3032d;
        if (adOverlayInfoParcel != null && (rVar = adOverlayInfoParcel.f10634d) != null) {
            rVar.n3();
        }
        if (!((Boolean) ct2.j.f.a(w2.F2)).booleanValue() && this.f3033e != null && (!this.f3031c.isFinishing() || this.f == null)) {
            this.f3033e.onPause();
        }
        L3();
    }

    @Override // c.d.b.a.e.a.og
    public final void l() {
        ir irVar = this.f3033e;
        if (irVar != null) {
            try {
                this.m.removeView(irVar.J());
            } catch (NullPointerException unused) {
            }
        }
        L3();
    }

    @Override // c.d.b.a.e.a.og
    public final void n() {
        if (((Boolean) ct2.j.f.a(w2.F2)).booleanValue() && this.f3033e != null && (!this.f3031c.isFinishing() || this.f == null)) {
            this.f3033e.onPause();
        }
        L3();
    }

    @Override // c.d.b.a.e.a.og
    public final void r() {
        this.t = true;
    }
}
