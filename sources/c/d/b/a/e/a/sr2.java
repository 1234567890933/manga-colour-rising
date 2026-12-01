package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sr2 extends x42<sr2, rr2> implements c62 {
    private static final sr2 zzg;
    private int zzb;
    private boolean zze;
    private int zzf;

    static {
        sr2 sr2Var = new sr2();
        zzg = sr2Var;
        x42.t(sr2.class, sr2Var);
    }

    public static rr2 w() {
        return zzg.o();
    }

    public static /* synthetic */ void y(sr2 sr2Var, boolean z) {
        sr2Var.zzb |= 1;
        sr2Var.zze = z;
    }

    public static /* synthetic */ void z(sr2 sr2Var, int i) {
        sr2Var.zzb |= 2;
        sr2Var.zzf = i;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new sr2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new rr2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final boolean v() {
        return this.zze;
    }
}
