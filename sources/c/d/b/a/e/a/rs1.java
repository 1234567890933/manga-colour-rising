package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class rs1<V> extends qs1<V> {
    public final ct1<V> i;

    public rs1(ct1<V> ct1Var) {
        Objects.requireNonNull(ct1Var);
        this.i = ct1Var;
    }

    @Override // c.d.b.a.e.a.ur1, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.i.cancel(z);
    }

    @Override // c.d.b.a.e.a.ur1, c.d.b.a.e.a.ct1
    public final void d(Runnable runnable, Executor executor) {
        this.i.d(runnable, executor);
    }

    @Override // c.d.b.a.e.a.ur1, java.util.concurrent.Future
    public final V get() {
        return this.i.get();
    }

    @Override // c.d.b.a.e.a.ur1, java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) {
        return this.i.get(j, timeUnit);
    }

    @Override // c.d.b.a.e.a.ur1, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.i.isCancelled();
    }

    @Override // c.d.b.a.e.a.ur1, java.util.concurrent.Future
    public final boolean isDone() {
        return this.i.isDone();
    }

    @Override // c.d.b.a.e.a.ur1
    public final String toString() {
        return this.i.toString();
    }
}
