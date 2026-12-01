package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ny1 extends x42<ny1, my1> implements c62 {
    private static final ny1 zzf;
    private int zzb;
    private int zze;

    static {
        ny1 ny1Var = new ny1();
        zzf = ny1Var;
        x42.t(ny1.class, ny1Var);
    }

    public static ny1 w(x32 x32Var, k42 k42Var) {
        return (ny1) x42.n(zzf, x32Var, k42Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new ny1();
        }
        if (i2 == 4) {
            return new my1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }
}
