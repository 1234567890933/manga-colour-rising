package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class zr1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ct1 f8830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bs1 f8832d;

    public zr1(bs1 bs1Var, ct1 ct1Var, int i) {
        this.f8832d = bs1Var;
        this.f8830b = ct1Var;
        this.f8831c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f8830b.isCancelled()) {
                bs1 bs1Var = this.f8832d;
                bs1Var.m = null;
                bs1Var.cancel(false);
            } else {
                this.f8832d.H(this.f8831c, this.f8830b);
            }
        } finally {
            bs1.D(this.f8832d, null);
        }
    }
}
