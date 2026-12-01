package c.d.b.a.e.a;

import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class e70 extends q80<f70> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f4264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c.d.b.a.b.k.b f4265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("this")
    public long f4266e;

    @GuardedBy("this")
    public long f;

    @GuardedBy("this")
    public boolean g;

    @GuardedBy("this")
    public ScheduledFuture<?> h;

    public e70(ScheduledExecutorService scheduledExecutorService, c.d.b.a.b.k.b bVar) {
        super(Collections.emptySet());
        this.f4266e = -1L;
        this.f = -1L;
        this.g = false;
        this.f4264c = scheduledExecutorService;
        this.f4265d = bVar;
    }

    public final synchronized void M0(int i) {
        if (i <= 0) {
            return;
        }
        long millis = TimeUnit.SECONDS.toMillis(i);
        if (this.g) {
            long j = this.f;
            if (j <= 0 || millis >= j) {
                millis = j;
            }
            this.f = millis;
            return;
        }
        long jC = this.f4265d.c();
        long j2 = this.f4266e;
        if (jC > j2 || j2 - this.f4265d.c() > millis) {
            N0(millis);
        }
    }

    public final synchronized void N0(long j) {
        ScheduledFuture<?> scheduledFuture = this.h;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            this.h.cancel(true);
        }
        this.f4266e = this.f4265d.c() + j;
        this.h = this.f4264c.schedule(new d70(this), j, TimeUnit.MILLISECONDS);
    }
}
