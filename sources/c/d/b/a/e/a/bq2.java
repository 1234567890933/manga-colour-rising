package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class bq2 extends x42<bq2, aq2> implements c62 {
    private static final bq2 zzg;
    private int zzb;
    private int zze;
    private tq2 zzf;

    static {
        bq2 bq2Var = new bq2();
        zzg = bq2Var;
        x42.t(bq2.class, bq2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", jp2.f5462a, "zzf"});
        }
        if (i2 == 3) {
            return new bq2();
        }
        if (i2 == 4) {
            return new aq2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
