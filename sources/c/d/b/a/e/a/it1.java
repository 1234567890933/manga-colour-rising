package c.d.b.a.e.a;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class it1 extends ft1 implements ScheduledExecutorService, dt1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f5261c;

    public it1(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.f5261c = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        pt1 pt1Var = new pt1(Executors.callable(runnable, null));
        return new gt1(pt1Var, this.f5261c.schedule(pt1Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        pt1 pt1Var = new pt1(callable);
        return new gt1(pt1Var, this.f5261c.schedule(pt1Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ht1 ht1Var = new ht1(runnable);
        return new gt1(ht1Var, this.f5261c.scheduleAtFixedRate(ht1Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        ht1 ht1Var = new ht1(runnable);
        return new gt1(ht1Var, this.f5261c.scheduleWithFixedDelay(ht1Var, j, j2, timeUnit));
    }
}
