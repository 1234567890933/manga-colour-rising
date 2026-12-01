package b.a0;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class b implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f387a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f388b;

    public b(c cVar, boolean z) {
        this.f388b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        StringBuilder sbJ = c.a.a.a.a.j(this.f388b ? "WM.task-" : "androidx.work-");
        sbJ.append(this.f387a.incrementAndGet());
        return new Thread(runnable, sbJ.toString());
    }
}
