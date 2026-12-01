package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class n12 extends x42<n12, m12> implements c62 {
    private static final n12 zzb;

    static {
        n12 n12Var = new n12();
        zzb = n12Var;
        x42.t(n12.class, n12Var);
    }

    public static n12 v(x32 x32Var, k42 k42Var) {
        return (n12) x42.n(zzb, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzb, "\u0000\u0000", null);
        }
        if (i2 == 3) {
            return new n12();
        }
        if (i2 == 4) {
            return new m12();
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
