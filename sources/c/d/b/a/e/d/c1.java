package c.d.b.a.e.d;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends u4<c1, a> implements f6 {
    private static final c1 zzj;
    private static volatile l6<c1> zzk;
    private int zzc;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private b5<c1> zzi = o6.f9095e;

    public static final class a extends u4.b<c1, a> implements f6 {
        public a() {
            super(c1.zzj);
        }

        public a(k1 k1Var) {
            super(c1.zzj);
        }

        public final a k(double d2) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            c1.s((c1) this.f9196c, d2);
            return this;
        }

        public final a l(long j) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            c1.t((c1) this.f9196c, j);
            return this;
        }

        public final a m(String str) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            c1.w((c1) this.f9196c, str);
            return this;
        }

        public final a n(String str) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            c1.A((c1) this.f9196c, str);
            return this;
        }
    }

    static {
        c1 c1Var = new c1();
        zzj = c1Var;
        u4.o(c1.class, c1Var);
    }

    public static void A(c1 c1Var, String str) {
        Objects.requireNonNull(c1Var);
        str.getClass();
        c1Var.zzc |= 2;
        c1Var.zze = str;
    }

    public static void B(c1 c1Var) {
        c1Var.zzc &= -17;
        c1Var.zzh = 0.0d;
    }

    public static void E(c1 c1Var) {
        Objects.requireNonNull(c1Var);
        c1Var.zzi = o6.f9095e;
    }

    public static a N() {
        return zzj.p();
    }

    public static void r(c1 c1Var) {
        c1Var.zzc &= -3;
        c1Var.zze = zzj.zze;
    }

    public static void s(c1 c1Var, double d2) {
        c1Var.zzc |= 16;
        c1Var.zzh = d2;
    }

    public static void t(c1 c1Var, long j) {
        c1Var.zzc |= 4;
        c1Var.zzf = j;
    }

    public static void u(c1 c1Var, c1 c1Var2) {
        Objects.requireNonNull(c1Var);
        b5<c1> b5Var = c1Var.zzi;
        if (!b5Var.zza()) {
            c1Var.zzi = u4.k(b5Var);
        }
        c1Var.zzi.add(c1Var2);
    }

    public static void v(c1 c1Var, Iterable iterable) {
        b5<c1> b5Var = c1Var.zzi;
        if (!b5Var.zza()) {
            c1Var.zzi = u4.k(b5Var);
        }
        l3.f(iterable, c1Var.zzi);
    }

    public static void w(c1 c1Var, String str) {
        Objects.requireNonNull(c1Var);
        str.getClass();
        c1Var.zzc |= 1;
        c1Var.zzd = str;
    }

    public static void z(c1 c1Var) {
        c1Var.zzc &= -5;
        c1Var.zzf = 0L;
    }

    public final boolean C() {
        return (this.zzc & 2) != 0;
    }

    public final String D() {
        return this.zze;
    }

    public final boolean F() {
        return (this.zzc & 4) != 0;
    }

    public final long G() {
        return this.zzf;
    }

    public final boolean H() {
        return (this.zzc & 8) != 0;
    }

    public final float I() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zzc & 16) != 0;
    }

    public final double K() {
        return this.zzh;
    }

    public final List<c1> L() {
        return this.zzi;
    }

    public final int M() {
        return this.zzi.size();
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new c1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", c1.class});
            case 4:
                return zzj;
            case 5:
                l6<c1> aVar = zzk;
                if (aVar == null) {
                    synchronized (c1.class) {
                        aVar = zzk;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzj);
                            zzk = aVar;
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

    public final boolean x() {
        return (this.zzc & 1) != 0;
    }

    public final String y() {
        return this.zzd;
    }
}
