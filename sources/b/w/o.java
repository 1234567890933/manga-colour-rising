package b.w;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f2179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f2180c;

    static {
        int i = Build.VERSION.SDK_INT;
        f2178a = true;
        f2179b = true;
        f2180c = i >= 28;
    }
}
