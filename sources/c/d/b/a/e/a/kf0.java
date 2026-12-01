package c.d.b.a.e.a;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class kf0 implements q92<jf0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<c.d.b.a.a.v.b.v0> f5624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<mg1> f5625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<pe0> f5626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<ke0> f5627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<uf0> f5628e;
    public final w92<cg0> f;
    public final w92<Executor> g;
    public final w92<Executor> h;
    public final w92<he0> i;

    public kf0(w92<c.d.b.a.a.v.b.v0> w92Var, w92<mg1> w92Var2, w92<pe0> w92Var3, w92<ke0> w92Var4, w92<uf0> w92Var5, w92<cg0> w92Var6, w92<Executor> w92Var7, w92<Executor> w92Var8, w92<he0> w92Var9) {
        this.f5624a = w92Var;
        this.f5625b = w92Var2;
        this.f5626c = w92Var3;
        this.f5627d = w92Var4;
        this.f5628e = w92Var5;
        this.f = w92Var6;
        this.g = w92Var7;
        this.h = w92Var8;
        this.i = w92Var9;
    }

    @Override // c.d.b.a.e.a.w92
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final jf0 a() {
        c.d.b.a.a.v.b.v0 v0VarA = ((jh1) this.f5624a).a();
        mg1 mg1VarB = ((i40) this.f5625b).b();
        pe0 pe0VarA = this.f5626c.a();
        ke0 ke0VarB = ((cf0) this.f5627d).b();
        uf0 uf0VarA = this.f5628e.a();
        cg0 cg0VarA = this.f.a();
        Executor executorA = this.g.a();
        dt1 dt1Var = zm.f8791a;
        Objects.requireNonNull(dt1Var, "Cannot return null from a non-@Nullable @Provides method");
        return new jf0(v0VarA, mg1VarB, pe0VarA, ke0VarB, uf0VarA, cg0VarA, executorA, dt1Var, this.i.a());
    }
}
