package c.d.b.a.e.a;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class xs0 extends rh {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f8427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ii f8428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hw f8429e;
    public final HashMap<String, us0> f;
    public final ji g;

    public xs0(Context context, Executor executor, ji jiVar, hw hwVar, ii iiVar, HashMap<String, us0> map) {
        w2.a(context);
        this.f8426b = context;
        this.f8427c = executor;
        this.g = jiVar;
        this.f8428d = iiVar;
        this.f8429e = hwVar;
        this.f = map;
    }

    public static ct1<JSONObject> H3(xh xhVar, bk1 bk1Var, final eu euVar) {
        is1 is1Var = new is1(euVar) { // from class: c.d.b.a.e.a.ls0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final eu f5913a;

            {
                this.f5913a = euVar;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                eu euVar2 = this.f5913a;
                Objects.requireNonNull(euVar2);
                dt1 dt1Var = zm.f8791a;
                Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
                rl rlVar = new rl();
                String str = euVar2.f4413a.f6219a.f8374e;
                Objects.requireNonNull(str, "Cannot return null from a non-@Nullable @Provides method");
                g71 g71Var = new g71(new da1(rlVar, dt1Var, str), 0L, euVar2.u.m.a());
                qg qgVar = new qg();
                ScheduledExecutorService scheduledExecutorServiceA = euVar2.u.m.a();
                Context context = euVar2.u.f5086b.f4406b;
                Objects.requireNonNull(context, "Cannot return null from a non-@Nullable @Provides method");
                g71 g71Var2 = new g71(new ka1(qgVar, scheduledExecutorServiceA, context), ((Long) ct2.j.f.a(w2.Z1)).longValue(), euVar2.u.m.a());
                tl tlVar = new tl();
                Context context2 = euVar2.u.f5086b.f4406b;
                Objects.requireNonNull(context2, "Cannot return null from a non-@Nullable @Provides method");
                g71 g71Var3 = new g71(new d91(tlVar, context2, euVar2.u.m.a(), dt1Var, euVar2.f4413a.f6220b), 0L, euVar2.u.m.a());
                g71 g71Var4 = new g71(new ua1(dt1Var), 0L, euVar2.u.m.a());
                o81 o81Var = ra1.f7046a;
                Context context3 = euVar2.u.f5086b.f4406b;
                Objects.requireNonNull(context3, "Cannot return null from a non-@Nullable @Provides method");
                String str2 = euVar2.f4413a.f6219a.f8374e;
                Objects.requireNonNull(str2, "Cannot return null from a non-@Nullable @Provides method");
                l91 l91Var = new l91(context3, str2, dt1Var);
                mn2 mn2Var = new mn2();
                Context context4 = euVar2.u.f5086b.f4406b;
                Objects.requireNonNull(context4, "Cannot return null from a non-@Nullable @Provides method");
                tl tlVar2 = new tl();
                int i = euVar2.f4413a.f6220b;
                Context context5 = euVar2.u.f5086b.f4406b;
                Objects.requireNonNull(context5, "Cannot return null from a non-@Nullable @Provides method");
                oq1<o81> oq1VarR = oq1.r(g71Var, g71Var2, g71Var3, g71Var4, o81Var, l91Var, new v91(mn2Var, dt1Var, context4), euVar2.b(), euVar2.c(), new r91(tlVar2, context5, euVar2.u.X.a(), euVar2.u.m.a(), dt1Var), (o81) euVar2.u.v0.a());
                JSONObject jSONObjectD = c.d.b.a.a.v.u.B.f3184c.D((Bundle) obj);
                ArrayList arrayList = new ArrayList(oq1VarR.size());
                for (o81 o81Var2 : oq1VarR) {
                    ct1 ct1VarZza = o81Var2.zza();
                    if (i4.f5120a.d().booleanValue()) {
                        ct1VarZza.d(new p81(o81Var2, c.d.b.a.a.v.u.B.j.c()), zm.f);
                    }
                    arrayList.add(ct1VarZza);
                }
                return hu0.v(arrayList).a(new q81(arrayList, jSONObjectD), dt1Var);
            }
        };
        gj1 gj1Var = ms0.f6135a;
        sj1<I> sj1VarA = bk1Var.a(vj1.GMS_SIGNALS, hu0.a(xhVar.f8371b));
        sj1 sj1VarB = sj1VarA.b(is1Var, sj1VarA.f.f7504a);
        return sj1VarB.b(new nj1(gj1Var), sj1VarB.f.f7504a).f();
    }

    public static ct1<ai> I3(ct1<JSONObject> ct1Var, bk1 bk1Var, zb zbVar) {
        ec ecVar = new ec(zbVar.f8726a, "AFMA_getAdDictionary", wb.f8120b, ns0.f6344a);
        sj1<I> sj1VarA = bk1Var.a(vj1.BUILD_URL, ct1Var);
        return sj1VarA.b(ecVar, sj1VarA.f.f7504a).f();
    }

    @Override // c.d.b.a.e.a.sh
    public final void A2(String str, wh whVar) {
        J3(F3(str), whVar);
    }

    public final ct1<InputStream> D3(xh xhVar, int i) {
        us0 us0VarRemove;
        String str;
        sj1 sj1VarA;
        vj1 vj1Var = vj1.PRE_PROCESS;
        vj1 vj1Var2 = vj1.HTTP;
        zb zbVarA = c.d.b.a.a.v.u.B.p.a(this.f8426b, tm.t());
        eu euVarA = ((ct) this.f8429e).a(new na1(xhVar, i));
        ec ecVar = new ec(zbVarA.f8726a, "google.afma.response.normalize", ws0.f8229d, wb.f8121c);
        bt0 bt0Var = new bt0(this.f8426b, xhVar.f8372c.f7519b, this.g, xhVar.h);
        bk1 bk1VarA = euVarA.a();
        if (l4.f5766a.d().booleanValue()) {
            String str2 = xhVar.k;
            if (str2 == null || str2.isEmpty()) {
                us0VarRemove = null;
            } else {
                us0VarRemove = this.f.remove(xhVar.k);
                if (us0VarRemove == null) {
                    str = "Request contained a PoolKey but no matching parameters were found.";
                    b.v.c.w0(str);
                    us0VarRemove = null;
                }
            }
        } else {
            String str3 = xhVar.k;
            if (str3 != null && !str3.isEmpty()) {
                str = "Request contained a PoolKey but split request is disabled.";
                b.v.c.w0(str);
            }
            us0VarRemove = null;
        }
        if (us0VarRemove == null) {
            final ct1<JSONObject> ct1VarH3 = H3(xhVar, bk1VarA, euVarA);
            final ct1<ai> ct1VarI3 = I3(ct1VarH3, bk1VarA, zbVarA);
            sj1 sj1VarA2 = bk1VarA.b(vj1Var2, ct1VarI3, ct1VarH3).a(new Callable(ct1VarH3, ct1VarI3) { // from class: c.d.b.a.e.a.is0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final ct1 f5257a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ct1 f5258b;

                {
                    this.f5257a = ct1VarH3;
                    this.f5258b = ct1VarI3;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new zs0((JSONObject) this.f5257a.get(), (ai) this.f5258b.get());
                }
            });
            final ij1 ij1VarF = sj1VarA2.b(new nj1(bt0Var), sj1VarA2.f.f7504a).f();
            sj1VarA = bk1VarA.b(vj1Var, ct1VarH3, ct1VarI3, ij1VarF).a(new Callable(ij1VarF, ct1VarH3, ct1VarI3) { // from class: c.d.b.a.e.a.js0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final ct1 f5478a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ct1 f5479b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final ct1 f5480c;

                {
                    this.f5478a = ij1VarF;
                    this.f5479b = ct1VarH3;
                    this.f5480c = ct1VarI3;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new ws0((at0) this.f5478a.get(), (JSONObject) this.f5479b.get(), (ai) this.f5480c.get());
                }
            });
        } else {
            sj1<I> sj1VarA3 = bk1VarA.a(vj1Var2, hu0.a(new zs0(us0VarRemove.f7781b, us0VarRemove.f7780a)));
            final ij1 ij1VarF2 = sj1VarA3.b(new nj1(bt0Var), sj1VarA3.f.f7504a).f();
            final ct1<?> ct1VarA = hu0.a(us0VarRemove);
            sj1VarA = bk1VarA.b(vj1Var, ij1VarF2, ct1VarA).a(new Callable(ij1VarF2, ct1VarA) { // from class: c.d.b.a.e.a.ks0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final ct1 f5713a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final ct1 f5714b;

                {
                    this.f5713a = ij1VarF2;
                    this.f5714b = ct1VarA;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ct1 ct1Var = this.f5713a;
                    ct1 ct1Var2 = this.f5714b;
                    return new ws0((at0) ct1Var.get(), ((us0) ct1Var2.get()).f7781b, ((us0) ct1Var2.get()).f7780a);
                }
            });
        }
        return sj1VarA.b(ecVar, sj1VarA.f.f7504a).f();
    }

    public final ct1<InputStream> E3(xh xhVar, int i) {
        if (!l4.f5766a.d().booleanValue()) {
            return new xs1(new Exception("Split request is disabled."));
        }
        xh1 xh1Var = xhVar.j;
        if (xh1Var == null) {
            return new xs1(new Exception("Pool configuration missing from request."));
        }
        if (xh1Var.f == 0 || xh1Var.g == 0) {
            return new xs1(new Exception("Caching is disabled."));
        }
        zb zbVarA = c.d.b.a.a.v.u.B.p.a(this.f8426b, tm.t());
        eu euVarA = ((ct) this.f8429e).a(new na1(xhVar, i));
        bk1 bk1VarA = euVarA.a();
        final ct1<JSONObject> ct1VarH3 = H3(xhVar, bk1VarA, euVarA);
        final ct1<ai> ct1VarI3 = I3(ct1VarH3, bk1VarA, zbVarA);
        return bk1VarA.b(vj1.GET_URL_AND_CACHE_KEY, ct1VarH3, ct1VarI3).a(new Callable(this, ct1VarI3, ct1VarH3) { // from class: c.d.b.a.e.a.ps0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final xs0 f6749a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ct1 f6750b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ct1 f6751c;

            {
                this.f6749a = this;
                this.f6750b = ct1VarI3;
                this.f6751c = ct1VarH3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                xs0 xs0Var = this.f6749a;
                ct1 ct1Var = this.f6750b;
                ct1 ct1Var2 = this.f6751c;
                Objects.requireNonNull(xs0Var);
                String str = ((ai) ct1Var.get()).i;
                xs0Var.f.put(str, new us0((ai) ct1Var.get(), (JSONObject) ct1Var2.get()));
                return new ByteArrayInputStream(str.getBytes(sp1.f7343a));
            }
        }).f();
    }

    public final ct1<InputStream> F3(String str) {
        if (!l4.f5766a.d().booleanValue()) {
            return new xs1(new Exception("Split request is disabled."));
        }
        ss0 ss0Var = new ss0();
        if (this.f.remove(str) != null) {
            return hu0.a(ss0Var);
        }
        String strValueOf = String.valueOf(str);
        return new xs1(new Exception(strValueOf.length() != 0 ? "URL to be removed not found for cache key: ".concat(strValueOf) : new String("URL to be removed not found for cache key: ")));
    }

    public final ct1<InputStream> G3(xh xhVar, int i) {
        zb zbVarA = c.d.b.a.a.v.u.B.p.a(this.f8426b, tm.t());
        if (!q4.f6808a.d().booleanValue()) {
            return new xs1(new Exception("Signal collection disabled."));
        }
        eu euVarA = ((ct) this.f8429e).a(new na1(xhVar, i));
        Object objA = euVarA.u.v0.a();
        i91 i91VarC = euVarA.c();
        ha1 ha1VarB = euVarA.b();
        m92 m92VarC = p92.c(euVarA.f4415c);
        m92 m92VarC2 = p92.c(euVarA.f4417e);
        m92 m92VarC3 = p92.c(euVarA.f);
        m92 m92VarC4 = p92.c(euVarA.g);
        p92.c(euVarA.h);
        m92 m92VarC5 = p92.c(euVarA.i);
        m92 m92VarC6 = p92.c(euVarA.j);
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        euVarA.u.m.a();
        HashSet hashSet = new HashSet();
        hashSet.add((z91) objA);
        hashSet.add(i91VarC);
        hashSet.add(ha1VarB);
        o2<Boolean> o2Var = w2.n3;
        ct2 ct2Var = ct2.j;
        if (((Boolean) ct2Var.f.a(o2Var)).booleanValue()) {
            hashSet.add((o81) m92VarC.a());
        }
        if (((Boolean) ct2Var.f.a(w2.o3)).booleanValue()) {
            hashSet.add((o81) m92VarC2.a());
        }
        if (((Boolean) ct2Var.f.a(w2.p3)).booleanValue()) {
            hashSet.add((o81) m92VarC3.a());
        }
        if (((Boolean) ct2Var.f.a(w2.q3)).booleanValue()) {
            hashSet.add((o81) m92VarC4.a());
        }
        if (((Boolean) ct2Var.f.a(w2.s3)).booleanValue()) {
            hashSet.add((o81) m92VarC5.a());
        }
        if (((Boolean) ct2Var.f.a(w2.t3)).booleanValue()) {
            hashSet.add((o81) m92VarC6.a());
        }
        final r81 r81Var = new r81(dt1Var, hashSet);
        ec ecVar = new ec(zbVarA.f8726a, "google.afma.request.getSignals", wb.f8120b, wb.f8121c);
        sj1<I> sj1VarA = euVarA.a().a(vj1.GET_SIGNALS, hu0.a(xhVar.f8371b));
        sj1 sj1VarB = sj1VarA.b(new is1(r81Var) { // from class: c.d.b.a.e.a.qs0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final r81 f6943a;

            {
                this.f6943a = r81Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                return this.f6943a.a(c.d.b.a.a.v.u.B.f3184c.D((Bundle) obj));
            }
        }, sj1VarA.f.f7504a);
        sj1 sj1VarA2 = sj1VarB.f.a(vj1.JS_SIGNALS, sj1VarB.f());
        return sj1VarA2.b(ecVar, sj1VarA2.f.f7504a).f();
    }

    public final void J3(ct1<InputStream> ct1Var, wh whVar) {
        ct1 ct1VarS = hu0.s(ct1Var, new is1(this) { // from class: c.d.b.a.e.a.rs0
            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) throws IOException {
                ParcelFileDescriptor[] parcelFileDescriptorArrCreatePipe = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorArrCreatePipe[0];
                zm.f8791a.execute(new Runnable((InputStream) obj, parcelFileDescriptorArrCreatePipe[1]) { // from class: c.d.b.a.e.a.bh1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final InputStream f3718b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final ParcelFileDescriptor f3719c;

                    {
                        this.f3718b = inputStream;
                        this.f3719c = parcelFileDescriptor;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        InputStream inputStream = this.f3718b;
                        try {
                            try {
                                ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = new ParcelFileDescriptor.AutoCloseOutputStream(this.f3719c);
                                try {
                                    b.v.c.m(inputStream, autoCloseOutputStream, false, 1024);
                                    autoCloseOutputStream.close();
                                    inputStream.close();
                                } catch (Throwable th) {
                                    try {
                                        autoCloseOutputStream.close();
                                    } catch (Throwable th2) {
                                        e32.f4247a.a(th, th2);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (Throwable th4) {
                                        e32.f4247a.a(th3, th4);
                                    }
                                }
                                throw th3;
                            }
                        } catch (IOException unused) {
                        }
                    }
                });
                return hu0.a(parcelFileDescriptor);
            }
        }, zm.f8791a);
        ts0 ts0Var = new ts0(whVar);
        dt1 dt1Var = zm.f;
        ((ur1) ct1VarS).d(new vs1(ct1VarS, ts0Var), dt1Var);
    }

    @Override // c.d.b.a.e.a.sh
    public final void W0(xh xhVar, wh whVar) {
        ct1<InputStream> ct1VarD3 = D3(xhVar, Binder.getCallingUid());
        J3(ct1VarD3, whVar);
        ((ij1) ct1VarD3).f5206d.d(new Runnable(this) { // from class: c.d.b.a.e.a.os0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final xs0 f6542b;

            {
                this.f6542b = this;
            }

            /*  JADX ERROR: Type inference failed with stack overflow
                jadx.core.utils.exceptions.JadxOverflowException
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                */
            @Override // java.lang.Runnable
            public final void run() {
                /*
                    r5 = this;
                    c.d.b.a.e.a.xs0 r0 = r5.f6542b
                    c.d.b.a.e.a.ii r0 = r0.f8428d
                    c.d.b.a.e.a.hi r0 = (c.d.b.a.e.a.hi) r0
                    java.lang.Object r1 = r0.f5004a
                    monitor-enter(r1)
                    android.content.SharedPreferences r2 = r0.f5006c     // Catch: java.lang.Throwable -> L60
                    if (r2 == 0) goto Le
                    goto L19
                Le:
                    android.content.Context r2 = r0.f5005b     // Catch: java.lang.Throwable -> L60
                    java.lang.String r3 = "google_ads_flags_meta"
                    r4 = 0
                    android.content.SharedPreferences r2 = r2.getSharedPreferences(r3, r4)     // Catch: java.lang.Throwable -> L60
                    r0.f5006c = r2     // Catch: java.lang.Throwable -> L60
                L19:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L60
                    android.content.SharedPreferences r1 = r0.f5006c
                    java.lang.String r2 = "js_last_update"
                    r3 = 0
                    long r1 = r1.getLong(r2, r3)
                    c.d.b.a.a.v.u r3 = c.d.b.a.a.v.u.B
                    c.d.b.a.b.k.b r3 = r3.j
                    long r3 = r3.a()
                    long r3 = r3 - r1
                    c.d.b.a.e.a.v3<java.lang.Long> r1 = c.d.b.a.e.a.h4.f4918b
                    java.lang.Object r1 = r1.d()
                    java.lang.Long r1 = (java.lang.Long) r1
                    long r1 = r1.longValue()
                    int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r1 >= 0) goto L43
                    r0 = 0
                    c.d.b.a.e.a.ct1 r0 = c.d.b.a.e.a.hu0.a(r0)
                    goto L5a
                L43:
                    android.content.Context r1 = r0.f5005b
                    org.json.JSONObject r1 = c.d.b.a.e.a.hi.a(r1)
                    c.d.b.a.e.a.ec<org.json.JSONObject, org.json.JSONObject> r2 = r0.f5007d
                    c.d.b.a.e.a.ct1 r1 = r2.b(r1)
                    c.d.b.a.e.a.gi r2 = new c.d.b.a.e.a.gi
                    r2.<init>(r0)
                    c.d.b.a.e.a.dt1 r0 = c.d.b.a.e.a.zm.f
                    c.d.b.a.e.a.ct1 r0 = c.d.b.a.e.a.hu0.t(r1, r2, r0)
                L5a:
                    java.lang.String r1 = "persistFlags"
                    b.v.c.v0(r0, r1)
                    return
                L60:
                    r0 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L60
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.os0.run():void");
            }
        }, this.f8427c);
    }

    @Override // c.d.b.a.e.a.sh
    public final void k1(xh xhVar, wh whVar) {
        J3(E3(xhVar, Binder.getCallingUid()), whVar);
    }

    @Override // c.d.b.a.e.a.sh
    public final void x0(xh xhVar, wh whVar) {
        J3(G3(xhVar, Binder.getCallingUid()), whVar);
    }
}
