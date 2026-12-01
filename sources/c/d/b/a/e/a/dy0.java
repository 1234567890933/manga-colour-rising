package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dy0 implements q92<cy0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<zc0> f4218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<xg0> f4219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ah1<ej0>> f4220c;

    public dy0(w92<zc0> w92Var, w92<dt1> w92Var2, w92<xg0> w92Var3, w92<ah1<ej0>> w92Var4) {
        this.f4218a = w92Var;
        this.f4219b = w92Var3;
        this.f4220c = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        zc0 zc0VarA = this.f4218a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new cy0(zc0VarA, dt1Var, ((yg0) this.f4219b).a(), this.f4220c.a());
    }
}
