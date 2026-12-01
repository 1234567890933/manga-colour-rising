package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ho2 extends x42<ho2, go2> implements c62 {
    private static final ho2 zzp;
    private int zzb;
    private int zze;
    private int zzf = 1000;
    private yo2 zzg;
    private ap2 zzh;
    private f52<wo2> zzi;
    private cp2 zzj;
    private lq2 zzk;
    private bq2 zzl;
    private rp2 zzm;
    private tp2 zzn;
    private f52<xq2> zzo;

    static {
        ho2 ho2Var = new ho2();
        zzp = ho2Var;
        x42.t(ho2.class, ho2Var);
    }

    public ho2() {
        k62<Object> k62Var = k62.f5567e;
        this.zzi = k62Var;
        this.zzo = k62Var;
    }

    public static ho2 w() {
        return zzp;
    }

    public static void y(ho2 ho2Var, fo2 fo2Var) {
        ho2Var.zze = fo2Var.f4614b;
        ho2Var.zzb |= 1;
    }

    public static /* synthetic */ void z(ho2 ho2Var, ap2 ap2Var) {
        ho2Var.zzh = ap2Var;
        ho2Var.zzb |= 8;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzp, "\u0001\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007ဌ\u0000\bဌ\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzb", "zze", eo2.f4385a, "zzf", jp2.f5462a, "zzg", "zzh", "zzi", wo2.class, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", xq2.class});
        }
        if (i2 == 3) {
            return new ho2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new go2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzp;
    }

    public final ap2 v() {
        ap2 ap2Var = this.zzh;
        return ap2Var == null ? ap2.v() : ap2Var;
    }
}
