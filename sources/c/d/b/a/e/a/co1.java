package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class co1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f3949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final pn1 f3950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qn1 f3951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bo1 f3952e;
    public final bo1 f;
    public c.d.b.a.g.f<w01> g;
    public c.d.b.a.g.f<w01> h;

    public co1(Context context, Executor executor, pn1 pn1Var, qn1 qn1Var, zn1 zn1Var, ao1 ao1Var) {
        this.f3948a = context;
        this.f3949b = executor;
        this.f3950c = pn1Var;
        this.f3951d = qn1Var;
        this.f3952e = zn1Var;
        this.f = ao1Var;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final c.d.b.a.g.f<w01> a(Callable<w01> callable) {
        Executor executor = this.f3949b;
        b.v.c.h(executor, "Executor must not be null");
        b.v.c.h(callable, "Callback must not be null");
        c.d.b.a.g.t tVar = new c.d.b.a.g.t();
        executor.execute(new c.d.b.a.g.v(tVar, callable));
        Executor executor2 = this.f3949b;
        c.d.b.a.g.c cVar = new c.d.b.a.g.c(this) { // from class: c.d.b.a.e.a.yn1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final co1 f8587a;

            {
                this.f8587a = this;
            }

            @Override // c.d.b.a.g.c
            public final void a(Exception exc) {
                co1 co1Var = this.f8587a;
                Objects.requireNonNull(co1Var);
                if (exc instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                co1Var.f3950c.c(2025, -1L, exc);
            }
        };
        c.d.b.a.g.q<TResult> qVar = tVar.f9898b;
        int i = c.d.b.a.g.u.f9902a;
        qVar.b(new c.d.b.a.g.n(executor2, cVar));
        tVar.g();
        return tVar;
    }
}
