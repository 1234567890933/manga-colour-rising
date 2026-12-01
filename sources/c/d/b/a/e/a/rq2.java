package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class rq2 extends x42<rq2, qq2> implements c62 {
    private static final rq2 zzh;
    private int zzb;
    private String zze = "";
    private int zzf;
    private tq2 zzg;

    static {
        rq2 rq2Var = new rq2();
        zzh = rq2Var;
        x42.t(rq2.class, rq2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", jp2.f5462a, "zzg"});
        }
        if (i2 == 3) {
            return new rq2();
        }
        if (i2 == 4) {
            return new qq2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
