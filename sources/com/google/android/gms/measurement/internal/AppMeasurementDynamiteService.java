package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import b.v.c;
import c.d.b.a.e.d.e;
import c.d.b.a.e.d.fc;
import c.d.b.a.e.d.hc;
import c.d.b.a.e.d.v8;
import c.d.b.a.f.b.a7;
import c.d.b.a.f.b.a8;
import c.d.b.a.f.b.aa;
import c.d.b.a.f.b.b6;
import c.d.b.a.f.b.b9;
import c.d.b.a.f.b.c6;
import c.d.b.a.f.b.c7;
import c.d.b.a.f.b.e6;
import c.d.b.a.f.b.f6;
import c.d.b.a.f.b.i6;
import c.d.b.a.f.b.j6;
import c.d.b.a.f.b.j7;
import c.d.b.a.f.b.k6;
import c.d.b.a.f.b.k7;
import c.d.b.a.f.b.n6;
import c.d.b.a.f.b.o;
import c.d.b.a.f.b.o6;
import c.d.b.a.f.b.p;
import c.d.b.a.f.b.r;
import c.d.b.a.f.b.u3;
import c.d.b.a.f.b.u6;
import c.d.b.a.f.b.v6;
import c.d.b.a.f.b.w4;
import c.d.b.a.f.b.w6;
import c.d.b.a.f.b.w9;
import c.d.b.a.f.b.x6;
import c.d.b.a.f.b.y5;
import c.d.b.a.f.b.z9;
import com.google.android.gms.common.util.DynamiteApi;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends fc {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w4 f10667b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<Integer, b6> f10668c = new b.f.a();

    public class a implements y5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.d.b.a.e.d.b f10669a;

        public a(c.d.b.a.e.d.b bVar) {
            this.f10669a = bVar;
        }
    }

    public class b implements b6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.d.b.a.e.d.b f10671a;

        public b(c.d.b.a.e.d.b bVar) {
            this.f10671a = bVar;
        }

        @Override // c.d.b.a.f.b.b6
        public final void a(String str, String str2, Bundle bundle, long j) {
            try {
                this.f10671a.O0(str, str2, bundle, j);
            } catch (RemoteException e2) {
                AppMeasurementDynamiteService.this.f10667b.l().i.b("Event listener threw exception", e2);
            }
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void beginAdUnitExposure(String str, long j) {
        h0();
        this.f10667b.A().v(str, j);
    }

    @Override // c.d.b.a.e.d.gc
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        h0();
        this.f10667b.s().R(str, str2, bundle);
    }

    @Override // c.d.b.a.e.d.gc
    public void clearMeasurementEnabled(long j) {
        h0();
        e6 e6VarS = this.f10667b.s();
        e6VarS.t();
        e6VarS.n().v(new w6(e6VarS, null));
    }

    @Override // c.d.b.a.e.d.gc
    public void endAdUnitExposure(String str, long j) {
        h0();
        this.f10667b.A().y(str, j);
    }

    @Override // c.d.b.a.e.d.gc
    public void generateEventId(hc hcVar) {
        h0();
        this.f10667b.t().K(hcVar, this.f10667b.t().t0());
    }

    @Override // c.d.b.a.e.d.gc
    public void getAppInstanceId(hc hcVar) {
        h0();
        this.f10667b.n().v(new c6(this, hcVar));
    }

    @Override // c.d.b.a.e.d.gc
    public void getCachedAppInstanceId(hc hcVar) {
        h0();
        this.f10667b.t().M(hcVar, this.f10667b.s().g.get());
    }

    @Override // c.d.b.a.e.d.gc
    public void getConditionalUserProperties(String str, String str2, hc hcVar) {
        h0();
        this.f10667b.n().v(new b9(this, hcVar, str, str2));
    }

    @Override // c.d.b.a.e.d.gc
    public void getCurrentScreenClass(hc hcVar) {
        h0();
        k7 k7Var = this.f10667b.s().f9757a.w().f9508c;
        this.f10667b.t().M(hcVar, k7Var != null ? k7Var.f9534b : null);
    }

    @Override // c.d.b.a.e.d.gc
    public void getCurrentScreenName(hc hcVar) {
        h0();
        k7 k7Var = this.f10667b.s().f9757a.w().f9508c;
        this.f10667b.t().M(hcVar, k7Var != null ? k7Var.f9533a : null);
    }

    @Override // c.d.b.a.e.d.gc
    public void getGmpAppId(hc hcVar) {
        h0();
        this.f10667b.t().M(hcVar, this.f10667b.s().O());
    }

    @Override // c.d.b.a.e.d.gc
    public void getMaxUserProperties(String str, hc hcVar) {
        h0();
        this.f10667b.s();
        c.f(str);
        this.f10667b.t().J(hcVar, 25);
    }

    @Override // c.d.b.a.e.d.gc
    public void getTestFlag(hc hcVar, int i) {
        h0();
        if (i == 0) {
            w9 w9VarT = this.f10667b.t();
            e6 e6VarS = this.f10667b.s();
            Objects.requireNonNull(e6VarS);
            AtomicReference atomicReference = new AtomicReference();
            w9VarT.M(hcVar, (String) e6VarS.n().s(atomicReference, 15000L, "String test flag value", new o6(e6VarS, atomicReference)));
            return;
        }
        if (i == 1) {
            w9 w9VarT2 = this.f10667b.t();
            e6 e6VarS2 = this.f10667b.s();
            Objects.requireNonNull(e6VarS2);
            AtomicReference atomicReference2 = new AtomicReference();
            w9VarT2.K(hcVar, ((Long) e6VarS2.n().s(atomicReference2, 15000L, "long test flag value", new v6(e6VarS2, atomicReference2))).longValue());
            return;
        }
        if (i == 2) {
            w9 w9VarT3 = this.f10667b.t();
            e6 e6VarS3 = this.f10667b.s();
            Objects.requireNonNull(e6VarS3);
            AtomicReference atomicReference3 = new AtomicReference();
            double dDoubleValue = ((Double) e6VarS3.n().s(atomicReference3, 15000L, "double test flag value", new x6(e6VarS3, atomicReference3))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                hcVar.I(bundle);
                return;
            } catch (RemoteException e2) {
                w9VarT3.f9757a.l().i.b("Error returning double value to wrapper", e2);
                return;
            }
        }
        if (i == 3) {
            w9 w9VarT4 = this.f10667b.t();
            e6 e6VarS4 = this.f10667b.s();
            Objects.requireNonNull(e6VarS4);
            AtomicReference atomicReference4 = new AtomicReference();
            w9VarT4.J(hcVar, ((Integer) e6VarS4.n().s(atomicReference4, 15000L, "int test flag value", new u6(e6VarS4, atomicReference4))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        w9 w9VarT5 = this.f10667b.t();
        e6 e6VarS5 = this.f10667b.s();
        Objects.requireNonNull(e6VarS5);
        AtomicReference atomicReference5 = new AtomicReference();
        w9VarT5.O(hcVar, ((Boolean) e6VarS5.n().s(atomicReference5, 15000L, "boolean test flag value", new f6(e6VarS5, atomicReference5))).booleanValue());
    }

    @Override // c.d.b.a.e.d.gc
    public void getUserProperties(String str, String str2, boolean z, hc hcVar) {
        h0();
        this.f10667b.n().v(new c7(this, hcVar, str, str2, z));
    }

    public final void h0() {
        if (this.f10667b == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void initForTests(Map map) {
        h0();
    }

    @Override // c.d.b.a.e.d.gc
    public void initialize(c.d.b.a.c.a aVar, e eVar, long j) {
        Context context = (Context) c.d.b.a.c.b.J1(aVar);
        w4 w4Var = this.f10667b;
        if (w4Var == null) {
            this.f10667b = w4.b(context, eVar, Long.valueOf(j));
        } else {
            w4Var.l().i.a("Attempting to initialize multiple times");
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void isDataCollectionEnabled(hc hcVar) {
        h0();
        this.f10667b.n().v(new aa(this, hcVar));
    }

    @Override // c.d.b.a.e.d.gc
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        h0();
        this.f10667b.s().I(str, str2, bundle, z, z2, j);
    }

    @Override // c.d.b.a.e.d.gc
    public void logEventAndBundle(String str, String str2, Bundle bundle, hc hcVar, long j) {
        h0();
        c.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f10667b.n().v(new a8(this, hcVar, new p(str2, new o(bundle), "app", j), str));
    }

    @Override // c.d.b.a.e.d.gc
    public void logHealthData(int i, String str, c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2, c.d.b.a.c.a aVar3) {
        h0();
        this.f10667b.l().w(i, true, false, str, aVar == null ? null : c.d.b.a.c.b.J1(aVar), aVar2 == null ? null : c.d.b.a.c.b.J1(aVar2), aVar3 != null ? c.d.b.a.c.b.J1(aVar3) : null);
    }

    @Override // c.d.b.a.e.d.gc
    public void onActivityCreated(c.d.b.a.c.a aVar, Bundle bundle, long j) {
        h0();
        a7 a7Var = this.f10667b.s().f9376c;
        if (a7Var != null) {
            this.f10667b.s().M();
            a7Var.onActivityCreated((Activity) c.d.b.a.c.b.J1(aVar), bundle);
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void onActivityDestroyed(c.d.b.a.c.a aVar, long j) {
        h0();
        a7 a7Var = this.f10667b.s().f9376c;
        if (a7Var != null) {
            this.f10667b.s().M();
            a7Var.onActivityDestroyed((Activity) c.d.b.a.c.b.J1(aVar));
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void onActivityPaused(c.d.b.a.c.a aVar, long j) {
        h0();
        a7 a7Var = this.f10667b.s().f9376c;
        if (a7Var != null) {
            this.f10667b.s().M();
            a7Var.onActivityPaused((Activity) c.d.b.a.c.b.J1(aVar));
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void onActivityResumed(c.d.b.a.c.a aVar, long j) {
        h0();
        a7 a7Var = this.f10667b.s().f9376c;
        if (a7Var != null) {
            this.f10667b.s().M();
            a7Var.onActivityResumed((Activity) c.d.b.a.c.b.J1(aVar));
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void onActivitySaveInstanceState(c.d.b.a.c.a aVar, hc hcVar, long j) {
        h0();
        a7 a7Var = this.f10667b.s().f9376c;
        Bundle bundle = new Bundle();
        if (a7Var != null) {
            this.f10667b.s().M();
            a7Var.onActivitySaveInstanceState((Activity) c.d.b.a.c.b.J1(aVar), bundle);
        }
        try {
            hcVar.I(bundle);
        } catch (RemoteException e2) {
            this.f10667b.l().i.b("Error returning bundle value to wrapper", e2);
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void onActivityStarted(c.d.b.a.c.a aVar, long j) {
        h0();
        if (this.f10667b.s().f9376c != null) {
            this.f10667b.s().M();
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void onActivityStopped(c.d.b.a.c.a aVar, long j) {
        h0();
        if (this.f10667b.s().f9376c != null) {
            this.f10667b.s().M();
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void performAction(Bundle bundle, hc hcVar, long j) {
        h0();
        hcVar.I(null);
    }

    @Override // c.d.b.a.e.d.gc
    public void registerOnMeasurementEventListener(c.d.b.a.e.d.b bVar) {
        b6 bVar2;
        h0();
        synchronized (this.f10668c) {
            bVar2 = this.f10668c.get(Integer.valueOf(bVar.zza()));
            if (bVar2 == null) {
                bVar2 = new b(bVar);
                this.f10668c.put(Integer.valueOf(bVar.zza()), bVar2);
            }
        }
        e6 e6VarS = this.f10667b.s();
        e6VarS.t();
        if (e6VarS.f9378e.add(bVar2)) {
            return;
        }
        e6VarS.l().i.a("OnEventListener already registered");
    }

    @Override // c.d.b.a.e.d.gc
    public void resetAnalyticsData(long j) {
        h0();
        e6 e6VarS = this.f10667b.s();
        e6VarS.g.set(null);
        e6VarS.n().v(new n6(e6VarS, j));
    }

    @Override // c.d.b.a.e.d.gc
    public void setConditionalUserProperty(Bundle bundle, long j) {
        h0();
        if (bundle == null) {
            this.f10667b.l().f.a("Conditional user property must not be null");
        } else {
            this.f10667b.s().y(bundle, j);
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void setConsent(Bundle bundle, long j) {
        h0();
        e6 e6VarS = this.f10667b.s();
        if (v8.a() && e6VarS.f9757a.g.t(null, r.H0)) {
            e6VarS.x(bundle, 30, j);
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void setConsentThirdParty(Bundle bundle, long j) {
        h0();
        e6 e6VarS = this.f10667b.s();
        if (v8.a() && e6VarS.f9757a.g.t(null, r.I0)) {
            e6VarS.x(bundle, 10, j);
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void setCurrentScreen(c.d.b.a.c.a aVar, String str, String str2, long j) {
        u3 u3Var;
        Integer numValueOf;
        String str3;
        u3 u3Var2;
        String str4;
        h0();
        j7 j7VarW = this.f10667b.w();
        Activity activity = (Activity) c.d.b.a.c.b.J1(aVar);
        if (!j7VarW.f9757a.g.y().booleanValue()) {
            u3Var2 = j7VarW.l().k;
            str4 = "setCurrentScreen cannot be called while screen reporting is disabled.";
        } else if (j7VarW.f9508c == null) {
            u3Var2 = j7VarW.l().k;
            str4 = "setCurrentScreen cannot be called while no activity active";
        } else if (j7VarW.f.get(activity) == null) {
            u3Var2 = j7VarW.l().k;
            str4 = "setCurrentScreen must be called with an activity in the activity lifecycle";
        } else {
            if (str2 == null) {
                str2 = j7.x(activity.getClass().getCanonicalName());
            }
            boolean zQ0 = w9.q0(j7VarW.f9508c.f9534b, str2);
            boolean zQ1 = w9.q0(j7VarW.f9508c.f9533a, str);
            if (!zQ0 || !zQ1) {
                if (str != null && (str.length() <= 0 || str.length() > 100)) {
                    u3Var = j7VarW.l().k;
                    numValueOf = Integer.valueOf(str.length());
                    str3 = "Invalid screen name length in setCurrentScreen. Length";
                } else {
                    if (str2 == null || (str2.length() > 0 && str2.length() <= 100)) {
                        j7VarW.l().n.c("Setting current screen to name, class", str == null ? "null" : str, str2);
                        k7 k7Var = new k7(str, str2, j7VarW.f().t0());
                        j7VarW.f.put(activity, k7Var);
                        j7VarW.z(activity, k7Var, true);
                        return;
                    }
                    u3Var = j7VarW.l().k;
                    numValueOf = Integer.valueOf(str2.length());
                    str3 = "Invalid class name length in setCurrentScreen. Length";
                }
                u3Var.b(str3, numValueOf);
                return;
            }
            u3Var2 = j7VarW.l().k;
            str4 = "setCurrentScreen cannot be called with the same class and name";
        }
        u3Var2.a(str4);
    }

    @Override // c.d.b.a.e.d.gc
    public void setDataCollectionEnabled(boolean z) {
        h0();
        e6 e6VarS = this.f10667b.s();
        e6VarS.t();
        e6VarS.n().v(new i6(e6VarS, z));
    }

    @Override // c.d.b.a.e.d.gc
    public void setDefaultEventParameters(Bundle bundle) {
        h0();
        final e6 e6VarS = this.f10667b.s();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        e6VarS.n().v(new Runnable(e6VarS, bundle2) { // from class: c.d.b.a.f.b.d6

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final e6 f9359b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Bundle f9360c;

            {
                this.f9359b = e6VarS;
                this.f9360c = bundle2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                e6 e6Var = this.f9359b;
                Bundle bundle3 = this.f9360c;
                Objects.requireNonNull(e6Var);
                if (c.d.b.a.e.d.ga.a() && e6Var.f9757a.g.j(r.z0)) {
                    if (bundle3 == null) {
                        e6Var.g().C.b(new Bundle());
                        return;
                    }
                    Bundle bundleA = e6Var.g().C.a();
                    for (String str : bundle3.keySet()) {
                        Object obj = bundle3.get(str);
                        if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                            e6Var.f();
                            if (w9.W(obj)) {
                                e6Var.f().R(e6Var.p, 27, null, null, 0);
                            }
                            e6Var.l().k.c("Invalid default event parameter type. Name, value", str, obj);
                        } else if (w9.r0(str)) {
                            e6Var.l().k.b("Invalid default event parameter name. Name", str);
                        } else if (obj == null) {
                            bundleA.remove(str);
                        } else if (e6Var.f().b0("param", str, 100, obj)) {
                            e6Var.f().I(bundleA, str, obj);
                        }
                    }
                    e6Var.f();
                    int iS = e6Var.f9757a.g.s();
                    if (bundleA.size() > iS) {
                        Iterator it = new TreeSet(bundleA.keySet()).iterator();
                        int i = 0;
                        while (true) {
                            z = true;
                            if (!it.hasNext()) {
                                break;
                            }
                            String str2 = (String) it.next();
                            i++;
                            if (i > iS) {
                                bundleA.remove(str2);
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        e6Var.f().R(e6Var.p, 26, null, null, 0);
                        e6Var.l().k.a("Too many default event parameters set. Discarding beyond event parameter limit");
                    }
                    e6Var.g().C.b(bundleA);
                    s7 s7VarP = e6Var.p();
                    s7VarP.b();
                    s7VarP.t();
                    s7VarP.z(new c8(s7VarP, bundleA, s7VarP.I(false)));
                }
            }
        });
    }

    @Override // c.d.b.a.e.d.gc
    public void setEventInterceptor(c.d.b.a.e.d.b bVar) {
        h0();
        a aVar = new a(bVar);
        if (this.f10667b.n().y()) {
            this.f10667b.s().B(aVar);
        } else {
            this.f10667b.n().v(new z9(this, aVar));
        }
    }

    @Override // c.d.b.a.e.d.gc
    public void setInstanceIdProvider(c.d.b.a.e.d.c cVar) {
        h0();
    }

    @Override // c.d.b.a.e.d.gc
    public void setMeasurementEnabled(boolean z, long j) {
        h0();
        e6 e6VarS = this.f10667b.s();
        Boolean boolValueOf = Boolean.valueOf(z);
        e6VarS.t();
        e6VarS.n().v(new w6(e6VarS, boolValueOf));
    }

    @Override // c.d.b.a.e.d.gc
    public void setMinimumSessionDuration(long j) {
        h0();
        e6 e6VarS = this.f10667b.s();
        e6VarS.n().v(new k6(e6VarS, j));
    }

    @Override // c.d.b.a.e.d.gc
    public void setSessionTimeoutDuration(long j) {
        h0();
        e6 e6VarS = this.f10667b.s();
        e6VarS.n().v(new j6(e6VarS, j));
    }

    @Override // c.d.b.a.e.d.gc
    public void setUserId(String str, long j) {
        h0();
        this.f10667b.s().L(null, "_id", str, true, j);
    }

    @Override // c.d.b.a.e.d.gc
    public void setUserProperty(String str, String str2, c.d.b.a.c.a aVar, boolean z, long j) {
        h0();
        this.f10667b.s().L(str, str2, c.d.b.a.c.b.J1(aVar), z, j);
    }

    @Override // c.d.b.a.e.d.gc
    public void unregisterOnMeasurementEventListener(c.d.b.a.e.d.b bVar) {
        b6 b6VarRemove;
        h0();
        synchronized (this.f10668c) {
            b6VarRemove = this.f10668c.remove(Integer.valueOf(bVar.zza()));
        }
        if (b6VarRemove == null) {
            b6VarRemove = new b(bVar);
        }
        e6 e6VarS = this.f10667b.s();
        e6VarS.t();
        if (e6VarS.f9378e.remove(b6VarRemove)) {
            return;
        }
        e6VarS.l().i.a("OnEventListener had not been registered");
    }
}
