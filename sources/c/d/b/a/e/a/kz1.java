package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class kz1 extends x42<kz1, jz1> implements c62 {
    private static final kz1 zzg;
    private sz1 zzb;
    private fz1 zze;
    private int zzf;

    static {
        kz1 kz1Var = new kz1();
        zzg = kz1Var;
        x42.t(kz1.class, kz1Var);
    }

    public static kz1 y() {
        return zzg;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\t\u0003\f", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new kz1();
        }
        if (i2 == 4) {
            return new jz1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final sz1 v() {
        sz1 sz1Var = this.zzb;
        return sz1Var == null ? sz1.y() : sz1Var;
    }

    public final fz1 w() {
        fz1 fz1Var = this.zze;
        return fz1Var == null ? fz1.w() : fz1Var;
    }

    public final dz1 x() {
        dz1 dz1Var;
        int i = this.zzf;
        if (i == 0) {
            dz1Var = dz1.UNKNOWN_FORMAT;
        } else if (i == 1) {
            dz1Var = dz1.UNCOMPRESSED;
        } else if (i != 2) {
            dz1Var = i != 3 ? null : dz1.DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
        } else {
            dz1Var = dz1.COMPRESSED;
        }
        return dz1Var == null ? dz1.UNRECOGNIZED : dz1Var;
    }
}
