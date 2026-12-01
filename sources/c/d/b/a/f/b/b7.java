package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class b7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f9308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9311e;
    public final /* synthetic */ e6 f;

    public b7(e6 e6Var, d dVar, int i, long j, boolean z) {
        this.f = e6Var;
        this.f9308b = dVar;
        this.f9309c = i;
        this.f9310d = j;
        this.f9311e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.z(this.f9308b);
        e6.C(this.f, this.f9308b, this.f9309c, this.f9310d, false, this.f9311e);
    }
}
