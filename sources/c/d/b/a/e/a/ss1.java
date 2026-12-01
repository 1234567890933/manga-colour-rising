package c.d.b.a.e.a;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Incorrect class signature: super class is equals to this class */
/* JADX INFO: loaded from: classes.dex */
public abstract class ss1<V> implements Future<V> {
    @Override // java.util.concurrent.Future
    public final V get() {
        return ((ts1) this).f7565b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return ((ts1) this).f7565b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return ((ts1) this).f7565b.isDone();
    }

    public final String toString() {
        return ((ts1) this).f7565b.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) {
        return ((ts1) this).f7565b.get(j, timeUnit);
    }
}
