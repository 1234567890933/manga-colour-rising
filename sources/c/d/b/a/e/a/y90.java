package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class y90 extends x42<y90, v40> implements c62 {
    private static final y90 zzr;
    private int zzb;
    private long zzf;
    private long zzj;
    private long zzk;
    private long zzm;
    private int zzq;
    private String zze = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzl = "";
    private String zzn = "";
    private String zzo = "";
    private f52<w60> zzp = k62.f5567e;

    static {
        y90 y90Var = new y90();
        zzr = y90Var;
        x42.t(y90.class, y90Var);
    }

    public static /* synthetic */ void A(y90 y90Var, String str) {
        str.getClass();
        y90Var.zzb |= 8;
        y90Var.zzh = str;
    }

    public static /* synthetic */ void B(y90 y90Var, String str) {
        y90Var.zzb |= 16;
        y90Var.zzi = str;
    }

    public static /* synthetic */ void C(y90 y90Var, String str) {
        y90Var.zzb |= 1024;
        y90Var.zzo = str;
    }

    public static void D(y90 y90Var, w80 w80Var) {
        y90Var.zzq = w80Var.f8107b;
        y90Var.zzb |= 2048;
    }

    public static v40 v() {
        return zzr.o();
    }

    public static /* synthetic */ void x(y90 y90Var, String str) {
        str.getClass();
        y90Var.zzb |= 1;
        y90Var.zze = str;
    }

    public static /* synthetic */ void y(y90 y90Var, long j) {
        y90Var.zzb |= 2;
        y90Var.zzf = j;
    }

    public static /* synthetic */ void z(y90 y90Var, String str) {
        str.getClass();
        y90Var.zzb |= 4;
        y90Var.zzg = str;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzr, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\rဌ\u000b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", w60.class, "zzq", w70.f8094a});
        }
        if (i2 == 3) {
            return new y90();
        }
        v30 v30Var = null;
        if (i2 == 4) {
            return new v40(v30Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzr;
    }
}
