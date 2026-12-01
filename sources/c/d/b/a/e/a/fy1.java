package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fy1 extends x42<fy1, ey1> implements c62 {
    private static final fy1 zzf;
    private hy1 zzb;
    private int zze;

    static {
        fy1 fy1Var = new fy1();
        zzf = fy1Var;
        x42.t(fy1.class, fy1Var);
    }

    public static fy1 x(x32 x32Var, k42 k42Var) {
        return (fy1) x42.n(zzf, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new fy1();
        }
        if (i2 == 4) {
            return new ey1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final hy1 v() {
        hy1 hy1Var = this.zzb;
        return hy1Var == null ? hy1.w() : hy1Var;
    }

    public final int w() {
        return this.zze;
    }
}
