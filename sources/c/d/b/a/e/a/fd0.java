package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class fd0 implements q92<a10<yy>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w92<ct> f4527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<c40> f4528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<s80> f4529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<uc0> f4530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w92<e70> f4531e;

    public fd0(w92<ct> w92Var, w92<c40> w92Var2, w92<s80> w92Var3, w92<uc0> w92Var4, w92<e70> w92Var5) {
        this.f4527a = w92Var;
        this.f4528b = w92Var2;
        this.f4529c = w92Var3;
        this.f4530d = w92Var4;
        this.f4531e = w92Var5;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        ct ctVarA = this.f4527a.a();
        c40 c40VarB = ((j40) this.f4528b).b();
        s80 s80Var = ((k90) this.f4529c).f5578a;
        uc0 uc0Var = ((wc0) this.f4530d).f8124a;
        e70 e70VarA = ((xy) this.f4531e).a();
        mu muVarL = ctVarA.l();
        muVarL.f6144b = new d40(c40VarB);
        muVarL.f6143a = s80Var;
        muVarL.f = uc0Var;
        muVarL.f6145c = new v01(null);
        muVarL.f6146d = new q00(e70VarA);
        muVarL.f6147e = new vy(null);
        z00<yy> z00VarA = ((pu) muVarL.d()).y1.a();
        Objects.requireNonNull(z00VarA, "Cannot return null from a non-@Nullable @Provides method");
        return z00VarA;
    }
}
