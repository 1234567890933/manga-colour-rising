package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class no1 extends x42<no1, ko1> implements c62 {
    private static final no1 zzi;
    private int zzb;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private io1 zzh;

    static {
        no1 no1Var = new no1();
        zzi = no1Var;
        x42.t(no1.class, no1Var);
    }

    public static ko1 v() {
        return zzi.o();
    }

    public static void x(no1 no1Var, mo1 mo1Var) {
        no1Var.zze = mo1Var.f6106b;
        no1Var.zzb |= 1;
    }

    public static /* synthetic */ void y(no1 no1Var, String str) {
        str.getClass();
        no1Var.zzb |= 2;
        no1Var.zzf = str;
    }

    public static /* synthetic */ void z(no1 no1Var, io1 io1Var) {
        no1Var.zzh = io1Var;
        no1Var.zzb |= 8;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", lo1.f5899a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new no1();
        }
        jo1 jo1Var = null;
        if (i2 == 4) {
            return new ko1(jo1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
