package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class hy1 extends x42<hy1, gy1> implements c62 {
    private static final hy1 zze;
    private int zzb;

    static {
        hy1 hy1Var = new hy1();
        zze = hy1Var;
        x42.t(hy1.class, hy1Var);
    }

    public static hy1 w() {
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
            return new hy1();
        }
        if (i2 == 4) {
            return new gy1();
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
