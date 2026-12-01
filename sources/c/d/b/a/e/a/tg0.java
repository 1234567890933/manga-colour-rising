package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class tg0 implements q92<sg0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<c.d.b.a.a.v.b.d0> f7480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<c.d.b.a.b.k.b> f7481b;

    public tg0(w92<c.d.b.a.a.v.b.d0> w92Var, w92<c.d.b.a.b.k.b> w92Var2, w92<Executor> w92Var3) {
        this.f7480a = w92Var;
        this.f7481b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        c.d.b.a.a.v.b.d0 d0VarA = this.f7480a.a();
        c.d.b.a.b.k.b bVarA = this.f7481b.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new sg0(d0VarA, bVarA, dt1Var);
    }
}
