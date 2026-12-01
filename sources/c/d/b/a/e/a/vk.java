package c.d.b.a.e.a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class vk implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f7953a = new AtomicInteger(1);

    public vk(yk ykVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, c.a.a.a.a.o(42, "AdWorker(SCION_TASK_EXECUTOR) #", this.f7953a.getAndIncrement()));
    }
}
