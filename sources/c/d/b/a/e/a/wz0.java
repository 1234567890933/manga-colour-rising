package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wz0 extends x42<wz0, wy0> implements c62 {
    private static final wz0 zzk;
    private int zzb;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;

    static {
        wz0 wz0Var = new wz0();
        zzk = wz0Var;
        x42.t(wz0.class, wz0Var);
    }

    public static /* synthetic */ void A(wz0 wz0Var, long j) {
        wz0Var.zzb |= 32;
        wz0Var.zzj = j;
    }

    public static wy0 v() {
        return zzk.o();
    }

    public static /* synthetic */ void x(wz0 wz0Var, long j) {
        wz0Var.zzb |= 4;
        wz0Var.zzg = j;
    }

    public static /* synthetic */ void y(wz0 wz0Var, long j) {
        wz0Var.zzb |= 8;
        wz0Var.zzh = j;
    }

    public static /* synthetic */ void z(wz0 wz0Var, long j) {
        wz0Var.zzb |= 16;
        wz0Var.zzi = j;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new wz0();
        }
        xk0 xk0Var = null;
        if (i2 == 4) {
            return new wy0(xk0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzk;
    }
}
