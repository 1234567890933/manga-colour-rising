package c.d.b.a.e.a;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class f50 implements q92<d50> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<c50> f4488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<Set<la0<w40>>> f4489b;

    public f50(w92<c50> w92Var, w92<Set<la0<w40>>> w92Var2, w92<Executor> w92Var3) {
        this.f4488a = w92Var;
        this.f4489b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        c50 c50Var = new c50(((u92) ((e50) this.f4488a).f4251a).a());
        Set setA = ((u92) this.f4489b).a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new d50(c50Var, setA, dt1Var);
    }
}
