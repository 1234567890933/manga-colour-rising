package c.d.b.a.e.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class zg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8753b;

    public zg2(String str, boolean z) {
        this.f8752a = str;
        this.f8753b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == zg2.class) {
            zg2 zg2Var = (zg2) obj;
            if (TextUtils.equals(this.f8752a, zg2Var.f8752a) && this.f8753b == zg2Var.f8753b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f8752a;
        return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (true != this.f8753b ? 1237 : 1231);
    }
}
