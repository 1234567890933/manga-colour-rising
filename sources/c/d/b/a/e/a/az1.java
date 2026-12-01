package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class az1 extends x42<az1, zy1> implements c62 {
    private static final az1 zzf;
    private int zzb;
    private x32 zze = x32.f8300c;

    static {
        az1 az1Var = new az1();
        zzf = az1Var;
        x42.t(az1.class, az1Var);
    }

    public static az1 x(x32 x32Var, k42 k42Var) {
        return (az1) x42.n(zzf, x32Var, k42Var);
    }

    public static zy1 y() {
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
            return new az1();
        }
        yy1 yy1Var = null;
        if (i2 == 4) {
            return new zy1(yy1Var);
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
