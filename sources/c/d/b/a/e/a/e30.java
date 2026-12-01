package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class e30 implements q92<la0<b80>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<jm0> f4244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ct0> f4245b;

    public e30(w92<jm0> w92Var, w92<Executor> w92Var2, w92<ct0> w92Var3) {
        this.f4244a = w92Var;
        this.f4245b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        jm0 jm0VarA = this.f4244a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return ((Boolean) ct2.j.f.a(w2.Z4)).booleanValue() ? new la0(this.f4245b.a(), dt1Var) : new la0(jm0VarA, dt1Var);
    }
}
