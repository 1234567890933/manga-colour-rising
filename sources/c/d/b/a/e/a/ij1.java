package c.d.b.a.e.a;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class ij1<E, V> implements ct1<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f5204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ct1<V> f5206d;

    public ij1(E e2, String str, ct1<V> ct1Var) {
        this.f5204b = e2;
        this.f5205c = str;
        this.f5206d = ct1Var;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f5206d.cancel(z);
    }

    @Override // c.d.b.a.e.a.ct1
    public final void d(Runnable runnable, Executor executor) {
        this.f5206d.d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        return this.f5206d.get();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) {
        return this.f5206d.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5206d.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f5206d.isDone();
    }

    public final String toString() {
        String str = this.f5205c;
        int iIdentityHashCode = System.identityHashCode(this);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(str);
        sb.append("@");
        sb.append(iIdentityHashCode);
        return sb.toString();
    }
}
