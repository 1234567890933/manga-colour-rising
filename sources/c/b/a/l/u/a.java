package c.b.a.l.u;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f2389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<c.b.a.l.m, b> f2390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReferenceQueue<q<?>> f2391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q.a f2392e;

    /* JADX INFO: renamed from: c.b.a.l.u.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0056a implements ThreadFactory {

        /* JADX INFO: renamed from: c.b.a.l.u.a$a$a, reason: collision with other inner class name */
        public class RunnableC0057a implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Runnable f2393b;

            public RunnableC0057a(ThreadFactoryC0056a threadFactoryC0056a, Runnable runnable) {
                this.f2393b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f2393b.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0057a(this, runnable), "glide-active-resources");
        }
    }

    public static final class b extends WeakReference<q<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c.b.a.l.m f2394a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2395b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public w<?> f2396c;

        public b(c.b.a.l.m mVar, q<?> qVar, ReferenceQueue<? super q<?>> referenceQueue, boolean z) {
            w<?> wVar;
            super(qVar, referenceQueue);
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.f2394a = mVar;
            if (qVar.f2548b && z) {
                wVar = qVar.f2550d;
                Objects.requireNonNull(wVar, "Argument must not be null");
            } else {
                wVar = null;
            }
            this.f2396c = wVar;
            this.f2395b = qVar.f2548b;
        }
    }

    public a(boolean z) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC0056a());
        this.f2390c = new HashMap();
        this.f2391d = new ReferenceQueue<>();
        this.f2388a = z;
        this.f2389b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new c.b.a.l.u.b(this));
    }

    public synchronized void a(c.b.a.l.m mVar, q<?> qVar) {
        b bVarPut = this.f2390c.put(mVar, new b(mVar, qVar, this.f2391d, this.f2388a));
        if (bVarPut != null) {
            bVarPut.f2396c = null;
            bVarPut.clear();
        }
    }

    public void b(b bVar) {
        w<?> wVar;
        synchronized (this) {
            this.f2390c.remove(bVar.f2394a);
            if (bVar.f2395b && (wVar = bVar.f2396c) != null) {
                this.f2392e.a(bVar.f2394a, new q<>(wVar, true, false, bVar.f2394a, this.f2392e));
            }
        }
    }
}
