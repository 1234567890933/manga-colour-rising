package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o41 implements q92<m41> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<mg1> f6410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f6411b;

    public o41(w92<dt1> w92Var, w92<mg1> w92Var2, w92<tm> w92Var3) {
        this.f6410a = w92Var2;
        this.f6411b = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new m41(dt1Var, ((i40) this.f6410a).b(), ((pt) this.f6411b).b());
    }
}
