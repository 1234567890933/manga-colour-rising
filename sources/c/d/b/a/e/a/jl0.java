package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class jl0 implements q92<la0<j70>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<tl0> f5436a;

    public jl0(w92<tl0> w92Var, w92<Executor> w92Var2) {
        this.f5436a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        tl0 tl0VarA = this.f5436a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(tl0VarA, dt1Var);
    }
}
