package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class w60 extends x42<w60, w50> implements c62 {
    private static final w60 zzg;
    private int zzb;
    private String zze = "";
    private String zzf = "";

    static {
        w60 w60Var = new w60();
        zzg = w60Var;
        x42.t(w60.class, w60Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new w60();
        }
        if (i2 == 4) {
            return new w50();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
