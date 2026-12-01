package c.d.b.a.e.a;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class np2 extends x42<np2, lp2> implements c62 {
    private static final np2 zzr;
    private int zzb;
    private int zze;
    private int zzg;
    private vq2 zzi;
    private ep2 zzk;
    private ip2 zzl;
    private zp2 zzm;
    private ho2 zzn;
    private iq2 zzo;
    private sr2 zzp;
    private so2 zzq;
    private String zzf = "";
    private int zzh = 1000;
    private e52 zzj = r52.f7016e;

    static {
        np2 np2Var = new np2();
        zzr = np2Var;
        x42.t(np2.class, np2Var);
    }

    public static /* synthetic */ void A(np2 np2Var, String str) {
        str.getClass();
        np2Var.zzb |= 2;
        np2Var.zzf = str;
    }

    public static void B(np2 np2Var, Iterable iterable) {
        RandomAccess randomAccess = np2Var.zzj;
        if (!((i32) randomAccess).f5119b) {
            r52 r52Var = (r52) randomAccess;
            int i = r52Var.f7018d;
            np2Var.zzj = r52Var.h(i == 0 ? 10 : i + i);
        }
        h32.h(iterable, np2Var.zzj);
    }

    public static void C(np2 np2Var) {
        np2Var.zzj = r52.f7016e;
    }

    public static /* synthetic */ void D(np2 np2Var, ep2 ep2Var) {
        np2Var.zzk = ep2Var;
        np2Var.zzb |= 32;
    }

    public static /* synthetic */ void F(np2 np2Var, ho2 ho2Var) {
        np2Var.zzn = ho2Var;
        np2Var.zzb |= 256;
    }

    public static /* synthetic */ void G(np2 np2Var, iq2 iq2Var) {
        iq2Var.getClass();
        np2Var.zzo = iq2Var;
        np2Var.zzb |= 512;
    }

    public static /* synthetic */ void H(np2 np2Var, sr2 sr2Var) {
        sr2Var.getClass();
        np2Var.zzp = sr2Var;
        np2Var.zzb |= 1024;
    }

    public static /* synthetic */ void I(np2 np2Var, so2 so2Var) {
        so2Var.getClass();
        np2Var.zzq = so2Var;
        np2Var.zzb |= 2048;
    }

    public static lp2 y() {
        return zzr.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzr, "\u0001\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\fဌ\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", jp2.f5462a, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq"});
        }
        if (i2 == 3) {
            return new np2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new lp2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzr;
    }

    public final String v() {
        return this.zzf;
    }

    public final ep2 w() {
        ep2 ep2Var = this.zzk;
        return ep2Var == null ? ep2.v() : ep2Var;
    }

    public final ho2 x() {
        ho2 ho2Var = this.zzn;
        return ho2Var == null ? ho2.w() : ho2Var;
    }
}
