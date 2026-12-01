package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class ys1<V> implements ct1<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ct1<?> f8624c = new ys1(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f8625d = Logger.getLogger(ys1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    public final V f8626b;

    public ys1(@NullableDecl V v) {
        this.f8626b = v;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // c.d.b.a.e.a.ct1
    public final void d(Runnable runnable, Executor executor) {
        wh1.s0(runnable, "Runnable was null.");
        wh1.s0(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Logger logger = f8625d;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            logger.logp(level, "com.google.common.util.concurrent.ImmediateFuture", "addListener", c.a.a.a.a.h(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e2);
        }
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        return this.f8626b;
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit);
        return this.f8626b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        String string = super.toString();
        String strValueOf = String.valueOf(this.f8626b);
        return c.a.a.a.a.h(new StringBuilder(String.valueOf(string).length() + 27 + strValueOf.length()), string, "[status=SUCCESS, result=[", strValueOf, "]]");
    }
}
