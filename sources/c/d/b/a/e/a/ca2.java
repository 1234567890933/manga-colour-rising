package c.d.b.a.e.a;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public final class ca2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f3856b;

    public ca2(MotionEvent motionEvent) {
        this.f3856b = motionEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ea2.z.g(this.f3856b);
        } catch (Exception e2) {
            ea2.B.c(2022, -1L, e2);
        }
    }
}
