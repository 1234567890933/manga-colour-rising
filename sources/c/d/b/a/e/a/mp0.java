package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class mp0 implements q92<la0<e60>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<tp0> f6116a;

    public mp0(w92<tp0> w92Var, w92<Executor> w92Var2) {
        this.f6116a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        tp0 tp0VarA = this.f6116a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(tp0VarA, dt1Var);
    }
}
