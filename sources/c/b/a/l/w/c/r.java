package c.b.a.l.w.c;

import android.os.Build;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final File f = new File("/proc/self/fd");
    public static volatile r g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2731e;

    public r() {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        this.f2731e = true;
        String str = Build.MODEL;
        if (str != null && str.length() >= 7) {
            String strSubstring = str.substring(0, 7);
            strSubstring.hashCode();
            switch (strSubstring) {
                case "SM-A520":
                case "SM-G930":
                case "SM-G935":
                case "SM-G960":
                case "SM-G965":
                case "SM-J720":
                case "SM-N935":
                    if (i == 26) {
                        z = false;
                        break;
                    }
                    break;
            }
        }
        this.f2727a = z;
        if (i >= 28) {
            this.f2728b = 20000;
            this.f2729c = 0;
        } else {
            this.f2728b = 700;
            this.f2729c = 128;
        }
    }

    public static r a() {
        if (g == null) {
            synchronized (r.class) {
                if (g == null) {
                    g = new r();
                }
            }
        }
        return g;
    }

    public boolean b(int i, int i2, boolean z, boolean z2) {
        int i3;
        boolean z3;
        if (!z || !this.f2727a || Build.VERSION.SDK_INT < 26 || z2 || i < (i3 = this.f2729c) || i2 < i3) {
            return false;
        }
        synchronized (this) {
            int i4 = this.f2730d + 1;
            this.f2730d = i4;
            if (i4 >= 50) {
                this.f2730d = 0;
                int length = f.list().length;
                boolean z4 = length < this.f2728b;
                this.f2731e = z4;
                if (!z4 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + this.f2728b);
                }
            }
            z3 = this.f2731e;
        }
        return z3;
    }
}
