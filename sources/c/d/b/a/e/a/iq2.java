package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class iq2 extends x42<iq2, fq2> implements c62 {
    private static final iq2 zzl;
    private int zzb;
    private int zzf;
    private int zzg;
    private long zzh;
    private long zzk;
    private f52<eq2> zze = k62.f5567e;
    private String zzi = "";
    private String zzj = "";

    static {
        iq2 iq2Var = new iq2();
        zzl = iq2Var;
        x42.t(iq2.class, iq2Var);
    }

    public static /* synthetic */ void A(iq2 iq2Var, long j) {
        iq2Var.zzb |= 4;
        iq2Var.zzh = j;
    }

    public static /* synthetic */ void B(iq2 iq2Var, String str) {
        str.getClass();
        iq2Var.zzb |= 8;
        iq2Var.zzi = str;
    }

    public static /* synthetic */ void C(iq2 iq2Var, String str) {
        str.getClass();
        iq2Var.zzb |= 16;
        iq2Var.zzj = str;
    }

    public static /* synthetic */ void D(iq2 iq2Var, long j) {
        iq2Var.zzb |= 32;
        iq2Var.zzk = j;
    }

    public static fq2 v() {
        return zzl.o();
    }

    public static /* synthetic */ void x(iq2 iq2Var, Iterable iterable) {
        f52<eq2> f52Var = iq2Var.zze;
        if (!f52Var.zza()) {
            iq2Var.zze = x42.l(f52Var);
        }
        h32.h(iterable, iq2Var.zze);
    }

    public static /* synthetic */ void y(iq2 iq2Var, int i) {
        iq2Var.zzb |= 1;
        iq2Var.zzf = i;
    }

    public static /* synthetic */ void z(iq2 iq2Var, int i) {
        iq2Var.zzb |= 2;
        iq2Var.zzg = i;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005", new Object[]{"zzb", "zze", eq2.class, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new iq2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new fq2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzl;
    }
}
