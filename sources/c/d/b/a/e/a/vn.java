package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class vn implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yn f7979b;

    public vn(yn ynVar) {
        this.f7979b = ynVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn znVar = this.f7979b.q;
        if (znVar != null) {
            ((io) znVar).g();
            ((io) this.f7979b.q).i();
        }
    }
}
