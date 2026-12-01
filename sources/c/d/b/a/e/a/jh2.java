package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class jh2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f5410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ji2 f5411c;

    public jh2(ji2 ji2Var, s0 s0Var) {
        this.f5411c = ji2Var;
        this.f5410b = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f5411c.f5417c.put(this.f5410b);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
