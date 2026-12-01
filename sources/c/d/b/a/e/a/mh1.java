package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class mh1 extends x42<mh1, rg1> implements c62 {
    private static final mh1 zzf;
    private int zzb;
    private String zze = "";

    static {
        mh1 mh1Var = new mh1();
        zzf = mh1Var;
        x42.t(mh1.class, mh1Var);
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
            return new mh1();
        }
        if (i2 == 4) {
            return new rg1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
