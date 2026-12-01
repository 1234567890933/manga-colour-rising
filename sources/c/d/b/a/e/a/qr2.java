package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class qr2 extends x42<qr2, pr2> implements c62 {
    private static final qr2 zzg;
    private int zzb;
    private int zze = 1000;
    private dr2 zzf;

    static {
        qr2 qr2Var = new qr2();
        zzg = qr2Var;
        x42.t(qr2.class, qr2Var);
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
            return new qr2();
        }
        if (i2 == 4) {
            return new pr2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
