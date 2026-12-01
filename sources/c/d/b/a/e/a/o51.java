package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o51 implements q92<j51<d51>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<c51> f6414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<c.d.b.a.b.k.b> f6415b;

    public o51(w92<c51> w92Var, w92<c.d.b.a.b.k.b> w92Var2) {
        this.f6414a = w92Var;
        this.f6415b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        e51 e51Var = (e51) this.f6414a;
        Objects.requireNonNull(e51Var);
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new j51(new c51(dt1Var, ((gt) e51Var.f4253b).b()), 10000L, this.f6415b.a());
    }
}
