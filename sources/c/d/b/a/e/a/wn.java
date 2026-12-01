package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wn implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yn f8193b;

    public wn(yn ynVar) {
        this.f8193b = ynVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn znVar = this.f8193b.q;
        if (znVar != null) {
            ((io) znVar).f();
        }
    }
}
