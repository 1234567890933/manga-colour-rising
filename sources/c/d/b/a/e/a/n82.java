package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class n82 extends x42<n82, m82> implements c62 {
    private static final n82 zzh;
    private int zzb;
    private int zze;
    private x32 zzf;
    private x32 zzg;

    static {
        n82 n82Var = new n82();
        zzh = n82Var;
        x42.t(n82.class, n82Var);
    }

    public n82() {
        x32 x32Var = x32.f8300c;
        this.zzf = x32Var;
        this.zzg = x32Var;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new n82();
        }
        if (i2 == 4) {
            return new m82();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
