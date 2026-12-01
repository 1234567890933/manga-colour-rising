package c.d.b.a.e.a;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class da2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4070d;

    public da2(int i, int i2, int i3) {
        this.f4068b = i;
        this.f4069c = i2;
        this.f4070d = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ea2.z.g(MotionEvent.obtain(0L, this.f4068b, 0, this.f4069c, this.f4070d, 0));
        } catch (Exception e2) {
            ea2.B.c(2022, -1L, e2);
        }
    }
}
