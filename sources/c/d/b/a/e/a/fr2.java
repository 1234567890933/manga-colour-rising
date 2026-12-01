package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class fr2 extends x42<fr2, er2> implements c62 {
    private static final fr2 zzi;
    private int zzb;
    private vq2 zze;
    private int zzf = 1000;
    private dr2 zzg;
    private tq2 zzh;

    static {
        fr2 fr2Var = new fr2();
        zzi = fr2Var;
        x42.t(fr2.class, fr2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", jp2.f5462a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new fr2();
        }
        if (i2 == 4) {
            return new er2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
