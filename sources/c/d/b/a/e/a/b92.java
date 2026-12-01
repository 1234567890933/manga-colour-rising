package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class b92 extends x42<b92, a92> implements c62 {
    private static final b92 zzh;
    private int zzb;
    private String zze = "";
    private long zzf;
    private boolean zzg;

    static {
        b92 b92Var = new b92();
        zzh = b92Var;
        x42.t(b92.class, b92Var);
    }

    public static a92 v() {
        return zzh.o();
    }

    public static /* synthetic */ void x(b92 b92Var, String str) {
        b92Var.zzb |= 1;
        b92Var.zze = str;
    }

    public static /* synthetic */ void y(b92 b92Var, long j) {
        b92Var.zzb |= 2;
        b92Var.zzf = j;
    }

    public static /* synthetic */ void z(b92 b92Var, boolean z) {
        b92Var.zzb |= 4;
        b92Var.zzg = z;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new b92();
        }
        y72 y72Var = null;
        if (i2 == 4) {
            return new a92(y72Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
