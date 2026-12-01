package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wx0 extends x42<wx0, xw0> implements c62 {
    private static final wx0 zzz;
    private int zzb;
    private long zzt;
    private long zzu;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private int zzk = 1000;
    private long zzl = -1;
    private long zzm = -1;
    private long zzn = -1;
    private int zzo = 1000;
    private long zzp = -1;
    private long zzq = -1;
    private long zzr = -1;
    private long zzs = -1;
    private long zzv = -1;
    private long zzw = -1;
    private long zzx = -1;
    private long zzy = -1;

    static {
        wx0 wx0Var = new wx0();
        zzz = wx0Var;
        x42.t(wx0.class, wx0Var);
    }

    public static /* synthetic */ void A(wx0 wx0Var, long j) {
        wx0Var.zzb |= 8;
        wx0Var.zzh = j;
    }

    public static /* synthetic */ void B(wx0 wx0Var) {
        wx0Var.zzb &= -9;
        wx0Var.zzh = -1L;
    }

    public static /* synthetic */ void C(wx0 wx0Var, long j) {
        wx0Var.zzb |= 16;
        wx0Var.zzi = j;
    }

    public static /* synthetic */ void D(wx0 wx0Var, long j) {
        wx0Var.zzb |= 32;
        wx0Var.zzj = j;
    }

    public static void F(wx0 wx0Var, za1 za1Var) {
        wx0Var.zzk = za1Var.f8721b;
        wx0Var.zzb |= 64;
    }

    public static /* synthetic */ void G(wx0 wx0Var, long j) {
        wx0Var.zzb |= 128;
        wx0Var.zzl = j;
    }

    public static /* synthetic */ void H(wx0 wx0Var, long j) {
        wx0Var.zzb |= 256;
        wx0Var.zzm = j;
    }

    public static /* synthetic */ void I(wx0 wx0Var, long j) {
        wx0Var.zzb |= 512;
        wx0Var.zzn = j;
    }

    public static void J(wx0 wx0Var, za1 za1Var) {
        wx0Var.zzo = za1Var.f8721b;
        wx0Var.zzb |= 1024;
    }

    public static /* synthetic */ void K(wx0 wx0Var, long j) {
        wx0Var.zzb |= 2048;
        wx0Var.zzp = j;
    }

    public static /* synthetic */ void L(wx0 wx0Var, long j) {
        wx0Var.zzb |= 4096;
        wx0Var.zzq = j;
    }

    public static /* synthetic */ void M(wx0 wx0Var, long j) {
        wx0Var.zzb |= 8192;
        wx0Var.zzr = j;
    }

    public static /* synthetic */ void N(wx0 wx0Var, long j) {
        wx0Var.zzb |= 16384;
        wx0Var.zzs = j;
    }

    public static /* synthetic */ void O(wx0 wx0Var, long j) {
        wx0Var.zzb |= 32768;
        wx0Var.zzt = j;
    }

    public static /* synthetic */ void P(wx0 wx0Var, long j) {
        wx0Var.zzb |= 65536;
        wx0Var.zzu = j;
    }

    public static /* synthetic */ void Q(wx0 wx0Var, long j) {
        wx0Var.zzb |= 131072;
        wx0Var.zzv = j;
    }

    public static /* synthetic */ void R(wx0 wx0Var, long j) {
        wx0Var.zzb |= 262144;
        wx0Var.zzw = j;
    }

    public static xw0 v() {
        return zzz.o();
    }

    public static /* synthetic */ void x(wx0 wx0Var, long j) {
        wx0Var.zzb |= 1;
        wx0Var.zze = j;
    }

    public static /* synthetic */ void y(wx0 wx0Var, long j) {
        wx0Var.zzb |= 2;
        wx0Var.zzf = j;
    }

    public static /* synthetic */ void z(wx0 wx0Var, long j) {
        wx0Var.zzb |= 4;
        wx0Var.zzg = j;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            a52 a52Var = aa1.f3441a;
            return new l62(zzz, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဌ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဌ\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", a52Var, "zzl", "zzm", "zzn", "zzo", a52Var, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy"});
        }
        if (i2 == 3) {
            return new wx0();
        }
        xk0 xk0Var = null;
        if (i2 == 4) {
            return new xw0(xk0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzz;
    }
}
