package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class bq0 implements q92<aq0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<dt1> f3772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<dt1> f3773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<hr0> f3774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<xs0> f3775d;

    public bq0(w92<dt1> w92Var, w92<dt1> w92Var2, w92<hr0> w92Var3, w92<xs0> w92Var4) {
        this.f3772a = w92Var;
        this.f3773b = w92Var2;
        this.f3774c = w92Var3;
        this.f3775d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final aq0 a() {
        dt1 dt1Var = zm.f8792b;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        dt1 dt1Var2 = zm.f8791a;
        Objects.requireNonNull(dt1Var2, "Cannot return null from a non-@Nullable @Provides method");
        return new aq0(dt1Var, dt1Var2, new hr0(((pq0) this.f3774c).f6742a.a()), p92.c(this.f3775d));
    }
}
