package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class yo2 extends x42<yo2, xo2> implements c62 {
    private static final yo2 zzh;
    private int zzb;
    private String zze = "";
    private f52<wo2> zzf = k62.f5567e;
    private int zzg;

    static {
        yo2 yo2Var = new yo2();
        zzh = yo2Var;
        x42.t(yo2.class, yo2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဌ\u0001", new Object[]{"zzb", "zze", "zzf", wo2.class, "zzg", jp2.f5462a});
        }
        if (i2 == 3) {
            return new yo2();
        }
        if (i2 == 4) {
            return new xo2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
