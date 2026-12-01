package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ap2 extends x42<ap2, zo2> implements c62 {
    private static final ap2 zzj;
    private int zzb;
    private String zze = "";
    private f52<wo2> zzf = k62.f5567e;
    private int zzg = 1000;
    private int zzh = 1000;
    private int zzi = 1000;

    static {
        ap2 ap2Var = new ap2();
        zzj = ap2Var;
        x42.t(ap2.class, ap2Var);
    }

    public static ap2 v() {
        return zzj;
    }

    public static /* synthetic */ void x(ap2 ap2Var, String str) {
        str.getClass();
        ap2Var.zzb |= 1;
        ap2Var.zze = str;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            a52 a52Var = jp2.f5462a;
            return new l62(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဌ\u0001\u0004ဌ\u0002\u0005ဌ\u0003", new Object[]{"zzb", "zze", "zzf", wo2.class, "zzg", a52Var, "zzh", a52Var, "zzi", a52Var});
        }
        if (i2 == 3) {
            return new ap2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new zo2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
