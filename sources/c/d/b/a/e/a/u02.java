package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class u02 extends x42<u02, r02> implements c62 {
    private static final u02 zzf;
    private int zzb;
    private f52<t02> zze = k62.f5567e;

    static {
        u02 u02Var = new u02();
        zzf = u02Var;
        x42.t(u02.class, u02Var);
    }

    public static r02 v() {
        return zzf.o();
    }

    public static /* synthetic */ void x(u02 u02Var, int i) {
        u02Var.zzb = i;
    }

    public static /* synthetic */ void y(u02 u02Var, t02 t02Var) {
        t02Var.getClass();
        f52<t02> f52Var = u02Var.zze;
        if (!f52Var.zza()) {
            u02Var.zze = x42.l(f52Var);
        }
        u02Var.zze.add(t02Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzb", "zze", t02.class});
        }
        if (i2 == 3) {
            return new u02();
        }
        q02 q02Var = null;
        if (i2 == 4) {
            return new r02(q02Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
