package c.d.b.a.g;

import java.util.ArrayDeque;
import java.util.Queue;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class q<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9894a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("mLock")
    public Queue<r<TResult>> f9895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("mLock")
    public boolean f9896c;

    public final void a(f<TResult> fVar) {
        r<TResult> rVarPoll;
        synchronized (this.f9894a) {
            if (this.f9895b != null && !this.f9896c) {
                this.f9896c = true;
                while (true) {
                    synchronized (this.f9894a) {
                        rVarPoll = this.f9895b.poll();
                        if (rVarPoll == null) {
                            this.f9896c = false;
                            return;
                        }
                    }
                    rVarPoll.a(fVar);
                }
            }
        }
    }

    public final void b(r<TResult> rVar) {
        synchronized (this.f9894a) {
            if (this.f9895b == null) {
                this.f9895b = new ArrayDeque();
            }
            this.f9895b.add(rVar);
        }
    }
}
