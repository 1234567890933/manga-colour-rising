package c.d.b.a.f.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class b5 extends n3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m9 f9305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f9306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9307d;

    public b5(m9 m9Var) {
        Objects.requireNonNull(m9Var, "null reference");
        this.f9305b = m9Var;
        this.f9307d = null;
    }

    @Override // c.d.b.a.f.b.k3
    public final byte[] B0(p pVar, String str) {
        b.v.c.f(str);
        Objects.requireNonNull(pVar, "null reference");
        P1(str, true);
        this.f9305b.l().m.b("Log and bundle. event", this.f9305b.O().u(pVar.f9649b));
        long jD = this.f9305b.j.n.d() / 1000000;
        t4 t4VarN = this.f9305b.n();
        n5 n5Var = new n5(this, pVar, str);
        t4VarN.j();
        u4<?> u4Var = new u4<>(t4VarN, (Callable<?>) n5Var, true, "Task exception on worker thread");
        if (Thread.currentThread() == t4VarN.f9729c) {
            u4Var.run();
        } else {
            t4VarN.u(u4Var);
        }
        try {
            byte[] bArr = (byte[]) u4Var.get();
            if (bArr == null) {
                this.f9305b.l().f.b("Log and bundle returned null. appId", s3.s(str));
                bArr = new byte[0];
            }
            this.f9305b.l().m.d("Log and bundle processed. event, size, time_ms", this.f9305b.O().u(pVar.f9649b), Integer.valueOf(bArr.length), Long.valueOf((this.f9305b.j.n.d() / 1000000) - jD));
            return bArr;
        } catch (InterruptedException | ExecutionException e2) {
            this.f9305b.l().f.d("Failed to log and bundle. appId, event, error", s3.s(str), this.f9305b.O().u(pVar.f9649b), e2);
            return null;
        }
    }

    @Override // c.d.b.a.f.b.k3
    public final void C0(ba baVar) {
        if (c.d.b.a.e.d.v8.a() && this.f9305b.j.g.j(r.J0)) {
            b.v.c.f(baVar.f9317b);
            Objects.requireNonNull(baVar.x, "null reference");
            m5 m5Var = new m5(this, baVar);
            if (this.f9305b.n().y()) {
                m5Var.run();
            } else {
                this.f9305b.n().w(m5Var);
            }
        }
    }

    public final void J1(Runnable runnable) {
        if (this.f9305b.n().y()) {
            runnable.run();
        } else {
            this.f9305b.n().v(runnable);
        }
    }

    public final void P1(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.f9305b.l().f.a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.f9306c == null) {
                    this.f9306c = Boolean.valueOf("com.google.android.gms".equals(this.f9307d) || b.v.c.I(this.f9305b.j.f9794a, Binder.getCallingUid()) || c.d.b.a.b.g.a(this.f9305b.j.f9794a).b(Binder.getCallingUid()));
                }
                if (this.f9306c.booleanValue()) {
                    return;
                }
            } catch (SecurityException e2) {
                this.f9305b.l().f.b("Measurement Service called with invalid calling package. appId", s3.s(str));
                throw e2;
            }
        }
        if (this.f9307d == null) {
            Context context = this.f9305b.j.f9794a;
            int callingUid = Binder.getCallingUid();
            boolean z2 = c.d.b.a.b.f.f3269a;
            if (b.v.c.W(context, callingUid, str)) {
                this.f9307d = str;
            }
        }
        if (str.equals(this.f9307d)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    public final void T1(ba baVar) {
        Objects.requireNonNull(baVar, "null reference");
        P1(baVar.f9317b, false);
        this.f9305b.j.t().c0(baVar.f9318c, baVar.s, baVar.w);
    }

    @Override // c.d.b.a.f.b.k3
    public final void W2(long j, String str, String str2, String str3) {
        J1(new r5(this, str2, str3, str, j));
    }

    @Override // c.d.b.a.f.b.k3
    public final void Z2(v9 v9Var, ba baVar) {
        Objects.requireNonNull(v9Var, "null reference");
        T1(baVar);
        J1(new q5(this, v9Var, baVar));
    }

    @Override // c.d.b.a.f.b.k3
    public final void d3(ba baVar) {
        P1(baVar.f9317b, false);
        J1(new j5(this, baVar));
    }

    @Override // c.d.b.a.f.b.k3
    public final List<na> e3(String str, String str2, String str3) {
        P1(str, true);
        try {
            return (List) ((FutureTask) this.f9305b.n().t(new k5(this, str, str2, str3))).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.f9305b.l().f.b("Failed to get conditional user properties as", e2);
            return Collections.emptyList();
        }
    }

    public final void h0(na naVar) {
        Objects.requireNonNull(naVar, "null reference");
        Objects.requireNonNull(naVar.f9630d, "null reference");
        P1(naVar.f9628b, true);
        J1(new g5(this, new na(naVar)));
    }

    @Override // c.d.b.a.f.b.k3
    public final void h3(na naVar, ba baVar) {
        Objects.requireNonNull(naVar, "null reference");
        Objects.requireNonNull(naVar.f9630d, "null reference");
        T1(baVar);
        na naVar2 = new na(naVar);
        naVar2.f9628b = baVar.f9317b;
        J1(new d5(this, naVar2, baVar));
    }

    @Override // c.d.b.a.f.b.k3
    public final void j2(p pVar, ba baVar) {
        Objects.requireNonNull(pVar, "null reference");
        T1(baVar);
        J1(new l5(this, pVar, baVar));
    }

    @Override // c.d.b.a.f.b.k3
    public final List<na> j3(String str, String str2, ba baVar) {
        T1(baVar);
        try {
            return (List) ((FutureTask) this.f9305b.n().t(new h5(this, baVar, str, str2))).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.f9305b.l().f.b("Failed to get conditional user properties", e2);
            return Collections.emptyList();
        }
    }

    @Override // c.d.b.a.f.b.k3
    public final String k2(ba baVar) {
        T1(baVar);
        m9 m9Var = this.f9305b;
        try {
            return (String) ((FutureTask) m9Var.j.n().t(new q9(m9Var, baVar))).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            m9Var.j.l().f.c("Failed to get app instance id. appId", s3.s(baVar.f9317b), e2);
            return null;
        }
    }

    @Override // c.d.b.a.f.b.k3
    public final List<v9> n0(String str, String str2, boolean z, ba baVar) {
        T1(baVar);
        try {
            List<x9> list = (List) ((FutureTask) this.f9305b.n().t(new f5(this, baVar, str, str2))).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (x9 x9Var : list) {
                if (z || !w9.r0(x9Var.f9835c)) {
                    arrayList.add(new v9(x9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e2) {
            this.f9305b.l().f.c("Failed to query user properties. appId", s3.s(baVar.f9317b), e2);
            return Collections.emptyList();
        }
    }

    @Override // c.d.b.a.f.b.k3
    public final void n1(ba baVar) {
        T1(baVar);
        J1(new e5(this, baVar));
    }

    @Override // c.d.b.a.f.b.k3
    public final void r0(ba baVar) {
        T1(baVar);
        J1(new s5(this, baVar));
    }

    @Override // c.d.b.a.f.b.k3
    public final List<v9> r1(String str, String str2, String str3, boolean z) {
        P1(str, true);
        try {
            List<x9> list = (List) ((FutureTask) this.f9305b.n().t(new i5(this, str, str2, str3))).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (x9 x9Var : list) {
                if (z || !w9.r0(x9Var.f9835c)) {
                    arrayList.add(new v9(x9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e2) {
            this.f9305b.l().f.c("Failed to get user properties as. appId", s3.s(str), e2);
            return Collections.emptyList();
        }
    }

    @Override // c.d.b.a.f.b.k3
    public final void s2(final Bundle bundle, final ba baVar) {
        if (c.d.b.a.e.d.ga.a() && this.f9305b.j.g.j(r.A0)) {
            T1(baVar);
            J1(new Runnable(this, baVar, bundle) { // from class: c.d.b.a.f.b.a5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final b5 f9284b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final ba f9285c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final Bundle f9286d;

                {
                    this.f9284b = this;
                    this.f9285c = baVar;
                    this.f9286d = bundle;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o oVar;
                    b5 b5Var = this.f9284b;
                    ba baVar2 = this.f9285c;
                    Bundle bundle2 = this.f9286d;
                    g gVarK = b5Var.f9305b.K();
                    String str = baVar2.f9317b;
                    gVarK.b();
                    gVarK.i();
                    w4 w4Var = gVarK.f9757a;
                    b.v.c.f(str);
                    b.v.c.f("dep");
                    TextUtils.isEmpty("");
                    if (bundle2 == null || bundle2.isEmpty()) {
                        oVar = new o(new Bundle());
                    } else {
                        Bundle bundle3 = new Bundle(bundle2);
                        Iterator<String> it = bundle3.keySet().iterator();
                        while (it.hasNext()) {
                            String next = it.next();
                            if (next == null) {
                                w4Var.l().f.a("Param name can't be null");
                            } else {
                                Object objD = w4Var.t().D(next, bundle3.get(next));
                                if (objD == null) {
                                    w4Var.l().i.b("Param value can't be null", w4Var.u().x(next));
                                } else {
                                    w4Var.t().I(bundle3, next, objD);
                                }
                            }
                            it.remove();
                        }
                        oVar = new o(bundle3);
                    }
                    s9 s9VarH = gVarK.h();
                    c.d.b.a.e.d.a1.a aVarJ = c.d.b.a.e.d.a1.J();
                    if (aVarJ.f9197d) {
                        aVarJ.h();
                        aVarJ.f9197d = false;
                    }
                    c.d.b.a.e.d.a1.B((c.d.b.a.e.d.a1) aVarJ.f9196c, 0L);
                    for (String str2 : oVar.f9632b.keySet()) {
                        c.d.b.a.e.d.c1.a aVarN = c.d.b.a.e.d.c1.N();
                        aVarN.m(str2);
                        s9VarH.F(aVarN, oVar.t(str2));
                        aVarJ.m(aVarN);
                    }
                    byte[] bArrG = ((c.d.b.a.e.d.a1) ((c.d.b.a.e.d.u4) aVarJ.j())).g();
                    gVarK.l().n.c("Saving default event parameters, appId, data size", gVarK.e().u(str), Integer.valueOf(bArrG.length));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("parameters", bArrG);
                    try {
                        if (gVarK.t().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                            gVarK.l().f.b("Failed to insert default event parameters (got -1). appId", s3.s(str));
                        }
                    } catch (SQLiteException e2) {
                        gVarK.l().f.c("Error storing default event parameters. appId", s3.s(str), e2);
                    }
                }
            });
        }
    }
}
