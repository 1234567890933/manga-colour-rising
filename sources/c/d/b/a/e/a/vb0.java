package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class vb0 implements q92<la0<r40>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<qc0> f7887a;

    public vb0(lb0 lb0Var, w92<qc0> w92Var, w92<Executor> w92Var2) {
        this.f7887a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        qc0 qc0VarA = this.f7887a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(qc0VarA, dt1Var);
    }
}
