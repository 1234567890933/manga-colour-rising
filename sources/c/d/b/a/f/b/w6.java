package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class w6 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Boolean f9803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e6 f9804c;

    public w6(e6 e6Var, Boolean bool) {
        this.f9804c = e6Var;
        this.f9803b = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9804c.D(this.f9803b, true);
    }
}
