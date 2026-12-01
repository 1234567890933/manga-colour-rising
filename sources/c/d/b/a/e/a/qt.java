package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qt implements q92<ah1<ej0>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<cj0> f6946a;

    public qt(w92<cj0> w92Var, w92<dt1> w92Var2) {
        this.f6946a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        cj0 cj0VarA = this.f6946a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new ah1(cj0VarA, dt1Var);
    }
}
