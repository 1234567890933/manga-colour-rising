package c.d.b.a.a.z.a;

import c.d.b.a.e.a.dt1;
import c.d.b.a.e.a.q92;
import c.d.b.a.e.a.vq0;
import c.d.b.a.e.a.w92;
import c.d.b.a.e.a.wq0;
import c.d.b.a.e.a.zm;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements q92<a0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Executor> f3205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<vq0> f3206b;

    public b(w92<Executor> w92Var, w92<vq0> w92Var2) {
        this.f3205a = w92Var;
        this.f3206b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new a0(dt1Var, ((wq0) this.f3206b).a());
    }
}
