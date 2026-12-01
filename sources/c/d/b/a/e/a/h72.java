package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h72 extends f72<g72, g72> {
    @Override // c.d.b.a.e.a.f72
    public final boolean a(b42 b42Var) {
        return false;
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void b(g72 g72Var, int i, long j) {
        g72Var.c(i << 3, Long.valueOf(j));
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void c(g72 g72Var, int i, int i2) {
        g72Var.c((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void d(g72 g72Var, int i, long j) {
        g72Var.c((i << 3) | 1, Long.valueOf(j));
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void e(g72 g72Var, int i, x32 x32Var) {
        g72Var.c((i << 3) | 2, x32Var);
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void f(g72 g72Var, int i, g72 g72Var2) {
        g72Var.c((i << 3) | 3, g72Var2);
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ g72 g() {
        return g72.a();
    }

    @Override // c.d.b.a.e.a.f72
    public final g72 h(g72 g72Var) {
        g72Var.f4722e = false;
        return g72Var;
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void i(Object obj, g72 g72Var) {
        ((x42) obj).zzc = g72Var;
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ g72 j(Object obj) {
        return ((x42) obj).zzc;
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ g72 k(Object obj) {
        x42 x42Var = (x42) obj;
        g72 g72Var = x42Var.zzc;
        if (g72Var != g72.f) {
            return g72Var;
        }
        g72 g72VarA = g72.a();
        x42Var.zzc = g72VarA;
        return g72VarA;
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void l(Object obj, g72 g72Var) {
        ((x42) obj).zzc = g72Var;
    }

    @Override // c.d.b.a.e.a.f72
    public final void m(Object obj) {
        ((x42) obj).zzc.f4722e = false;
    }

    @Override // c.d.b.a.e.a.f72
    public final g72 o(g72 g72Var, g72 g72Var2) {
        g72 g72Var3 = g72Var2;
        if (g72Var3.equals(g72.f)) {
            return g72Var;
        }
        g72 g72Var4 = g72Var;
        int i = g72Var4.f4718a + g72Var3.f4718a;
        int[] iArrCopyOf = Arrays.copyOf(g72Var4.f4719b, i);
        System.arraycopy(g72Var3.f4719b, 0, iArrCopyOf, g72Var4.f4718a, g72Var3.f4718a);
        Object[] objArrCopyOf = Arrays.copyOf(g72Var4.f4720c, i);
        System.arraycopy(g72Var3.f4720c, 0, objArrCopyOf, g72Var4.f4718a, g72Var3.f4718a);
        return new g72(i, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // c.d.b.a.e.a.f72
    public final int p(g72 g72Var) {
        g72 g72Var2 = g72Var;
        int i = g72Var2.f4721d;
        if (i != -1) {
            return i;
        }
        int iU = 0;
        for (int i2 = 0; i2 < g72Var2.f4718a; i2++) {
            int i3 = g72Var2.f4719b[i2];
            x32 x32Var = (x32) g72Var2.f4720c[i2];
            int iU2 = f42.u(8);
            int iU3 = f42.u(16);
            int iU4 = f42.u(i3 >>> 3);
            int iU5 = f42.u(24);
            int iM = x32Var.m();
            iU += f42.u(iM) + iM + iU5 + iU3 + iU4 + iU2 + iU2;
        }
        g72Var2.f4721d = iU;
        return iU;
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ int q(g72 g72Var) {
        return g72Var.b();
    }

    @Override // c.d.b.a.e.a.f72
    public final /* bridge */ /* synthetic */ void r(g72 g72Var, g42 g42Var) {
        g72Var.d(g42Var);
    }
}
