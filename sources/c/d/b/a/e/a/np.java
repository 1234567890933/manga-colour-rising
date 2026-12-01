package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class np {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mj2 f6313a = new mj2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6314b = 15000000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f6315c = 30000000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6316d = 2500000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6317e = 5000000;
    public int f;
    public boolean g;

    public final void a() {
        d(false);
    }

    public final void b() {
        d(true);
    }

    public final synchronized boolean c(long j, boolean z) {
        long j2;
        try {
            j2 = z ? this.f6317e : this.f6316d;
        } catch (Throwable th) {
            throw th;
        }
        return j2 <= 0 || j >= j2;
    }

    public final void d(boolean z) {
        this.f = 0;
        this.g = false;
        if (z) {
            mj2 mj2Var = this.f6313a;
            synchronized (mj2Var) {
                mj2Var.a(0);
            }
        }
    }
}
