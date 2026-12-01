package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class pd0 implements q92<se0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<jd0> f6652a;

    public pd0(ld0 ld0Var, w92<jd0> w92Var) {
        this.f6652a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        jd0 jd0VarA = this.f6652a.a();
        Objects.requireNonNull(jd0VarA, "Cannot return null from a non-@Nullable @Provides method");
        return jd0VarA;
    }
}
