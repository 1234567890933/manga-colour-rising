package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class od0 implements q92<pe0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<oe0> f6453a;

    public od0(ld0 ld0Var, w92<oe0> w92Var) {
        this.f6453a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final pe0 a() {
        oe0 oe0VarA = this.f6453a.a();
        Objects.requireNonNull(oe0VarA, "Cannot return null from a non-@Nullable @Provides method");
        return oe0VarA;
    }
}
