package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class pc2 extends x42<pc2, oc2> implements c62 {
    private static final pc2 zzh;
    private int zzb;
    private sc2 zze;
    private x32 zzf;
    private x32 zzg;

    static {
        pc2 pc2Var = new pc2();
        zzh = pc2Var;
        x42.t(pc2.class, pc2Var);
    }

    public pc2() {
        x32 x32Var = x32.f8300c;
        this.zzf = x32Var;
        this.zzg = x32Var;
    }

    public static pc2 y(x32 x32Var, k42 k42Var) {
        return (pc2) x42.n(zzh, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new pc2();
        }
        if (i2 == 4) {
            return new oc2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final sc2 v() {
        sc2 sc2Var = this.zze;
        return sc2Var == null ? sc2.D() : sc2Var;
    }

    public final x32 w() {
        return this.zzf;
    }

    public final x32 x() {
        return this.zzg;
    }
}
