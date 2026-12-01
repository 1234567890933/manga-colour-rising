package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a51 implements q92<x41> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f3417a;

    public a51(w92<dt1> w92Var, w92<Context> w92Var2) {
        this.f3417a = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new x41(dt1Var, ((kh1) this.f3417a).b());
    }
}
