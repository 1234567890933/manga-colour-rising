package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class g82 extends x42<g82, f82> implements c62 {
    private static final g82 zzh;
    private int zzb;
    private x32 zze;
    private x32 zzf;
    private byte zzg = 2;

    static {
        g82 g82Var = new g82();
        zzh = g82Var;
        x42.t(g82.class, g82Var);
    }

    public g82() {
        x32 x32Var = x32.f8300c;
        this.zze = x32Var;
        this.zzf = x32Var;
    }

    public static f82 v() {
        return zzh.o();
    }

    public static /* synthetic */ void x(g82 g82Var, x32 x32Var) {
        g82Var.zzb |= 1;
        g82Var.zze = x32Var;
    }

    public static /* synthetic */ void y(g82 g82Var, x32 x32Var) {
        g82Var.zzb |= 2;
        g82Var.zzf = x32Var;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new g82();
        }
        y72 y72Var = null;
        if (i2 == 4) {
            return new f82(y72Var);
        }
        if (i2 == 5) {
            return zzh;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
