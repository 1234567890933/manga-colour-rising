package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class l12 extends x42<l12, k12> implements c62 {
    private static final l12 zzf;
    private int zzb;
    private x32 zze = x32.f8300c;

    static {
        l12 l12Var = new l12();
        zzf = l12Var;
        x42.t(l12.class, l12Var);
    }

    public static l12 x(x32 x32Var, k42 k42Var) {
        return (l12) x42.n(zzf, x32Var, k42Var);
    }

    public static k12 y() {
        return zzf.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new l12();
        }
        j12 j12Var = null;
        if (i2 == 4) {
            return new k12(j12Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }

    public final x32 w() {
        return this.zze;
    }
}
