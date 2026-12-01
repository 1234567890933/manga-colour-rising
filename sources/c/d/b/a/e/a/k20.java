package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class k20 implements q92<la0<sa0>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<sa0> f5525a;

    public k20(w92<sa0> w92Var, w92<Executor> w92Var2) {
        this.f5525a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        sa0 sa0VarA = this.f5525a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(sa0VarA, dt1Var);
    }
}
