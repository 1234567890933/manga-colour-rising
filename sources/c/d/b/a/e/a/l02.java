package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class l02 extends x42<l02, k02> implements c62 {
    private static final l02 zzi;
    private int zzf;
    private boolean zzg;
    private String zzb = "";
    private String zze = "";
    private String zzh = "";

    static {
        l02 l02Var = new l02();
        zzi = l02Var;
        x42.t(l02.class, l02Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzi, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u0007\u0005Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new l02();
        }
        if (i2 == 4) {
            return new k02();
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }

    public final String v() {
        return this.zzb;
    }

    public final String w() {
        return this.zze;
    }

    public final boolean x() {
        return this.zzg;
    }

    public final String y() {
        return this.zzh;
    }
}
