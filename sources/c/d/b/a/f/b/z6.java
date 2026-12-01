package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class z6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f9862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f9865e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ e6 g;

    public z6(e6 e6Var, d dVar, long j, int i, long j2, boolean z) {
        this.g = e6Var;
        this.f9862b = dVar;
        this.f9863c = j;
        this.f9864d = i;
        this.f9865e = j2;
        this.f = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.g.z(this.f9862b);
        this.g.w(this.f9863c, false);
        e6.C(this.g, this.f9862b, this.f9864d, this.f9865e, true, this.f);
    }
}
