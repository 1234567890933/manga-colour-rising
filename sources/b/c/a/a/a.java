package b.c.a.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f1110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Executor f1111d = new ExecutorC0017a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f1112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f1113b;

    /* JADX INFO: renamed from: b.c.a.a.a$a, reason: collision with other inner class name */
    public static class ExecutorC0017a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.d().f1112a.a(runnable);
        }
    }

    public a() {
        b bVar = new b();
        this.f1113b = bVar;
        this.f1112a = bVar;
    }

    public static a d() {
        if (f1110c != null) {
            return f1110c;
        }
        synchronized (a.class) {
            if (f1110c == null) {
                f1110c = new a();
            }
        }
        return f1110c;
    }

    @Override // b.c.a.a.c
    public void a(Runnable runnable) {
        this.f1112a.a(runnable);
    }

    @Override // b.c.a.a.c
    public boolean b() {
        return this.f1112a.b();
    }

    @Override // b.c.a.a.c
    public void c(Runnable runnable) {
        this.f1112a.c(runnable);
    }
}
