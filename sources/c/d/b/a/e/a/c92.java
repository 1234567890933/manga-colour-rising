package c.d.b.a.e.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c92 extends x42<c92, c82> implements c62 {
    private static final c92 zzx;
    private int zzb;
    private int zze;
    private int zzf;
    private e82 zzj;
    private f52<y82> zzk;
    private String zzl;
    private s82 zzm;
    private boolean zzn;
    private f52<String> zzo;
    private String zzp;
    private boolean zzq;
    private boolean zzr;
    private x32 zzs;
    private b92 zzt;
    private f52<String> zzu;
    private f52<String> zzv;
    private byte zzw = 2;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        c92 c92Var = new c92();
        zzx = c92Var;
        x42.t(c92.class, c92Var);
    }

    public c92() {
        k62<Object> k62Var = k62.f5567e;
        this.zzk = k62Var;
        this.zzl = "";
        this.zzo = k62Var;
        this.zzp = "";
        this.zzs = x32.f8300c;
        this.zzu = k62Var;
        this.zzv = k62Var;
    }

    public static void A(c92 c92Var, u82 u82Var) {
        c92Var.zze = u82Var.f7644b;
        c92Var.zzb |= 1;
    }

    public static /* synthetic */ void B(c92 c92Var, String str) {
        str.getClass();
        c92Var.zzb |= 4;
        c92Var.zzg = str;
    }

    public static /* synthetic */ void C(c92 c92Var, String str) {
        str.getClass();
        c92Var.zzb |= 8;
        c92Var.zzh = str;
    }

    public static /* synthetic */ void D(c92 c92Var, e82 e82Var) {
        e82Var.getClass();
        c92Var.zzj = e82Var;
        c92Var.zzb |= 32;
    }

    public static /* synthetic */ void F(c92 c92Var, y82 y82Var) {
        y82Var.getClass();
        f52<y82> f52Var = c92Var.zzk;
        if (!f52Var.zza()) {
            c92Var.zzk = x42.l(f52Var);
        }
        c92Var.zzk.add(y82Var);
    }

    public static /* synthetic */ void G(c92 c92Var, String str) {
        c92Var.zzb |= 64;
        c92Var.zzl = str;
    }

    public static /* synthetic */ void H(c92 c92Var) {
        c92Var.zzb &= -65;
        c92Var.zzl = zzx.zzl;
    }

    public static /* synthetic */ void I(c92 c92Var, s82 s82Var) {
        s82Var.getClass();
        c92Var.zzm = s82Var;
        c92Var.zzb |= 128;
    }

    public static /* synthetic */ void J(c92 c92Var, b92 b92Var) {
        b92Var.getClass();
        c92Var.zzt = b92Var;
        c92Var.zzb |= 8192;
    }

    public static /* synthetic */ void K(c92 c92Var, Iterable iterable) {
        f52<String> f52Var = c92Var.zzu;
        if (!f52Var.zza()) {
            c92Var.zzu = x42.l(f52Var);
        }
        h32.h(iterable, c92Var.zzu);
    }

    public static /* synthetic */ void L(c92 c92Var, Iterable iterable) {
        f52<String> f52Var = c92Var.zzv;
        if (!f52Var.zza()) {
            c92Var.zzv = x42.l(f52Var);
        }
        h32.h(iterable, c92Var.zzv);
    }

    public static c82 y() {
        return zzx.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzw);
        }
        if (i2 == 2) {
            return new l62(zzx, "\u0001\u0012\u0000\u0001\u0001\u0015\u0012\u0000\u0004\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\nဌ\u0000\u000bဌ\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0011ဉ\r\u0014\u001a\u0015\u001a", new Object[]{"zzb", "zzg", "zzh", "zzi", "zzk", y82.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zze", t82.f7430a, "zzf", z72.f8704a, "zzj", "zzl", "zzm", "zzs", "zzt", "zzu", "zzv"});
        }
        if (i2 == 3) {
            return new c92();
        }
        y72 y72Var = null;
        if (i2 == 4) {
            return new c82(y72Var);
        }
        if (i2 == 5) {
            return zzx;
        }
        this.zzw = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String v() {
        return this.zzg;
    }

    public final List<y82> w() {
        return this.zzk;
    }

    public final String x() {
        return this.zzl;
    }
}
