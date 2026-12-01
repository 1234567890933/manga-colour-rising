package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class dj1 implements q92<ScheduledExecutorService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ThreadFactory> f4121a;

    public dj1(w92<ThreadFactory> w92Var) {
        this.f4121a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, this.f4121a.a()));
        Objects.requireNonNull(scheduledExecutorServiceUnconfigurableScheduledExecutorService, "Cannot return null from a non-@Nullable @Provides method");
        return scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }
}
