package c.d.b.a.e.a;

import android.text.TextUtils;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b20<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fr0 f3618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mg1 f3619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bk1 f3620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final iw f3621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final az0<T> f3622e;
    public final l80 f;
    public final hg1 g;
    public final hs0 h;
    public final y30 i;
    public final Executor j;
    public final ur0 k;
    public final mv0 l;

    public b20(fr0 fr0Var, mg1 mg1Var, bk1 bk1Var, iw iwVar, az0<T> az0Var, l80 l80Var, hg1 hg1Var, hs0 hs0Var, y30 y30Var, Executor executor, ur0 ur0Var, mv0 mv0Var) {
        this.f3618a = fr0Var;
        this.f3619b = mg1Var;
        this.f3620c = bk1Var;
        this.f3621d = iwVar;
        this.f3622e = az0Var;
        this.f = l80Var;
        this.g = hg1Var;
        this.h = hs0Var;
        this.i = y30Var;
        this.j = executor;
        this.k = ur0Var;
        this.l = mv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    public final ct1<hg1> a(ct1<xh> ct1Var) {
        bk1 bk1Var;
        ct1 ct1VarS;
        vj1 vj1Var = vj1.SERVER_TRANSACTION;
        hg1 hg1Var = this.g;
        if (hg1Var != null) {
            bk1Var = this.f3620c;
            ct1VarS = hu0.a(hg1Var);
        } else {
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            fn2 fn2Var = uVar.i;
            Objects.requireNonNull(fn2Var);
            o2<Boolean> o2Var = w2.c2;
            ct2 ct2Var = ct2.j;
            if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
                synchronized (fn2Var.f4604b) {
                    fn2Var.d();
                    op1 op1Var = c.d.b.a.a.v.b.g1.i;
                    op1Var.removeCallbacks(fn2Var.f4603a);
                    op1Var.postDelayed(fn2Var.f4603a, ((Long) ct2Var.f.a(w2.d2)).longValue());
                }
            }
            if (this.f3619b.f6045d.t == null) {
                sj1<I> sj1VarA = this.f3620c.a(vj1Var, ct1Var);
                final ur0 ur0Var = this.k;
                return sj1VarA.b(new is1(ur0Var) { // from class: c.d.b.a.e.a.w10

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ur0 f8068a;

                    {
                        this.f8068a = ur0Var;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) {
                        return this.f8068a.a((xh) obj);
                    }
                }, sj1VarA.f.f7504a).f();
            }
            bk1Var = this.f3620c;
            final fr0 fr0Var = this.f3618a;
            Objects.requireNonNull(fr0Var);
            zb zbVarB = uVar.p.b(fr0Var.f4627a, fr0Var.f4628b);
            vb<JSONObject> vbVar = wb.f8120b;
            final ec ecVar = new ec(zbVarB.f8726a, "google.afma.response.normalize", vbVar, vbVar);
            final vr2 vr2Var = fr0Var.f4629c.f6045d.t;
            if (((Boolean) ct2Var.f.a(w2.n4)).booleanValue()) {
                if (vr2Var != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(vr2Var.f8013b);
                        JSONObject jSONObject2 = new JSONObject(vr2Var.f8014c);
                        String strOptString = jSONObject.optString("request_id", "");
                        String strOptString2 = jSONObject2.optString("request_id", "");
                        if (!TextUtils.isEmpty(strOptString2) && strOptString.equals(strOptString2)) {
                            ct1VarS = hu0.s(hu0.s(hu0.s(hu0.a(""), new is1(fr0Var, vr2Var) { // from class: c.d.b.a.e.a.cr0

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final vr2 f3963a;

                                {
                                    this.f3963a = vr2Var;
                                }

                                @Override // c.d.b.a.e.a.is1
                                public final ct1 a(Object obj) throws JSONException {
                                    vr2 vr2Var2 = this.f3963a;
                                    String str = vr2Var2.f8013b;
                                    String str2 = vr2Var2.f8014c;
                                    JSONObject jSONObject3 = new JSONObject();
                                    JSONObject jSONObject4 = new JSONObject();
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("headers", new JSONObject());
                                    jSONObject5.put("body", str);
                                    jSONObject4.put("base_url", "");
                                    jSONObject4.put("signals", new JSONObject(str2));
                                    jSONObject3.put("request", jSONObject4);
                                    jSONObject3.put("response", jSONObject5);
                                    jSONObject3.put("flags", new JSONObject());
                                    return hu0.a(jSONObject3);
                                }
                            }, fr0Var.f4630d), new is1(ecVar) { // from class: c.d.b.a.e.a.dr0

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final ec f4164a;

                                {
                                    this.f4164a = ecVar;
                                }

                                /*  JADX ERROR: Type inference failed with stack overflow
                                    jadx.core.utils.exceptions.JadxOverflowException
                                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                                    */
                                @Override // c.d.b.a.e.a.is1
                                public final c.d.b.a.e.a.ct1 a(java.lang.Object r2) {
                                    /*
                                        r1 = this;
                                        c.d.b.a.e.a.ec r0 = r1.f4164a
                                        org.json.JSONObject r2 = (org.json.JSONObject) r2
                                        c.d.b.a.e.a.ct1 r2 = r0.b(r2)
                                        return r2
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.dr0.a(java.lang.Object):c.d.b.a.e.a.ct1");
                                }
                            }, fr0Var.f4630d), new is1(fr0Var) { // from class: c.d.b.a.e.a.er0

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final fr0 f4398a;

                                {
                                    this.f4398a = fr0Var;
                                }

                                @Override // c.d.b.a.e.a.is1
                                public final ct1 a(Object obj) {
                                    return hu0.a(new hg1(new eg1(this.f4398a.f4629c), gg1.a(new StringReader(((JSONObject) obj).toString()))));
                                }
                            }, fr0Var.f4630d);
                        }
                    } catch (JSONException unused) {
                    }
                }
                ct1VarS = new xs1(new yy0(14, "Mismatch request IDs."));
            } else {
                ct1VarS = hu0.s(hu0.s(hu0.s(hu0.a(""), new is1(fr0Var, vr2Var) { // from class: c.d.b.a.e.a.cr0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final vr2 f3963a;

                    {
                        this.f3963a = vr2Var;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) throws JSONException {
                        vr2 vr2Var2 = this.f3963a;
                        String str = vr2Var2.f8013b;
                        String str2 = vr2Var2.f8014c;
                        JSONObject jSONObject3 = new JSONObject();
                        JSONObject jSONObject4 = new JSONObject();
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("headers", new JSONObject());
                        jSONObject5.put("body", str);
                        jSONObject4.put("base_url", "");
                        jSONObject4.put("signals", new JSONObject(str2));
                        jSONObject3.put("request", jSONObject4);
                        jSONObject3.put("response", jSONObject5);
                        jSONObject3.put("flags", new JSONObject());
                        return hu0.a(jSONObject3);
                    }
                }, fr0Var.f4630d), new is1(ecVar) { // from class: c.d.b.a.e.a.dr0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final ec f4164a;

                    {
                        this.f4164a = ecVar;
                    }

                    /*  JADX ERROR: Type inference failed with stack overflow
                        jadx.core.utils.exceptions.JadxOverflowException
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        */
                    @Override // c.d.b.a.e.a.is1
                    public final c.d.b.a.e.a.ct1 a(java.lang.Object r2) {
                        /*
                            r1 = this;
                            c.d.b.a.e.a.ec r0 = r1.f4164a
                            org.json.JSONObject r2 = (org.json.JSONObject) r2
                            c.d.b.a.e.a.ct1 r2 = r0.b(r2)
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.dr0.a(java.lang.Object):c.d.b.a.e.a.ct1");
                    }
                }, fr0Var.f4630d), new is1(fr0Var) { // from class: c.d.b.a.e.a.er0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final fr0 f4398a;

                    {
                        this.f4398a = fr0Var;
                    }

                    @Override // c.d.b.a.e.a.is1
                    public final ct1 a(Object obj) {
                        return hu0.a(new hg1(new eg1(this.f4398a.f4629c), gg1.a(new StringReader(((JSONObject) obj).toString()))));
                    }
                }, fr0Var.f4630d);
            }
        }
        return wh1.q(ct1VarS, vj1Var, bk1Var).f();
    }

    public final ct1<hg1> b() {
        return a(this.i.b());
    }

    public final ct1<T> c(ct1<hg1> ct1Var) {
        sj1<I> sj1VarA = this.f3620c.a(vj1.RENDERER, ct1Var);
        sj1 sj1VarA2 = sj1VarA.b(new nj1(new gj1(this) { // from class: c.d.b.a.e.a.x10

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b20 f8280a;

            {
                this.f8280a = this;
            }

            @Override // c.d.b.a.e.a.gj1
            public final Object a(Object obj) {
                hg1 hg1Var = (hg1) obj;
                iw iwVar = this.f8280a.f3621d;
                Objects.requireNonNull(iwVar);
                for (fg1 fg1Var : hg1Var.f4989b.f4771c) {
                    if (iwVar.f5275a.containsKey(fg1Var.f4548a)) {
                        iwVar.f5275a.get(fg1Var.f4548a).u(fg1Var.f4549b);
                    } else if (iwVar.f5276b.containsKey(fg1Var.f4548a)) {
                        jw jwVar = iwVar.f5276b.get(fg1Var.f4548a);
                        JSONObject jSONObject = fg1Var.f4549b;
                        HashMap map = new HashMap();
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            String strOptString = jSONObject.optString(next);
                            if (strOptString != null) {
                                map.put(next, strOptString);
                            }
                        }
                        jwVar.a(map);
                    }
                }
                return hg1Var;
            }
        }), sj1VarA.f.f7504a).a(this.f3622e);
        o2<Boolean> o2Var = w2.d3;
        ct2 ct2Var = ct2.j;
        if (!((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            sj1VarA2 = sj1VarA2.e(((Integer) ct2Var.f.a(w2.e3)).intValue(), TimeUnit.SECONDS);
        }
        return sj1VarA2.f();
    }
}
