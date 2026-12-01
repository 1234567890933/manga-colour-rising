package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class vy1 extends x42<vy1, uy1> implements c62 {
    private static final vy1 zzf;
    private int zzb;
    private x32 zze = x32.f8300c;

    static {
        vy1 vy1Var = new vy1();
        zzf = vy1Var;
        x42.t(vy1.class, vy1Var);
    }

    public static vy1 x(x32 x32Var, k42 k42Var) {
        return (vy1) x42.n(zzf, x32Var, k42Var);
    }

    public static uy1 y() {
        return zzf.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new vy1();
        }
        ty1 ty1Var = null;
        if (i2 == 4) {
            return new uy1(ty1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }

    public final x32 w() {
        return this.zze;
    }
}
