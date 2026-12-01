package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ls1 extends bt1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f5914e;
    public final /* synthetic */ ms1 f;
    public final Callable g;
    public final /* synthetic */ ms1 h;

    public ls1(ms1 ms1Var, Callable callable, Executor executor) {
        this.h = ms1Var;
        this.f = ms1Var;
        Objects.requireNonNull(executor);
        this.f5914e = executor;
        Objects.requireNonNull(callable);
        this.g = callable;
    }

    @Override // c.d.b.a.e.a.bt1
    public final Object a() {
        return this.g.call();
    }

    @Override // c.d.b.a.e.a.bt1
    public final String b() {
        return this.g.toString();
    }

    @Override // c.d.b.a.e.a.bt1
    public final boolean c() {
        return this.f.isDone();
    }

    @Override // c.d.b.a.e.a.bt1
    public final void d(Object obj, Throwable th) {
        ms1 ms1Var = this.f;
        ms1Var.q = null;
        if (th == null) {
            this.h.k(obj);
            return;
        }
        if (th instanceof ExecutionException) {
            ms1Var.l(th.getCause());
        } else if (th instanceof CancellationException) {
            ms1Var.cancel(false);
        } else {
            ms1Var.l(th);
        }
    }
}
