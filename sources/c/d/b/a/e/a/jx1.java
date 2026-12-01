package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class jx1 extends x42<jx1, ix1> implements c62 {
    private static final jx1 zzg;
    private int zzb;
    private x32 zze = x32.f8300c;
    private nx1 zzf;

    static {
        jx1 jx1Var = new jx1();
        zzg = jx1Var;
        x42.t(jx1.class, jx1Var);
    }

    public static /* synthetic */ void D(jx1 jx1Var, nx1 nx1Var) {
        nx1Var.getClass();
        jx1Var.zzf = nx1Var;
    }

    public static jx1 y(x32 x32Var, k42 k42Var) {
        return (jx1) x42.n(zzg, x32Var, k42Var);
    }

    public static ix1 z() {
        return zzg.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new jx1();
        }
        hx1 hx1Var = null;
        if (i2 == 4) {
            return new ix1(hx1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int v() {
        return this.zzb;
    }

    public final x32 w() {
        return this.zze;
    }

    public final nx1 x() {
        nx1 nx1Var = this.zzf;
        return nx1Var == null ? nx1.w() : nx1Var;
    }
}
