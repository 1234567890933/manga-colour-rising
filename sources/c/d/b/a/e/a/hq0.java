package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class hq0 implements q92<la0<j70>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<qr0> f5061a;

    public hq0(w92<qr0> w92Var, w92<Executor> w92Var2) {
        this.f5061a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        qr0 qr0VarA = ((rr0) this.f5061a).a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new la0(qr0VarA, dt1Var);
    }
}
