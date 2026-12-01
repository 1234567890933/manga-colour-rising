package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ep2 extends x42<ep2, dp2> implements c62 {
    private static final ep2 zzm;
    private int zzb;
    private tq2 zzf;
    private int zzg;
    private vq2 zzh;
    private int zzi;
    private String zze = "";
    private int zzj = 1000;
    private int zzk = 1000;
    private int zzl = 1000;

    static {
        ep2 ep2Var = new ep2();
        zzm = ep2Var;
        x42.t(ep2.class, ep2Var);
    }

    public static ep2 v() {
        return zzm;
    }

    public static /* synthetic */ void x(ep2 ep2Var, String str) {
        ep2Var.zzb |= 1;
        ep2Var.zze = str;
    }

    public static /* synthetic */ void y(ep2 ep2Var, vq2 vq2Var) {
        vq2Var.getClass();
        ep2Var.zzh = vq2Var;
        ep2Var.zzb |= 8;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            a52 a52Var = jp2.f5462a;
            return new l62(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006ဌ\u0005\u0007ဌ\u0006\bဌ\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", a52Var, "zzk", a52Var, "zzl", a52Var});
        }
        if (i2 == 3) {
            return new ep2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new dp2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzm;
    }
}
