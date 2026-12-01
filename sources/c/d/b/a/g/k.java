package c.d.b.a.g;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f9880b;

    public k(l lVar) {
        this.f9880b = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9880b.f9882b) {
            b bVar = this.f9880b.f9883c;
            if (bVar != null) {
                ((h) bVar).f9874a.countDown();
            }
        }
    }
}
