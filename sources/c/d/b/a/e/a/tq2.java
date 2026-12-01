package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class tq2 extends x42<tq2, sq2> implements c62 {
    private static final tq2 zzg;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        tq2 tq2Var = new tq2();
        zzg = tq2Var;
        x42.t(tq2.class, tq2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new tq2();
        }
        if (i2 == 4) {
            return new sq2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
