package c.d.b.a.a.v.b;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import c.d.b.a.e.a.op1;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerThread f3073a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f3074b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3075c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3076d = new Object();

    public final Looper a() {
        Looper looper;
        synchronized (this.f3076d) {
            if (this.f3075c != 0) {
                b.v.c.h(this.f3073a, "Invalid state: mHandlerThread should already been initialized.");
            } else if (this.f3073a == null) {
                b.v.c.w0("Starting the looper thread.");
                HandlerThread handlerThread = new HandlerThread("LooperProvider");
                this.f3073a = handlerThread;
                handlerThread.start();
                this.f3074b = new op1(this.f3073a.getLooper());
                b.v.c.w0("Looper thread started.");
            } else {
                b.v.c.w0("Resuming the looper thread");
                this.f3076d.notifyAll();
            }
            this.f3075c++;
            looper = this.f3073a.getLooper();
        }
        return looper;
    }
}
