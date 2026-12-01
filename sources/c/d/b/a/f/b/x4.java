package c.d.b.a.f.b;

import android.os.Process;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class x4 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BlockingQueue<u4<?>> f9819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9820d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t4 f9821e;

    public x4(t4 t4Var, String str, BlockingQueue<u4<?>> blockingQueue) {
        this.f9821e = t4Var;
        Objects.requireNonNull(blockingQueue, "null reference");
        this.f9818b = new Object();
        this.f9819c = blockingQueue;
        setName(str);
    }

    public final void a(InterruptedException interruptedException) {
        this.f9821e.l().i.b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void b() {
        synchronized (this.f9821e.i) {
            if (!this.f9820d) {
                this.f9821e.j.release();
                this.f9821e.i.notifyAll();
                t4 t4Var = this.f9821e;
                if (this == t4Var.f9729c) {
                    t4Var.f9729c = null;
                } else if (this == t4Var.f9730d) {
                    t4Var.f9730d = null;
                } else {
                    t4Var.l().f.a("Current scheduler thread is neither worker nor network");
                }
                this.f9820d = true;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f9821e.j.acquire();
                z = true;
            } catch (InterruptedException e2) {
                a(e2);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                u4<?> u4VarPoll = this.f9819c.poll();
                if (u4VarPoll == null) {
                    synchronized (this.f9818b) {
                        if (this.f9819c.peek() == null) {
                            Objects.requireNonNull(this.f9821e);
                            try {
                                this.f9818b.wait(30000L);
                            } catch (InterruptedException e3) {
                                a(e3);
                            }
                        }
                    }
                    synchronized (this.f9821e.i) {
                        if (this.f9819c.peek() == null) {
                            break;
                        }
                    }
                } else {
                    Process.setThreadPriority(u4VarPoll.f9754c ? threadPriority : 10);
                    u4VarPoll.run();
                }
            }
            if (this.f9821e.f9757a.g.j(r.r0)) {
                b();
            }
            b();
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
