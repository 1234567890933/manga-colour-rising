package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ip2 extends x42<ip2, fp2> implements c62 {
    private static final ip2 zzi;
    private int zzb;
    private int zze;
    private vq2 zzf;
    private String zzg = "";
    private String zzh = "";

    static {
        ip2 ip2Var = new ip2();
        zzi = ip2Var;
        x42.t(ip2.class, ip2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzi, "\u0001\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005ဌ\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zzb", "zze", gp2.f4843a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new ip2();
        }
        if (i2 == 4) {
            return new fp2();
        }
        if (i2 != 5) {
            return null;
        }
        return zzi;
    }
}
