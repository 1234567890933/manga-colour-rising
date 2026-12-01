package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class so2 extends x42<so2, ko2> implements c62 {
    private static final so2 zze;
    private f52<jo2> zzb = k62.f5567e;

    static {
        so2 so2Var = new so2();
        zze = so2Var;
        x42.t(so2.class, so2Var);
    }

    public static ko2 v() {
        return zze.o();
    }

    public static /* synthetic */ void x(so2 so2Var, jo2 jo2Var) {
        f52<jo2> f52Var = so2Var.zzb;
        if (!f52Var.zza()) {
            so2Var.zzb = x42.l(f52Var);
        }
        so2Var.zzb.add(jo2Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", jo2.class});
        }
        if (i2 == 3) {
            return new so2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new ko2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zze;
    }
}
