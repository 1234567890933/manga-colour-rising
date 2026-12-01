package c.d.b.a.f.b;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import c.d.b.a.e.a.wh1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class w4 implements v5 {
    public static volatile w4 H;
    public volatile Boolean A;
    public Boolean B;
    public Boolean C;
    public volatile boolean D;
    public int E;
    public final long G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9798e;
    public final ka f;
    public final c g;
    public final f4 h;
    public final s3 i;
    public final t4 j;
    public final y8 k;
    public final w9 l;
    public final q3 m;
    public final c.d.b.a.b.k.b n;
    public final j7 o;
    public final e6 p;
    public final a q;
    public final f7 r;
    public o3 s;
    public s7 t;
    public j u;
    public p3 v;
    public o4 w;
    public Boolean y;
    public long z;
    public boolean x = false;
    public AtomicInteger F = new AtomicInteger(0);

    public w4(a6 a6Var) {
        Context context;
        u3 u3Var;
        String str;
        Bundle bundle;
        boolean z = false;
        Context context2 = a6Var.f9287a;
        ka kaVar = new ka();
        this.f = kaVar;
        wh1.f8157b = kaVar;
        this.f9794a = context2;
        this.f9795b = a6Var.f9288b;
        this.f9796c = a6Var.f9289c;
        this.f9797d = a6Var.f9290d;
        this.f9798e = a6Var.h;
        this.A = a6Var.f9291e;
        this.D = true;
        c.d.b.a.e.d.e eVar = a6Var.g;
        if (eVar != null && (bundle = eVar.h) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = eVar.h.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        synchronized (c.d.b.a.e.d.l2.g) {
            c.d.b.a.e.d.t2 t2Var = c.d.b.a.e.d.l2.h;
            final Context applicationContext = context2.getApplicationContext();
            applicationContext = applicationContext == null ? context2 : applicationContext;
            if (t2Var == null || t2Var.a() != applicationContext) {
                c.d.b.a.e.d.y1.c();
                c.d.b.a.e.d.s2.b();
                synchronized (c.d.b.a.e.d.c2.class) {
                    c.d.b.a.e.d.c2 c2Var = c.d.b.a.e.d.c2.f8909c;
                    if (c2Var != null && (context = c2Var.f8910a) != null && c2Var.f8911b != null) {
                        context.getContentResolver().unregisterContentObserver(c.d.b.a.e.d.c2.f8909c.f8911b);
                    }
                    c.d.b.a.e.d.c2.f8909c = null;
                }
                c.d.b.a.e.d.l2.h = new c.d.b.a.e.d.v1(applicationContext, wh1.v(new c.d.b.a.e.d.z2(applicationContext) { // from class: c.d.b.a.e.d.k2

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final Context f9034b;

                    {
                        this.f9034b = applicationContext;
                    }

                    @Override // c.d.b.a.e.d.z2
                    public final Object zza() {
                        x2 y2Var;
                        Context contextCreateDeviceProtectedStorageContext = this.f9034b;
                        w2<Object> w2Var = w2.f9220b;
                        String str2 = Build.TYPE;
                        String str3 = Build.TAGS;
                        if (!((str2.equals("eng") || str2.equals("userdebug")) && (str3.contains("dev-keys") || str3.contains("test-keys")))) {
                            return w2Var;
                        }
                        if (w1.a() && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                            contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                        }
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            StrictMode.allowThreadDiskWrites();
                            try {
                                File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                y2Var = file.exists() ? new y2(file) : w2Var;
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            } catch (RuntimeException e2) {
                                Log.e("HermeticFileOverrides", "no data dir", e2);
                                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                y2Var = w2Var;
                            }
                            if (!y2Var.b()) {
                                return w2Var;
                            }
                            File file2 = (File) y2Var.c();
                            try {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                try {
                                    HashMap map = new HashMap();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            String strValueOf = String.valueOf(file2);
                                            StringBuilder sb = new StringBuilder(strValueOf.length() + 7);
                                            sb.append("Parsed ");
                                            sb.append(strValueOf);
                                            Log.i("HermeticFileOverrides", sb.toString());
                                            h2 h2Var = new h2(map);
                                            bufferedReader.close();
                                            return new y2(h2Var);
                                        }
                                        String[] strArrSplit = line.split(" ", 3);
                                        if (strArrSplit.length != 3) {
                                            Log.e("HermeticFileOverrides", line.length() != 0 ? "Invalid: ".concat(line) : new String("Invalid: "));
                                        } else {
                                            String str4 = strArrSplit[0];
                                            String strDecode = Uri.decode(strArrSplit[1]);
                                            String strDecode2 = Uri.decode(strArrSplit[2]);
                                            if (!map.containsKey(str4)) {
                                                map.put(str4, new HashMap());
                                            }
                                            ((Map) map.get(str4)).put(strDecode, strDecode2);
                                        }
                                        throw new RuntimeException(e);
                                    }
                                } catch (Throwable th) {
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th2) {
                                        g3.f8972a.a(th, th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException e3) {
                                throw new RuntimeException(e3);
                            }
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th3;
                        }
                    }
                }));
                c.d.b.a.e.d.l2.j.incrementAndGet();
            }
        }
        this.n = c.d.b.a.b.k.d.f3350a;
        Long l = a6Var.i;
        this.G = l != null ? l.longValue() : System.currentTimeMillis();
        this.g = new c(this);
        f4 f4Var = new f4(this);
        f4Var.p();
        this.h = f4Var;
        s3 s3Var = new s3(this);
        s3Var.p();
        this.i = s3Var;
        w9 w9Var = new w9(this);
        w9Var.p();
        this.l = w9Var;
        q3 q3Var = new q3(this);
        q3Var.p();
        this.m = q3Var;
        this.q = new a(this);
        j7 j7Var = new j7(this);
        j7Var.u();
        this.o = j7Var;
        e6 e6Var = new e6(this);
        e6Var.u();
        this.p = e6Var;
        y8 y8Var = new y8(this);
        y8Var.u();
        this.k = y8Var;
        f7 f7Var = new f7(this);
        f7Var.p();
        this.r = f7Var;
        t4 t4Var = new t4(this);
        t4Var.p();
        this.j = t4Var;
        c.d.b.a.e.d.e eVar2 = a6Var.g;
        if (eVar2 != null && eVar2.f8926c != 0) {
            z = true;
        }
        boolean z2 = !z;
        if (context2.getApplicationContext() instanceof Application) {
            e6 e6VarS = s();
            if (e6VarS.f9757a.f9794a.getApplicationContext() instanceof Application) {
                Application application = (Application) e6VarS.f9757a.f9794a.getApplicationContext();
                if (e6VarS.f9376c == null) {
                    e6VarS.f9376c = new a7(e6VarS, null);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(e6VarS.f9376c);
                    application.registerActivityLifecycleCallbacks(e6VarS.f9376c);
                    u3Var = e6VarS.l().n;
                    str = "Registered activity lifecycle callback";
                }
            }
            t4Var.v(new y4(this, a6Var));
        }
        u3Var = l().i;
        str = "Application context is not an Application";
        u3Var.a(str);
        t4Var.v(new y4(this, a6Var));
    }

    public static w4 b(Context context, c.d.b.a.e.d.e eVar, Long l) {
        Bundle bundle;
        if (eVar != null && (eVar.f == null || eVar.g == null)) {
            eVar = new c.d.b.a.e.d.e(eVar.f8925b, eVar.f8926c, eVar.f8927d, eVar.f8928e, null, null, eVar.h);
        }
        Objects.requireNonNull(context, "null reference");
        Objects.requireNonNull(context.getApplicationContext(), "null reference");
        if (H == null) {
            synchronized (w4.class) {
                if (H == null) {
                    H = new w4(new a6(context, eVar, l));
                }
            }
        } else if (eVar != null && (bundle = eVar.h) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            H.A = Boolean.valueOf(eVar.h.getBoolean("dataCollectionDefaultEnabled"));
        }
        return H;
    }

    public static void c(u5 u5Var) {
        if (u5Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static void p(c5 c5Var) {
        if (c5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (c5Var.f9334b) {
            return;
        }
        String strValueOf = String.valueOf(c5Var.getClass());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    public static void q(t5 t5Var) {
        if (t5Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (t5Var.i()) {
            return;
        }
        String strValueOf = String.valueOf(t5Var.getClass());
        StringBuilder sb = new StringBuilder(strValueOf.length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    public final a A() {
        a aVar = this.q;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Component not created");
    }

    public final boolean B() {
        return this.A != null && this.A.booleanValue();
    }

    public final c a() {
        return this.g;
    }

    public final boolean d() {
        return e() == 0;
    }

    public final int e() {
        n().b();
        if (this.g.w()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        if (c.d.b.a.e.d.v8.a() && this.g.j(r.H0) && !f()) {
            return 8;
        }
        Boolean boolX = j().x();
        if (boolX != null) {
            return boolX.booleanValue() ? 0 : 3;
        }
        Boolean boolV = this.g.v("firebase_analytics_collection_enabled");
        if (boolV != null) {
            return boolV.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        if (c.d.b.a.b.h.a.b.a("isMeasurementExplicitlyDisabled").f3287c) {
            return 6;
        }
        return (!this.g.j(r.S) || this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    public final boolean f() {
        n().b();
        return this.D;
    }

    public final void g() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    public final boolean h() {
        if (!this.x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        n().b();
        Boolean bool = this.y;
        if (bool == null || this.z == 0 || (!bool.booleanValue() && Math.abs(this.n.c() - this.z) > 1000)) {
            this.z = this.n.c();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(t().p0("android.permission.INTERNET") && t().p0("android.permission.ACCESS_NETWORK_STATE") && (c.d.b.a.b.l.b.a(this.f9794a).c() || this.g.B() || (p4.a(this.f9794a) && w9.U(this.f9794a))));
            this.y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                w9 w9VarT = t();
                p3 p3VarZ = z();
                p3VarZ.t();
                String str = p3VarZ.k;
                p3 p3VarZ2 = z();
                p3VarZ2.t();
                String str2 = p3VarZ2.l;
                p3 p3VarZ3 = z();
                p3VarZ3.t();
                if (!w9VarT.c0(str, str2, p3VarZ3.m)) {
                    p3 p3VarZ4 = z();
                    p3VarZ4.t();
                    if (TextUtils.isEmpty(p3VarZ4.l)) {
                        z = false;
                    }
                }
                this.y = Boolean.valueOf(z);
            }
        }
        return this.y.booleanValue();
    }

    public final f7 i() {
        q(this.r);
        return this.r;
    }

    public final f4 j() {
        c(this.h);
        return this.h;
    }

    @Override // c.d.b.a.f.b.v5
    public final c.d.b.a.b.k.b k() {
        return this.n;
    }

    @Override // c.d.b.a.f.b.v5
    public final s3 l() {
        q(this.i);
        return this.i;
    }

    @Override // c.d.b.a.f.b.v5
    public final Context m() {
        return this.f9794a;
    }

    @Override // c.d.b.a.f.b.v5
    public final t4 n() {
        q(this.j);
        return this.j;
    }

    @Override // c.d.b.a.f.b.v5
    public final ka o() {
        return this.f;
    }

    public final y8 r() {
        p(this.k);
        return this.k;
    }

    public final e6 s() {
        p(this.p);
        return this.p;
    }

    public final w9 t() {
        c(this.l);
        return this.l;
    }

    public final q3 u() {
        c(this.m);
        return this.m;
    }

    public final boolean v() {
        return TextUtils.isEmpty(this.f9795b);
    }

    public final j7 w() {
        p(this.o);
        return this.o;
    }

    public final s7 x() {
        p(this.t);
        return this.t;
    }

    public final j y() {
        q(this.u);
        return this.u;
    }

    public final p3 z() {
        p(this.v);
        return this.v;
    }
}
