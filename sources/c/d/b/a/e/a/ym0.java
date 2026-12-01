package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ym0 implements q92<xm0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<cn0> f8583a;

    public ym0(w92<cn0> w92Var, w92<Executor> w92Var2) {
        this.f8583a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        cn0 cn0VarA = this.f8583a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new xm0(cn0VarA, dt1Var);
    }
}
