package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class k6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9532c;

    public k6(e6 e6Var, long j) {
        this.f9532c = e6Var;
        this.f9531b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9532c.g().p.b(this.f9531b);
        this.f9532c.l().m.b("Minimum session duration set", Long.valueOf(this.f9531b));
    }
}
