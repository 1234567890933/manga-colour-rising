package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class a12 extends x42<a12, z02> implements c62 {
    private static final a12 zze;
    private String zzb = "";

    static {
        a12 a12Var = new a12();
        zze = a12Var;
        x42.t(a12.class, a12Var);
    }

    public static a12 w(x32 x32Var, k42 k42Var) {
        return (a12) x42.n(zze, x32Var, k42Var);
    }

    public static a12 x() {
        return zze;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzb"});
        }
        if (i2 == 3) {
            return new a12();
        }
        if (i2 == 4) {
            return new z02();
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }

    public final String v() {
        return this.zzb;
    }
}
