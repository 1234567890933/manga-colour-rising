package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class i6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9482c;

    public i6(e6 e6Var, boolean z) {
        this.f9482c = e6Var;
        this.f9481b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zD = this.f9482c.f9757a.d();
        boolean zB = this.f9482c.f9757a.B();
        this.f9482c.f9757a.A = Boolean.valueOf(this.f9481b);
        if (zB == this.f9481b) {
            this.f9482c.f9757a.l().n.b("Default data collection state already set to", Boolean.valueOf(this.f9481b));
        }
        if (this.f9482c.f9757a.d() == zD || this.f9482c.f9757a.d() != this.f9482c.f9757a.B()) {
            this.f9482c.f9757a.l().k.c("Default data collection is different than actual status", Boolean.valueOf(this.f9481b), Boolean.valueOf(zD));
        }
        this.f9482c.P();
    }
}
