package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v5 f9517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f9518c;

    public k(i iVar, v5 v5Var) {
        this.f9518c = iVar;
        this.f9517b = v5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9517b.o();
        if (ka.a()) {
            this.f9517b.n().v(this);
            return;
        }
        boolean z = this.f9518c.f9472c != 0;
        this.f9518c.f9472c = 0L;
        if (z) {
            this.f9518c.a();
        }
    }
}
