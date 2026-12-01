package c.d.b.a.e.a;

import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class tb0 implements q92<Set<la0<r40>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lb0 f7446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<r30> f7447b;

    public tb0(lb0 lb0Var, w92<r30> w92Var) {
        this.f7446a = lb0Var;
        this.f7447b = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Set<la0<r40>> setA = this.f7446a.a(this.f7447b.a());
        Objects.requireNonNull(setA, "Cannot return null from a non-@Nullable @Provides method");
        return setA;
    }
}
