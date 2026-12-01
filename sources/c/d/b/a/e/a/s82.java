package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class s82 extends x42<s82, p82> implements c62 {
    private static final s82 zzh;
    private int zzb;
    private int zze;
    private String zzf = "";
    private x32 zzg = x32.f8300c;

    static {
        s82 s82Var = new s82();
        zzh = s82Var;
        x42.t(s82.class, s82Var);
    }

    public static p82 v() {
        return zzh.o();
    }

    public static void x(s82 s82Var, r82 r82Var) {
        s82Var.zze = r82Var.f7036b;
        s82Var.zzb |= 1;
    }

    public static /* synthetic */ void y(s82 s82Var) {
        s82Var.zzb |= 2;
        s82Var.zzf = "image/png";
    }

    public static /* synthetic */ void z(s82 s82Var, x32 x32Var) {
        x32Var.getClass();
        s82Var.zzb |= 4;
        s82Var.zzg = x32Var;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ည\u0002", new Object[]{"zzb", "zze", q82.f6835a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new s82();
        }
        y72 y72Var = null;
        if (i2 == 4) {
            return new p82(y72Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
