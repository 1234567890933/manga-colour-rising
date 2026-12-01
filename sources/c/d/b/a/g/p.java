package c.d.b.a.g;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f9892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f9893c;

    public p(o oVar, f fVar) {
        this.f9893c = oVar;
        this.f9892b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9893c.f9890b) {
            Object obj = this.f9893c.f9891c;
            if (obj != null) {
                this.f9892b.b();
                ((h) obj).f9874a.countDown();
            }
        }
    }
}
