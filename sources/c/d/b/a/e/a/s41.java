package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class s41 implements q92<r41> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<am> f7213a;

    public s41(w92<Executor> w92Var, w92<am> w92Var2) {
        this.f7213a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new r41(dt1Var, this.f7213a.a());
    }
}
