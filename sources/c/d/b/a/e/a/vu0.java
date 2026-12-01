package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vu0 implements q92<uu0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f8033a;

    public vu0(w92<Context> w92Var, w92<dt1> w92Var2) {
        this.f8033a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context contextB = ((gt) this.f8033a).b();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new uu0(contextB, dt1Var);
    }
}
