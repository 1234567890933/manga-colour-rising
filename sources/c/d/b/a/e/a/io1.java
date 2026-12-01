package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class io1 extends x42<io1, ho1> implements c62 {
    private static final c52<Integer, go1> zzf = new eo1();
    private static final io1 zzj;
    private int zzb;
    private b52 zze = y42.f8499e;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        io1 io1Var = new io1();
        zzj = io1Var;
        x42.t(io1.class, io1Var);
    }

    public static ho1 v() {
        return zzj.o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x(io1 io1Var, go1 go1Var) {
        go1Var.getClass();
        b52 b52Var = io1Var.zze;
        if (!((i32) b52Var).f5119b) {
            io1Var.zze = x42.k(b52Var);
        }
        ((y42) io1Var.zze).k(go1Var.f4830b);
    }

    public static /* synthetic */ void y(io1 io1Var, String str) {
        str.getClass();
        io1Var.zzb |= 1;
        io1Var.zzg = str;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzj, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001e\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzb", "zze", fo1.f4610a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new io1();
        }
        eo1 eo1Var = null;
        if (i2 == 4) {
            return new ho1(eo1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }
}
