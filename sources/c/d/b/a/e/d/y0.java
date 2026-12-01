package c.d.b.a.e.d;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends u4<y0, a> implements f6 {
    private static final y0 zzh;
    private static volatile l6<y0> zzi;
    private int zzc;
    private int zzd;
    private g1 zze;
    private g1 zzf;
    private boolean zzg;

    public static final class a extends u4.b<y0, a> implements f6 {
        public a() {
            super(y0.zzh);
        }

        public a(k1 k1Var) {
            super(y0.zzh);
        }
    }

    static {
        y0 y0Var = new y0();
        zzh = y0Var;
        u4.o(y0.class, y0Var);
    }

    public static a C() {
        return zzh.p();
    }

    public static void r(y0 y0Var, int i) {
        y0Var.zzc |= 1;
        y0Var.zzd = i;
    }

    public static void s(y0 y0Var, g1 g1Var) {
        Objects.requireNonNull(y0Var);
        y0Var.zze = g1Var;
        y0Var.zzc |= 2;
    }

    public static void t(y0 y0Var, boolean z) {
        y0Var.zzc |= 8;
        y0Var.zzg = z;
    }

    public static void w(y0 y0Var, g1 g1Var) {
        Objects.requireNonNull(y0Var);
        g1Var.getClass();
        y0Var.zzf = g1Var;
        y0Var.zzc |= 4;
    }

    public final boolean A() {
        return (this.zzc & 8) != 0;
    }

    public final boolean B() {
        return this.zzg;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new y0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                l6<y0> aVar = zzi;
                if (aVar == null) {
                    synchronized (y0.class) {
                        aVar = zzi;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzh);
                            zzi = aVar;
                        }
                        break;
                    }
                }
                return aVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final boolean u() {
        return (this.zzc & 1) != 0;
    }

    public final int v() {
        return this.zzd;
    }

    public final g1 x() {
        g1 g1Var = this.zze;
        return g1Var == null ? g1.K() : g1Var;
    }

    public final boolean y() {
        return (this.zzc & 4) != 0;
    }

    public final g1 z() {
        g1 g1Var = this.zzf;
        return g1Var == null ? g1.K() : g1Var;
    }
}
