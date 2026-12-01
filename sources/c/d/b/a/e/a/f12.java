package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class f12 extends x42<f12, e12> implements c62 {
    private static final f12 zzf;
    private String zzb = "";
    private j02 zze;

    static {
        f12 f12Var = new f12();
        zzf = f12Var;
        x42.t(f12.class, f12Var);
    }

    public static f12 x(x32 x32Var, k42 k42Var) {
        return (f12) x42.n(zzf, x32Var, k42Var);
    }

    public static f12 y() {
        return zzf;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new f12();
        }
        if (i2 == 4) {
            return new e12();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final String v() {
        return this.zzb;
    }

    public final j02 w() {
        j02 j02Var = this.zze;
        return j02Var == null ? j02.x() : j02Var;
    }
}
