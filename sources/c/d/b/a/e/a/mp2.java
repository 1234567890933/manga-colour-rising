package c.d.b.a.e.a;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public final class mp2 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlockingQueue<s0<?>> f6117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oo2 f6118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kg2 f6119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f6120e = false;
    public final um2 f;

    public mp2(BlockingQueue<s0<?>> blockingQueue, oo2 oo2Var, kg2 kg2Var, um2 um2Var) {
        this.f6117b = blockingQueue;
        this.f6118c = oo2Var;
        this.f6119d = kg2Var;
        this.f = um2Var;
    }

    public final void a() throws InterruptedException {
        s0<?> s0VarTake = this.f6117b.take();
        SystemClock.elapsedRealtime();
        s0VarTake.g(3);
        try {
            s0VarTake.d("network-queue-take");
            s0VarTake.k();
            TrafficStats.setThreadStatsTag(s0VarTake.f7186e);
            kr2 kr2VarA = this.f6118c.a(s0VarTake);
            s0VarTake.d("network-http-complete");
            if (kr2VarA.f5712e && s0VarTake.o()) {
                s0VarTake.f("not-modified");
                s0VarTake.s();
                return;
            }
            a6<?> a6VarP = s0VarTake.p(kr2VarA);
            s0VarTake.d("network-parse-complete");
            if (a6VarP.f3419b != null) {
                ((nj) this.f6119d).b(s0VarTake.j(), a6VarP.f3419b);
                s0VarTake.d("network-cache-written");
            }
            s0VarTake.n();
            this.f.a(s0VarTake, a6VarP, null);
            s0VarTake.r(a6VarP);
        } catch (u8 e2) {
            SystemClock.elapsedRealtime();
            this.f.b(s0VarTake, e2);
            s0VarTake.s();
        } catch (Exception e3) {
            Log.e("Volley", bb.d("Unhandled exception %s", e3.toString()), e3);
            u8 u8Var = new u8(e3);
            SystemClock.elapsedRealtime();
            this.f.b(s0VarTake, u8Var);
            s0VarTake.s();
        } finally {
            s0VarTake.g(4);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.f6120e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                bb.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
