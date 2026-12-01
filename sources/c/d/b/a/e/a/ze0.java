package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class ze0 implements q92<la0<b70>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<p21> f8737a;

    public ze0(w92<p21> w92Var, w92<Executor> w92Var2) {
        this.f8737a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        p21 p21VarA = this.f8737a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(p21VarA, dt1Var);
    }
}
