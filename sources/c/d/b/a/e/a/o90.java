package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o90 implements q92<uy0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s80 f6429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w92<c.d.b.a.b.k.b> f6430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w92<vy0> f6431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w92<mv0> f6432d;

    public o90(s80 s80Var, w92<c.d.b.a.b.k.b> w92Var, w92<vy0> w92Var2, w92<mv0> w92Var3) {
        this.f6429a = s80Var;
        this.f6430b = w92Var;
        this.f6431c = w92Var2;
        this.f6432d = w92Var3;
    }

    @Override // c.d.b.a.e.a.w92
    public final Object a() {
        s80 s80Var = this.f6429a;
        c.d.b.a.b.k.b bVarA = this.f6430b.a();
        vy0 vy0VarA = ((xy0) this.f6431c).a();
        mv0 mv0VarA = this.f6432d.a();
        if (s80Var.p == null) {
            s80Var.p = new uy0(bVarA, vy0VarA, mv0VarA);
        }
        uy0 uy0Var = s80Var.p;
        Objects.requireNonNull(uy0Var, "Cannot return null from a non-@Nullable @Provides method");
        return uy0Var;
    }
}
