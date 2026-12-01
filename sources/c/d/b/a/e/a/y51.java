package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y51 implements q92<w51> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f8502a;

    public y51(w92<Context> w92Var, w92<dt1> w92Var2) {
        this.f8502a = w92Var;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context contextA = this.f8502a.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new w51(contextA, dt1Var);
    }
}
