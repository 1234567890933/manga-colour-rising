package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class as1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hq1 f3570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ bs1 f3571c;

    public as1(bs1 bs1Var, hq1 hq1Var) {
        this.f3571c = bs1Var;
        this.f3570b = hq1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bs1.D(this.f3571c, this.f3570b);
    }
}
