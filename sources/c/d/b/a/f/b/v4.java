package c.d.b.a.f.b;

/* JADX INFO: loaded from: classes.dex */
public final class v4 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t4 f9777b;

    public v4(t4 t4Var, String str) {
        this.f9777b = t4Var;
        this.f9776a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f9777b.l().f.b(this.f9776a, th);
    }
}
