package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class zp2 extends x42<zp2, up2> implements c62 {
    private static final zp2 zzg;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zp2 zp2Var = new zp2();
        zzg = zp2Var;
        x42.t(zp2.class, zp2Var);
    }

    public static zp2 A() {
        return zzg;
    }

    public static void C(zp2 zp2Var, yp2 yp2Var) {
        zp2Var.zze = yp2Var.f8612b;
        zp2Var.zzb |= 1;
    }

    public static void D(zp2 zp2Var, wp2 wp2Var) {
        zp2Var.zzf = wp2Var.f8217b;
        zp2Var.zzb |= 2;
    }

    public static up2 z() {
        return zzg.o();
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zze", xp2.f8413a, "zzf", vp2.f8000a});
        }
        if (i2 == 3) {
            return new zp2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new up2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzg;
    }

    public final boolean v() {
        return (this.zzb & 1) != 0;
    }

    public final yp2 w() {
        yp2 yp2VarD = yp2.d(this.zze);
        return yp2VarD == null ? yp2.NETWORKTYPE_UNSPECIFIED : yp2VarD;
    }

    public final boolean x() {
        return (this.zzb & 2) != 0;
    }

    public final wp2 y() {
        wp2 wp2VarD = wp2.d(this.zzf);
        return wp2VarD == null ? wp2.CELLULAR_NETWORK_TYPE_UNSPECIFIED : wp2VarD;
    }
}
