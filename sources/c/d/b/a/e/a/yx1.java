package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class yx1 extends x42<yx1, xx1> implements c62 {
    private static final yx1 zzf;
    private ay1 zzb;
    private int zze;

    static {
        yx1 yx1Var = new yx1();
        zzf = yx1Var;
        x42.t(yx1.class, yx1Var);
    }

    public static yx1 x(x32 x32Var, k42 k42Var) {
        return (yx1) x42.n(zzf, x32Var, k42Var);
    }

    public static yx1 y() {
        return zzf;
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
            return new yx1();
        }
        if (i2 == 4) {
            return new xx1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final ay1 v() {
        ay1 ay1Var = this.zzb;
        return ay1Var == null ? ay1.w() : ay1Var;
    }

    public final int w() {
        return this.zze;
    }
}
