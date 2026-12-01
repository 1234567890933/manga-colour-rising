package b.a0.y.u;

import androidx.work.impl.workers.ConstraintTrackingWorker;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.d.c.a.a.a f694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f695c;

    public a(ConstraintTrackingWorker constraintTrackingWorker, c.d.c.a.a.a aVar) {
        this.f695c = constraintTrackingWorker;
        this.f694b = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f695c.h) {
            if (this.f695c.i) {
                this.f695c.b();
            } else {
                this.f695c.j.m(this.f694b);
            }
        }
    }
}
