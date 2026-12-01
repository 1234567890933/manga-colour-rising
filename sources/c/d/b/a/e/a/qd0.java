package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qd0 implements q92<ej0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ld0 f6851a;

    public qd0(ld0 ld0Var) {
        this.f6851a = ld0Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        ej0 ej0Var = this.f6851a.f5820b;
        Objects.requireNonNull(ej0Var, "Cannot return null from a non-@Nullable @Provides method");
        return ej0Var;
    }

    public final ej0 b() {
        ej0 ej0Var = this.f6851a.f5820b;
        Objects.requireNonNull(ej0Var, "Cannot return null from a non-@Nullable @Provides method");
        return ej0Var;
    }
}
