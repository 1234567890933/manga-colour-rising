package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rp2 extends x42<rp2, qp2> implements c62 {
    private static final rp2 zzg;
    private int zzb;
    private int zze;
    private b52 zzf = y42.f8499e;

    static {
        rp2 rp2Var = new rp2();
        zzg = rp2Var;
        x42.t(rp2.class, rp2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u0016", new Object[]{"zzb", "zze", jp2.f5462a, "zzf"});
        }
        if (i2 == 3) {
            return new rp2();
        }
        if (i2 == 4) {
            return new qp2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
