package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class p20 implements q92<la0<e60>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<zw> f6596a;

    public p20(w92<zw> w92Var, w92<Executor> w92Var2) {
        this.f6596a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        zw zwVarA = this.f6596a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(zwVarA, dt1Var);
    }
}
