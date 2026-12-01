package c.d.b.a.f.b;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class y4 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a6 f9842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w4 f9843c;

    public y4(w4 w4Var, a6 a6Var) {
        this.f9843c = w4Var;
        this.f9842b = a6Var;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0306  */
    /* JADX WARN: Code duplicated, block: B:110:0x0343  */
    /* JADX WARN: Code duplicated, block: B:112:0x0369  */
    /* JADX WARN: Code duplicated, block: B:138:0x0474  */
    /* JADX WARN: Code duplicated, block: B:144:0x0499  */
    /* JADX WARN: Code duplicated, block: B:68:0x01de A[PHI: r1 r9
      0x01de: PHI (r1v136 c.d.b.a.f.b.d) = (r1v135 c.d.b.a.f.b.d), (r1v140 c.d.b.a.f.b.d) binds: [B:67:0x01dc, B:59:0x01bf] A[DONT_GENERATE, DONT_INLINE]
      0x01de: PHI (r9v5 int) = (r9v4 int), (r9v7 int) binds: [B:67:0x01dc, B:59:0x01bf] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String string;
        String str2;
        f4 f4VarJ;
        f4 f4VarJ2;
        Boolean boolX;
        boolean zD;
        d dVarG;
        String strConcat;
        u3 u3Var;
        w4 w4Var = this.f9843c;
        a6 a6Var = this.f9842b;
        w4Var.n().b();
        j jVar = new j(w4Var);
        jVar.p();
        w4Var.u = jVar;
        p3 p3Var = new p3(w4Var, a6Var.f);
        p3Var.u();
        w4Var.v = p3Var;
        o3 o3Var = new o3(w4Var);
        o3Var.u();
        w4Var.s = o3Var;
        s7 s7Var = new s7(w4Var);
        s7Var.u();
        w4Var.t = s7Var;
        w4Var.l.q();
        w4Var.h.q();
        w4Var.w = new o4(w4Var);
        p3 p3Var2 = w4Var.v;
        if (p3Var2.f9334b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        p3Var2.w();
        p3Var2.f9757a.F.incrementAndGet();
        boolean z = true;
        p3Var2.f9334b = true;
        w4Var.l().l.b("App measurement initialized, version", 33025L);
        w4Var.l().l.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        p3Var.t();
        String str3 = p3Var.f9656c;
        if (TextUtils.isEmpty(w4Var.f9795b)) {
            if (w4Var.t().s0(str3)) {
                u3Var = w4Var.l().l;
                strConcat = "Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.";
            } else {
                u3 u3Var2 = w4Var.l().l;
                String strValueOf = String.valueOf(str3);
                strConcat = strValueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(strValueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ");
                u3Var = u3Var2;
            }
            u3Var.a(strConcat);
        }
        w4Var.l().m.a("Debug-level message logging enabled");
        if (w4Var.E != w4Var.F.get()) {
            w4Var.l().f.c("Not all components initialized", Integer.valueOf(w4Var.E), Integer.valueOf(w4Var.F.get()));
        }
        w4Var.x = true;
        w4 w4Var2 = this.f9843c;
        c.d.b.a.e.d.e eVar = this.f9842b.g;
        d dVar = d.f9346c;
        w4Var2.n().b();
        if (c.d.b.a.e.d.v8.a() && w4Var2.g.j(r.H0)) {
            d dVarY = w4Var2.j().y();
            f4 f4VarJ3 = w4Var2.j();
            f4VarJ3.b();
            int i = f4VarJ3.w().getInt("consent_source", 100);
            int i2 = 40;
            if (w4Var2.g.j(r.I0)) {
                c cVar = w4Var2.g;
                Objects.requireNonNull(cVar);
                Boolean boolV = (c.d.b.a.e.d.v8.a() && cVar.j(r.I0)) ? cVar.v("google_analytics_default_allow_ad_storage") : null;
                c cVar2 = w4Var2.g;
                Objects.requireNonNull(cVar2);
                Boolean boolV2 = (c.d.b.a.e.d.v8.a() && cVar2.j(r.I0)) ? cVar2.v("google_analytics_default_allow_analytics_storage") : null;
                if (!(boolV == null && boolV2 == null) && w4Var2.j().t(20)) {
                    dVarG = new d(boolV, boolV2);
                    i2 = 20;
                } else {
                    p3 p3VarZ = w4Var2.z();
                    p3VarZ.t();
                    if (!TextUtils.isEmpty(p3VarZ.k) && (i == 30 || i == 40)) {
                        w4Var2.s().A(dVar, 20, w4Var2.G);
                    } else if (eVar != null && eVar.h != null && w4Var2.j().t(40)) {
                        dVarG = d.g(eVar.h);
                        if (dVarG.equals(dVar)) {
                        }
                    }
                    i2 = 0;
                    dVarG = null;
                }
                if (dVarG != null) {
                    dVarY = dVarG;
                    w4Var2.s().A(dVarY, i2, w4Var2.G);
                }
            } else if (eVar != null && eVar.h != null && w4Var2.j().t(40)) {
                dVarG = d.g(eVar.h);
                if (!dVarG.equals(dVar)) {
                    dVarY = dVarG;
                    w4Var2.s().A(dVarY, i2, w4Var2.G);
                }
            }
            w4Var2.s().z(dVarY);
        }
        if (w4Var2.j().f9401e.a() == 0) {
            w4Var2.j().f9401e.b(w4Var2.n.a());
        }
        if (Long.valueOf(w4Var2.j().j.a()).longValue() == 0) {
            w4Var2.l().n.b("Persisting first open", Long.valueOf(w4Var2.G));
            w4Var2.j().j.b(w4Var2.G);
        }
        if (w4Var2.g.j(r.D0)) {
            ca caVar = w4Var2.s().n;
            if (caVar.c() && caVar.b()) {
                caVar.f9345a.j().A.b(null);
            }
        }
        if (w4Var2.h()) {
            p3 p3VarZ2 = w4Var2.z();
            p3VarZ2.t();
            if (TextUtils.isEmpty(p3VarZ2.k)) {
                p3 p3VarZ3 = w4Var2.z();
                p3VarZ3.t();
                if (!TextUtils.isEmpty(p3VarZ3.l)) {
                    w4Var2.t();
                    p3 p3VarZ4 = w4Var2.z();
                    p3VarZ4.t();
                    str = p3VarZ4.k;
                    f4 f4VarJ4 = w4Var2.j();
                    f4VarJ4.b();
                    string = f4VarJ4.w().getString("gmp_app_id", null);
                    p3 p3VarZ5 = w4Var2.z();
                    p3VarZ5.t();
                    str2 = p3VarZ5.l;
                    f4VarJ = w4Var2.j();
                    f4VarJ.b();
                    if (w9.d0(str, string, str2, f4VarJ.w().getString("admob_app_id", null))) {
                        w4Var2.l().l.a("Rechecking which service to use due to a GMP App Id change");
                        f4VarJ2 = w4Var2.j();
                        f4VarJ2.b();
                        boolX = f4VarJ2.x();
                        SharedPreferences.Editor editorEdit = f4VarJ2.w().edit();
                        editorEdit.clear();
                        editorEdit.apply();
                        if (boolX != null) {
                            f4VarJ2.s(boolX);
                        }
                        w4.p(w4Var2.s);
                        w4Var2.s.y();
                        w4Var2.t.D();
                        w4Var2.t.C();
                        w4Var2.j().j.b(w4Var2.G);
                        w4Var2.j().l.b(null);
                    }
                    f4 f4VarJ5 = w4Var2.j();
                    p3 p3VarZ6 = w4Var2.z();
                    p3VarZ6.t();
                    String str4 = p3VarZ6.k;
                    f4VarJ5.b();
                    SharedPreferences.Editor editorEdit2 = f4VarJ5.w().edit();
                    editorEdit2.putString("gmp_app_id", str4);
                    editorEdit2.apply();
                    f4 f4VarJ6 = w4Var2.j();
                    p3 p3VarZ7 = w4Var2.z();
                    p3VarZ7.t();
                    String str5 = p3VarZ7.l;
                    f4VarJ6.b();
                    SharedPreferences.Editor editorEdit3 = f4VarJ6.w().edit();
                    editorEdit3.putString("admob_app_id", str5);
                    editorEdit3.apply();
                }
            } else {
                w4Var2.t();
                p3 p3VarZ8 = w4Var2.z();
                p3VarZ8.t();
                str = p3VarZ8.k;
                f4 f4VarJ7 = w4Var2.j();
                f4VarJ7.b();
                string = f4VarJ7.w().getString("gmp_app_id", null);
                p3 p3VarZ9 = w4Var2.z();
                p3VarZ9.t();
                str2 = p3VarZ9.l;
                f4VarJ = w4Var2.j();
                f4VarJ.b();
                if (w9.d0(str, string, str2, f4VarJ.w().getString("admob_app_id", null))) {
                    w4Var2.l().l.a("Rechecking which service to use due to a GMP App Id change");
                    f4VarJ2 = w4Var2.j();
                    f4VarJ2.b();
                    boolX = f4VarJ2.x();
                    SharedPreferences.Editor editorEdit4 = f4VarJ2.w().edit();
                    editorEdit4.clear();
                    editorEdit4.apply();
                    if (boolX != null) {
                        f4VarJ2.s(boolX);
                    }
                    w4.p(w4Var2.s);
                    w4Var2.s.y();
                    w4Var2.t.D();
                    w4Var2.t.C();
                    w4Var2.j().j.b(w4Var2.G);
                    w4Var2.j().l.b(null);
                }
                f4 f4VarJ8 = w4Var2.j();
                p3 p3VarZ10 = w4Var2.z();
                p3VarZ10.t();
                String str6 = p3VarZ10.k;
                f4VarJ8.b();
                SharedPreferences.Editor editorEdit5 = f4VarJ8.w().edit();
                editorEdit5.putString("gmp_app_id", str6);
                editorEdit5.apply();
                f4 f4VarJ9 = w4Var2.j();
                p3 p3VarZ11 = w4Var2.z();
                p3VarZ11.t();
                String str7 = p3VarZ11.l;
                f4VarJ9.b();
                SharedPreferences.Editor editorEdit6 = f4VarJ9.w().edit();
                editorEdit6.putString("admob_app_id", str7);
                editorEdit6.apply();
            }
            if (c.d.b.a.e.d.v8.a() && w4Var2.g.j(r.H0) && !w4Var2.j().y().k()) {
                w4Var2.j().l.b(null);
            }
            w4Var2.s().g.set(w4Var2.j().l.a());
            if (c.d.b.a.e.d.c9.a() && w4Var2.g.j(r.p0)) {
                w9 w9VarT = w4Var2.t();
                Objects.requireNonNull(w9VarT);
                try {
                    w9VarT.f9757a.f9794a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    z = false;
                }
                if (!z && !TextUtils.isEmpty(w4Var2.j().z.a())) {
                    w4Var2.l().i.a("Remote config removed with active feature rollouts");
                    w4Var2.j().z.b(null);
                }
            }
            p3 p3VarZ12 = w4Var2.z();
            p3VarZ12.t();
            if (TextUtils.isEmpty(p3VarZ12.k)) {
                p3 p3VarZ13 = w4Var2.z();
                p3VarZ13.t();
                if (!TextUtils.isEmpty(p3VarZ13.l)) {
                    zD = w4Var2.d();
                    if (!w4Var2.j().f9399c.contains("deferred_analytics_collection") && !w4Var2.g.w()) {
                        w4Var2.j().v(!zD);
                    }
                    if (zD) {
                        w4Var2.s().N();
                    }
                    w4Var2.r().f9851d.a();
                    w4Var2.x().A(new AtomicReference<>());
                    if (c.d.b.a.e.d.ga.a() && w4Var2.g.j(r.z0)) {
                        s7 s7VarX = w4Var2.x();
                        Bundle bundleA = w4Var2.j().C.a();
                        s7VarX.b();
                        s7VarX.t();
                        s7VarX.z(new c8(s7VarX, bundleA, s7VarX.I(false)));
                    }
                }
            } else {
                zD = w4Var2.d();
                if (!w4Var2.j().f9399c.contains("deferred_analytics_collection")) {
                    w4Var2.j().v(!zD);
                }
                if (zD) {
                    w4Var2.s().N();
                }
                w4Var2.r().f9851d.a();
                w4Var2.x().A(new AtomicReference<>());
                if (c.d.b.a.e.d.ga.a()) {
                    s7 s7VarX2 = w4Var2.x();
                    Bundle bundleA2 = w4Var2.j().C.a();
                    s7VarX2.b();
                    s7VarX2.t();
                    s7VarX2.z(new c8(s7VarX2, bundleA2, s7VarX2.I(false)));
                }
            }
        } else if (w4Var2.d()) {
            if (!w4Var2.t().p0("android.permission.INTERNET")) {
                w4Var2.l().f.a("App is missing INTERNET permission");
            }
            if (!w4Var2.t().p0("android.permission.ACCESS_NETWORK_STATE")) {
                w4Var2.l().f.a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!c.d.b.a.b.l.b.a(w4Var2.f9794a).c() && !w4Var2.g.B()) {
                if (!p4.a(w4Var2.f9794a)) {
                    w4Var2.l().f.a("AppMeasurementReceiver not registered/enabled");
                }
                if (!w9.U(w4Var2.f9794a)) {
                    w4Var2.l().f.a("AppMeasurementService not registered/enabled");
                }
            }
            w4Var2.l().f.a("Uploading is not possible. App measurement disabled");
        }
        w4Var2.j().t.a(w4Var2.g.j(r.Y));
    }
}
