package c.d.b.a.e.a;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class gb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f4737a = 0;

    static {
        "0123456789abcdef".toCharArray();
    }

    public static boolean a(String str) {
        return str == null || str.isEmpty();
    }

    public static long b(double d2, DisplayMetrics displayMetrics) {
        return Math.round(d2 / ((double) displayMetrics.density));
    }
}
