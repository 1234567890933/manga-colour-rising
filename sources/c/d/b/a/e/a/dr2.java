package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class dr2 extends x42<dr2, ar2> implements c62 {
    private static final dr2 zzf;
    private int zzb;
    private int zze;

    static {
        dr2 dr2Var = new dr2();
        zzf = dr2Var;
        x42.t(dr2.class, dr2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"zzb", "zze", br2.f3783a});
        }
        if (i2 == 3) {
            return new dr2();
        }
        if (i2 == 4) {
            return new ar2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
