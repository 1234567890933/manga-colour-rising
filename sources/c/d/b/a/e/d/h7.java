package c.d.b.a.e.d;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class h7 extends f7<e7, e7> {
    @Override // c.d.b.a.e.d.f7
    public final /* synthetic */ e7 a() {
        return e7.c();
    }

    @Override // c.d.b.a.e.d.f7
    public final /* synthetic */ void b(e7 e7Var, int i, long j) {
        e7Var.a(i << 3, Long.valueOf(j));
    }

    @Override // c.d.b.a.e.d.f7
    public final /* synthetic */ void c(e7 e7Var, x7 x7Var) {
        e7Var.d(x7Var);
    }

    @Override // c.d.b.a.e.d.f7
    public final void d(Object obj, e7 e7Var) {
        ((u4) obj).zzb = e7Var;
    }

    @Override // c.d.b.a.e.d.f7
    public final /* synthetic */ e7 e(Object obj) {
        return ((u4) obj).zzb;
    }

    @Override // c.d.b.a.e.d.f7
    public final void f(e7 e7Var, x7 x7Var) {
        e7 e7Var2 = e7Var;
        Objects.requireNonNull(e7Var2);
        Objects.requireNonNull(x7Var);
        for (int i = 0; i < e7Var2.f8937a; i++) {
            ((g4) x7Var).c(e7Var2.f8938b[i] >>> 3, e7Var2.f8939c[i]);
        }
    }

    @Override // c.d.b.a.e.d.f7
    public final e7 g(e7 e7Var, e7 e7Var2) {
        e7 e7Var3 = e7Var;
        e7 e7Var4 = e7Var2;
        if (e7Var4.equals(e7.f)) {
            return e7Var3;
        }
        int i = e7Var3.f8937a + e7Var4.f8937a;
        int[] iArrCopyOf = Arrays.copyOf(e7Var3.f8938b, i);
        System.arraycopy(e7Var4.f8938b, 0, iArrCopyOf, e7Var3.f8937a, e7Var4.f8937a);
        Object[] objArrCopyOf = Arrays.copyOf(e7Var3.f8939c, i);
        System.arraycopy(e7Var4.f8939c, 0, objArrCopyOf, e7Var3.f8937a, e7Var4.f8937a);
        return new e7(i, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // c.d.b.a.e.d.f7
    public final void h(Object obj) {
        ((u4) obj).zzb.f8941e = false;
    }

    @Override // c.d.b.a.e.d.f7
    public final int i(e7 e7Var) {
        e7 e7Var2 = e7Var;
        int i = e7Var2.f8940d;
        if (i != -1) {
            return i;
        }
        int iW = 0;
        for (int i2 = 0; i2 < e7Var2.f8937a; i2++) {
            int i3 = e7Var2.f8938b[i2] >>> 3;
            iW += e4.w(3, (t3) e7Var2.f8939c[i2]) + e4.M(2, i3) + (e4.L(8) << 1);
        }
        e7Var2.f8940d = iW;
        return iW;
    }

    @Override // c.d.b.a.e.d.f7
    public final /* synthetic */ int j(e7 e7Var) {
        return e7Var.e();
    }
}
