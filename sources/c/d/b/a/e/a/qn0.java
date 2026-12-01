package c.d.b.a.e.a;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class qn0 implements q92<Set<la0<tr2>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<tn0> f6918a;

    public qn0(kn0 kn0Var, w92<tn0> w92Var, w92<Executor> w92Var2) {
        this.f6918a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        tn0 tn0VarA = this.f6918a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        Set setA = kn0.a(tn0VarA, dt1Var);
        Objects.requireNonNull(setA, "Cannot return null from a non-@Nullable @Provides method");
        return setA;
    }
}
