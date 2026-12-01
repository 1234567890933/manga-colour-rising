package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class f8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f9409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba f9410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f9411e;
    public final /* synthetic */ s7 f;

    public f8(s7 s7Var, boolean z, boolean z2, p pVar, ba baVar, String str) {
        this.f = s7Var;
        this.f9408b = z2;
        this.f9409c = pVar;
        this.f9410d = baVar;
        this.f9411e = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        s7 s7Var = this.f;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Discarding data. Failed to send event to service");
        } else {
            s7Var.w(k3Var, this.f9408b ? null : this.f9409c, this.f9410d);
            this.f.F();
        }
    }
}
