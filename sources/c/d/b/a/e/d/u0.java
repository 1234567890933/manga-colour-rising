package c.d.b.a.e.d;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends u4<u0, a> implements f6 {
    private static final u0 zzm;
    private static volatile l6<u0> zzn;
    private int zzc;
    private long zzd;
    private String zze = "";
    private int zzf;
    private b5<v0> zzg;
    private b5<t0> zzh;
    private b5<k0> zzi;
    private String zzj;
    private boolean zzk;
    private b5<p1> zzl;

    public static final class a extends u4.b<u0, a> implements f6 {
        public a() {
            super(u0.zzm);
        }

        public a(x0 x0Var) {
            super(u0.zzm);
        }
    }

    static {
        u0 u0Var = new u0();
        zzm = u0Var;
        u4.o(u0.class, u0Var);
    }

    public u0() {
        o6<Object> o6Var = o6.f9095e;
        this.zzg = o6Var;
        this.zzh = o6Var;
        this.zzi = o6Var;
        this.zzj = "";
        this.zzl = o6Var;
    }

    public static a C() {
        return zzm.p();
    }

    public static u0 D() {
        return zzm;
    }

    public static void s(u0 u0Var) {
        Objects.requireNonNull(u0Var);
        u0Var.zzi = o6.f9095e;
    }

    public static void t(u0 u0Var, int i, t0 t0Var) {
        Objects.requireNonNull(u0Var);
        b5<t0> b5Var = u0Var.zzh;
        if (!b5Var.zza()) {
            u0Var.zzh = u4.k(b5Var);
        }
        u0Var.zzh.set(i, t0Var);
    }

    public final List<k0> A() {
        return this.zzi;
    }

    public final boolean B() {
        return this.zzk;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (x0.f9230a[i - 1]) {
            case 1:
                return new u0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", v0.class, "zzh", t0.class, "zzi", k0.class, "zzj", "zzk", "zzl", p1.class});
            case 4:
                return zzm;
            case 5:
                l6<u0> aVar = zzn;
                if (aVar == null) {
                    synchronized (u0.class) {
                        aVar = zzn;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzm);
                            zzn = aVar;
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

    public final t0 r(int i) {
        return this.zzh.get(i);
    }

    public final boolean u() {
        return (this.zzc & 1) != 0;
    }

    public final long v() {
        return this.zzd;
    }

    public final boolean w() {
        return (this.zzc & 2) != 0;
    }

    public final String x() {
        return this.zze;
    }

    public final List<v0> y() {
        return this.zzg;
    }

    public final int z() {
        return this.zzh.size();
    }
}
