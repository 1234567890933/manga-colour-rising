package b.a0.y.t;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class r {
    public static final String f = b.a0.m.e("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadFactory f656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, c> f658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, b> f659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f660e;

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f661a = 0;

        public a(r rVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            StringBuilder sbJ = c.a.a.a.a.j("WorkManager-WorkTimer-thread-");
            sbJ.append(this.f661a);
            threadNewThread.setName(sbJ.toString());
            this.f661a++;
            return threadNewThread;
        }
    }

    public interface b {
        void b(String str);
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r f662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f663c;

        public c(r rVar, String str) {
            this.f662b = rVar;
            this.f663c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f662b.f660e) {
                if (this.f662b.f658c.remove(this.f663c) != null) {
                    b bVarRemove = this.f662b.f659d.remove(this.f663c);
                    if (bVarRemove != null) {
                        bVarRemove.b(this.f663c);
                    }
                } else {
                    b.a0.m.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f663c), new Throwable[0]);
                }
            }
        }
    }

    public r() {
        a aVar = new a(this);
        this.f656a = aVar;
        this.f658c = new HashMap();
        this.f659d = new HashMap();
        this.f660e = new Object();
        this.f657b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public void a(String str, long j, b bVar) {
        synchronized (this.f660e) {
            b.a0.m.c().a(f, String.format("Starting timer for %s", str), new Throwable[0]);
            b(str);
            c cVar = new c(this, str);
            this.f658c.put(str, cVar);
            this.f659d.put(str, bVar);
            this.f657b.schedule(cVar, j, TimeUnit.MILLISECONDS);
        }
    }

    public void b(String str) {
        synchronized (this.f660e) {
            if (this.f658c.remove(str) != null) {
                b.a0.m.c().a(f, String.format("Stopping timer for %s", str), new Throwable[0]);
                this.f659d.remove(str);
            }
        }
    }
}
