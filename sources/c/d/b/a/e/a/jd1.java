package c.d.b.a.e.a;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class jd1 implements tp1<xh, kd1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ld1 f5376a;

    public jd1(ld1 ld1Var) {
        this.f5376a = ld1Var;
    }

    @Override // c.d.b.a.e.a.tp1
    @NullableDecl
    public final kd1 a(@NullableDecl xh xhVar) {
        xh xhVar2 = xhVar;
        ld1 ld1Var = this.f5376a;
        kd1 kd1Var = new kd1(xhVar2, new ci1(xhVar2.k));
        ld1Var.f5825e = kd1Var;
        return kd1Var;
    }
}
