package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class x91 implements q92<v91> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f8327a;

    public x91(w92<mn2> w92Var, w92<dt1> w92Var2, w92<Context> w92Var3) {
        this.f8327a = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        mn2 mn2Var = new mn2();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new v91(mn2Var, dt1Var, ((gt) this.f8327a).b());
    }
}
