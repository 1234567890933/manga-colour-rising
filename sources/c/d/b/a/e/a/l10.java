package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class l10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f5758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f5759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct1<e10> f5760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f5761d = true;

    public l10(Executor executor, ScheduledExecutorService scheduledExecutorService, ct1<e10> ct1Var) {
        this.f5758a = executor;
        this.f5759b = scheduledExecutorService;
        this.f5760c = ct1Var;
    }
}
