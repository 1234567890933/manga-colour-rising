package c.d.b.a.e.a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class id1 implements tp1<xr0, kd1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ld1 f5160a;

    public id1(ld1 ld1Var) {
        this.f5160a = ld1Var;
    }

    @Override // c.d.b.a.e.a.tp1
    @NullableDecl
    public final kd1 a(@NullableDecl xr0 xr0Var) {
        b.v.c.p1("", xr0Var);
        b.v.c.w0("Failed to get a cache key, reverting to legacy flow.");
        ld1 ld1Var = this.f5160a;
        ld1Var.f5825e = new kd1(null, ld1Var.a());
        return this.f5160a.f5825e;
    }
}
