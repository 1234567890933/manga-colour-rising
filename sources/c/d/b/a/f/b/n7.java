package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class n7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j7 f9624c;

    public n7(j7 j7Var, long j) {
        this.f9624c = j7Var;
        this.f9623b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9624c.h().t(this.f9623b);
        this.f9624c.f9510e = null;
    }
}
