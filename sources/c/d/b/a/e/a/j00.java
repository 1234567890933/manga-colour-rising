package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j00 implements q92<u6> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h00 f5291a;

    public j00(h00 h00Var) {
        this.f5291a = h00Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        u6 u6Var = this.f5291a.f4890a;
        Objects.requireNonNull(u6Var, "Cannot return null from a non-@Nullable @Provides method");
        return u6Var;
    }
}
