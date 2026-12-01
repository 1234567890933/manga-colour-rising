package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class zl2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s0 f8788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a6 f8789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Runnable f8790d;

    public zl2(s0 s0Var, a6 a6Var, Runnable runnable) {
        this.f8788b = s0Var;
        this.f8789c = a6Var;
        this.f8790d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e4 e4Var;
        this.f8788b.k();
        a6 a6Var = this.f8789c;
        u8 u8Var = a6Var.f3420c;
        if (u8Var == null) {
            this.f8788b.q(a6Var.f3418a);
        } else {
            s0 s0Var = this.f8788b;
            synchronized (s0Var.f) {
                e4Var = s0Var.g;
            }
            if (e4Var != null) {
                e4Var.a(u8Var);
            }
        }
        if (this.f8789c.f3421d) {
            this.f8788b.d("intermediate-response");
        } else {
            this.f8788b.f("done");
        }
        Runnable runnable = this.f8790d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
