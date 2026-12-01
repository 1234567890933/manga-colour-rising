package c.d.b.a.e.a;

import android.os.RemoteException;
import com.google.ads.mediation.AdUrlAdapter;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.internal.ads.zzasu;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class uk0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rk0 f7719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<xc> f7720b = new AtomicReference<>();

    public uk0(rk0 rk0Var) {
        this.f7719a = rk0Var;
    }

    public final zg1 a(String str, JSONObject jSONObject) throws qg1 {
        ad adVarT;
        try {
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                adVarT = new vd(new AdMobAdapter());
            } else if ("com.google.ads.mediation.AdUrlAdapter".equals(str)) {
                adVarT = new vd(new AdUrlAdapter());
            } else if ("com.google.ads.mediation.admob.AdMobCustomTabsAdapter".equals(str)) {
                adVarT = new vd(new zzasu());
            } else {
                xc xcVarC = c();
                if ("com.google.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                    try {
                        String string = jSONObject.getString("class_name");
                        if (xcVarC.w(string)) {
                            string = "com.google.android.gms.ads.mediation.customevent.CustomEventAdapter";
                        } else if (!xcVarC.i0(string)) {
                            string = "com.google.ads.mediation.customevent.CustomEventAdapter";
                        }
                        adVarT = xcVarC.t(string);
                    } catch (JSONException e2) {
                        b.v.c.p1("Invalid custom event.", e2);
                        adVarT = xcVarC.t(str);
                    }
                } else {
                    adVarT = xcVarC.t(str);
                }
            }
            zg1 zg1Var = new zg1(adVarT);
            rk0 rk0Var = this.f7719a;
            synchronized (rk0Var) {
                try {
                    if (!rk0Var.f7111a.containsKey(str)) {
                        try {
                            try {
                                rk0Var.f7111a.put(str, new qk0(str, zg1Var.f8751a.J(), zg1Var.f8751a.j0()));
                            } catch (Throwable th) {
                                throw new qg1(th);
                            }
                        } catch (Throwable th2) {
                            throw new qg1(th2);
                        }
                    }
                } catch (qg1 unused) {
                }
            }
            return zg1Var;
        } catch (Throwable th3) {
            throw new qg1(th3);
        }
    }

    public final ue b(String str) {
        ue ueVarE = c().E(str);
        rk0 rk0Var = this.f7719a;
        synchronized (rk0Var) {
            if (!rk0Var.f7111a.containsKey(str)) {
                try {
                    rk0Var.f7111a.put(str, new qk0(str, ueVarE.d(), ueVarE.g()));
                } catch (Throwable unused) {
                }
            }
        }
        return ueVarE;
    }

    public final xc c() throws RemoteException {
        xc xcVar = this.f7720b.get();
        if (xcVar != null) {
            return xcVar;
        }
        b.v.c.t1("Unexpected call to adapter creator.");
        throw new RemoteException();
    }
}
