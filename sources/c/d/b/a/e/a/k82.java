package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class k82 extends x42<k82, h82> implements c62 {
    private static final k82 zzk;
    private int zzb;
    private j82 zze;
    private x32 zzg;
    private x32 zzh;
    private int zzi;
    private byte zzj = 2;
    private f52<g82> zzf = k62.f5567e;

    static {
        k82 k82Var = new k82();
        zzk = k82Var;
        x42.t(k82.class, k82Var);
    }

    public k82() {
        x32 x32Var = x32.f8300c;
        this.zzg = x32Var;
        this.zzh = x32Var;
    }

    public static h82 v() {
        return zzk.o();
    }

    public static /* synthetic */ void x(k82 k82Var, g82 g82Var) {
        g82Var.getClass();
        f52<g82> f52Var = k82Var.zzf;
        if (!f52Var.zza()) {
            k82Var.zzf = x42.l(f52Var);
        }
        k82Var.zzf.add(g82Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzj);
        }
        if (i2 == 2) {
            return new l62(zzk, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zzb", "zze", "zzf", g82.class, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new k82();
        }
        y72 y72Var = null;
        if (i2 == 4) {
            return new h82(y72Var);
        }
        if (i2 == 5) {
            return zzk;
        }
        this.zzj = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
