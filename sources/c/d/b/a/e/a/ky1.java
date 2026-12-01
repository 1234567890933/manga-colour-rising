package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ky1 extends x42<ky1, jy1> implements c62 {
    private static final ky1 zzf;
    private int zzb;
    private x32 zze = x32.f8300c;

    static {
        ky1 ky1Var = new ky1();
        zzf = ky1Var;
        x42.t(ky1.class, ky1Var);
    }

    public static ky1 x(x32 x32Var, k42 k42Var) {
        return (ky1) x42.n(zzf, x32Var, k42Var);
    }

    public static jy1 y() {
        return zzf.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new ky1();
        }
        iy1 iy1Var = null;
        if (i2 == 4) {
            return new jy1(iy1Var);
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
