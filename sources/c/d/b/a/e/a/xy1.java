package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class xy1 extends x42<xy1, wy1> implements c62 {
    private static final xy1 zze;
    private int zzb;

    static {
        xy1 xy1Var = new xy1();
        zze = xy1Var;
        x42.t(xy1.class, xy1Var);
    }

    public static xy1 w(x32 x32Var, k42 k42Var) {
        return (xy1) x42.n(zze, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new xy1();
        }
        if (i2 == 4) {
            return new wy1();
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final int v() {
        return this.zzb;
    }
}
