package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class kg0 implements q92<se0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<hg0> f5638a;

    public kg0(jg0 jg0Var, w92<hg0> w92Var) {
        this.f5638a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        hg0 hg0VarA = this.f5638a.a();
        Objects.requireNonNull(hg0VarA, "Cannot return null from a non-@Nullable @Provides method");
        return hg0VarA;
    }
}
