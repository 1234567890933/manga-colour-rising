package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class jo2 extends x42<jo2, io2> implements c62 {
    private static final jo2 zzh;
    private int zzb;
    private int zze;
    private po2 zzf;
    private ro2 zzg;

    static {
        jo2 jo2Var = new jo2();
        zzh = jo2Var;
        x42.t(jo2.class, jo2Var);
    }

    public static io2 v() {
        return zzh.o();
    }

    public static void x(jo2 jo2Var, mo2 mo2Var) {
        jo2Var.zze = mo2Var.f6110b;
        jo2Var.zzb |= 1;
    }

    public static /* synthetic */ void y(jo2 jo2Var, po2 po2Var) {
        jo2Var.zzf = po2Var;
        jo2Var.zzb |= 2;
    }

    public static /* synthetic */ void z(jo2 jo2Var, ro2 ro2Var) {
        ro2Var.getClass();
        jo2Var.zzg = ro2Var;
        jo2Var.zzb |= 4;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", lo2.f5900a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new jo2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new io2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
