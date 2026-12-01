package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p51 implements q92<j51<t81>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<v81> f6610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<c.d.b.a.b.k.b> f6611b;

    public p51(w92<v81> w92Var, w92<c.d.b.a.b.k.b> w92Var2) {
        this.f6610a = w92Var;
        this.f6611b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        w81 w81Var = (w81) this.f6610a;
        Objects.requireNonNull(w81Var);
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new j51(new v81(dt1Var, ((gt) w81Var.f8109b).b()), y3.f8475a.d().longValue(), this.f6611b.a());
    }
}
