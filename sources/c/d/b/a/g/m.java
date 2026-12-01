package c.d.b.a.g;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f9884b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f9885c;

    public m(n nVar, f fVar) {
        this.f9885c = nVar;
        this.f9884b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f9885c.f9887b) {
            c cVar = this.f9885c.f9888c;
            if (cVar != null) {
                cVar.a(this.f9884b.a());
            }
        }
    }
}
