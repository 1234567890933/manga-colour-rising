package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class q7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k7 f9683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f9684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f9685d;

    public q7(j7 j7Var, k7 k7Var, long j) {
        this.f9685d = j7Var;
        this.f9683b = k7Var;
        this.f9684c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9685d.C(this.f9683b, false, this.f9684c);
        j7 j7Var = this.f9685d;
        j7Var.f9510e = null;
        s7 s7VarP = j7Var.p();
        s7VarP.b();
        s7VarP.t();
        s7VarP.z(new y7(s7VarP, null));
    }
}
