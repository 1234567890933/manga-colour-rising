package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class jr2 extends x42<jr2, ir2> implements c62 {
    private static final jr2 zzh;
    private int zzb;
    private int zze = 1000;
    private dr2 zzf;
    private tq2 zzg;

    static {
        jr2 jr2Var = new jr2();
        zzh = jr2Var;
        x42.t(jr2.class, jr2Var);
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
            return new jr2();
        }
        if (i2 == 4) {
            return new ir2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
