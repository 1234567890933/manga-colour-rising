package c.d.b.a.e.a;

import c.d.b.a.e.a.n81;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class g71<S extends n81> implements o81<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o81<S> f4715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f4717c;

    public g71(o81<S> o81Var, long j, ScheduledExecutorService scheduledExecutorService) {
        this.f4715a = o81Var;
        this.f4716b = j;
        this.f4717c = scheduledExecutorService;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<S> zza() {
        ct1 ct1VarZza = this.f4715a.zza();
        long j = this.f4716b;
        if (j > 0) {
            ct1VarZza = hu0.r(ct1VarZza, j, TimeUnit.MILLISECONDS, this.f4717c);
        }
        return hu0.q(ct1VarZza, Throwable.class, f71.f4498a, zm.f);
    }
}
