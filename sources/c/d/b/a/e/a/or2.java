package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class or2 extends x42<or2, nr2> implements c62 {
    private static final or2 zzh;
    private int zzb;
    private int zze = 1000;
    private dr2 zzf;
    private tq2 zzg;

    static {
        or2 or2Var = new or2();
        zzh = or2Var;
        x42.t(or2.class, or2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", jp2.f5462a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new or2();
        }
        if (i2 == 4) {
            return new nr2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
