package c.d.b.a.e.d;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends u4<a1, a> implements f6 {
    private static final a1 zzi;
    private static volatile l6<a1> zzj;
    private int zzc;
    private b5<c1> zzd = o6.f9095e;
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;

    public static final class a extends u4.b<a1, a> implements f6 {
        public a() {
            super(a1.zzi);
        }

        public a(k1 k1Var) {
            super(a1.zzi);
        }

        public final a k(int i, c1 c1Var) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            a1.v((a1) this.f9196c, i, c1Var);
            return this;
        }

        public final a l(long j) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            a1.w((a1) this.f9196c, j);
            return this;
        }

        public final a m(c1.a aVar) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            a1.x((a1) this.f9196c, (c1) ((u4) aVar.j()));
            return this;
        }

        public final a n(String str) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            a1.z((a1) this.f9196c, str);
            return this;
        }

        public final c1 o(int i) {
            return ((a1) this.f9196c).r(i);
        }

        public final List<c1> p() {
            return Collections.unmodifiableList(((a1) this.f9196c).s());
        }

        public final int q() {
            return ((a1) this.f9196c).A();
        }

        public final a r(int i) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            a1.u((a1) this.f9196c, i);
            return this;
        }

        public final String s() {
            return ((a1) this.f9196c).C();
        }

        public final long t() {
            return ((a1) this.f9196c).E();
        }

        public final long u() {
            return ((a1) this.f9196c).G();
        }
    }

    static {
        a1 a1Var = new a1();
        zzi = a1Var;
        u4.o(a1.class, a1Var);
    }

    public static void B(a1 a1Var, long j) {
        a1Var.zzc |= 4;
        a1Var.zzg = j;
    }

    public static a J() {
        return zzi.p();
    }

    public static void t(a1 a1Var) {
        Objects.requireNonNull(a1Var);
        a1Var.zzd = o6.f9095e;
    }

    public static void u(a1 a1Var, int i) {
        a1Var.L();
        a1Var.zzd.remove(i);
    }

    public static void v(a1 a1Var, int i, c1 c1Var) {
        Objects.requireNonNull(a1Var);
        c1Var.getClass();
        a1Var.L();
        a1Var.zzd.set(i, c1Var);
    }

    public static void w(a1 a1Var, long j) {
        a1Var.zzc |= 2;
        a1Var.zzf = j;
    }

    public static void x(a1 a1Var, c1 c1Var) {
        Objects.requireNonNull(a1Var);
        c1Var.getClass();
        a1Var.L();
        a1Var.zzd.add(c1Var);
    }

    public static void y(a1 a1Var, Iterable iterable) {
        a1Var.L();
        l3.f(iterable, a1Var.zzd);
    }

    public static void z(a1 a1Var, String str) {
        Objects.requireNonNull(a1Var);
        str.getClass();
        a1Var.zzc |= 1;
        a1Var.zze = str;
    }

    public final int A() {
        return this.zzd.size();
    }

    public final String C() {
        return this.zze;
    }

    public final boolean D() {
        return (this.zzc & 2) != 0;
    }

    public final long E() {
        return this.zzf;
    }

    public final boolean F() {
        return (this.zzc & 4) != 0;
    }

    public final long G() {
        return this.zzg;
    }

    public final boolean H() {
        return (this.zzc & 8) != 0;
    }

    public final int I() {
        return this.zzh;
    }

    public final void L() {
        b5<c1> b5Var = this.zzd;
        if (b5Var.zza()) {
            return;
        }
        this.zzd = u4.k(b5Var);
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new a1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", c1.class, "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                l6<a1> aVar = zzj;
                if (aVar == null) {
                    synchronized (a1.class) {
                        aVar = zzj;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzi);
                            zzj = aVar;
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

    public final c1 r(int i) {
        return this.zzd.get(i);
    }

    public final List<c1> s() {
        return this.zzd;
    }
}
