package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class mx implements q92<fx> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<cl2> f6160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<jc> f6161b;

    public mx(w92<cl2> w92Var, w92<jc> w92Var2, w92<Executor> w92Var3) {
        this.f6160a = w92Var;
        this.f6161b = w92Var2;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        cl2 cl2VarA = this.f6160a.a();
        jc jcVarA = this.f6161b.a();
        dt1 dt1VarS = wh1.s();
        Objects.requireNonNull(dt1VarS, "Cannot return null from a non-@Nullable @Provides method");
        return new fx(cl2VarA.f3931c, jcVarA, dt1VarS);
    }
}
