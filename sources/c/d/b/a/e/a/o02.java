package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class o02 extends x42<o02, n02> implements c62 {
    private static final o02 zzh;
    private g02 zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        o02 o02Var = new o02();
        zzh = o02Var;
        x42.t(o02.class, o02Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new o02();
        }
        if (i2 == 4) {
            return new n02();
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }

    public final boolean v() {
        return this.zzb != null;
    }

    public final g02 w() {
        g02 g02Var = this.zzb;
        return g02Var == null ? g02.z() : g02Var;
    }

    public final h02 x() {
        h02 h02Var;
        int i = this.zze;
        if (i == 0) {
            h02Var = h02.UNKNOWN_STATUS;
        } else if (i == 1) {
            h02Var = h02.ENABLED;
        } else if (i != 2) {
            h02Var = i != 3 ? null : h02.DESTROYED;
        } else {
            h02Var = h02.DISABLED;
        }
        return h02Var == null ? h02.UNRECOGNIZED : h02Var;
    }

    public final int y() {
        return this.zzf;
    }

    public final g12 z() {
        g12 g12Var;
        int i = this.zzg;
        if (i == 0) {
            g12Var = g12.UNKNOWN_PREFIX;
        } else if (i == 1) {
            g12Var = g12.TINK;
        } else if (i == 2) {
            g12Var = g12.LEGACY;
        } else if (i != 3) {
            g12Var = i != 4 ? null : g12.CRUNCHY;
        } else {
            g12Var = g12.RAW;
        }
        return g12Var == null ? g12.UNRECOGNIZED : g12Var;
    }
}
