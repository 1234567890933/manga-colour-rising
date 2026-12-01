package c.d.b.a.e.a;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ws1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kq1<ct1<? extends V>> f8234b;

    public /* synthetic */ ws1(boolean z, kq1 kq1Var) {
        this.f8233a = z;
        this.f8234b = kq1Var;
    }

    public final <C> ct1<C> a(Callable<C> callable, Executor executor) {
        return new ms1(this.f8234b, this.f8233a, executor, callable);
    }
}
