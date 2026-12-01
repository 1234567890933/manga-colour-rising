package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class vf0 implements q92<uf0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<hk0> f7913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<ej0> f7914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<ux> f7915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<se0> f7916d;

    public vf0(w92<hk0> w92Var, w92<ej0> w92Var2, w92<ux> w92Var3, w92<se0> w92Var4) {
        this.f7913a = w92Var;
        this.f7914b = w92Var2;
        this.f7915c = w92Var3;
        this.f7916d = w92Var4;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        hk0 hk0VarA = this.f7913a.a();
        ej0 ej0VarB = ((qd0) this.f7914b).b();
        ux uxVarA = this.f7915c.a();
        jd0 jd0VarA = ((pd0) this.f7916d).f6652a.a();
        Objects.requireNonNull(jd0VarA, "Cannot return null from a non-@Nullable @Provides method");
        return new uf0(hk0VarA, ej0VarB, uxVarA, jd0VarA);
    }
}
