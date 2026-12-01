package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class nx1 extends x42<nx1, mx1> implements c62 {
    private static final nx1 zze;
    private int zzb;

    static {
        nx1 nx1Var = new nx1();
        zze = nx1Var;
        x42.t(nx1.class, nx1Var);
    }

    public static nx1 w() {
        return zze;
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
            return new nx1();
        }
        if (i2 == 4) {
            return new mx1();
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
