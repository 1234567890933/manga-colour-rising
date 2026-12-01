package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class l20 implements q92<la0<tr2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<zw> f5762a;

    public l20(w92<zw> w92Var, w92<Executor> w92Var2) {
        this.f5762a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        zw zwVarA = this.f5762a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(zwVarA, dt1Var);
    }
}
