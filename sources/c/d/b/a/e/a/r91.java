package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class r91 implements o81<s91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final am f7038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f7039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f7040c;

    public r91(tl tlVar, Context context, am amVar, ScheduledExecutorService scheduledExecutorService, Executor executor) {
        this.f7038a = amVar;
        this.f7039b = scheduledExecutorService;
        this.f7040c = executor;
    }

    @Override // c.d.b.a.e.a.o81
    public final ct1<s91> zza() {
        return hu0.p((qs1) hu0.r(hu0.t(qs1.x(hu0.n(new hs1(this) { // from class: c.d.b.a.e.a.o91
            @Override // c.d.b.a.e.a.hs1
            public final ct1 zza() {
                return hu0.a(null);
            }
        }, this.f7040c)), p91.f6632a, this.f7040c), ((Long) ct2.j.f.a(w2.B0)).longValue(), TimeUnit.MILLISECONDS, this.f7039b), Exception.class, new tp1(this) { // from class: c.d.b.a.e.a.q91

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final r91 f6837a;

            {
                this.f6837a = this;
            }

            @Override // c.d.b.a.e.a.tp1
            public final Object a(Object obj) {
                am amVar = this.f6837a.f7038a;
                ih.c(amVar.f3527e, amVar.f).a((Exception) obj, "AttestationTokenSignal");
                return null;
            }
        }, ns1.INSTANCE);
    }
}
