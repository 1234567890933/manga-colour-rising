package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class tx1 extends x42<tx1, sx1> implements c62 {
    private static final tx1 zzf;
    private yx1 zzb;
    private zz1 zze;

    static {
        tx1 tx1Var = new tx1();
        zzf = tx1Var;
        x42.t(tx1.class, tx1Var);
    }

    public static tx1 x(x32 x32Var, k42 k42Var) {
        return (tx1) x42.n(zzf, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new tx1();
        }
        if (i2 == 4) {
            return new sx1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final yx1 v() {
        yx1 yx1Var = this.zzb;
        return yx1Var == null ? yx1.y() : yx1Var;
    }

    public final zz1 w() {
        zz1 zz1Var = this.zze;
        return zz1Var == null ? zz1.y() : zz1Var;
    }
}
