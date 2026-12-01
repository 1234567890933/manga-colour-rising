package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class jd0 implements se0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ue0 f5372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f5373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ej0 f5374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ke0 f5375e;
    public final ga2 f;
    public final i50 g;
    public final p40 h;
    public final wf1 i;
    public final tm j;
    public final mg1 k;
    public final kx l;
    public final mf0 m;
    public final c.d.b.a.b.k.b n;
    public final na0 o;
    public final el1 p;
    public boolean r;
    public j0 y;
    public boolean q = false;
    public boolean s = false;
    public boolean t = false;
    public Point u = new Point();
    public Point v = new Point();
    public long w = 0;
    public long x = 0;

    public jd0(Context context, ue0 ue0Var, JSONObject jSONObject, ej0 ej0Var, ke0 ke0Var, ga2 ga2Var, i50 i50Var, p40 p40Var, wf1 wf1Var, tm tmVar, mg1 mg1Var, kx kxVar, mf0 mf0Var, c.d.b.a.b.k.b bVar, na0 na0Var, el1 el1Var) {
        this.f5371a = context;
        this.f5372b = ue0Var;
        this.f5373c = jSONObject;
        this.f5374d = ej0Var;
        this.f5375e = ke0Var;
        this.f = ga2Var;
        this.g = i50Var;
        this.h = p40Var;
        this.i = wf1Var;
        this.j = tmVar;
        this.k = mg1Var;
        this.l = kxVar;
        this.m = mf0Var;
        this.n = bVar;
        this.o = na0Var;
        this.p = el1Var;
    }

    @Override // c.d.b.a.e.a.se0
    public final void A() {
        ej0 ej0Var = this.f5374d;
        synchronized (ej0Var) {
            ct1<ir> ct1Var = ej0Var.l;
            if (ct1Var != null) {
                ti0 ti0Var = new ti0();
                ct1Var.d(new vs1(ct1Var, ti0Var), ej0Var.f);
                ej0Var.l = null;
            }
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void a(View view, MotionEvent motionEvent, View view2) {
        this.u = b.v.c.r1(motionEvent, view2);
        long jA = this.n.a();
        this.x = jA;
        if (motionEvent.getAction() == 0) {
            this.w = jA;
            this.v = this.u;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        Point point = this.u;
        motionEventObtain.setLocation(point.x, point.y);
        this.f.f4733b.g(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // c.d.b.a.e.a.se0
    public final void b(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        this.u = new Point();
        this.v = new Point();
        if (!this.r) {
            this.o.M0(view);
            this.r = true;
        }
        view.setOnTouchListener(onTouchListener);
        view.setClickable(true);
        view.setOnClickListener(onClickListener);
        kx kxVar = this.l;
        Objects.requireNonNull(kxVar);
        kxVar.k = new WeakReference<>(this);
        boolean zX0 = b.v.c.x0(this.j.f7521d);
        if (map != null) {
            Iterator<Map.Entry<String, WeakReference<View>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = it.next().getValue().get();
                if (view2 != null) {
                    if (zX0) {
                        view2.setOnTouchListener(onTouchListener);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(onClickListener);
                }
            }
        }
        if (map2 != null) {
            Iterator<Map.Entry<String, WeakReference<View>>> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                View view3 = it2.next().getValue().get();
                if (view3 != null) {
                    if (zX0) {
                        view3.setOnTouchListener(onTouchListener);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void c(View view, Map<String, WeakReference<View>> map) {
        this.u = new Point();
        this.v = new Point();
        na0 na0Var = this.o;
        synchronized (na0Var) {
            if (na0Var.f6216c.containsKey(view)) {
                na0Var.f6216c.get(view).n.remove(na0Var);
                na0Var.f6216c.remove(view);
            }
        }
        this.r = false;
    }

    @Override // c.d.b.a.e.a.se0
    public final void d(View view, View view2, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        JSONObject jSONObjectJ1 = b.v.c.j1(this.f5371a, map, map2, view2);
        JSONObject jSONObjectK0 = b.v.c.K0(this.f5371a, view2);
        JSONObject jSONObjectV0 = b.v.c.V0(view2);
        JSONObject jSONObjectF1 = b.v.c.f1(this.f5371a, view2);
        String strU = u(view, map);
        x(true == ((Boolean) ct2.j.f.a(w2.G1)).booleanValue() ? view2 : view, jSONObjectK0, jSONObjectJ1, jSONObjectV0, jSONObjectF1, strU, b.v.c.m1(strU, this.f5371a, this.v, this.u), null, z, false);
    }

    @Override // c.d.b.a.e.a.se0
    public final JSONObject e(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2) {
        JSONObject jSONObjectJ1 = b.v.c.j1(this.f5371a, map, map2, view);
        JSONObject jSONObjectK0 = b.v.c.K0(this.f5371a, view);
        JSONObject jSONObjectV0 = b.v.c.V0(view);
        JSONObject jSONObjectF1 = b.v.c.f1(this.f5371a, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", jSONObjectJ1);
            jSONObject.put("ad_view_signal", jSONObjectK0);
            jSONObject.put("scroll_view_signal", jSONObjectV0);
            jSONObject.put("lock_screen_signal", jSONObjectF1);
            return jSONObject;
        } catch (JSONException e2) {
            b.v.c.p1("Unable to create native ad view signals JSON.", e2);
            return null;
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final boolean f() {
        return v();
    }

    @Override // c.d.b.a.e.a.se0
    public final void g() {
        this.t = true;
    }

    @Override // c.d.b.a.e.a.se0
    public final void h(j0 j0Var) {
        this.y = j0Var;
    }

    @Override // c.d.b.a.e.a.se0
    public final void i(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2) {
        String strF;
        JSONObject jSONObjectJ1 = b.v.c.j1(this.f5371a, map, map2, view);
        JSONObject jSONObjectK0 = b.v.c.K0(this.f5371a, view);
        JSONObject jSONObjectV0 = b.v.c.V0(view);
        JSONObject jSONObjectF1 = b.v.c.f1(this.f5371a, view);
        if (((Boolean) ct2.j.f.a(w2.F1)).booleanValue()) {
            try {
                strF = this.f.f4733b.f(this.f5371a, view, null);
            } catch (Exception unused) {
                b.v.c.n1("Exception getting data.");
                strF = null;
            }
        } else {
            strF = null;
        }
        w(jSONObjectK0, jSONObjectJ1, jSONObjectV0, jSONObjectF1, strF, null, b.v.c.u1(this.f5371a, this.i));
    }

    @Override // c.d.b.a.e.a.se0
    public final void i0(String str) {
        x(null, null, null, null, null, str, null, null, false, false);
    }

    @Override // c.d.b.a.e.a.se0
    public final void j(View view) {
        if (!this.f5373c.optBoolean("custom_one_point_five_click_enabled", false)) {
            b.v.c.t1("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        mf0 mf0Var = this.m;
        if (view == null) {
            return;
        }
        view.setOnClickListener(mf0Var);
        view.setClickable(true);
        mf0Var.h = new WeakReference<>(view);
    }

    @Override // c.d.b.a.e.a.se0
    public final void k(Bundle bundle) {
        if (bundle == null) {
            b.v.c.h1("Touch event data is null. No touch event is reported.");
            return;
        }
        if (!y("touch_reporting")) {
            b.v.c.n1("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
            return;
        }
        float f = bundle.getFloat("x");
        float f2 = bundle.getFloat("y");
        this.f.f4733b.d((int) f, (int) f2, bundle.getInt("duration_ms"));
    }

    @Override // c.d.b.a.e.a.se0
    public final boolean l(Bundle bundle) {
        if (!y("impression_reporting")) {
            b.v.c.n1("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
            return false;
        }
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        Objects.requireNonNull(g1Var);
        JSONObject jSONObjectD = null;
        if (bundle != null) {
            try {
                jSONObjectD = g1Var.D(bundle);
            } catch (JSONException e2) {
                b.v.c.p1("Error converting Bundle to JSON", e2);
            }
        }
        return w(null, null, null, null, null, jSONObjectD, false);
    }

    @Override // c.d.b.a.e.a.se0
    public final void m() {
        w(null, null, null, null, null, null, false);
    }

    @Override // c.d.b.a.e.a.se0
    public final void n() {
        if (this.f5373c.optBoolean("custom_one_point_five_click_enabled", false)) {
            mf0 mf0Var = this.m;
            if (mf0Var.f6036d == null || mf0Var.g == null) {
                return;
            }
            mf0Var.a();
            try {
                mf0Var.f6036d.d();
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void o(final w6 w6Var) {
        if (!this.f5373c.optBoolean("custom_one_point_five_click_enabled", false)) {
            b.v.c.t1("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        final mf0 mf0Var = this.m;
        mf0Var.f6036d = w6Var;
        f8<Object> f8Var = mf0Var.f6037e;
        if (f8Var != null) {
            mf0Var.f6034b.c("/unconfirmedClick", f8Var);
        }
        f8<Object> f8Var2 = new f8(mf0Var, w6Var) { // from class: c.d.b.a.e.a.lf0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final mf0 f5834a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final w6 f5835b;

            {
                this.f5834a = mf0Var;
                this.f5835b = w6Var;
            }

            @Override // c.d.b.a.e.a.f8
            public final void a(Object obj, Map map) {
                mf0 mf0Var2 = this.f5834a;
                w6 w6Var2 = this.f5835b;
                try {
                    mf0Var2.g = Long.valueOf(Long.parseLong((String) map.get("timestamp")));
                } catch (NumberFormatException unused) {
                    b.v.c.n1("Failed to call parse unconfirmedClickTimestamp.");
                }
                mf0Var2.f = (String) map.get("id");
                String str = (String) map.get("asset_id");
                if (w6Var2 == null) {
                    b.v.c.h1("Received unconfirmed click but UnconfirmedClickListener is null.");
                    return;
                }
                try {
                    w6Var2.t2(str);
                } catch (RemoteException e2) {
                    b.v.c.z1("#007 Could not call remote method.", e2);
                }
            }
        };
        mf0Var.f6037e = f8Var2;
        mf0Var.f6034b.b("/unconfirmedClick", f8Var2);
    }

    @Override // c.d.b.a.e.a.se0
    public final void p(Bundle bundle) {
        if (bundle == null) {
            b.v.c.h1("Click data is null. No click is reported.");
            return;
        }
        if (!y("click_reporting")) {
            b.v.c.n1("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
            return;
        }
        Bundle bundle2 = bundle.getBundle("click_signal");
        JSONObject jSONObjectD = null;
        String string = bundle2 != null ? bundle2.getString("asset_id") : null;
        c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
        Objects.requireNonNull(g1Var);
        try {
            jSONObjectD = g1Var.D(bundle);
        } catch (JSONException e2) {
            b.v.c.p1("Error converting Bundle to JSON", e2);
        }
        x(null, null, null, null, null, string, null, jSONObjectD, false, false);
    }

    @Override // c.d.b.a.e.a.se0
    public final void q() {
        b.v.c.e("recordDownloadedImpression must be called on the main UI thread.");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f5373c);
            b.v.c.v0(this.f5374d.a("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression");
        } catch (JSONException e2) {
            b.v.c.p1("", e2);
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void r() {
        try {
            j0 j0Var = this.y;
            if (j0Var != null) {
                j0Var.c();
            }
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    @Override // c.d.b.a.e.a.se0
    public final void s(View view, Map<String, WeakReference<View>> map, Map<String, WeakReference<View>> map2, boolean z) {
        if (!this.t) {
            b.v.c.h1("Custom click reporting failed. enableCustomClickGesture is not set.");
            return;
        }
        if (!v()) {
            b.v.c.h1("Custom click reporting failed. Ad unit id not in the allow list.");
            return;
        }
        JSONObject jSONObjectJ1 = b.v.c.j1(this.f5371a, map, map2, view);
        JSONObject jSONObjectK0 = b.v.c.K0(this.f5371a, view);
        JSONObject jSONObjectV0 = b.v.c.V0(view);
        JSONObject jSONObjectF1 = b.v.c.f1(this.f5371a, view);
        String strU = u(null, map);
        x(view, jSONObjectK0, jSONObjectJ1, jSONObjectV0, jSONObjectF1, strU, b.v.c.m1(strU, this.f5371a, this.v, this.u), null, z, true);
    }

    @Override // c.d.b.a.e.a.se0
    public final void t(l0 l0Var) {
        try {
            if (this.s) {
                return;
            }
            if (l0Var == null && this.f5375e.b() != null) {
                this.s = true;
                this.p.b(this.f5375e.b().f5956c);
                r();
                return;
            }
            this.s = true;
            this.p.b(l0Var.d());
            r();
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }

    public final String u(View view, Map<String, WeakReference<View>> map) {
        if (map != null && view != null) {
            for (Map.Entry<String, WeakReference<View>> entry : map.entrySet()) {
                if (view.equals(entry.getValue().get())) {
                    return entry.getKey();
                }
            }
        }
        int iR = this.f5375e.r();
        if (iR == 1) {
            return "1099";
        }
        if (iR == 2) {
            return "2099";
        }
        if (iR != 6) {
            return null;
        }
        return "3099";
    }

    public final boolean v() {
        return this.f5373c.optBoolean("allow_custom_click_gesture", false);
    }

    public final boolean w(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, boolean z) {
        ej0 ej0Var;
        f8<Object> gd0Var;
        String str2;
        b.v.c.e("recordImpression must be called on the main UI thread.");
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.f5373c);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            o2<Boolean> o2Var = w2.F1;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                jSONObject6.put("view_signals", str);
            }
            jSONObject6.put("policy_validator_enabled", z);
            Context context = this.f5371a;
            JSONObject jSONObject7 = new JSONObject();
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            DisplayMetrics displayMetricsK = c.d.b.a.a.v.b.g1.K((WindowManager) context.getSystemService("window"));
            try {
                jSONObject7.put("width", ct2Var.f3976a.a(context, displayMetricsK.widthPixels));
                jSONObject7.put("height", ct2Var.f3976a.a(context, displayMetricsK.heightPixels));
            } catch (JSONException unused) {
                jSONObject7 = null;
            }
            jSONObject6.put("screen", jSONObject7);
            if (((Boolean) ct2.j.f.a(w2.T4)).booleanValue()) {
                ej0Var = this.f5374d;
                gd0Var = new hd0(this);
                str2 = "/clickRecorded";
            } else {
                ej0Var = this.f5374d;
                gd0Var = new gd0(this);
                str2 = "/logScionEvent";
            }
            ej0Var.b(str2, gd0Var);
            this.f5374d.b("/nativeImpression", new id0(this));
            b.v.c.v0(this.f5374d.a("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression");
            if (this.q) {
                return true;
            }
            this.q = c.d.b.a.a.v.u.B.m.a(this.f5371a, this.j.f7519b, this.i.B.toString(), this.k.f);
            return true;
        } catch (JSONException e2) {
            b.v.c.p1("Unable to create impression JSON.", e2);
            return false;
        }
    }

    public final void x(View view, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, JSONObject jSONObject6, boolean z, boolean z2) {
        String strA;
        b.v.c.e("performClick must be called on the main UI thread.");
        try {
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("ad", this.f5373c);
            jSONObject7.put("asset_view_signal", jSONObject2);
            jSONObject7.put("ad_view_signal", jSONObject);
            jSONObject7.put("click_signal", jSONObject5);
            jSONObject7.put("scroll_view_signal", jSONObject3);
            jSONObject7.put("lock_screen_signal", jSONObject4);
            jSONObject7.put("has_custom_click_handler", this.f5372b.a(this.f5375e.h()) != null);
            jSONObject7.put("provided_signals", jSONObject6);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("asset_id", str);
            jSONObject8.put("template", this.f5375e.r());
            jSONObject8.put("view_aware_api_used", z);
            b5 b5Var = this.k.i;
            jSONObject8.put("custom_mute_requested", b5Var != null && b5Var.h);
            jSONObject8.put("custom_mute_enabled", (this.f5375e.a().isEmpty() || this.f5375e.b() == null) ? false : true);
            if (this.m.f6036d != null && this.f5373c.optBoolean("custom_one_point_five_click_enabled", false)) {
                jSONObject8.put("custom_one_point_five_click_eligible", true);
            }
            jSONObject8.put("timestamp", this.n.a());
            if (this.t && v()) {
                jSONObject8.put("custom_click_gesture_eligible", true);
            }
            if (z2) {
                jSONObject8.put("is_custom_click_gesture", true);
            }
            jSONObject8.put("has_custom_click_handler", this.f5372b.a(this.f5375e.h()) != null);
            try {
                JSONObject jSONObjectOptJSONObject = this.f5373c.optJSONObject("tracking_urls_and_actions");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                strA = this.f.f4733b.a(this.f5371a, jSONObjectOptJSONObject.optString("click_string"), view);
            } catch (Exception e2) {
                b.v.c.p1("Exception obtaining click signals", e2);
                strA = null;
            }
            jSONObject8.put("click_signals", strA);
            o2<Boolean> o2Var = w2.s2;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                jSONObject8.put("open_chrome_custom_tab", true);
            }
            if (((Boolean) ct2Var.f.a(w2.X4)).booleanValue() && b.v.c.G()) {
                jSONObject8.put("try_fallback_for_deep_link", true);
            }
            if (((Boolean) ct2Var.f.a(w2.Y4)).booleanValue() && b.v.c.G()) {
                jSONObject8.put("in_app_link_handling_for_android_11_enabled", true);
            }
            jSONObject7.put("click", jSONObject8);
            JSONObject jSONObject9 = new JSONObject();
            long jA = this.n.a();
            jSONObject9.put("time_from_last_touch_down", jA - this.w);
            jSONObject9.put("time_from_last_touch", jA - this.x);
            jSONObject7.put("touch_signal", jSONObject9);
            b.v.c.v0(this.f5374d.a("google.afma.nativeAds.handleClick", jSONObject7), "Error during performing handleClick");
        } catch (JSONException e3) {
            b.v.c.p1("Unable to create click JSON.", e3);
        }
    }

    public final boolean y(String str) {
        JSONObject jSONObjectOptJSONObject = this.f5373c.optJSONObject("allow_pub_event_reporting");
        return jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean(str, false);
    }
}
