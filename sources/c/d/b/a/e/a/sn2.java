package c.d.b.a.e.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class sn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7332b;

    public sn2(String str, String str2) {
        this.f7331a = str;
        this.f7332b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sn2.class == obj.getClass()) {
            sn2 sn2Var = (sn2) obj;
            if (TextUtils.equals(this.f7331a, sn2Var.f7331a) && TextUtils.equals(this.f7332b, sn2Var.f7332b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f7332b.hashCode() + (this.f7331a.hashCode() * 31);
    }

    public final String toString() {
        String str = this.f7331a;
        String str2 = this.f7332b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length());
        c.a.a.a.a.k(sb, "Header[name=", str, ",value=", str2);
        sb.append("]");
        return sb.toString();
    }
}
