package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class v31 implements q92<u31> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ct1<String>> f7847a;

    public v31(w92<ct1<String>> w92Var, w92<Executor> w92Var2) {
        this.f7847a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        ct1<String> ct1VarA = this.f7847a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new u31(ct1VarA, dt1Var);
    }
}
