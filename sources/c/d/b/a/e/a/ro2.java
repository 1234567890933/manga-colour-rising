package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ro2 extends x42<ro2, qo2> implements c62 {
    private static final ro2 zzh;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        ro2 ro2Var = new ro2();
        zzh = ro2Var;
        x42.t(ro2.class, ro2Var);
    }

    public static qo2 v() {
        return zzh.o();
    }

    public static /* synthetic */ void x(ro2 ro2Var, boolean z) {
        ro2Var.zzb |= 1;
        ro2Var.zze = z;
    }

    public static /* synthetic */ void y(ro2 ro2Var, boolean z) {
        ro2Var.zzb |= 2;
        ro2Var.zzf = z;
    }

    public static /* synthetic */ void z(ro2 ro2Var, int i) {
        ro2Var.zzb |= 4;
        ro2Var.zzg = i;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ro2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new qo2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
