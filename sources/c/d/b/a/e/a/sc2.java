package c.d.b.a.e.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class sc2 extends x42<sc2, rc2> implements c62 {
    private static final sc2 zzj;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private long zzh;
    private long zzi;

    static {
        sc2 sc2Var = new sc2();
        zzj = sc2Var;
        x42.t(sc2.class, sc2Var);
    }

    public static sc2 A(x32 x32Var) throws j52 {
        sc2 sc2Var = zzj;
        k42 k42VarA = k42.a();
        try {
            a42 a42VarZ = x32Var.z();
            x42 x42Var = (x42) sc2Var.u(4, null, null);
            try {
                try {
                    r62 r62VarA = j62.f5332c.a(x42Var.getClass());
                    b42 b42Var = a42VarZ.f3415b;
                    if (b42Var == null) {
                        b42Var = new b42(a42VarZ);
                    }
                    r62VarA.i(x42Var, b42Var, k42VarA);
                    r62VarA.h(x42Var);
                    try {
                        a42VarZ.g(0);
                        x42.i(x42Var);
                        x42.i(x42Var);
                        return (sc2) x42Var;
                    } catch (j52 e2) {
                        throw e2;
                    }
                } catch (IOException e3) {
                    if (e3.getCause() instanceof j52) {
                        throw ((j52) e3.getCause());
                    }
                    throw new j52(e3.getMessage());
                }
            } catch (RuntimeException e4) {
                if (e4.getCause() instanceof j52) {
                    throw ((j52) e4.getCause());
                }
                throw e4;
            }
        } catch (j52 e5) {
            throw e5;
        }
    }

    public static sc2 B(x32 x32Var, k42 k42Var) {
        return (sc2) x42.n(zzj, x32Var, k42Var);
    }

    public static rc2 C() {
        return zzj.o();
    }

    public static sc2 D() {
        return zzj;
    }

    public static /* synthetic */ void G(sc2 sc2Var, String str) {
        str.getClass();
        sc2Var.zzb |= 1;
        sc2Var.zze = str;
    }

    public static /* synthetic */ void H(sc2 sc2Var, String str) {
        str.getClass();
        sc2Var.zzb |= 2;
        sc2Var.zzf = str;
    }

    public static /* synthetic */ void I(sc2 sc2Var, long j) {
        sc2Var.zzb |= 4;
        sc2Var.zzg = j;
    }

    public static /* synthetic */ void J(sc2 sc2Var, long j) {
        sc2Var.zzb |= 8;
        sc2Var.zzh = j;
    }

    public static /* synthetic */ void K(sc2 sc2Var, long j) {
        sc2Var.zzb |= 16;
        sc2Var.zzi = j;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new sc2();
        }
        qc2 qc2Var = null;
        if (i2 == 4) {
            return new rc2(qc2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzj;
    }

    public final String v() {
        return this.zze;
    }

    public final String w() {
        return this.zzf;
    }

    public final long x() {
        return this.zzg;
    }

    public final long y() {
        return this.zzh;
    }

    public final long z() {
        return this.zzi;
    }
}
