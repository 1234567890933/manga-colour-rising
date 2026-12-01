package c.d.b.a.f.b;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j7 extends c5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile k7 f9508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k7 f9509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k7 f9510e;
    public final Map<Activity, k7> f;
    public Activity g;
    public volatile boolean h;
    public volatile k7 i;
    public k7 j;
    public boolean k;
    public final Object l;
    public String m;

    public j7(w4 w4Var) {
        super(w4Var);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    public static void A(k7 k7Var, Bundle bundle, boolean z) {
        if (k7Var == null || (bundle.containsKey("_sc") && !z)) {
            if (k7Var == null && z) {
                bundle.remove("_sn");
                bundle.remove("_sc");
                bundle.remove("_si");
                return;
            }
            return;
        }
        String str = k7Var.f9533a;
        if (str != null) {
            bundle.putString("_sn", str);
        } else {
            bundle.remove("_sn");
        }
        String str2 = k7Var.f9534b;
        if (str2 != null) {
            bundle.putString("_sc", str2);
        } else {
            bundle.remove("_sc");
        }
        bundle.putLong("_si", k7Var.f9535c);
    }

    public static String x(String str) {
        String[] strArrSplit = str.split("\\.");
        String str2 = strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : "";
        return str2.length() > 100 ? str2.substring(0, 100) : str2;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    public final void B(k7 k7Var, k7 k7Var2, long j, boolean z, Bundle bundle) {
        boolean z2;
        k7 k7Var3;
        String str;
        long j2;
        long jB;
        b();
        if (this.f9757a.g.j(r.T)) {
            z2 = z && this.f9510e != null;
            if (z2) {
                C(this.f9510e, true, j);
            }
        } else {
            if (z && (k7Var3 = this.f9510e) != null) {
                C(k7Var3, true, j);
            }
            z2 = false;
        }
        if ((k7Var2 != null && k7Var2.f9535c == k7Var.f9535c && w9.q0(k7Var2.f9534b, k7Var.f9534b) && w9.q0(k7Var2.f9533a, k7Var.f9533a)) ? false : true) {
            Bundle bundle2 = new Bundle();
            if (this.f9757a.g.j(r.v0)) {
                bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            }
            Bundle bundle3 = bundle2;
            A(k7Var, bundle3, true);
            if (k7Var2 != null) {
                String str2 = k7Var2.f9533a;
                if (str2 != null) {
                    bundle3.putString("_pn", str2);
                }
                String str3 = k7Var2.f9534b;
                if (str3 != null) {
                    bundle3.putString("_pc", str3);
                }
                bundle3.putLong("_pi", k7Var2.f9535c);
            }
            if (this.f9757a.g.j(r.T) && z2) {
                if (((c.d.b.a.e.d.x9) c.d.b.a.e.d.u9.f9203c.zza()).zza() && this.f9757a.g.j(r.V)) {
                    f9 f9Var = s().f9852e;
                    jB = j - f9Var.f9413b;
                    f9Var.f9413b = j;
                } else {
                    jB = s().f9852e.b();
                }
                if (jB > 0) {
                    f().G(bundle3, jB);
                }
            }
            if (this.f9757a.g.j(r.v0)) {
                if (!this.f9757a.g.y().booleanValue()) {
                    bundle3.putLong("_mst", 1L);
                }
                if (k7Var.f9537e) {
                    str = "app";
                } else {
                    str = "auto";
                }
            } else {
                str = "auto";
            }
            String str4 = str;
            if (this.f9757a.g.j(r.v0)) {
                long jA = this.f9757a.n.a();
                if (k7Var.f9537e) {
                    long j3 = k7Var.f;
                    if (j3 != 0) {
                        j2 = j3;
                    } else {
                        j2 = jA;
                    }
                } else {
                    j2 = jA;
                }
                i().E(str4, "_vs", j2, bundle3);
            } else {
                e6 e6VarI = i();
                e6VarI.b();
                e6VarI.E(str4, "_vs", e6VarI.f9757a.n.a(), bundle3);
            }
        }
        this.f9510e = k7Var;
        if (this.f9757a.g.j(r.v0) && k7Var.f9537e) {
            this.j = k7Var;
        }
        s7 s7VarP = p();
        s7VarP.b();
        s7VarP.t();
        s7VarP.z(new y7(s7VarP, k7Var));
    }

    public final void C(k7 k7Var, boolean z, long j) {
        h().t(this.f9757a.n.c());
        if (!s().w(k7Var != null && k7Var.f9536d, z, j) || k7Var == null) {
            return;
        }
        k7Var.f9536d = false;
    }

    public final void D(String str, k7 k7Var) {
        b();
        synchronized (this) {
            String str2 = this.m;
            if (str2 == null || str2.equals(str)) {
                this.m = str;
            }
        }
    }

    public final k7 E(Activity activity) {
        Objects.requireNonNull(activity, "null reference");
        k7 k7Var = this.f.get(activity);
        if (k7Var == null) {
            k7 k7Var2 = new k7(null, x(activity.getClass().getCanonicalName()), f().t0());
            this.f.put(activity, k7Var2);
            k7Var = k7Var2;
        }
        return (this.f9757a.g.j(r.v0) && this.i != null) ? this.i : k7Var;
    }

    @Override // c.d.b.a.f.b.c5
    public final boolean v() {
        return false;
    }

    public final k7 w(boolean z) {
        t();
        b();
        if (!this.f9757a.g.j(r.v0) || !z) {
            return this.f9510e;
        }
        k7 k7Var = this.f9510e;
        return k7Var != null ? k7Var : this.j;
    }

    public final void y(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.f9757a.g.y().booleanValue() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new k7(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void z(Activity activity, k7 k7Var, boolean z) {
        k7 k7Var2;
        k7 k7Var3 = this.f9508c == null ? this.f9509d : this.f9508c;
        if (k7Var.f9534b == null) {
            k7Var2 = new k7(k7Var.f9533a, activity != null ? x(activity.getClass().getCanonicalName()) : null, k7Var.f9535c, k7Var.f9537e, k7Var.f);
        } else {
            k7Var2 = k7Var;
        }
        this.f9509d = this.f9508c;
        this.f9508c = k7Var2;
        n().v(new l7(this, k7Var2, k7Var3, this.f9757a.n.c(), z));
    }
}
