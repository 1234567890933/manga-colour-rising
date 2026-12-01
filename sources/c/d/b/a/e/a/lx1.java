package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class lx1 extends x42<lx1, kx1> implements c62 {
    private static final lx1 zzf;
    private int zzb;
    private nx1 zze;

    static {
        lx1 lx1Var = new lx1();
        zzf = lx1Var;
        x42.t(lx1.class, lx1Var);
    }

    public static lx1 x(x32 x32Var, k42 k42Var) {
        return (lx1) x42.n(zzf, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new lx1();
        }
        if (i2 == 4) {
            return new kx1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }

    public final nx1 w() {
        nx1 nx1Var = this.zze;
        return nx1Var == null ? nx1.w() : nx1Var;
    }
}
