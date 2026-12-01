package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class l7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k7 f9568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k7 f9569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f9571e;
    public final /* synthetic */ j7 f;

    public l7(j7 j7Var, k7 k7Var, k7 k7Var2, long j, boolean z) {
        this.f = j7Var;
        this.f9568b = k7Var;
        this.f9569c = k7Var2;
        this.f9570d = j;
        this.f9571e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.B(this.f9568b, this.f9569c, this.f9570d, this.f9571e, null);
    }
}
