package c.d.b.a.e.a;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class gt1<V> extends ts1<V> implements ScheduledFuture<V>, ct1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledFuture<?> f4857c;

    public gt1(ct1<V> ct1Var, ScheduledFuture<?> scheduledFuture) {
        super(ct1Var);
        this.f4857c = scheduledFuture;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zCancel = this.f7565b.cancel(z);
        if (zCancel) {
            this.f4857c.cancel(z);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f4857c.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f4857c.getDelay(timeUnit);
    }
}
