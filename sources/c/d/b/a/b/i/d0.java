package c.d.b.a.b.i;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Uri f3303e = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3307d;

    public d0(String str, String str2, int i, boolean z) {
        b.v.c.f(str);
        this.f3304a = str;
        b.v.c.f(str2);
        this.f3305b = str2;
        this.f3306c = i;
        this.f3307d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return b.v.c.w(this.f3304a, d0Var.f3304a) && b.v.c.w(this.f3305b, d0Var.f3305b) && b.v.c.w(null, null) && this.f3306c == d0Var.f3306c && this.f3307d == d0Var.f3307d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3304a, this.f3305b, null, Integer.valueOf(this.f3306c), Boolean.valueOf(this.f3307d)});
    }

    public final String toString() {
        String str = this.f3304a;
        if (str != null) {
            return str;
        }
        throw null;
    }
}
