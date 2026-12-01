package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public class dn<T> implements ct1<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jt1<T> f4147b = new jt1<>();

    public final boolean a(T t) {
        boolean zK = this.f4147b.k(t);
        if (!zK) {
            c.d.b.a.a.v.u.B.g.d(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture");
        }
        return zK;
    }

    public final boolean b(Throwable th) {
        boolean zL = this.f4147b.l(th);
        if (!zL) {
            c.d.b.a.a.v.u.B.g.d(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture");
        }
        return zL;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.f4147b.cancel(z);
    }

    @Override // c.d.b.a.e.a.ct1
    public final void d(Runnable runnable, Executor executor) {
        this.f4147b.d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final T get() {
        return this.f4147b.get();
    }

    @Override // java.util.concurrent.Future
    public final T get(long j, TimeUnit timeUnit) {
        return this.f4147b.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f4147b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f4147b.isDone();
    }
}
