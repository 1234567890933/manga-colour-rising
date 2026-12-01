package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g02 extends x42<g02, e02> implements c62 {
    private static final g02 zzg;
    private String zzb = "";
    private x32 zze = x32.f8300c;
    private int zzf;

    static {
        g02 g02Var = new g02();
        zzg = g02Var;
        x42.t(g02.class, g02Var);
    }

    public static /* synthetic */ void B(g02 g02Var, String str) {
        g02Var.zzb = str;
    }

    public static /* synthetic */ void C(g02 g02Var, x32 x32Var) {
        g02Var.zze = x32Var;
    }

    public static void D(g02 g02Var, f02 f02Var) {
        Objects.requireNonNull(f02Var);
        if (f02Var == f02.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        g02Var.zzf = f02Var.f4453b;
    }

    public static e02 y() {
        return zzg.o();
    }

    public static g02 z() {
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
            return new g02();
        }
        d02 d02Var = null;
        if (i2 == 4) {
            return new e02(d02Var);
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

    public final f02 x() {
        f02 f02Var;
        int i = this.zzf;
        if (i == 0) {
            f02Var = f02.UNKNOWN_KEYMATERIAL;
        } else if (i == 1) {
            f02Var = f02.SYMMETRIC;
        } else if (i == 2) {
            f02Var = f02.ASYMMETRIC_PRIVATE;
        } else if (i != 3) {
            f02Var = i != 4 ? null : f02.REMOTE;
        } else {
            f02Var = f02.ASYMMETRIC_PUBLIC;
        }
        return f02Var == null ? f02.UNRECOGNIZED : f02Var;
    }
}
