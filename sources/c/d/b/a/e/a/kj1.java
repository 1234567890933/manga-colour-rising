package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class kj1 extends x42<kj1, li1> implements c62 {
    private static final kj1 zzi;
    private int zzb;
    private f52<x32> zze = k62.f5567e;
    private x32 zzf = x32.f8300c;
    private int zzg = 1;
    private int zzh = 1;

    static {
        kj1 kj1Var = new kj1();
        zzi = kj1Var;
        x42.t(kj1.class, kj1Var);
    }

    public static li1 v() {
        return zzi.o();
    }

    public static /* synthetic */ void x(kj1 kj1Var, x32 x32Var) {
        f52<x32> f52Var = kj1Var.zze;
        if (!f52Var.zza()) {
            kj1Var.zze = x42.l(f52Var);
        }
        kj1Var.zze.add(x32Var);
    }

    public static /* synthetic */ void y(kj1 kj1Var, x32 x32Var) {
        kj1Var.zzb |= 1;
        kj1Var.zzf = x32Var;
    }

    public static void z(kj1 kj1Var, a81 a81Var) {
        kj1Var.zzh = a81Var.f3433b;
        kj1Var.zzb |= 4;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003ဌ\u0001\u0004ဌ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", wc1.f8125a, "zzh", z61.f8694a});
        }
        if (i2 == 3) {
            return new kj1();
        }
        xk0 xk0Var = null;
        if (i2 == 4) {
            return new li1(xk0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
