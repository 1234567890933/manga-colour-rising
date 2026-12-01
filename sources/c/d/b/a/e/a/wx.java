package c.d.b.a.e.a;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class wx implements am2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f8263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.d.b.a.b.k.b f8264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    public ScheduledFuture<?> f8265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("this")
    public long f8266d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public long f8267e = -1;

    @GuardedBy("this")
    public Runnable f = null;

    @GuardedBy("this")
    public boolean g = false;

    public wx(ScheduledExecutorService scheduledExecutorService, c.d.b.a.b.k.b bVar) {
        this.f8263a = scheduledExecutorService;
        this.f8264b = bVar;
        c.d.b.a.a.v.u.B.f.b(this);
    }

    @Override // c.d.b.a.e.a.am2
    public final void a(boolean z) {
        ScheduledFuture<?> scheduledFuture;
        if (z) {
            synchronized (this) {
                if (this.g) {
                    if (this.f8267e > 0 && (scheduledFuture = this.f8265c) != null && scheduledFuture.isCancelled()) {
                        this.f8265c = this.f8263a.schedule(this.f, this.f8267e, TimeUnit.MILLISECONDS);
                    }
                    this.g = false;
                }
            }
            return;
        }
        synchronized (this) {
            if (!this.g) {
                ScheduledFuture<?> scheduledFuture2 = this.f8265c;
                if (scheduledFuture2 == null || scheduledFuture2.isDone()) {
                    this.f8267e = -1L;
                } else {
                    this.f8265c.cancel(true);
                    this.f8267e = this.f8266d - this.f8264b.c();
                }
                this.g = true;
            }
        }
    }

    public final synchronized void b(int i, Runnable runnable) {
        this.f = runnable;
        long j = i;
        this.f8266d = this.f8264b.c() + j;
        this.f8265c = this.f8263a.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }
}
