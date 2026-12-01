package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i40 implements q92<mg1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d40 f5121a;

    public i40(d40 d40Var) {
        this.f5121a = d40Var;
    }

    public static mg1 c(d40 d40Var) {
        mg1 mg1Var = d40Var.f4031b;
        Objects.requireNonNull(mg1Var, "Cannot return null from a non-@Nullable @Provides method");
        return mg1Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        mg1 mg1Var = this.f5121a.f4031b;
        Objects.requireNonNull(mg1Var, "Cannot return null from a non-@Nullable @Provides method");
        return mg1Var;
    }

    public final mg1 b() {
        mg1 mg1Var = this.f5121a.f4031b;
        Objects.requireNonNull(mg1Var, "Cannot return null from a non-@Nullable @Provides method");
        return mg1Var;
    }
}
