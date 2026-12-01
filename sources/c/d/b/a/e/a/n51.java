package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class n51 implements q92<l51> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<al0> f6201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<mg1> f6202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<String> f6203c;

    public n51(w92<dt1> w92Var, w92<al0> w92Var2, w92<mg1> w92Var3, w92<String> w92Var4) {
        this.f6201a = w92Var2;
        this.f6202b = w92Var3;
        this.f6203c = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new l51(dt1Var, this.f6201a.a(), ((i40) this.f6202b).b(), this.f6203c.a());
    }
}
