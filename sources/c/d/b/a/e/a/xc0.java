package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class xc0 extends x42<xc0, yb0> implements c62 {
    private static final xc0 zzg;
    private int zzb;
    private ve0 zze;
    private wj0 zzf;

    static {
        xc0 xc0Var = new xc0();
        zzg = xc0Var;
        x42.t(xc0.class, xc0Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new xc0();
        }
        if (i2 == 4) {
            return new yb0();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
