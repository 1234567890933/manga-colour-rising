package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s61 implements q92<q61> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<vf1> f7221a;

    public s61(w92<dt1> w92Var, w92<vf1> w92Var2) {
        this.f7221a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new q61(dt1Var, this.f7221a.a());
    }
}
