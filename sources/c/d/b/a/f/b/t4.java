package c.d.b.a.f.b;

import java.util.Objects;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t4 extends t5 {
    public static final AtomicLong k = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x4 f9729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x4 f9730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PriorityBlockingQueue<u4<?>> f9731e;
    public final BlockingQueue<u4<?>> f;
    public final Thread.UncaughtExceptionHandler g;
    public final Thread.UncaughtExceptionHandler h;
    public final Object i;
    public final Semaphore j;

    public t4(w4 w4Var) {
        super(w4Var);
        this.i = new Object();
        this.j = new Semaphore(2);
        this.f9731e = new PriorityBlockingQueue<>();
        this.f = new LinkedBlockingQueue();
        this.g = new v4(this, "Thread death: Uncaught exception on worker thread");
        this.h = new v4(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // c.d.b.a.f.b.u5
    public final void a() {
        if (Thread.currentThread() != this.f9730d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // c.d.b.a.f.b.u5
    public final void b() {
        if (Thread.currentThread() != this.f9729c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // c.d.b.a.f.b.t5
    public final boolean r() {
        return false;
    }

    public final <T> T s(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            n().v(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                l().i.a(str.length() != 0 ? "Interrupted waiting for ".concat(str) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            l().i.a(str.length() != 0 ? "Timed out waiting for ".concat(str) : new String("Timed out waiting for "));
        }
        return t;
    }

    public final <V> Future<V> t(Callable<V> callable) {
        j();
        u4<?> u4Var = new u4<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f9729c) {
            if (!this.f9731e.isEmpty()) {
                l().i.a("Callable skipped the worker queue.");
            }
            u4Var.run();
        } else {
            u(u4Var);
        }
        return u4Var;
    }

    public final void u(u4<?> u4Var) {
        synchronized (this.i) {
            this.f9731e.add(u4Var);
            x4 x4Var = this.f9729c;
            if (x4Var == null) {
                x4 x4Var2 = new x4(this, "Measurement Worker", this.f9731e);
                this.f9729c = x4Var2;
                x4Var2.setUncaughtExceptionHandler(this.g);
                this.f9729c.start();
            } else {
                synchronized (x4Var.f9818b) {
                    x4Var.f9818b.notifyAll();
                }
            }
        }
    }

    public final void v(Runnable runnable) {
        j();
        Objects.requireNonNull(runnable, "null reference");
        u(new u4<>(this, runnable, false, "Task exception on worker thread"));
    }

    public final void w(Runnable runnable) {
        j();
        u(new u4<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final void x(Runnable runnable) {
        j();
        u4<?> u4Var = new u4<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.i) {
            this.f.add(u4Var);
            x4 x4Var = this.f9730d;
            if (x4Var == null) {
                x4 x4Var2 = new x4(this, "Measurement Network", this.f);
                this.f9730d = x4Var2;
                x4Var2.setUncaughtExceptionHandler(this.h);
                this.f9730d.start();
            } else {
                synchronized (x4Var.f9818b) {
                    x4Var.f9818b.notifyAll();
                }
            }
        }
    }

    public final boolean y() {
        return Thread.currentThread() == this.f9729c;
    }
}
