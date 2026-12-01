package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class j6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9507c;

    public j6(e6 e6Var, long j) {
        this.f9507c = e6Var;
        this.f9506b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9507c.g().q.b(this.f9506b);
        this.f9507c.l().m.b("Session timeout duration set", Long.valueOf(this.f9506b));
    }
}
