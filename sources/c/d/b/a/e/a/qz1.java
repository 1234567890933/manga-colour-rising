package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class qz1 extends x42<qz1, pz1> implements c62 {
    private static final qz1 zzh;
    private int zzb;
    private kz1 zze;
    private x32 zzf;
    private x32 zzg;

    static {
        qz1 qz1Var = new qz1();
        zzh = qz1Var;
        x42.t(qz1.class, qz1Var);
    }

    public qz1() {
        x32 x32Var = x32.f8300c;
        this.zzf = x32Var;
        this.zzg = x32Var;
    }

    public static pz1 A() {
        return zzh.o();
    }

    public static qz1 B() {
        return zzh;
    }

    public static /* synthetic */ void F(qz1 qz1Var, kz1 kz1Var) {
        kz1Var.getClass();
        qz1Var.zze = kz1Var;
    }

    public static qz1 z(x32 x32Var, k42 k42Var) {
        return (qz1) x42.n(zzh, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n\u0004\n", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new qz1();
        }
        oz1 oz1Var = null;
        if (i2 == 4) {
            return new pz1(oz1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final int v() {
        return this.zzb;
    }

    public final kz1 w() {
        kz1 kz1Var = this.zze;
        return kz1Var == null ? kz1.y() : kz1Var;
    }

    public final x32 x() {
        return this.zzf;
    }

    public final x32 y() {
        return this.zzg;
    }
}
