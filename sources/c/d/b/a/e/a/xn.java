package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class xn implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yn f8399b;

    public xn(yn ynVar) {
        this.f8399b = ynVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn znVar = this.f8399b.q;
        if (znVar != null) {
            ((io) znVar).g();
        }
    }
}
