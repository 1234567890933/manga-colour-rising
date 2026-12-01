package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class hr2 extends x42<hr2, gr2> implements c62 {
    private static final hr2 zzj;
    private int zzb;
    private int zze = 1000;
    private dr2 zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        hr2 hr2Var = new hr2();
        zzj = hr2Var;
        x42.t(hr2.class, hr2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzb", "zze", jp2.f5462a, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new hr2();
        }
        if (i2 == 4) {
            return new gr2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
