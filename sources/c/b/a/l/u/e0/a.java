package c.b.a.l.u.e0;

import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f2468c = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile int f2469d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f2470b;

    /* JADX INFO: renamed from: c.b.a.l.u.e0.a$a, reason: collision with other inner class name */
    public static final class ThreadFactoryC0059a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f2471a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2473c;

        /* JADX INFO: renamed from: c.b.a.l.u.e0.a$a$a, reason: collision with other inner class name */
        public class C0060a extends Thread {
            public C0060a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (ThreadFactoryC0059a.this.f2472b) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th) {
                    Objects.requireNonNull(ThreadFactoryC0059a.this);
                    ((b.C0061a) b.f2476b).a(th);
                }
            }
        }

        public ThreadFactoryC0059a(String str, b bVar, boolean z) {
            this.f2471a = str;
            this.f2472b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            C0060a c0060a;
            c0060a = new C0060a(runnable, "glide-" + this.f2471a + "-thread-" + this.f2473c);
            this.f2473c = this.f2473c + 1;
            return c0060a;
        }
    }

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f2476b;

        /* JADX INFO: renamed from: c.b.a.l.u.e0.a$b$a, reason: collision with other inner class name */
        public class C0061a implements b {
            public void a(Throwable th) {
                if (Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                }
            }
        }

        static {
            C0061a c0061a = new C0061a();
            f2475a = c0061a;
            f2476b = c0061a;
        }
    }

    public a(ExecutorService executorService) {
        this.f2470b = executorService;
    }

    public static int a() {
        if (f2469d == 0) {
            f2469d = Math.min(4, Runtime.getRuntime().availableProcessors());
        }
        return f2469d;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f2470b.awaitTermination(j, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f2470b.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f2470b.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f2470b.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f2470b.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f2470b.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f2470b.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f2470b.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f2470b.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f2470b.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f2470b.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f2470b.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f2470b.submit(callable);
    }

    public String toString() {
        return this.f2470b.toString();
    }
}
