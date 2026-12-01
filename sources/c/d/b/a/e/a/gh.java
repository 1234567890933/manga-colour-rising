package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class gh implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f4777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ih f4778b;

    public gh(ih ihVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f4778b = ihVar;
        this.f4777a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            try {
                this.f4778b.d(thread, th);
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f4777a;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f4777a;
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(thread, th);
                }
            }
        } catch (Throwable unused) {
            b.v.c.n1("AdMob exception reporter failed reporting the exception.");
            if (this.f4777a != null) {
            }
        }
    }
}
