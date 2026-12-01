package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class e82 extends x42<e82, d82> implements c62 {
    private static final e82 zzf;
    private int zzb;
    private String zze = "";

    static {
        e82 e82Var = new e82();
        zzf = e82Var;
        x42.t(e82.class, e82Var);
    }

    public static d82 v() {
        return zzf.o();
    }

    public static /* synthetic */ void x(e82 e82Var, String str) {
        e82Var.zzb |= 1;
        e82Var.zze = str;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new e82();
        }
        y72 y72Var = null;
        if (i2 == 4) {
            return new d82(y72Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
