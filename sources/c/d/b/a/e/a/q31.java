package c.d.b.a.e.a;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class q31 implements n81<Bundle> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mg1 f6806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6807b;

    public q31(mg1 mg1Var, long j) {
        b.v.c.h(mg1Var, "the targeting must not be null");
        this.f6806a = mg1Var;
        this.f6807b = j;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:14:0x0055  */
    /* JADX WARN: Code duplicated, block: B:16:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:56:0x014a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0153  */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165  */
    /* JADX WARN: Code duplicated, block: B:66:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x017c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0186  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    @Override // c.d.b.a.e.a.n81
    public final void c(Bundle bundle) {
        String str;
        boolean z;
        Bundle bundle2;
        boolean z2;
        boolean z3;
        boolean z4;
        String str2;
        boolean z5;
        Location location;
        String str3;
        Bundle bundle3;
        String str4;
        String str5;
        boolean z6;
        String str6;
        String str7;
        Bundle bundle4 = bundle;
        ds2 ds2Var = this.f6806a.f6045d;
        bundle4.putInt("http_timeout_millis", ds2Var.x);
        bundle4.putString("slotname", this.f6806a.f);
        int i = this.f6806a.o.f4102a;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 != 1) {
            str7 = i2 == 2 ? "is_rewarded_interstitial" : "is_new_rewarded";
            bundle4.putLong("start_signals_timestamp", this.f6807b);
            str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(ds2Var.f4173c));
            if (ds2Var.f4173c != -1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                bundle4.putString("cust_age", str);
            }
            bundle2 = ds2Var.f4174d;
            if (bundle2 != null) {
                bundle4.putBundle("extras", bundle2);
            }
            Integer numValueOf = Integer.valueOf(ds2Var.f4175e);
            if (ds2Var.f4175e != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            b.v.c.W0(bundle4, "cust_gender", numValueOf, z2);
            b.v.c.o1(bundle4, "kw", ds2Var.f);
            Integer numValueOf2 = Integer.valueOf(ds2Var.h);
            if (ds2Var.h != -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            b.v.c.W0(bundle4, "tag_for_child_directed_treatment", numValueOf2, z3);
            if (ds2Var.g) {
                bundle4.putBoolean("test_request", true);
            }
            if (ds2Var.f4172b >= 2 || !ds2Var.i) {
                z4 = false;
            } else {
                z4 = true;
            }
            b.v.c.W0(bundle4, "d_imp_hdr", 1, z4);
            str2 = ds2Var.j;
            if (ds2Var.f4172b >= 2 || TextUtils.isEmpty(str2)) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                bundle4.putString("ppid", str2);
            }
            location = ds2Var.l;
            if (location != null) {
                Float fValueOf = Float.valueOf(location.getAccuracy() * 1000.0f);
                Long lValueOf = Long.valueOf(location.getTime() * 1000);
                Long lValueOf2 = Long.valueOf((long) (location.getLatitude() * 1.0E7d));
                Long lValueOf3 = Long.valueOf((long) (location.getLongitude() * 1.0E7d));
                Bundle bundle5 = new Bundle();
                bundle5.putFloat("radius", fValueOf.floatValue());
                bundle5.putLong("lat", lValueOf2.longValue());
                bundle5.putLong("long", lValueOf3.longValue());
                bundle5.putLong("time", lValueOf.longValue());
                bundle4.putBundle("uule", bundle5);
            }
            str3 = ds2Var.m;
            if (str3 != null) {
                bundle4.putString("url", str3);
            }
            b.v.c.o1(bundle4, "neighboring_content_urls", ds2Var.w);
            bundle3 = ds2Var.o;
            if (bundle3 != null) {
                bundle4.putBundle("custom_targeting", bundle3);
            }
            b.v.c.o1(bundle4, "category_exclusions", ds2Var.p);
            str4 = ds2Var.q;
            if (str4 != null) {
                bundle4.putString("request_agent", str4);
            }
            str5 = ds2Var.r;
            if (str5 != null) {
                bundle4.putString("request_pkg", str5);
            }
            Boolean boolValueOf = Boolean.valueOf(ds2Var.s);
            if (ds2Var.f4172b >= 7) {
                z6 = true;
            } else {
                z6 = false;
            }
            b.v.c.g1(bundle4, "is_designed_for_families", boolValueOf, z6);
            if (ds2Var.f4172b >= 8) {
                b.v.c.W0(bundle4, "tag_for_under_age_of_consent", Integer.valueOf(ds2Var.u), ds2Var.u != -1);
                str6 = ds2Var.v;
                if (str6 != null) {
                    bundle4.putString("max_ad_content_rating", str6);
                }
            }
        }
        bundle4.putBoolean(str7, true);
        bundle4.putLong("start_signals_timestamp", this.f6807b);
        str = new SimpleDateFormat("yyyyMMdd", Locale.US).format(new Date(ds2Var.f4173c));
        if (ds2Var.f4173c != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bundle4.putString("cust_age", str);
        }
        bundle2 = ds2Var.f4174d;
        if (bundle2 != null) {
            bundle4.putBundle("extras", bundle2);
        }
        Integer numValueOf3 = Integer.valueOf(ds2Var.f4175e);
        if (ds2Var.f4175e != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        b.v.c.W0(bundle4, "cust_gender", numValueOf3, z2);
        b.v.c.o1(bundle4, "kw", ds2Var.f);
        Integer numValueOf4 = Integer.valueOf(ds2Var.h);
        if (ds2Var.h != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        b.v.c.W0(bundle4, "tag_for_child_directed_treatment", numValueOf4, z3);
        if (ds2Var.g) {
            bundle4.putBoolean("test_request", true);
        }
        if (ds2Var.f4172b >= 2) {
            z4 = false;
        } else {
            z4 = false;
        }
        b.v.c.W0(bundle4, "d_imp_hdr", 1, z4);
        str2 = ds2Var.j;
        if (ds2Var.f4172b >= 2) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (z5) {
            bundle4.putString("ppid", str2);
        }
        location = ds2Var.l;
        if (location != null) {
            Float fValueOf2 = Float.valueOf(location.getAccuracy() * 1000.0f);
            Long lValueOf4 = Long.valueOf(location.getTime() * 1000);
            Long lValueOf5 = Long.valueOf((long) (location.getLatitude() * 1.0E7d));
            Long lValueOf6 = Long.valueOf((long) (location.getLongitude() * 1.0E7d));
            Bundle bundle6 = new Bundle();
            bundle6.putFloat("radius", fValueOf2.floatValue());
            bundle6.putLong("lat", lValueOf5.longValue());
            bundle6.putLong("long", lValueOf6.longValue());
            bundle6.putLong("time", lValueOf4.longValue());
            bundle4.putBundle("uule", bundle6);
        }
        str3 = ds2Var.m;
        if (str3 != null) {
            bundle4.putString("url", str3);
        }
        b.v.c.o1(bundle4, "neighboring_content_urls", ds2Var.w);
        bundle3 = ds2Var.o;
        if (bundle3 != null) {
            bundle4.putBundle("custom_targeting", bundle3);
        }
        b.v.c.o1(bundle4, "category_exclusions", ds2Var.p);
        str4 = ds2Var.q;
        if (str4 != null) {
            bundle4.putString("request_agent", str4);
        }
        str5 = ds2Var.r;
        if (str5 != null) {
            bundle4.putString("request_pkg", str5);
        }
        Boolean boolValueOf2 = Boolean.valueOf(ds2Var.s);
        if (ds2Var.f4172b >= 7) {
            z6 = true;
        } else {
            z6 = false;
        }
        b.v.c.g1(bundle4, "is_designed_for_families", boolValueOf2, z6);
        if (ds2Var.f4172b >= 8) {
            b.v.c.W0(bundle4, "tag_for_under_age_of_consent", Integer.valueOf(ds2Var.u), ds2Var.u != -1);
            str6 = ds2Var.v;
            if (str6 != null) {
                bundle4.putString("max_ad_content_rating", str6);
            }
        }
    }
}
