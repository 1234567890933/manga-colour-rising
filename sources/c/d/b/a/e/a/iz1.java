package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class iz1 extends x42<iz1, hz1> implements c62 {
    private static final iz1 zze;
    private kz1 zzb;

    static {
        iz1 iz1Var = new iz1();
        zze = iz1Var;
        x42.t(iz1.class, iz1Var);
    }

    public static iz1 w(x32 x32Var, k42 k42Var) {
        return (iz1) x42.n(zze, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new iz1();
        }
        if (i2 == 4) {
            return new hz1();
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final kz1 v() {
        kz1 kz1Var = this.zzb;
        return kz1Var == null ? kz1.y() : kz1Var;
    }
}
