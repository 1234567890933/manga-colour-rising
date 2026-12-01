package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class zz1 extends x42<zz1, yz1> implements c62 {
    private static final zz1 zzg;
    private c02 zzb;
    private int zze;
    private int zzf;

    static {
        zz1 zz1Var = new zz1();
        zzg = zz1Var;
        x42.t(zz1.class, zz1Var);
    }

    public static zz1 x(x32 x32Var, k42 k42Var) {
        return (zz1) x42.n(zzg, x32Var, k42Var);
    }

    public static zz1 y() {
        return zzg;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zz1();
        }
        if (i2 == 4) {
            return new yz1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final c02 v() {
        c02 c02Var = this.zzb;
        return c02Var == null ? c02.x() : c02Var;
    }

    public final int w() {
        return this.zze;
    }
}
