package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class xz1 extends x42<xz1, wz1> implements c62 {
    private static final xz1 zzg;
    private int zzb;
    private c02 zze;
    private x32 zzf = x32.f8300c;

    static {
        xz1 xz1Var = new xz1();
        zzg = xz1Var;
        x42.t(xz1.class, xz1Var);
    }

    public static xz1 A() {
        return zzg;
    }

    public static /* synthetic */ void D(xz1 xz1Var, c02 c02Var) {
        c02Var.getClass();
        xz1Var.zze = c02Var;
    }

    public static xz1 y(x32 x32Var, k42 k42Var) {
        return (xz1) x42.n(zzg, x32Var, k42Var);
    }

    public static wz1 z() {
        return zzg.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new xz1();
        }
        vz1 vz1Var = null;
        if (i2 == 4) {
            return new wz1(vz1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int v() {
        return this.zzb;
    }

    public final c02 w() {
        c02 c02Var = this.zze;
        return c02Var == null ? c02.x() : c02Var;
    }

    public final x32 x() {
        return this.zzf;
    }
}
