package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class y82 extends x42<y82, x82> implements c62 {
    private static final y82 zzo;
    private int zzb;
    private int zze;
    private k82 zzg;
    private o82 zzh;
    private int zzi;
    private int zzl;
    private byte zzn = 2;
    private String zzf = "";
    private b52 zzj = y42.f8499e;
    private String zzk = "";
    private f52<String> zzm = k62.f5567e;

    static {
        y82 y82Var = new y82();
        zzo = y82Var;
        x42.t(y82.class, y82Var);
    }

    public static /* synthetic */ void A(y82 y82Var, String str) {
        str.getClass();
        y82Var.zzb |= 2;
        y82Var.zzf = str;
    }

    public static /* synthetic */ void B(y82 y82Var, k82 k82Var) {
        k82Var.getClass();
        y82Var.zzg = k82Var;
        y82Var.zzb |= 4;
    }

    public static void C(y82 y82Var, w82 w82Var) {
        y82Var.zzl = w82Var.f8113b;
        y82Var.zzb |= 64;
    }

    public static /* synthetic */ void D(y82 y82Var, String str) {
        str.getClass();
        f52<String> f52Var = y82Var.zzm;
        if (!f52Var.zza()) {
            y82Var.zzm = x42.l(f52Var);
        }
        y82Var.zzm.add(str);
    }

    public static x82 x() {
        return zzo.o();
    }

    public static /* synthetic */ void z(y82 y82Var, int i) {
        y82Var.zzb |= 1;
        y82Var.zze = i;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzn);
        }
        if (i2 == 2) {
            return new l62(zzo, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\bဌ\u0006\t\u001a", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", v82.f7870a, "zzm"});
        }
        if (i2 == 3) {
            return new y82();
        }
        y72 y72Var = null;
        if (i2 == 4) {
            return new x82(y72Var);
        }
        if (i2 == 5) {
            return zzo;
        }
        this.zzn = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String v() {
        return this.zzf;
    }

    public final int w() {
        return this.zzm.size();
    }
}
