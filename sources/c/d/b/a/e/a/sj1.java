package c.d.b.a.e.a;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class sj1<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct1<?> f7300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<ct1<?>> f7301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ct1<O> f7302e;
    public final /* synthetic */ tj1 f;

    public /* synthetic */ sj1(tj1 tj1Var, Object obj, ct1 ct1Var, List list, ct1 ct1Var2) {
        this(tj1Var, obj, null, ct1Var, list, ct1Var2);
    }

    public sj1(tj1 tj1Var, tj1 tj1Var2, String str, ct1 ct1Var, List<ct1> list, ct1<O> ct1Var2) {
        this.f = tj1Var;
        this.f7298a = tj1Var2;
        this.f7299b = str;
        this.f7300c = ct1Var;
        this.f7301d = list;
        this.f7302e = ct1Var2;
    }

    public final <O2> sj1<O2> a(is1<O, O2> is1Var) {
        return b(is1Var, this.f.f7504a);
    }

    public final <O2> sj1<O2> b(is1<O, O2> is1Var, Executor executor) {
        return new sj1<>(this.f, this.f7298a, this.f7299b, this.f7300c, this.f7301d, hu0.s(this.f7302e, is1Var, executor));
    }

    public final <O2> sj1<O2> c(final ct1<O2> ct1Var) {
        return b(new is1(ct1Var) { // from class: c.d.b.a.e.a.oj1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ct1 f6493a;

            {
                this.f6493a = ct1Var;
            }

            @Override // c.d.b.a.e.a.is1
            public final ct1 a(Object obj) {
                return this.f6493a;
            }
        }, zm.f);
    }

    public final <T extends Throwable> sj1<O> d(Class<T> cls, is1<T, O> is1Var) {
        tj1 tj1Var = this.f;
        return new sj1<>(tj1Var, this.f7298a, this.f7299b, this.f7300c, this.f7301d, hu0.q(this.f7302e, cls, is1Var, tj1Var.f7504a));
    }

    public final sj1<O> e(long j, TimeUnit timeUnit) {
        tj1 tj1Var = this.f;
        return new sj1<>(tj1Var, this.f7298a, this.f7299b, this.f7300c, this.f7301d, hu0.r(this.f7302e, j, timeUnit, tj1Var.f7505b));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final ij1 f() {
        Object obj = this.f7298a;
        String str = this.f7299b;
        if (str == null) {
            Objects.requireNonNull((bk1) this.f);
            str = ((vj1) obj).f7952b;
        }
        final ij1 ij1Var = new ij1(obj, str, this.f7302e);
        this.f.f7506c.s((ij1<E, ?>) ij1Var);
        ct1<?> ct1Var = this.f7300c;
        Runnable runnable = new Runnable(this, ij1Var) { // from class: c.d.b.a.e.a.qj1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final sj1 f6891b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ij1 f6892c;

            {
                this.f6891b = this;
                this.f6892c = ij1Var;
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // java.lang.Runnable
            public final void run() {
                this.f6891b.f.f7506c.x0((ij1<E, ?>) this.f6892c);
            }
        };
        dt1 dt1Var = zm.f;
        ct1Var.d(runnable, dt1Var);
        ij1Var.d(new vs1(ij1Var, new rj1(this, ij1Var)), dt1Var);
        return ij1Var;
    }
}
