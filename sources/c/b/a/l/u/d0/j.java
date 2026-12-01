package c.b.a.l.u.d0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2455d;

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f2456e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ActivityManager f2458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f2459c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f2460d;

        static {
            f2456e = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f2460d = f2456e;
            this.f2457a = context;
            this.f2458b = (ActivityManager) context.getSystemService("activity");
            this.f2459c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !this.f2458b.isLowRamDevice()) {
                return;
            }
            this.f2460d = 0.0f;
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DisplayMetrics f2461a;

        public b(DisplayMetrics displayMetrics) {
            this.f2461a = displayMetrics;
        }
    }

    public interface c {
    }

    public j(a aVar) {
        this.f2454c = aVar.f2457a;
        int i = aVar.f2458b.isLowRamDevice() ? 2097152 : 4194304;
        this.f2455d = i;
        ActivityManager activityManager = aVar.f2458b;
        int iRound = Math.round(activityManager.getMemoryClass() * 1024 * 1024 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = ((b) aVar.f2459c).f2461a;
        float f = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        int iRound2 = Math.round(aVar.f2460d * f);
        int iRound3 = Math.round(f * 2.0f);
        int i2 = iRound - i;
        int i3 = iRound3 + iRound2;
        if (i3 <= i2) {
            this.f2453b = iRound3;
            this.f2452a = iRound2;
        } else {
            float f2 = i2 / (aVar.f2460d + 2.0f);
            this.f2453b = Math.round(2.0f * f2);
            this.f2452a = Math.round(f2 * aVar.f2460d);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sbJ = c.a.a.a.a.j("Calculation complete, Calculated memory cache size: ");
            sbJ.append(a(this.f2453b));
            sbJ.append(", pool size: ");
            sbJ.append(a(this.f2452a));
            sbJ.append(", byte array size: ");
            sbJ.append(a(i));
            sbJ.append(", memory class limited? ");
            sbJ.append(i3 > iRound);
            sbJ.append(", max size: ");
            sbJ.append(a(iRound));
            sbJ.append(", memoryClass: ");
            sbJ.append(aVar.f2458b.getMemoryClass());
            sbJ.append(", isLowMemoryDevice: ");
            sbJ.append(aVar.f2458b.isLowRamDevice());
            Log.d("MemorySizeCalculator", sbJ.toString());
        }
    }

    public final String a(int i) {
        return Formatter.formatFileSize(this.f2454c, i);
    }
}
