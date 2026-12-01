package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class vq2 extends x42<vq2, uq2> implements c62 {
    private static final vq2 zzh;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        vq2 vq2Var = new vq2();
        zzh = vq2Var;
        x42.t(vq2.class, vq2Var);
    }

    public static uq2 v() {
        return zzh.o();
    }

    public static /* synthetic */ void x(vq2 vq2Var, int i) {
        vq2Var.zzb |= 1;
        vq2Var.zze = i;
    }

    public static /* synthetic */ void y(vq2 vq2Var, int i) {
        vq2Var.zzb |= 2;
        vq2Var.zzf = i;
    }

    public static /* synthetic */ void z(vq2 vq2Var, int i) {
        vq2Var.zzb |= 4;
        vq2Var.zzg = i;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new vq2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new uq2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzh;
    }
}
