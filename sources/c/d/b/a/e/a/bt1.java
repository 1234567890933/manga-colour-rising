package c.d.b.a.e.a;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class bt1<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Runnable f3792b = new at1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Runnable f3793c = new at1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Runnable f3794d = new at1();

    public abstract T a();

    public abstract String b();

    public abstract boolean c();

    public abstract void d(@NullableDecl T t, @NullableDecl Throwable th);

    public final void e() {
        Runnable runnable = f3794d;
        Runnable runnable2 = f3792b;
        Runnable runnable3 = get();
        if ((runnable3 instanceof Thread) && compareAndSet(runnable3, f3793c)) {
            try {
                ((Thread) runnable3).interrupt();
                if (getAndSet(runnable2) == runnable) {
                }
            } finally {
                if (getAndSet(runnable2) == runnable) {
                    LockSupport.unpark((Thread) runnable3);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tA;
        Runnable runnable = f3793c;
        Runnable runnable2 = f3792b;
        Runnable runnable3 = f3794d;
        Thread threadCurrentThread = Thread.currentThread();
        if (compareAndSet(null, threadCurrentThread)) {
            boolean z = !c();
            if (z) {
                try {
                    tA = a();
                } catch (Throwable th) {
                    if (!compareAndSet(threadCurrentThread, runnable2)) {
                        Runnable runnable4 = get();
                        boolean z2 = false;
                        int i = 0;
                        while (true) {
                            if (runnable4 != runnable && runnable4 != runnable3) {
                                break;
                            }
                            i++;
                            if (i <= 1000) {
                                Thread.yield();
                            } else if (runnable4 == runnable3 || compareAndSet(runnable, runnable3)) {
                                z2 = Thread.interrupted() || z2;
                                LockSupport.park(this);
                            }
                            runnable4 = get();
                        }
                        if (z2) {
                            threadCurrentThread.interrupt();
                        }
                    }
                    d(null, th);
                    return;
                }
            } else {
                tA = null;
            }
            if (!compareAndSet(threadCurrentThread, runnable2)) {
                Runnable runnable5 = get();
                boolean z3 = false;
                int i2 = 0;
                while (true) {
                    if (runnable5 != runnable && runnable5 != runnable3) {
                        break;
                    }
                    i2++;
                    if (i2 <= 1000) {
                        Thread.yield();
                    } else if (runnable5 == runnable3 || compareAndSet(runnable, runnable3)) {
                        z3 = Thread.interrupted() || z3;
                        LockSupport.park(this);
                    }
                    runnable5 = get();
                }
                if (z3) {
                    threadCurrentThread.interrupt();
                }
            }
            if (z) {
                d(tA, null);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String strG;
        Runnable runnable = get();
        if (runnable == f3792b) {
            strG = "running=[DONE]";
        } else if (runnable == f3793c) {
            strG = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            String name = ((Thread) runnable).getName();
            strG = c.a.a.a.a.g(new StringBuilder(String.valueOf(name).length() + 21), "running=[RUNNING ON ", name, "]");
        } else {
            strG = "running=[NOT STARTED YET]";
        }
        String strB = b();
        return c.a.a.a.a.g(new StringBuilder(String.valueOf(strG).length() + 2 + String.valueOf(strB).length()), strG, ", ", strB);
    }
}
