package c.d.b.a.f.b;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f9346c = new d(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f9347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f9348b;

    public d(Boolean bool, Boolean bool2) {
        this.f9347a = bool;
        this.f9348b = bool2;
    }

    public static int a(Boolean bool) {
        if (bool == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    public static d b(String str) {
        Boolean bool;
        Boolean bool2 = Boolean.TRUE;
        Boolean bool3 = Boolean.FALSE;
        Boolean bool4 = null;
        if (str != null) {
            if (str.length() < 3) {
                bool = null;
            } else {
                char cCharAt = str.charAt(2);
                if (cCharAt == '0') {
                    bool = bool3;
                } else if (cCharAt != '1') {
                    bool = null;
                } else {
                    bool = bool2;
                }
            }
            if (str.length() < 4) {
                bool2 = null;
            } else {
                char cCharAt2 = str.charAt(3);
                if (cCharAt2 == '0') {
                    bool2 = bool3;
                } else if (cCharAt2 != '1') {
                    bool2 = null;
                }
            }
            bool4 = bool;
        } else {
            bool2 = null;
        }
        return new d(bool4, bool2);
    }

    public static Boolean c(Boolean bool, Boolean bool2) {
        if (bool == null) {
            return bool2;
        }
        if (bool2 == null) {
            return bool;
        }
        return Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
    }

    public static boolean e(int i, int i2) {
        return i <= i2;
    }

    public static d g(Bundle bundle) {
        return bundle == null ? f9346c : new d(i(bundle.getString("ad_storage")), i(bundle.getString("analytics_storage")));
    }

    public static Boolean i(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("granted")) {
            return Boolean.TRUE;
        }
        if (str.equals("denied")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public final String d() {
        char c2;
        StringBuilder sb = new StringBuilder("G1");
        Boolean bool = this.f9347a;
        char c3 = '1';
        if (bool == null) {
            c2 = '-';
        } else {
            c2 = bool.booleanValue() ? '1' : '0';
        }
        sb.append(c2);
        Boolean bool2 = this.f9348b;
        if (bool2 == null) {
            c3 = '-';
        } else if (!bool2.booleanValue()) {
            c3 = '0';
        }
        sb.append(c3);
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return a(this.f9347a) == a(dVar.f9347a) && a(this.f9348b) == a(dVar.f9348b);
    }

    public final boolean f(d dVar) {
        Boolean bool = this.f9347a;
        Boolean bool2 = Boolean.FALSE;
        if (bool != bool2 || dVar.f9347a == bool2) {
            return this.f9348b == bool2 && dVar.f9348b != bool2;
        }
        return true;
    }

    public final d h(d dVar) {
        return new d(c(this.f9347a, dVar.f9347a), c(this.f9348b, dVar.f9348b));
    }

    public final int hashCode() {
        return a(this.f9348b) + ((a(this.f9347a) + 527) * 31);
    }

    public final boolean j() {
        Boolean bool = this.f9347a;
        return bool == null || bool.booleanValue();
    }

    public final boolean k() {
        Boolean bool = this.f9348b;
        return bool == null || bool.booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConsentSettings: ");
        sb.append("adStorage=");
        Boolean bool = this.f9347a;
        if (bool == null) {
            sb.append("uninitialized");
        } else {
            sb.append(bool.booleanValue() ? "granted" : "denied");
        }
        sb.append(", analyticsStorage=");
        Boolean bool2 = this.f9348b;
        if (bool2 == null) {
            sb.append("uninitialized");
        } else {
            sb.append(bool2.booleanValue() ? "granted" : "denied");
        }
        return sb.toString();
    }
}
