package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class r30 implements r40, da0, b80, g50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i50 f7002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wf1 f7003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f7004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f7005e;
    public final jt1<Boolean> f = new jt1<>();
    public ScheduledFuture<?> g;

    public r30(i50 i50Var, wf1 wf1Var, ScheduledExecutorService scheduledExecutorService, Executor executor) {
        this.f7002b = i50Var;
        this.f7003c = wf1Var;
        this.f7004d = scheduledExecutorService;
        this.f7005e = executor;
    }

    @Override // c.d.b.a.e.a.b80
    public final synchronized void a() {
        if (this.f.isDone()) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = this.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.f.k(Boolean.TRUE);
    }

    @Override // c.d.b.a.e.a.r40
    public final void b() {
        int i = this.f7003c.S;
        if (i == 0 || i == 1) {
            this.f7002b.zza();
        }
    }

    @Override // c.d.b.a.e.a.g50
    public final synchronized void b0(xr2 xr2Var) {
        if (this.f.isDone()) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = this.g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.f.l(new Exception());
    }

    @Override // c.d.b.a.e.a.r40
    public final void c() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void e() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void f() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void g() {
    }

    @Override // c.d.b.a.e.a.da0
    public final void h() {
    }

    @Override // c.d.b.a.e.a.b80
    public final void j() {
    }

    @Override // c.d.b.a.e.a.r40
    public final void y(mi miVar, String str, String str2) {
    }

    @Override // c.d.b.a.e.a.da0
    public final void zza() {
        if (((Boolean) ct2.j.f.a(w2.U0)).booleanValue()) {
            wf1 wf1Var = this.f7003c;
            if (wf1Var.S == 2) {
                if (wf1Var.p == 0) {
                    this.f7002b.zza();
                    return;
                }
                jt1<Boolean> jt1Var = this.f;
                jt1Var.d(new vs1(jt1Var, new q30(this)), this.f7005e);
                this.g = this.f7004d.schedule(new Runnable(this) { // from class: c.d.b.a.e.a.p30

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final r30 f6601b;

                    {
                        this.f6601b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        r30 r30Var = this.f6601b;
                        synchronized (r30Var) {
                            if (!r30Var.f.isDone()) {
                                r30Var.f.k(Boolean.TRUE);
                            }
                        }
                    }
                }, this.f7003c.p, TimeUnit.MILLISECONDS);
            }
        }
    }
}
