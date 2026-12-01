package b.a0.y.t;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class j implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f620c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Runnable f622e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<a> f619b = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f621d = new Object();

    public static class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j f623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Runnable f624c;

        public a(j jVar, Runnable runnable) {
            this.f623b = jVar;
            this.f624c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f624c.run();
            } finally {
                this.f623b.a();
            }
        }
    }

    public j(Executor executor) {
        this.f620c = executor;
    }

    public void a() {
        synchronized (this.f621d) {
            a aVarPoll = this.f619b.poll();
            this.f622e = aVarPoll;
            if (aVarPoll != null) {
                this.f620c.execute(this.f622e);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f621d) {
            this.f619b.add(new a(this, runnable));
            if (this.f622e == null) {
                a();
            }
        }
    }
}
