package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wx1 extends x42<wx1, vx1> implements c62 {
    private static final wx1 zzg;
    private int zzb;
    private ay1 zze;
    private x32 zzf = x32.f8300c;

    static {
        wx1 wx1Var = new wx1();
        zzg = wx1Var;
        x42.t(wx1.class, wx1Var);
    }

    public static wx1 A() {
        return zzg;
    }

    public static /* synthetic */ void D(wx1 wx1Var, ay1 ay1Var) {
        ay1Var.getClass();
        wx1Var.zze = ay1Var;
    }

    public static wx1 y(x32 x32Var, k42 k42Var) {
        return (wx1) x42.n(zzg, x32Var, k42Var);
    }

    public static vx1 z() {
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
            return new wx1();
        }
        ux1 ux1Var = null;
        if (i2 == 4) {
            return new vx1(ux1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int v() {
        return this.zzb;
    }

    public final ay1 w() {
        ay1 ay1Var = this.zze;
        return ay1Var == null ? ay1.w() : ay1Var;
    }

    public final x32 x() {
        return this.zzf;
    }
}
