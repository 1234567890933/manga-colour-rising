package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class nq2 extends x42<nq2, mq2> implements c62 {
    private static final nq2 zzg;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        nq2 nq2Var = new nq2();
        zzg = nq2Var;
        x42.t(nq2.class, nq2Var);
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
            return new nq2();
        }
        if (i2 == 4) {
            return new mq2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }
}
