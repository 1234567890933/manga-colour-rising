package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wo2 extends x42<wo2, vo2> implements c62 {
    private static final wo2 zzg;
    private int zzb;
    private int zze;
    private pq2 zzf;

    static {
        wo2 wo2Var = new wo2();
        zzg = wo2Var;
        x42.t(wo2.class, wo2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", to2.f7548a, "zzf"});
        }
        if (i2 == 3) {
            return new wo2();
        }
        if (i2 == 4) {
            return new vo2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
