package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class qm0 implements q92<la0<ck1>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<an0> f6914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<lt0> f6915b;

    public qm0(w92<an0> w92Var, w92<Executor> w92Var2, w92<lt0> w92Var3) {
        this.f6914a = w92Var;
        this.f6915b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        an0 an0VarA = this.f6914a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return ((Boolean) ct2.j.f.a(w2.Z4)).booleanValue() ? new la0(this.f6915b.a(), dt1Var) : new la0(an0VarA, dt1Var);
    }
}
