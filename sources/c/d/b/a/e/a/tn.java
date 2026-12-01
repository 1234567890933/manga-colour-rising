package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class tn implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yn f7528b;

    public tn(yn ynVar) {
        this.f7528b = ynVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn znVar = this.f7528b.q;
        if (znVar != null) {
            io ioVar = (io) znVar;
            ioVar.f5238e.b();
            c.d.b.a.a.v.b.g1.i.post(new eo(ioVar));
        }
    }
}
