package c.d.b.a.e.a;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class t02 extends x42<t02, s02> implements c62 {
    private static final t02 zzh;
    private String zzb = "";
    private int zze;
    private int zzf;
    private int zzg;

    static {
        t02 t02Var = new t02();
        zzh = t02Var;
        x42.t(t02.class, t02Var);
    }

    public static void A(t02 t02Var, g12 g12Var) {
        Objects.requireNonNull(g12Var);
        if (g12Var == g12.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        t02Var.zzg = g12Var.f4686b;
    }

    public static s02 v() {
        return zzh.o();
    }

    public static /* synthetic */ void x(t02 t02Var, String str) {
        str.getClass();
        t02Var.zzb = str;
    }

    public static void y(t02 t02Var, h02 h02Var) {
        Objects.requireNonNull(h02Var);
        if (h02Var == h02.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        t02Var.zze = h02Var.f4898b;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new t02();
        }
        q02 q02Var = null;
        if (i2 == 4) {
            return new s02(q02Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
