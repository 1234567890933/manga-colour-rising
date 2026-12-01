package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class tf1 extends x42<tf1, ue1> implements c62 {
    private static final tf1 zzh;
    private int zzb;
    private long zze;
    private String zzf = "";
    private x32 zzg = x32.f8300c;

    static {
        tf1 tf1Var = new tf1();
        zzh = tf1Var;
        x42.t(tf1.class, tf1Var);
    }

    public static tf1 x() {
        return zzh;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new tf1();
        }
        if (i2 == 4) {
            return new ue1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final boolean v() {
        return (this.zzb & 1) != 0;
    }

    public final long w() {
        return this.zze;
    }
}
