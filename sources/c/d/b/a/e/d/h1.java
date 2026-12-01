package c.d.b.a.e.d;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends u4<h1, a> implements f6 {
    private static final h1 zzf;
    private static volatile l6<h1> zzg;
    private int zzc;
    private int zzd;
    private c5 zze = s5.f9168e;

    public static final class a extends u4.b<h1, a> implements f6 {
        public a() {
            super(h1.zzf);
        }

        public a(k1 k1Var) {
            super(h1.zzf);
        }
    }

    static {
        h1 h1Var = new h1();
        zzf = h1Var;
        u4.o(h1.class, h1Var);
    }

    public static void s(h1 h1Var, int i) {
        h1Var.zzc |= 1;
        h1Var.zzd = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void t(h1 h1Var, Iterable iterable) {
        c5 c5Var = h1Var.zze;
        if (!((o3) c5Var).f9088b) {
            h1Var.zze = u4.l(c5Var);
        }
        l3.f(iterable, h1Var.zze);
    }

    public static a y() {
        return zzf.p();
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new h1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                l6<h1> aVar = zzg;
                if (aVar == null) {
                    synchronized (h1.class) {
                        aVar = zzg;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzf);
                            zzg = aVar;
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

    public final long r(int i) {
        s5 s5Var = (s5) this.zze;
        s5Var.m(i);
        return s5Var.f9169c[i];
    }

    public final boolean u() {
        return (this.zzc & 1) != 0;
    }

    public final int v() {
        return this.zzd;
    }

    public final List<Long> w() {
        return this.zze;
    }

    public final int x() {
        return ((s5) this.zze).size();
    }
}
