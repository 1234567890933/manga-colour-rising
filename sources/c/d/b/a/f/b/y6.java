package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class y6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f9844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9847e;
    public final /* synthetic */ e6 f;

    public y6(e6 e6Var, d dVar, int i, long j, boolean z) {
        this.f = e6Var;
        this.f9844b = dVar;
        this.f9845c = i;
        this.f9846d = j;
        this.f9847e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.z(this.f9844b);
        e6.C(this.f, this.f9844b, this.f9845c, this.f9846d, false, this.f9847e);
    }
}
