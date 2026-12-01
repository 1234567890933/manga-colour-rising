package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class pt0 implements q92<la0<ck1>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<bu0> f6753a;

    public pt0(w92<bu0> w92Var, w92<Executor> w92Var2) {
        this.f6753a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        bu0 bu0Var = new bu0(((cu0) this.f6753a).f3981a.a());
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(bu0Var, dt1Var);
    }
}
