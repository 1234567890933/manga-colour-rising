package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class d12 extends x42<d12, c12> implements c62 {
    private static final d12 zzf;
    private int zzb;
    private f12 zze;

    static {
        d12 d12Var = new d12();
        zzf = d12Var;
        x42.t(d12.class, d12Var);
    }

    public static /* synthetic */ void B(d12 d12Var, f12 f12Var) {
        f12Var.getClass();
        d12Var.zze = f12Var;
    }

    public static d12 x(x32 x32Var, k42 k42Var) {
        return (d12) x42.n(zzf, x32Var, k42Var);
    }

    public static c12 y() {
        return zzf.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"zzb", "zze"});
        }
        if (i2 == 3) {
            return new d12();
        }
        b12 b12Var = null;
        if (i2 == 4) {
            return new c12(b12Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }

    public final f12 w() {
        f12 f12Var = this.zze;
        return f12Var == null ? f12.y() : f12Var;
    }
}
