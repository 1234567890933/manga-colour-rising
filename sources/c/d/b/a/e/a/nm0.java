package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class nm0 implements q92<la0<j70>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<lm0> f6305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<et0> f6306b;

    public nm0(w92<lm0> w92Var, w92<Executor> w92Var2, w92<et0> w92Var3) {
        this.f6305a = w92Var;
        this.f6306b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        lm0 lm0VarA = this.f6305a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return ((Boolean) ct2.j.f.a(w2.Z4)).booleanValue() ? new la0(this.f6306b.a(), dt1Var) : new la0(lm0VarA, dt1Var);
    }
}
