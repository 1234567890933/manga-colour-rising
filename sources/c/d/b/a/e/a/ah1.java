package c.d.b.a.e.a;

import java.util.Deque;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingDeque;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class ah1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public final Deque<ct1<T>> f3488a = new LinkedBlockingDeque();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Callable<T> f3489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dt1 f3490c;

    public ah1(Callable<T> callable, dt1 dt1Var) {
        this.f3489b = callable;
        this.f3490c = dt1Var;
    }

    public final synchronized void a(int i) {
        int size = i - this.f3488a.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.f3488a.add(this.f3490c.d(this.f3489b));
        }
    }

    public final synchronized ct1<T> b() {
        a(1);
        return this.f3488a.poll();
    }
}
