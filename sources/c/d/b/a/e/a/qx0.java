package c.d.b.a.e.a;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class qx0 implements q92<px0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<Context> f6971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<tm> f6972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<dc0> f6973c;

    public qx0(w92<Context> w92Var, w92<tm> w92Var2, w92<dc0> w92Var3, w92<Executor> w92Var4) {
        this.f6971a = w92Var;
        this.f6972b = w92Var2;
        this.f6973c = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        Context contextA = this.f6971a.a();
        tm tmVarB = ((pt) this.f6972b).b();
        dc0 dc0VarA = this.f6973c.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new px0(contextA, tmVarB, dc0VarA, dt1Var);
    }
}
