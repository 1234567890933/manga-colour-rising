package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class nh0 implements q92<mh0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Executor> f6263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<hh0> f6264b;

    public nh0(w92<Executor> w92Var, w92<hh0> w92Var2) {
        this.f6263a = w92Var;
        this.f6264b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new mh0(dt1Var, ((ih0) this.f6264b).a());
    }
}
