package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class ve0 extends x42<ve0, vd0> implements c62 {
    private static final ve0 zzf;
    private int zzb;
    private int zze = 2;

    static {
        ve0 ve0Var = new ve0();
        zzf = ve0Var;
        x42.t(ve0.class, ve0Var);
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0001\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001bဌ\u0000", new Object[]{"zzb", "zze", wg0.f8153a});
        }
        if (i2 == 3) {
            return new ve0();
        }
        if (i2 == 4) {
            return new vd0();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }
}
