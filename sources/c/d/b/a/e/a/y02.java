package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class y02 extends x42<y02, w02> implements c62 {
    private static final y02 zzf;
    private int zzb;
    private a12 zze;

    static {
        y02 y02Var = new y02();
        zzf = y02Var;
        x42.t(y02.class, y02Var);
    }

    public static /* synthetic */ void B(y02 y02Var, a12 a12Var) {
        a12Var.getClass();
        y02Var.zze = a12Var;
    }

    public static y02 x(x32 x32Var, k42 k42Var) {
        return (y02) x42.n(zzf, x32Var, k42Var);
    }

    public static w02 y() {
        return zzf.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new y02();
        }
        v02 v02Var = null;
        if (i2 == 4) {
            return new w02(v02Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }

    public final a12 w() {
        a12 a12Var = this.zze;
        return a12Var == null ? a12.x() : a12Var;
    }
}
