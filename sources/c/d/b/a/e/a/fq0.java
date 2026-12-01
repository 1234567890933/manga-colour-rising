package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class fq0 implements q92<ct1<String>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ga2> f4621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Context> f4622b;

    public fq0(w92<ga2> w92Var, w92<Context> w92Var2, w92<dt1> w92Var3) {
        this.f4621a = w92Var;
        this.f4622b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        final ga2 ga2VarA = this.f4621a.a();
        final Context contextB = ((kh1) this.f4622b).b();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        ct1 ct1VarD = dt1Var.d(new Callable(ga2VarA, contextB) { // from class: c.d.b.a.e.a.eq0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ga2 f4394a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Context f4395b;

            {
                this.f4394a = ga2VarA;
                this.f4395b = contextB;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                ga2 ga2Var = this.f4394a;
                return ga2Var.f4733b.c(this.f4395b);
            }
        });
        Objects.requireNonNull(ct1VarD, "Cannot return null from a non-@Nullable @Provides method");
        return ct1VarD;
    }
}
