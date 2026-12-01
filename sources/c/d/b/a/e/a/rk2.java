package c.d.b.a.e.a;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class rk2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qk2 f7115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7119e;
    public long f;
    public long g;
    public boolean h;
    public long i;
    public long j;
    public long k;

    public rk2(Context context) {
        long j;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        double refreshRate = windowManager.getDefaultDisplay() != null ? windowManager.getDefaultDisplay().getRefreshRate() : -1.0d;
        boolean z = refreshRate != -1.0d;
        this.f7116b = z;
        if (z) {
            this.f7115a = qk2.g;
            long j2 = (long) (1.0E9d / refreshRate);
            this.f7117c = j2;
            j = (j2 * 80) / 100;
        } else {
            this.f7115a = null;
            j = -1;
            this.f7117c = -1L;
        }
        this.f7118d = j;
    }

    public final boolean a(long j, long j2) {
        return Math.abs((j2 - this.i) - (j - this.j)) > 20000000;
    }
}
