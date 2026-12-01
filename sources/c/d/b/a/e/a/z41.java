package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class z41 extends x42<z41, z31> implements c62 {
    private static final z41 zzi;
    private int zzb;
    private x32 zze;
    private x32 zzf;
    private x32 zzg;
    private x32 zzh;

    static {
        z41 z41Var = new z41();
        zzi = z41Var;
        x42.t(z41.class, z41Var);
    }

    public z41() {
        x32 x32Var = x32.f8300c;
        this.zze = x32Var;
        this.zzf = x32Var;
        this.zzg = x32Var;
        this.zzh = x32Var;
    }

    public static z31 A() {
        return zzi.o();
    }

    public static /* synthetic */ void C(z41 z41Var, x32 x32Var) {
        z41Var.zzb |= 1;
        z41Var.zze = x32Var;
    }

    public static /* synthetic */ void D(z41 z41Var, x32 x32Var) {
        z41Var.zzb |= 2;
        z41Var.zzf = x32Var;
    }

    public static /* synthetic */ void F(z41 z41Var, x32 x32Var) {
        z41Var.zzb |= 4;
        z41Var.zzg = x32Var;
    }

    public static /* synthetic */ void G(z41 z41Var, x32 x32Var) {
        z41Var.zzb |= 8;
        z41Var.zzh = x32Var;
    }

    public static z41 z(byte[] bArr, k42 k42Var) throws j52 {
        x42 x42VarM = x42.m(zzi, bArr, 0, bArr.length, k42Var);
        x42.i(x42VarM);
        return (z41) x42VarM;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new z41();
        }
        xk0 xk0Var = null;
        if (i2 == 4) {
            return new z31(xk0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }

    public final x32 v() {
        return this.zze;
    }

    public final x32 w() {
        return this.zzf;
    }

    public final x32 x() {
        return this.zzg;
    }

    public final x32 y() {
        return this.zzh;
    }
}
