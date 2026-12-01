package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rx1 extends x42<rx1, px1> implements c62 {
    private static final rx1 zzg;
    private int zzb;
    private wx1 zze;
    private xz1 zzf;

    static {
        rx1 rx1Var = new rx1();
        zzg = rx1Var;
        x42.t(rx1.class, rx1Var);
    }

    public static /* synthetic */ void C(rx1 rx1Var, wx1 wx1Var) {
        wx1Var.getClass();
        rx1Var.zze = wx1Var;
    }

    public static /* synthetic */ void D(rx1 rx1Var, xz1 xz1Var) {
        xz1Var.getClass();
        rx1Var.zzf = xz1Var;
    }

    public static rx1 y(x32 x32Var, k42 k42Var) {
        return (rx1) x42.n(zzg, x32Var, k42Var);
    }

    public static px1 z() {
        return zzg.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new rx1();
        }
        ox1 ox1Var = null;
        if (i2 == 4) {
            return new px1(ox1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int v() {
        return this.zzb;
    }

    public final wx1 w() {
        wx1 wx1Var = this.zze;
        return wx1Var == null ? wx1.A() : wx1Var;
    }

    public final xz1 x() {
        xz1 xz1Var = this.zzf;
        return xz1Var == null ? xz1.A() : xz1Var;
    }
}
