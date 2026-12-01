package c.d.b.a.e.d;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends u4<g1, a> implements f6 {
    private static final g1 zzg;
    private static volatile l6<g1> zzh;
    private c5 zzc;
    private c5 zzd;
    private b5<z0> zze;
    private b5<h1> zzf;

    public static final class a extends u4.b<g1, a> implements f6 {
        public a() {
            super(g1.zzg);
        }

        public a(k1 k1Var) {
            super(g1.zzg);
        }
    }

    static {
        g1 g1Var = new g1();
        zzg = g1Var;
        u4.o(g1.class, g1Var);
    }

    public g1() {
        s5 s5Var = s5.f9168e;
        this.zzc = s5Var;
        this.zzd = s5Var;
        o6<Object> o6Var = o6.f9095e;
        this.zze = o6Var;
        this.zzf = o6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A(g1 g1Var, Iterable iterable) {
        c5 c5Var = g1Var.zzd;
        if (!((o3) c5Var).f9088b) {
            g1Var.zzd = u4.l(c5Var);
        }
        l3.f(iterable, g1Var.zzd);
    }

    public static void C(g1 g1Var, Iterable iterable) {
        b5<z0> b5Var = g1Var.zze;
        if (!b5Var.zza()) {
            g1Var.zze = u4.k(b5Var);
        }
        l3.f(iterable, g1Var.zze);
    }

    public static void E(g1 g1Var, Iterable iterable) {
        b5<h1> b5Var = g1Var.zzf;
        if (!b5Var.zza()) {
            g1Var.zzf = u4.k(b5Var);
        }
        l3.f(iterable, g1Var.zzf);
    }

    public static a J() {
        return zzg.p();
    }

    public static g1 K() {
        return zzg;
    }

    public static void t(g1 g1Var) {
        Objects.requireNonNull(g1Var);
        g1Var.zzc = s5.f9168e;
    }

    public static void u(g1 g1Var, int i) {
        b5<z0> b5Var = g1Var.zze;
        if (!b5Var.zza()) {
            g1Var.zze = u4.k(b5Var);
        }
        g1Var.zze.remove(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void v(g1 g1Var, Iterable iterable) {
        c5 c5Var = g1Var.zzc;
        if (!((o3) c5Var).f9088b) {
            g1Var.zzc = u4.l(c5Var);
        }
        l3.f(iterable, g1Var.zzc);
    }

    public static void y(g1 g1Var) {
        Objects.requireNonNull(g1Var);
        g1Var.zzd = s5.f9168e;
    }

    public static void z(g1 g1Var, int i) {
        b5<h1> b5Var = g1Var.zzf;
        if (!b5Var.zza()) {
            g1Var.zzf = u4.k(b5Var);
        }
        g1Var.zzf.remove(i);
    }

    public final List<Long> B() {
        return this.zzd;
    }

    public final int D() {
        return ((s5) this.zzd).size();
    }

    public final List<z0> F() {
        return this.zze;
    }

    public final int G() {
        return this.zze.size();
    }

    public final List<h1> H() {
        return this.zzf;
    }

    public final int I() {
        return this.zzf.size();
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new g1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzg, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzc", "zzd", "zze", z0.class, "zzf", h1.class});
            case 4:
                return zzg;
            case 5:
                l6<g1> aVar = zzh;
                if (aVar == null) {
                    synchronized (g1.class) {
                        aVar = zzh;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzg);
                            zzh = aVar;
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

    public final z0 r(int i) {
        return this.zze.get(i);
    }

    public final List<Long> s() {
        return this.zzc;
    }

    public final int w() {
        return ((s5) this.zzc).size();
    }

    public final h1 x(int i) {
        return this.zzf.get(i);
    }
}
