package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sz1 extends x42<sz1, rz1> implements c62 {
    private static final sz1 zzg;
    private int zzb;
    private int zze;
    private x32 zzf = x32.f8300c;

    static {
        sz1 sz1Var = new sz1();
        zzg = sz1Var;
        x42.t(sz1.class, sz1Var);
    }

    public static sz1 y() {
        return zzg;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new sz1();
        }
        if (i2 == 4) {
            return new rz1();
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final tz1 v() {
        tz1 tz1Var;
        int i = this.zzb;
        if (i == 0) {
            tz1Var = tz1.UNKNOWN_CURVE;
        } else if (i == 2) {
            tz1Var = tz1.NIST_P256;
        } else if (i == 3) {
            tz1Var = tz1.NIST_P384;
        } else if (i != 4) {
            tz1Var = i != 5 ? null : tz1.CURVE25519;
        } else {
            tz1Var = tz1.NIST_P521;
        }
        return tz1Var == null ? tz1.UNRECOGNIZED : tz1Var;
    }

    public final uz1 w() {
        uz1 uz1VarD = uz1.d(this.zze);
        return uz1VarD == null ? uz1.UNRECOGNIZED : uz1VarD;
    }

    public final x32 x() {
        return this.zzf;
    }
}
