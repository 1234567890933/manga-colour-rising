package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class nz1 extends x42<nz1, mz1> implements c62 {
    private static final nz1 zzg;
    private int zzb;
    private qz1 zze;
    private x32 zzf = x32.f8300c;

    static {
        nz1 nz1Var = new nz1();
        zzg = nz1Var;
        x42.t(nz1.class, nz1Var);
    }

    public static /* synthetic */ void C(nz1 nz1Var, qz1 qz1Var) {
        qz1Var.getClass();
        nz1Var.zze = qz1Var;
    }

    public static nz1 y(x32 x32Var, k42 k42Var) {
        return (nz1) x42.n(zzg, x32Var, k42Var);
    }

    public static mz1 z() {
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
            return new nz1();
        }
        lz1 lz1Var = null;
        if (i2 == 4) {
            return new mz1(lz1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final int v() {
        return this.zzb;
    }

    public final qz1 w() {
        qz1 qz1Var = this.zze;
        return qz1Var == null ? qz1.B() : qz1Var;
    }

    public final x32 x() {
        return this.zzf;
    }
}
