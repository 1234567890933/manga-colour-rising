package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rn implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yn f7132b;

    public rn(yn ynVar) {
        this.f7132b = ynVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn znVar = this.f7132b.q;
        if (znVar != null) {
            io ioVar = (io) znVar;
            ioVar.c("ended", new String[0]);
            ioVar.d();
        }
    }
}
