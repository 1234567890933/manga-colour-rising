package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class c02 extends x42<c02, a02> implements c62 {
    private static final c02 zzf;
    private int zzb;
    private int zze;

    static {
        c02 c02Var = new c02();
        zzf = c02Var;
        x42.t(c02.class, c02Var);
    }

    public static c02 x() {
        return zzf;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new c02();
        }
        if (i2 == 4) {
            return new a02();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final uz1 v() {
        uz1 uz1VarD = uz1.d(this.zzb);
        return uz1VarD == null ? uz1.UNRECOGNIZED : uz1VarD;
    }

    public final int w() {
        return this.zze;
    }
}
