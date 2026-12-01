package c.d.b.a.e.a;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class cy0 implements vx0<fe0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zc0 f4005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dt1 f4006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xg0 f4007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ah1<ej0> f4008d;

    public cy0(zc0 zc0Var, dt1 dt1Var, xg0 xg0Var, ah1<ej0> ah1Var) {
        this.f4005a = zc0Var;
        this.f4006b = dt1Var;
        this.f4007c = xg0Var;
        this.f4008d = ah1Var;
    }

    @Override // c.d.b.a.e.a.hv0
    public final boolean a(hg1 hg1Var, wf1 wf1Var) {
        bg1 bg1Var = wf1Var.r;
        return (bg1Var == null || bg1Var.f3708c == null) ? false : true;
    }

    @Override // c.d.b.a.e.a.hv0
    public final ct1<List<ct1<fe0>>> b(final hg1 hg1Var, final wf1 wf1Var) {
        return hu0.s(hu0.s(this.f4008d.b(), new is1(this, wf1Var) { // from class: c.d.b.a.e.a.xx0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final cy0 f8448a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final wf1 f8449b;

            {
                this.f8448a = this;
                this.f8449b = wf1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) throws JSONException {
                final cy0 cy0Var = this.f8448a;
                wf1 wf1Var2 = this.f8449b;
                final ej0 ej0Var = (ej0) obj;
                Objects.requireNonNull(cy0Var);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isNonagon", true);
                if (((Boolean) ct2.j.f.a(w2.W4)).booleanValue() && b.v.c.G()) {
                    jSONObject.put("skipDeepLinkValidation", true);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("response", wf1Var2.r.f3708c);
                jSONObject2.put("sdk_params", jSONObject);
                return hu0.s(ej0Var.a("google.afma.nativeAds.preProcessJson", jSONObject2), new is1(cy0Var, ej0Var) { // from class: c.d.b.a.e.a.zx0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final cy0 f8865a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final ej0 f8866b;

                    {
                        this.f8865a = cy0Var;
                        this.f8866b = ej0Var;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj2) throws qb {
                        cy0 cy0Var2 = this.f8865a;
                        ej0 ej0Var2 = this.f8866b;
                        JSONObject jSONObject3 = (JSONObject) obj2;
                        ah1<ej0> ah1Var = cy0Var2.f4008d;
                        ct1<ej0> ct1VarA = hu0.a(ej0Var2);
                        synchronized (ah1Var) {
                            ah1Var.f3488a.addFirst(ct1VarA);
                        }
                        if (jSONObject3.optBoolean("success")) {
                            return hu0.a(jSONObject3.getJSONObject("json").getJSONArray("ads"));
                        }
                        throw new qb("process json failed");
                    }
                }, cy0Var.f4006b);
            }
        }, this.f4006b), new is1(this, hg1Var, wf1Var) { // from class: c.d.b.a.e.a.yx0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final cy0 f8658a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final hg1 f8659b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final wf1 f8660c;

            {
                this.f8658a = this;
                this.f8659b = hg1Var;
                this.f8660c = wf1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                cy0 cy0Var = this.f8658a;
                hg1 hg1Var2 = this.f8659b;
                wf1 wf1Var2 = this.f8660c;
                JSONArray jSONArray = (JSONArray) obj;
                Objects.requireNonNull(cy0Var);
                if (jSONArray.length() == 0) {
                    return new xs1(new wp0(3));
                }
                if (hg1Var2.f4988a.f4324a.k <= 1) {
                    return hu0.t(cy0Var.c(hg1Var2, wf1Var2, jSONArray.getJSONObject(0)), ay0.f3607a, cy0Var.f4006b);
                }
                int length = jSONArray.length();
                cy0Var.f4008d.a(Math.min(length, hg1Var2.f4988a.f4324a.k));
                ArrayList arrayList = new ArrayList(hg1Var2.f4988a.f4324a.k);
                for (int i = 0; i < hg1Var2.f4988a.f4324a.k; i++) {
                    if (i < length) {
                        arrayList.add(cy0Var.c(hg1Var2, wf1Var2, jSONArray.getJSONObject(i)));
                    } else {
                        arrayList.add(new xs1(new wp0(3)));
                    }
                }
                return hu0.a(arrayList);
            }
        }, this.f4006b);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0160  */
    public final ct1<fe0> c(final hg1 hg1Var, final wf1 wf1Var, final JSONObject jSONObject) {
        ct1 ct1VarD;
        ct1 ct1VarS;
        ct1 ct1VarA;
        ct1 ct1VarT;
        int i;
        lh0 lh0Var;
        ct1 ct1VarA2;
        final String strOptString;
        JSONObject jSONObjectOptJSONObject;
        final ct1<ej0> ct1VarB = this.f4008d.b();
        final xg0 xg0Var = this.f4007c;
        final ct1 ct1VarD2 = xg0Var.f8367a.d(new Callable(xg0Var, hg1Var, wf1Var, jSONObject) { // from class: c.d.b.a.e.a.ug0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final hg1 f7683a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final wf1 f7684b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final JSONObject f7685c;

            {
                this.f7683a = hg1Var;
                this.f7684b = wf1Var;
                this.f7685c = jSONObject;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() throws yy0 {
                hg1 hg1Var2 = this.f7683a;
                wf1 wf1Var2 = this.f7684b;
                JSONObject jSONObject2 = this.f7685c;
                ke0 ke0Var = new ke0();
                int iOptInt = jSONObject2.optInt("template_id", -1);
                synchronized (ke0Var) {
                    ke0Var.f5612a = iOptInt;
                }
                String strOptString2 = jSONObject2.optString("custom_template_id");
                synchronized (ke0Var) {
                    ke0Var.q = strOptString2;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("omid_settings");
                String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("omid_partner_name") : null;
                synchronized (ke0Var) {
                    ke0Var.u = strOptString3;
                }
                mg1 mg1Var = hg1Var2.f4988a.f4324a;
                if (!mg1Var.g.contains(Integer.toString(ke0Var.r()))) {
                    throw new yy0(1, c.a.a.a.a.o(32, "Invalid template ID: ", ke0Var.r()));
                }
                if (ke0Var.r() == 3) {
                    if (ke0Var.h() == null) {
                        throw new yy0(1, "No custom template id for custom template ad response.");
                    }
                    if (!mg1Var.h.contains(ke0Var.h())) {
                        throw new yy0(1, "Unexpected custom template id in the response.");
                    }
                }
                double dOptDouble = jSONObject2.optDouble("rating", -1.0d);
                synchronized (ke0Var) {
                    ke0Var.n = dOptDouble;
                }
                String strOptString4 = jSONObject2.optString("headline", null);
                if (wf1Var2.H) {
                    c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
                    String strA = c.d.b.a.a.v.b.g1.a();
                    strOptString4 = c.a.a.a.a.g(new StringBuilder(String.valueOf(strA).length() + 3 + String.valueOf(strOptString4).length()), strA, " : ", strOptString4);
                }
                ke0Var.p("headline", strOptString4);
                ke0Var.p("body", jSONObject2.optString("body", null));
                ke0Var.p("call_to_action", jSONObject2.optString("call_to_action", null));
                ke0Var.p("store", jSONObject2.optString("store", null));
                ke0Var.p("price", jSONObject2.optString("price", null));
                ke0Var.p("advertiser", jSONObject2.optString("advertiser", null));
                return ke0Var;
            }
        });
        hh0 hh0Var = xg0Var.f8368b;
        Objects.requireNonNull(hh0Var);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        b5 b5Var = hh0Var.h;
        final ct1<List<y4>> ct1VarA3 = hh0Var.a(jSONArrayOptJSONArray, b5Var.f3636c, b5Var.f3638e);
        hh0 hh0Var2 = xg0Var.f8368b;
        Objects.requireNonNull(hh0Var2);
        final ct1<y4> ct1VarB2 = hh0Var2.b(jSONObject.optJSONObject("secondary_image"), hh0Var2.h.f3636c);
        hh0 hh0Var3 = xg0Var.f8368b;
        Objects.requireNonNull(hh0Var3);
        final ct1<y4> ct1VarB3 = hh0Var3.b(jSONObject.optJSONObject("app_icon"), hh0Var3.h.f3636c);
        final hh0 hh0Var4 = xg0Var.f8368b;
        Objects.requireNonNull(hh0Var4);
        final JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject2 == null) {
            ct1VarD = hu0.a(null);
        } else {
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("images");
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("image");
            if (jSONArrayOptJSONArray2 == null && jSONObjectOptJSONObject3 != null) {
                jSONArrayOptJSONArray2 = new JSONArray();
                jSONArrayOptJSONArray2.put(jSONObjectOptJSONObject3);
            }
            ct1VarD = hh0.d(jSONObjectOptJSONObject2.optBoolean("require"), hu0.t(hh0Var4.a(jSONArrayOptJSONArray2, false, true), new tp1(hh0Var4, jSONObjectOptJSONObject2) { // from class: c.d.b.a.e.a.bh0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final hh0 f3716a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final JSONObject f3717b;

                {
                    this.f3716a = hh0Var4;
                    this.f3717b = jSONObjectOptJSONObject2;
                }

                @Override // c.d.b.a.e.a.tp1
                public final Object a(Object obj) {
                    hh0 hh0Var5 = this.f3716a;
                    JSONObject jSONObject2 = this.f3717b;
                    List list = (List) obj;
                    Objects.requireNonNull(hh0Var5);
                    if (list == null || list.isEmpty()) {
                        return null;
                    }
                    String strOptString2 = jSONObject2.optString("text");
                    Integer numC = hh0.c(jSONObject2, "bg_color");
                    Integer numC2 = hh0.c(jSONObject2, "text_color");
                    int iOptInt = jSONObject2.optInt("text_size", -1);
                    boolean zOptBoolean = jSONObject2.optBoolean("allow_pub_rendering");
                    int iOptInt2 = jSONObject2.optInt("animation_ms", 1000);
                    return new v4(strOptString2, list, numC, numC2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject2.optInt("presentation_ms", 4000) + iOptInt2, hh0Var5.h.f, zOptBoolean);
                }
            }, hh0Var4.g));
        }
        hh0 hh0Var5 = xg0Var.f8368b;
        Objects.requireNonNull(hh0Var5);
        JSONObject jSONObjectH = c.d.b.a.a.v.b.h0.h(jSONObject, "html_containers", "instream");
        if (jSONObjectH == null) {
            final JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("video");
            if (jSONObjectOptJSONObject4 == null) {
                ct1VarS = hu0.a(null);
            } else if (TextUtils.isEmpty(jSONObjectOptJSONObject4.optString("vast_xml"))) {
                b.v.c.t1("Required field 'vast_xml' is missing");
                ct1VarS = hu0.a(null);
            } else {
                final ai0 ai0Var = hh0Var5.i;
                Objects.requireNonNull(ai0Var);
                ct1VarS = hu0.q(hu0.r(hu0.s(hu0.s(hu0.a(null), new is1(ai0Var) { // from class: c.d.b.a.e.a.qh0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ai0 f6874a;

                    {
                        this.f6874a = ai0Var;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) {
                        ai0 ai0Var2 = this.f6874a;
                        ir irVarA = ai0Var2.f3498c.a(hs2.t(), null, null);
                        final cn cnVar = new cn(irVarA);
                        ai0Var2.a(irVarA);
                        ((pr) irVarA.L0()).i = new ts(cnVar) { // from class: c.d.b.a.e.a.rh0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final cn f7096a;

                            {
                                this.f7096a = cnVar;
                            }

                            @Override // c.d.b.a.e.a.ts
                            public final void a() {
                                cn cnVar2 = this.f7096a;
                                cnVar2.a(cnVar2.f3940c);
                            }
                        };
                        irVarA.loadUrl((String) ct2.j.f.a(w2.K1));
                        return cnVar;
                    }
                }, ai0Var.f3497b), new is1(ai0Var, jSONObjectOptJSONObject4) { // from class: c.d.b.a.e.a.oh0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ai0 f6483a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final JSONObject f6484b;

                    {
                        this.f6483a = ai0Var;
                        this.f6484b = jSONObjectOptJSONObject4;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) {
                        final ai0 ai0Var2 = this.f6483a;
                        JSONObject jSONObject2 = this.f6484b;
                        final ir irVar = (ir) obj;
                        Objects.requireNonNull(ai0Var2);
                        final cn cnVar = new cn(irVar);
                        irVar.a0(ai0Var2.f3496a.f6043b != null ? new ws(5, 0, 0) : new ws(4, 0, 0));
                        ((pr) irVar.L0()).h = new ss(ai0Var2, irVar, cnVar) { // from class: c.d.b.a.e.a.th0

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final ai0 f7489b;

                            /* JADX INFO: renamed from: c, reason: collision with root package name */
                            public final ir f7490c;

                            /* JADX INFO: renamed from: d, reason: collision with root package name */
                            public final cn f7491d;

                            {
                                this.f7489b = ai0Var2;
                                this.f7490c = irVar;
                                this.f7491d = cnVar;
                            }

                            @Override // c.d.b.a.e.a.ss
                            public final void a(boolean z) {
                                ai0 ai0Var3 = this.f7489b;
                                ir irVar2 = this.f7490c;
                                cn cnVar2 = this.f7491d;
                                if (ai0Var3.f3496a.f6042a != null && irVar2.f() != null) {
                                    irVar2.f().E3(ai0Var3.f3496a.f6042a);
                                }
                                cnVar2.a(cnVar2.f3940c);
                            }
                        };
                        irVar.t("google.afma.nativeAds.renderVideo", jSONObject2);
                        return cnVar;
                    }
                }, ai0Var.f3497b), ((Integer) ct2.j.f.a(w2.M1)).intValue(), TimeUnit.SECONDS, hh0Var5.j), Exception.class, new eh0(), zm.f);
            }
        } else {
            final ai0 ai0Var2 = hh0Var5.i;
            final String strOptString2 = jSONObjectH.optString("base_url");
            final String strOptString3 = jSONObjectH.optString("html");
            Objects.requireNonNull(ai0Var2);
            final ct1 ct1VarS2 = hu0.s(hu0.a(null), new is1(ai0Var2, strOptString2, strOptString3) { // from class: c.d.b.a.e.a.ph0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final ai0 f6668a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final String f6669b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f6670c;

                {
                    this.f6668a = ai0Var2;
                    this.f6669b = strOptString2;
                    this.f6670c = strOptString3;
                }

                @Override // c.d.b.a.e.a.is1
                public final ct1 a(Object obj) {
                    final ai0 ai0Var3 = this.f6668a;
                    String str = this.f6669b;
                    String str2 = this.f6670c;
                    final ir irVarA = ai0Var3.f3498c.a(hs2.t(), null, null);
                    final cn cnVar = new cn(irVarA);
                    ai0Var3.a(irVarA);
                    irVarA.a0(ai0Var3.f3496a.f6043b != null ? new ws(5, 0, 0) : new ws(4, 0, 0));
                    ((pr) irVarA.L0()).h = new ss(ai0Var3, irVarA, cnVar) { // from class: c.d.b.a.e.a.sh0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final ai0 f7286b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final ir f7287c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final cn f7288d;

                        {
                            this.f7286b = ai0Var3;
                            this.f7287c = irVarA;
                            this.f7288d = cnVar;
                        }

                        @Override // c.d.b.a.e.a.ss
                        public final void a(boolean z) {
                            ai0 ai0Var4 = this.f7286b;
                            ir irVar = this.f7287c;
                            cn cnVar2 = this.f7288d;
                            Objects.requireNonNull(ai0Var4);
                            if (!z) {
                                cnVar2.b(new yy0(1, "Instream video Web View failed to load."));
                                return;
                            }
                            if (ai0Var4.f3496a.f6042a != null && irVar.f() != null) {
                                irVar.f().E3(ai0Var4.f3496a.f6042a);
                            }
                            cnVar2.a(cnVar2.f3940c);
                        }
                    };
                    irVarA.G0(str, str2, null);
                    return cnVar;
                }
            }, ai0Var2.f3497b);
            ct1VarS = hu0.s(ct1VarS2, new is1(ct1VarS2) { // from class: c.d.b.a.e.a.dh0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final ct1 f4109a;

                {
                    this.f4109a = ct1VarS2;
                }

                @Override // c.d.b.a.e.a.is1
                public final ct1 a(Object obj) throws yy0 {
                    ct1 ct1Var = this.f4109a;
                    ir irVar = (ir) obj;
                    if (irVar == null || irVar.f() == null) {
                        throw new yy0(1, "Retrieve video view in instream ad response failed.");
                    }
                    return ct1Var;
                }
            }, zm.f);
        }
        final hh0 hh0Var6 = xg0Var.f8368b;
        if (jSONObject.optBoolean("enable_omid") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings")) != null) {
            final String strOptString4 = jSONObjectOptJSONObject.optString("omid_html");
            if (TextUtils.isEmpty(strOptString4)) {
                ct1VarA = hu0.a(null);
            } else {
                ct1VarA = hu0.s(hu0.a(null), new is1(hh0Var6, strOptString4) { // from class: c.d.b.a.e.a.ch0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final hh0 f3890a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final String f3891b;

                    {
                        this.f3890a = hh0Var6;
                        this.f3891b = strOptString4;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) throws tr {
                        hh0 hh0Var7 = this.f3890a;
                        String str = this.f3891b;
                        Objects.requireNonNull(hh0Var7);
                        ur urVar = c.d.b.a.a.v.u.B.f3185d;
                        ir irVarA = ur.a(hh0Var7.f4996a, ws.b(), "native-omid", false, false, hh0Var7.f4998c, null, hh0Var7.f4999d, null, null, hh0Var7.f5000e, hh0Var7.f, null, null);
                        final cn cnVar = new cn(irVarA);
                        ((pr) irVarA.L0()).h = new ss(cnVar) { // from class: c.d.b.a.e.a.gh0

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final cn f4779b;

                            {
                                this.f4779b = cnVar;
                            }

                            @Override // c.d.b.a.e.a.ss
                            public final void a(boolean z) {
                                cn cnVar2 = this.f4779b;
                                cnVar2.a(cnVar2.f3940c);
                            }
                        };
                        irVarA.loadData(str, "text/html", "UTF-8");
                        return cnVar;
                    }
                }, zm.f8795e);
            }
        } else {
            ct1VarA = hu0.a(null);
        }
        final ct1 ct1Var = ct1VarA;
        mh0 mh0Var = xg0Var.f8369c;
        Objects.requireNonNull(mh0Var);
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray3 == null) {
            ct1VarT = hu0.a(Collections.emptyList());
        } else {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray3.length();
            int i2 = 0;
            while (i2 < length) {
                JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray3.optJSONObject(i2);
                JSONArray jSONArray = jSONArrayOptJSONArray3;
                if (jSONObjectOptJSONObject5 == null || (strOptString = jSONObjectOptJSONObject5.optString("name")) == null) {
                    i = length;
                } else {
                    i = length;
                    String strOptString5 = jSONObjectOptJSONObject5.optString("type");
                    if ("string".equals(strOptString5)) {
                        lh0Var = new lh0(strOptString, jSONObjectOptJSONObject5.optString("string_value"));
                        ct1VarA2 = hu0.a(lh0Var);
                    } else if ("image".equals(strOptString5)) {
                        hh0 hh0Var7 = mh0Var.f6057b;
                        Objects.requireNonNull(hh0Var7);
                        ct1VarA2 = hu0.t(hh0Var7.b(jSONObjectOptJSONObject5.optJSONObject("image_value"), hh0Var7.h.f3636c), new tp1(strOptString) { // from class: c.d.b.a.e.a.kh0

                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                            public final String f5639a;

                            {
                                this.f5639a = strOptString;
                            }

                            @Override // c.d.b.a.e.a.tp1
                            public final Object a(Object obj) {
                                return new lh0(this.f5639a, (y4) obj);
                            }
                        }, mh0Var.f6056a);
                    }
                    arrayList.add(ct1VarA2);
                    i2++;
                    jSONArrayOptJSONArray3 = jSONArray;
                    length = i;
                }
                lh0Var = null;
                ct1VarA2 = hu0.a(lh0Var);
                arrayList.add(ct1VarA2);
                i2++;
                jSONArrayOptJSONArray3 = jSONArray;
                length = i;
            }
            fq1<Object> fq1Var = kq1.f5701c;
            ct1VarT = hu0.t(new js1(kq1.s(arrayList)), jh0.f5408a, mh0Var.f6056a);
        }
        fq1<Object> fq1Var2 = kq1.f5701c;
        Object[] objArr = (Object[]) new ct1[]{ct1VarD2, ct1VarA3, ct1VarB2, ct1VarB3, ct1VarD, ct1VarS, ct1Var, ct1VarT}.clone();
        int length2 = objArr.length;
        wh1.h0(objArr, length2);
        final ct1 ct1Var2 = ct1VarD;
        final ct1 ct1Var3 = ct1VarS;
        final ct1 ct1Var4 = ct1VarT;
        final ms1 ms1Var = new ms1(kq1.t(objArr, length2), false, xg0Var.f8367a, new Callable(xg0Var, ct1VarD2, ct1VarA3, ct1VarB3, ct1VarB2, ct1Var2, jSONObject, ct1Var3, ct1Var, ct1Var4) { // from class: c.d.b.a.e.a.vg0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ct1 f7926a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ct1 f7927b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ct1 f7928c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final ct1 f7929d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final ct1 f7930e;
            public final JSONObject f;
            public final ct1 g;
            public final ct1 h;
            public final ct1 i;

            {
                this.f7926a = ct1VarD2;
                this.f7927b = ct1VarA3;
                this.f7928c = ct1VarB3;
                this.f7929d = ct1VarB2;
                this.f7930e = ct1Var2;
                this.f = jSONObject;
                this.g = ct1Var3;
                this.h = ct1Var;
                this.i = ct1Var4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                JSONArray jSONArrayOptJSONArray4;
                kq1<Object> kq1VarS;
                JSONObject jSONObjectOptJSONObject6;
                ct1 ct1Var5 = this.f7926a;
                ct1 ct1Var6 = this.f7927b;
                ct1 ct1Var7 = this.f7928c;
                ct1 ct1Var8 = this.f7929d;
                ct1 ct1Var9 = this.f7930e;
                JSONObject jSONObject2 = this.f;
                ct1 ct1Var10 = this.g;
                ct1 ct1Var11 = this.h;
                ct1 ct1Var12 = this.i;
                ke0 ke0Var = (ke0) ct1Var5.get();
                List<?> list = (List) ct1Var6.get();
                synchronized (ke0Var) {
                    ke0Var.f5616e = list;
                }
                l5 l5Var = (l5) ct1Var7.get();
                synchronized (ke0Var) {
                    ke0Var.o = l5Var;
                }
                l5 l5Var2 = (l5) ct1Var8.get();
                synchronized (ke0Var) {
                    ke0Var.p = l5Var2;
                }
                f5 f5Var = (f5) ct1Var9.get();
                synchronized (ke0Var) {
                    ke0Var.f5614c = f5Var;
                }
                JSONObject jSONObjectOptJSONObject7 = jSONObject2.optJSONObject("mute");
                if (jSONObjectOptJSONObject7 == null || (jSONArrayOptJSONArray4 = jSONObjectOptJSONObject7.optJSONArray("reasons")) == null || jSONArrayOptJSONArray4.length() <= 0) {
                    fq1<Object> fq1Var3 = kq1.f5701c;
                    kq1VarS = sq1.f;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray4.length(); i3++) {
                        m1 m1VarE = hh0.e(jSONArrayOptJSONArray4.optJSONObject(i3));
                        if (m1VarE != null) {
                            arrayList2.add(m1VarE);
                        }
                    }
                    kq1VarS = kq1.s(arrayList2);
                }
                synchronized (ke0Var) {
                    ke0Var.f = kq1VarS;
                }
                JSONObject jSONObjectOptJSONObject8 = jSONObject2.optJSONObject("mute");
                m1 m1VarE2 = null;
                if (jSONObjectOptJSONObject8 != null && (jSONObjectOptJSONObject6 = jSONObjectOptJSONObject8.optJSONObject("default_reason")) != null) {
                    m1VarE2 = hh0.e(jSONObjectOptJSONObject6);
                }
                synchronized (ke0Var) {
                    ke0Var.g = m1VarE2;
                }
                ir irVar = (ir) ct1Var10.get();
                if (irVar != null) {
                    synchronized (ke0Var) {
                        ke0Var.i = irVar;
                    }
                    View viewJ = irVar.J();
                    synchronized (ke0Var) {
                        ke0Var.l = viewJ;
                    }
                    es esVarF = irVar.f();
                    synchronized (ke0Var) {
                        ke0Var.f5613b = esVarF;
                    }
                }
                ir irVar2 = (ir) ct1Var11.get();
                if (irVar2 != null) {
                    synchronized (ke0Var) {
                        ke0Var.j = irVar2;
                    }
                }
                for (lh0 lh0Var2 : (List) ct1Var12.get()) {
                    if (lh0Var2.f5855a != 1) {
                        String str = lh0Var2.f5856b;
                        y4 y4Var = lh0Var2.f5858d;
                        synchronized (ke0Var) {
                            if (y4Var == null) {
                                ke0Var.r.remove(str);
                            } else {
                                ke0Var.r.put(str, y4Var);
                            }
                        }
                    } else {
                        ke0Var.p(lh0Var2.f5856b, lh0Var2.f5857c);
                    }
                }
                return ke0Var;
            }
        });
        return hu0.u(ct1VarB, ms1Var).a(new Callable(this, ms1Var, ct1VarB, hg1Var, wf1Var, jSONObject) { // from class: c.d.b.a.e.a.by0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final cy0 f3814a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ct1 f3815b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ct1 f3816c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final hg1 f3817d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final wf1 f3818e;
            public final JSONObject f;

            {
                this.f3814a = this;
                this.f3815b = ms1Var;
                this.f3816c = ct1VarB;
                this.f3817d = hg1Var;
                this.f3818e = wf1Var;
                this.f = jSONObject;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cy0 cy0Var = this.f3814a;
                ct1 ct1Var5 = this.f3815b;
                ct1 ct1Var6 = this.f3816c;
                hg1 hg1Var2 = this.f3817d;
                wf1 wf1Var2 = this.f3818e;
                JSONObject jSONObject2 = this.f;
                Objects.requireNonNull(cy0Var);
                ke0 ke0Var = (ke0) ct1Var5.get();
                ej0 ej0Var = (ej0) ct1Var6.get();
                le0 le0VarC = cy0Var.f4005a.c(new m10(hg1Var2, wf1Var2, null), new we0(ke0Var), new ld0(jSONObject2, ej0Var));
                au auVar = (au) le0VarC;
                ue0 ue0Var = auVar.a1.f4187d.f7659a;
                Objects.requireNonNull(ue0Var, "Cannot return null from a non-@Nullable @Provides method");
                ke0 ke0Var2 = auVar.f3584b.f8133a;
                Objects.requireNonNull(ke0Var2, "Cannot return null from a non-@Nullable @Provides method");
                ej0 ej0Var2 = auVar.f3585c.f5820b;
                Objects.requireNonNull(ej0Var2, "Cannot return null from a non-@Nullable @Provides method");
                qi0 qi0Var = new qi0(ue0Var, ke0Var2, ej0Var2, p92.c(auVar.V0));
                if (qi0Var.f6880a != null) {
                    qi0Var.f6881b.b("/nativeAdCustomClick", qi0Var);
                }
                bj0 bj0VarA = auVar.X0.a();
                Objects.requireNonNull(bj0VarA);
                zi0 zi0Var = ej0Var.f4336a;
                p40 p40Var = bj0VarA.f3729a;
                k60 k60Var = bj0VarA.f3731c;
                v60 v60Var = bj0VarA.f3732d;
                d80 d80Var = bj0VarA.f3733e;
                y50 y50Var = bj0VarA.f3730b;
                y50Var.getClass();
                c.d.b.a.a.v.a.y yVar = new c.d.b.a.a.v.a.y(y50Var) { // from class: c.d.b.a.e.a.aj0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final y50 f3503b;

                    {
                        this.f3503b = y50Var;
                    }

                    @Override // c.d.b.a.a.v.a.y
                    public final void d() {
                        this.f3503b.K0(s50.f7216a);
                    }
                };
                synchronized (zi0Var) {
                    zi0Var.f8763b = p40Var;
                    zi0Var.f8764c = k60Var;
                    zi0Var.f8765d = v60Var;
                    zi0Var.f8766e = d80Var;
                    zi0Var.f = yVar;
                }
                wf1 wf1Var3 = bj0VarA.f;
                zf1 zf1Var = bj0VarA.g;
                synchronized (ej0Var) {
                    ct1<ir> ct1Var7 = ej0Var.l;
                    if (ct1Var7 != null) {
                        xi0 xi0Var = new xi0(wf1Var3, zf1Var);
                        ct1Var7.d(new vs1(ct1Var7, xi0Var), ej0Var.f);
                    }
                }
                final zh0 zh0VarA = auVar.Z0.a();
                final ir irVarI = ke0Var.i();
                Objects.requireNonNull(zh0VarA);
                if (irVarI != null) {
                    zh0VarA.f8758c.M0(irVarI.J());
                    zh0VarA.f8758c.E0(new gl2(irVarI) { // from class: c.d.b.a.e.a.uh0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final ir f7695b;

                        {
                            this.f7695b = irVarI;
                        }

                        @Override // c.d.b.a.e.a.gl2
                        public final void Y(fl2 fl2Var) {
                            us usVarL0 = this.f7695b.L0();
                            Rect rect = fl2Var.f4589d;
                            ((pr) usVarL0).i(rect.left, rect.top, false);
                        }
                    }, zh0VarA.f8756a);
                    zh0VarA.f8758c.E0(new gl2(irVarI) { // from class: c.d.b.a.e.a.vh0

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final ir f7935b;

                        {
                            this.f7935b = irVarI;
                        }

                        @Override // c.d.b.a.e.a.gl2
                        public final void Y(fl2 fl2Var) {
                            ir irVar = this.f7935b;
                            HashMap map = new HashMap();
                            map.put("isVisible", true != fl2Var.j ? "0" : "1");
                            irVar.c("onAdVisibilityChanged", map);
                        }
                    }, zh0VarA.f8756a);
                    zh0VarA.f8758c.E0(zh0VarA.f8757b, zh0VarA.f8756a);
                    zh0VarA.f8757b.f7810b = irVarI;
                    irVarI.G("/trackActiveViewUnit", new f8(zh0VarA) { // from class: c.d.b.a.e.a.wh0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final zh0 f8155a;

                        {
                            this.f8155a = zh0VarA;
                        }

                        @Override // c.d.b.a.e.a.f8
                        public final void a(Object obj, Map map) {
                            ux uxVar = this.f8155a.f8757b;
                            uxVar.f = true;
                            uxVar.a();
                        }
                    });
                    irVarI.G("/untrackActiveViewUnit", new f8(zh0VarA) { // from class: c.d.b.a.e.a.yh0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final zh0 f8559a;

                        {
                            this.f8559a = zh0VarA;
                        }

                        @Override // c.d.b.a.e.a.f8
                        public final void a(Object obj, Map map) {
                            this.f8559a.f8757b.f = false;
                        }
                    });
                }
                return le0VarC.h();
            }
        }, this.f4006b);
    }
}
