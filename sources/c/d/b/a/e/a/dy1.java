package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class dy1 extends x42<dy1, cy1> implements c62 {
    private static final dy1 zzg;
    private int zzb;
    private hy1 zze;
    private x32 zzf = x32.f8300c;

    static {
        dy1 dy1Var = new dy1();
        zzg = dy1Var;
        x42.t(dy1.class, dy1Var);
    }

    public static /* synthetic */ void C(dy1 dy1Var, hy1 hy1Var) {
        hy1Var.getClass();
        dy1Var.zze = hy1Var;
    }

    public static dy1 y(x32 x32Var, k42 k42Var) {
        return (dy1) x42.n(zzg, x32Var, k42Var);
    }

    public static cy1 z() {
        return zzg.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new dy1();
        }
        by1 by1Var = null;
        if (i2 == 4) {
            return new cy1(by1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int v() {
        return this.zzb;
    }

    public final hy1 w() {
        hy1 hy1Var = this.zze;
        return hy1Var == null ? hy1.w() : hy1Var;
    }

    public final x32 x() {
        return this.zzf;
    }
}
