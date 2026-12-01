package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class i8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ na f9484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba f9485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ na f9486e;
    public final /* synthetic */ s7 f;

    public i8(s7 s7Var, boolean z, na naVar, ba baVar, na naVar2) {
        this.f = s7Var;
        this.f9483b = z;
        this.f9484c = naVar;
        this.f9485d = baVar;
        this.f9486e = naVar2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        s7 s7Var = this.f;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Discarding data. Failed to send conditional user property to service");
        } else {
            s7Var.w(k3Var, this.f9483b ? null : this.f9484c, this.f9485d);
            this.f.F();
        }
    }
}
