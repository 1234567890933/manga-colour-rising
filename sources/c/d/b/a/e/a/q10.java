package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class q10 implements q92<hg1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m10 f6789a;

    public q10(m10 m10Var) {
        this.f6789a = m10Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        hg1 hg1Var = this.f6789a.f5957a;
        Objects.requireNonNull(hg1Var, "Cannot return null from a non-@Nullable @Provides method");
        return hg1Var;
    }

    public final hg1 b() {
        hg1 hg1Var = this.f6789a.f5957a;
        Objects.requireNonNull(hg1Var, "Cannot return null from a non-@Nullable @Provides method");
        return hg1Var;
    }
}
