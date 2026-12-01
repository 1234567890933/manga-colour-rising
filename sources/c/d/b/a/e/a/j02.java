package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class j02 extends x42<j02, i02> implements c62 {
    private static final j02 zzg;
    private String zzb = "";
    private x32 zze = x32.f8300c;
    private int zzf;

    static {
        j02 j02Var = new j02();
        zzg = j02Var;
        x42.t(j02.class, j02Var);
    }

    public static j02 x() {
        return zzg;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new j02();
        }
        if (i2 == 4) {
            return new i02();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final String v() {
        return this.zzb;
    }

    public final x32 w() {
        return this.zze;
    }
}
