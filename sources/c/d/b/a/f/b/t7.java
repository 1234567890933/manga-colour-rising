package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class t7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v9 f9738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ba f9739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s7 f9740e;

    public t7(s7 s7Var, boolean z, v9 v9Var, ba baVar) {
        this.f9740e = s7Var;
        this.f9737b = z;
        this.f9738c = v9Var;
        this.f9739d = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        s7 s7Var = this.f9740e;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Discarding data. Failed to set user property");
        } else {
            s7Var.w(k3Var, this.f9737b ? null : this.f9738c, this.f9739d);
            this.f9740e.F();
        }
    }
}
