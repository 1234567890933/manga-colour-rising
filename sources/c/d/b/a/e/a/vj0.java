package c.d.b.a.e.a;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class vj0 implements c.d.b.a.a.v.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hk0 f7948b;

    public vj0(hk0 hk0Var) {
        this.f7948b = hk0Var;
    }

    @Override // c.d.b.a.a.v.n
    public final void a() {
        e70 e70Var = this.f7948b.g;
        synchronized (e70Var) {
            if (!e70Var.g) {
                ScheduledFuture<?> scheduledFuture = e70Var.h;
                if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                    e70Var.f = -1L;
                } else {
                    e70Var.h.cancel(true);
                    e70Var.f = e70Var.f4266e - e70Var.f4265d.c();
                }
                e70Var.g = true;
            }
        }
    }

    @Override // c.d.b.a.a.v.n
    public final void e() {
        e70 e70Var = this.f7948b.g;
        synchronized (e70Var) {
            if (e70Var.g) {
                if (e70Var.f > 0 && e70Var.h.isCancelled()) {
                    e70Var.N0(e70Var.f);
                }
                e70Var.g = false;
            }
        }
    }
}
