package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class o82 extends x42<o82, l82> implements c62 {
    private static final o82 zzl;
    private int zzb;
    private n82 zze;
    private x32 zzg;
    private x32 zzh;
    private int zzi;
    private x32 zzj;
    private byte zzk = 2;
    private f52<g82> zzf = k62.f5567e;

    static {
        o82 o82Var = new o82();
        zzl = o82Var;
        x42.t(o82.class, o82Var);
    }

    public o82() {
        x32 x32Var = x32.f8300c;
        this.zzg = x32Var;
        this.zzh = x32Var;
        this.zzj = x32Var;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i2 == 2) {
            return new l62(zzl, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003\u0006ည\u0004", new Object[]{"zzb", "zze", "zzf", g82.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new o82();
        }
        if (i2 == 4) {
            return new l82();
        }
        if (i2 == 5) {
            return zzl;
        }
        this.zzk = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
