package c.d.b.a.f.b;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import c.d.b.a.e.d.qa;
import c.d.b.a.e.d.ra;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends u5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f9321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f9322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f9323d;

    public c(w4 w4Var) {
        super(w4Var);
        this.f9322c = b.f9301a;
    }

    public static long A() {
        return r.D.a(null).longValue();
    }

    public final boolean B() {
        if (this.f9321b == null) {
            Boolean boolV = v("app_measurement_lite");
            this.f9321b = boolV;
            if (boolV == null) {
                this.f9321b = Boolean.FALSE;
            }
        }
        return this.f9321b.booleanValue() || !this.f9757a.f9798e;
    }

    public final Bundle C() {
        try {
            if (this.f9757a.f9794a.getPackageManager() == null) {
                l().f.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoA = c.d.b.a.b.l.b.a(this.f9757a.f9794a).a(this.f9757a.f9794a.getPackageName(), 128);
            if (applicationInfoA != null) {
                return applicationInfoA.metaData;
            }
            l().f.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e2) {
            l().f.b("Failed to load metadata: Package name not found", e2);
            return null;
        }
    }

    public final String d(String str, String str2) {
        u3 u3Var;
        String str3;
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (ClassNotFoundException e2) {
            e = e2;
            u3Var = l().f;
            str3 = "Could not find SystemProperties class";
            u3Var.b(str3, e);
            return str2;
        } catch (IllegalAccessException e3) {
            e = e3;
            u3Var = l().f;
            str3 = "Could not access SystemProperties.get()";
            u3Var.b(str3, e);
            return str2;
        } catch (NoSuchMethodException e4) {
            e = e4;
            u3Var = l().f;
            str3 = "Could not find SystemProperties.get() method";
            u3Var.b(str3, e);
            return str2;
        } catch (InvocationTargetException e5) {
            e = e5;
            u3Var = l().f;
            str3 = "SystemProperties.get() threw an exception";
            u3Var.b(str3, e);
            return str2;
        }
    }

    public final int h(String str) {
        return Math.max(Math.min(q(str, r.I), 100), 25);
    }

    public final long i(String str, l3<Long> l3Var) {
        if (str != null) {
            String strD = this.f9322c.d(str, l3Var.f9552a);
            if (!TextUtils.isEmpty(strD)) {
                try {
                    return l3Var.a(Long.valueOf(Long.parseLong(strD))).longValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return l3Var.a(null).longValue();
    }

    public final boolean j(l3<Boolean> l3Var) {
        return t(null, l3Var);
    }

    public final int p(String str) {
        if (c.d.b.a.e.d.q8.a() && t(null, r.w0)) {
            return Math.max(Math.min(q(str, r.H), 2000), 500);
        }
        return 500;
    }

    public final int q(String str, l3<Integer> l3Var) {
        if (str != null) {
            String strD = this.f9322c.d(str, l3Var.f9552a);
            if (!TextUtils.isEmpty(strD)) {
                try {
                    return l3Var.a(Integer.valueOf(Integer.parseInt(strD))).intValue();
                } catch (NumberFormatException unused) {
                }
            }
        }
        return l3Var.a(null).intValue();
    }

    public final int r(String str) {
        return q(str, r.o);
    }

    public final int s() {
        if (!c.d.b.a.e.d.q8.a() || !this.f9757a.g.t(null, r.x0)) {
            return 25;
        }
        w9 w9VarF = f();
        Boolean bool = w9VarF.f9757a.x().f9722e;
        return w9VarF.y0() >= 201500 || (bool != null && !bool.booleanValue()) ? 100 : 25;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    public final boolean t(String str, l3<Boolean> l3Var) {
        Boolean boolA;
        if (str == null) {
            boolA = l3Var.a(null);
        } else {
            String strD = this.f9322c.d(str, l3Var.f9552a);
            if (TextUtils.isEmpty(strD)) {
                boolA = l3Var.a(null);
            } else {
                boolA = l3Var.a(Boolean.valueOf(Boolean.parseBoolean(strD)));
            }
        }
        return boolA.booleanValue();
    }

    public final boolean u(String str, l3<Boolean> l3Var) {
        return t(str, l3Var);
    }

    public final Boolean v(String str) {
        b.v.c.f(str);
        Bundle bundleC = C();
        if (bundleC == null) {
            l().f.a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleC.containsKey(str)) {
            return Boolean.valueOf(bundleC.getBoolean(str));
        }
        return null;
    }

    public final boolean w() {
        Boolean boolV = v("firebase_analytics_collection_deactivated");
        return boolV != null && boolV.booleanValue();
    }

    public final Boolean x() {
        Boolean boolV = v("google_analytics_adid_collection_enabled");
        return Boolean.valueOf(boolV == null || boolV.booleanValue());
    }

    public final Boolean y() {
        if (!((qa) ra.f9153c.zza()).zza() || !j(r.u0)) {
            return Boolean.TRUE;
        }
        Boolean boolV = v("google_analytics_automatic_screen_reporting_enabled");
        return Boolean.valueOf(boolV == null || boolV.booleanValue());
    }

    public final boolean z(String str) {
        return "1".equals(this.f9322c.d(str, "measurement.event_sampling_enabled"));
    }
}
