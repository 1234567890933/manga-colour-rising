package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class xv0 extends x42<xv0, wu0> implements c62 {
    private static final xv0 zzg;
    private int zzb;
    private int zze;
    private long zzf = -1;

    static {
        xv0 xv0Var = new xv0();
        zzg = xv0Var;
        x42.t(xv0.class, xv0Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zze", uq0.f7770a, "zzf"});
        }
        if (i2 == 3) {
            return new xv0();
        }
        if (i2 == 4) {
            return new wu0();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
