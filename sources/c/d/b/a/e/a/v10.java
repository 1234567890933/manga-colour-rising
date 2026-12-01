package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class v10 implements q92<la0<p60>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<z60> f7832a;

    public v10(w92<z60> w92Var, w92<Executor> w92Var2) {
        this.f7832a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        z60 z60VarA = this.f7832a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(z60VarA, dt1Var);
    }
}
