package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class i42 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g52 f5123b;

    public i42(g52 g52Var) {
        this.f5123b = g52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f5123b.l) {
            if (this.f5123b.m) {
                return;
            }
            this.f5123b.m = true;
            try {
                g52.k(this.f5123b);
            } catch (Exception e2) {
                this.f5123b.g.c(2023, -1L, e2);
            }
            synchronized (this.f5123b.l) {
                this.f5123b.m = false;
            }
        }
    }
}
