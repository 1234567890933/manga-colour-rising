package c.d.b.a.a;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.annotation.RecentlyNonNull;
import c.d.b.a.e.a.ct2;
import c.d.b.a.e.a.hs2;
import c.d.b.a.e.a.im;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    @RecentlyNonNull
    public static final f h = new f(320, 50, "320x50_mb");

    @RecentlyNonNull
    public static final f i = new f(468, 60, "468x60_as");

    @RecentlyNonNull
    public static final f j = new f(320, 100, "320x100_as");

    @RecentlyNonNull
    public static final f k = new f(728, 90, "728x90_as");

    @RecentlyNonNull
    public static final f l = new f(300, 250, "300x250_as");

    @RecentlyNonNull
    public static final f m = new f(160, 600, "160x600_as");

    @RecentlyNonNull
    @Deprecated
    public static final f n = new f(-1, -2, "smart_banner");

    @RecentlyNonNull
    public static final f o = new f(-3, -4, "fluid");

    @RecentlyNonNull
    public static final f p = new f(0, 0, "invalid");

    @RecentlyNonNull
    public static final f q = new f(50, 50, "50x50_mb");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2970e;
    public boolean f;
    public int g;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(int i2, int i3) {
        String strValueOf = i2 == -1 ? "FULL" : String.valueOf(i2);
        String strValueOf2 = i3 == -2 ? "AUTO" : String.valueOf(i3);
        this(i2, i3, c.a.a.a.a.h(new StringBuilder(String.valueOf(strValueOf).length() + 4 + String.valueOf(strValueOf2).length()), strValueOf, "x", strValueOf2, "_as"));
    }

    public f(int i2, int i3, String str) {
        if (i2 < 0 && i2 != -1 && i2 != -3) {
            throw new IllegalArgumentException(c.a.a.a.a.o(37, "Invalid width for AdSize: ", i2));
        }
        if (i3 < 0 && i3 != -2 && i3 != -4) {
            throw new IllegalArgumentException(c.a.a.a.a.o(38, "Invalid height for AdSize: ", i3));
        }
        this.f2966a = i2;
        this.f2967b = i3;
        this.f2968c = str;
    }

    public int a(@RecentlyNonNull Context context) {
        int i2 = this.f2967b;
        if (i2 == -4 || i2 == -3) {
            return -1;
        }
        if (i2 != -2) {
            im imVar = ct2.j.f3976a;
            return im.d(context.getResources().getDisplayMetrics(), i2);
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        return (int) (hs2.v(displayMetrics) * displayMetrics.density);
    }

    public int b(@RecentlyNonNull Context context) {
        int i2 = this.f2966a;
        if (i2 == -3) {
            return -1;
        }
        if (i2 == -1) {
            return context.getResources().getDisplayMetrics().widthPixels;
        }
        im imVar = ct2.j.f3976a;
        return im.d(context.getResources().getDisplayMetrics(), i2);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f2966a == fVar.f2966a && this.f2967b == fVar.f2967b && this.f2968c.equals(fVar.f2968c);
    }

    public int hashCode() {
        return this.f2968c.hashCode();
    }

    @RecentlyNonNull
    public String toString() {
        return this.f2968c;
    }
}
