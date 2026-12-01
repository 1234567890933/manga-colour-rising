package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fz1 extends x42<fz1, ez1> implements c62 {
    private static final fz1 zze;
    private j02 zzb;

    static {
        fz1 fz1Var = new fz1();
        zze = fz1Var;
        x42.t(fz1.class, fz1Var);
    }

    public static fz1 w() {
        return zze;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zze, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002\t", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new fz1();
        }
        if (i2 == 4) {
            return new ez1();
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final j02 v() {
        j02 j02Var = this.zzb;
        return j02Var == null ? j02.x() : j02Var;
    }
}
