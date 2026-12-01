package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class o00 implements e60, gl2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wf1 f6378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i50 f6379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n60 f6380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f6381e = new AtomicBoolean();
    public final AtomicBoolean f = new AtomicBoolean();

    public o00(wf1 wf1Var, i50 i50Var, n60 n60Var) {
        this.f6378b = wf1Var;
        this.f6379c = i50Var;
        this.f6380d = n60Var;
    }

    @Override // c.d.b.a.e.a.gl2
    public final void Y(fl2 fl2Var) {
        if (this.f6378b.f8147e == 1 && fl2Var.j && this.f6381e.compareAndSet(false, true)) {
            this.f6379c.zza();
        }
        if (fl2Var.j && this.f.compareAndSet(false, true)) {
            n60 n60Var = this.f6380d;
            synchronized (n60Var) {
                n60Var.K0(m60.f5990a);
            }
        }
    }

    @Override // c.d.b.a.e.a.e60
    public final synchronized void m() {
        if (this.f6378b.f8147e != 1) {
            if (this.f6381e.compareAndSet(false, true)) {
                this.f6379c.zza();
            }
        }
    }
}
