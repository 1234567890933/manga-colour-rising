package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class un implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yn f7744d;

    public un(yn ynVar, int i, int i2) {
        this.f7744d = ynVar;
        this.f7742b = i;
        this.f7743c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn znVar = this.f7744d.q;
        if (znVar != null) {
            ((io) znVar).j(this.f7742b, this.f7743c);
        }
    }
}
