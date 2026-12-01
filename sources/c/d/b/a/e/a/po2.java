package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class po2 extends x42<po2, no2> implements c62 {
    private static final po2 zzg;
    private int zzb;
    private boolean zze;
    private int zzf;

    static {
        po2 po2Var = new po2();
        zzg = po2Var;
        x42.t(po2.class, po2Var);
    }

    public static no2 v() {
        return zzg.o();
    }

    public static /* synthetic */ void x(po2 po2Var, boolean z) {
        po2Var.zzb |= 1;
        po2Var.zze = z;
    }

    public static /* synthetic */ void y(po2 po2Var, int i) {
        po2Var.zzb |= 2;
        po2Var.zzf = i;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new po2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new no2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
