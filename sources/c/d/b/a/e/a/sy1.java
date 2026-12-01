package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sy1 extends x42<sy1, ry1> implements c62 {
    private static final sy1 zzf;
    private int zzb;
    private int zze;

    static {
        sy1 sy1Var = new sy1();
        zzf = sy1Var;
        x42.t(sy1.class, sy1Var);
    }

    public static sy1 w(x32 x32Var, k42 k42Var) {
        return (sy1) x42.n(zzf, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zze", "zzb"});
        }
        if (i2 == 3) {
            return new sy1();
        }
        if (i2 == 4) {
            return new ry1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }
}
