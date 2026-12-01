package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class cz1 extends x42<cz1, bz1> implements c62 {
    private static final cz1 zzb;

    static {
        cz1 cz1Var = new cz1();
        zzb = cz1Var;
        x42.t(cz1.class, cz1Var);
    }

    public static cz1 v(x32 x32Var, k42 k42Var) {
        return (cz1) x42.n(zzb, x32Var, k42Var);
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
            return new cz1();
        }
        if (i2 == 4) {
            return new bz1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
