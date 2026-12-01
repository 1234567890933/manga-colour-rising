package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class uo implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final io f7753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7754c = false;

    public uo(io ioVar) {
        this.f7753b = ioVar;
    }

    public final void a() {
        this.f7754c = true;
        this.f7753b.b();
    }

    public final void b() {
        this.f7754c = false;
        op1 op1Var = c.d.b.a.a.v.b.g1.i;
        op1Var.removeCallbacks(this);
        op1Var.postDelayed(this, 250L);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7754c) {
            return;
        }
        this.f7753b.b();
        op1 op1Var = c.d.b.a.a.v.b.g1.i;
        op1Var.removeCallbacks(this);
        op1Var.postDelayed(this, 250L);
    }
}
