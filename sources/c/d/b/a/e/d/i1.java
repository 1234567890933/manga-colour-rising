package c.d.b.a.e.d;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends u4<i1, a> implements f6 {
    private static final i1 zzj;
    private static volatile l6<i1> zzk;
    private int zzc;
    private long zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private float zzh;
    private double zzi;

    public static final class a extends u4.b<i1, a> implements f6 {
        public a() {
            super(i1.zzj);
        }

        public a(k1 k1Var) {
            super(i1.zzj);
        }

        public final a k(long j) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            i1.t((i1) this.f9196c, j);
            return this;
        }

        public final a l(String str) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            i1.u((i1) this.f9196c, str);
            return this;
        }

        public final a m(long j) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            i1.y((i1) this.f9196c, j);
            return this;
        }
    }

    static {
        i1 i1Var = new i1();
        zzj = i1Var;
        u4.o(i1.class, i1Var);
    }

    public static void B(i1 i1Var) {
        i1Var.zzc &= -33;
        i1Var.zzi = 0.0d;
    }

    public static a I() {
        return zzj.p();
    }

    public static void r(i1 i1Var) {
        i1Var.zzc &= -5;
        i1Var.zzf = zzj.zzf;
    }

    public static void s(i1 i1Var, double d2) {
        i1Var.zzc |= 32;
        i1Var.zzi = d2;
    }

    public static void t(i1 i1Var, long j) {
        i1Var.zzc |= 1;
        i1Var.zzd = j;
    }

    public static void u(i1 i1Var, String str) {
        Objects.requireNonNull(i1Var);
        str.getClass();
        i1Var.zzc |= 2;
        i1Var.zze = str;
    }

    public static void x(i1 i1Var) {
        i1Var.zzc &= -9;
        i1Var.zzg = 0L;
    }

    public static void y(i1 i1Var, long j) {
        i1Var.zzc |= 8;
        i1Var.zzg = j;
    }

    public static void z(i1 i1Var, String str) {
        Objects.requireNonNull(i1Var);
        str.getClass();
        i1Var.zzc |= 4;
        i1Var.zzf = str;
    }

    public final String A() {
        return this.zze;
    }

    public final boolean C() {
        return (this.zzc & 4) != 0;
    }

    public final String D() {
        return this.zzf;
    }

    public final boolean E() {
        return (this.zzc & 8) != 0;
    }

    public final long F() {
        return this.zzg;
    }

    public final boolean G() {
        return (this.zzc & 32) != 0;
    }

    public final double H() {
        return this.zzi;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new i1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l6<i1> aVar = zzk;
                if (aVar == null) {
                    synchronized (i1.class) {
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

    public final boolean v() {
        return (this.zzc & 1) != 0;
    }

    public final long w() {
        return this.zzd;
    }
}
