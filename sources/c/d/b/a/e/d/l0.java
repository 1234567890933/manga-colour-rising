package c.d.b.a.e.d;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends u4<l0, a> implements f6 {
    private static final l0 zzl;
    private static volatile l6<l0> zzm;
    private int zzc;
    private int zzd;
    private String zze = "";
    private b5<m0> zzf = o6.f9095e;
    private boolean zzg;
    private n0 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    public static final class a extends u4.b<l0, a> implements f6 {
        public a() {
            super(l0.zzl);
        }

        public a(q0 q0Var) {
            super(l0.zzl);
        }
    }

    static {
        l0 l0Var = new l0();
        zzl = l0Var;
        u4.o(l0.class, l0Var);
    }

    public static a F() {
        return zzl.p();
    }

    public static void s(l0 l0Var, int i, m0 m0Var) {
        Objects.requireNonNull(l0Var);
        m0Var.getClass();
        b5<m0> b5Var = l0Var.zzf;
        if (!b5Var.zza()) {
            l0Var.zzf = u4.k(b5Var);
        }
        l0Var.zzf.set(i, m0Var);
    }

    public static void t(l0 l0Var, String str) {
        Objects.requireNonNull(l0Var);
        str.getClass();
        l0Var.zzc |= 2;
        l0Var.zze = str;
    }

    public final n0 A() {
        n0 n0Var = this.zzh;
        return n0Var == null ? n0.B() : n0Var;
    }

    public final boolean B() {
        return this.zzi;
    }

    public final boolean C() {
        return this.zzj;
    }

    public final boolean D() {
        return (this.zzc & 64) != 0;
    }

    public final boolean E() {
        return this.zzk;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (q0.f9114a[i - 1]) {
            case 1:
                return new l0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", m0.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                l6<l0> aVar = zzm;
                if (aVar == null) {
                    synchronized (l0.class) {
                        aVar = zzm;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzl);
                            zzm = aVar;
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

    public final m0 r(int i) {
        return this.zzf.get(i);
    }

    public final boolean u() {
        return (this.zzc & 1) != 0;
    }

    public final int v() {
        return this.zzd;
    }

    public final String w() {
        return this.zze;
    }

    public final List<m0> x() {
        return this.zzf;
    }

    public final int y() {
        return this.zzf.size();
    }

    public final boolean z() {
        return (this.zzc & 8) != 0;
    }
}
