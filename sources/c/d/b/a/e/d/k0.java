package c.d.b.a.e.d;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends u4<k0, a> implements f6 {
    private static final k0 zzi;
    private static volatile l6<k0> zzj;
    private int zzc;
    private int zzd;
    private b5<o0> zze;
    private b5<l0> zzf;
    private boolean zzg;
    private boolean zzh;

    public static final class a extends u4.b<k0, a> implements f6 {
        public a() {
            super(k0.zzi);
        }

        public a(q0 q0Var) {
            super(k0.zzi);
        }
    }

    static {
        k0 k0Var = new k0();
        zzi = k0Var;
        u4.o(k0.class, k0Var);
    }

    public k0() {
        o6<Object> o6Var = o6.f9095e;
        this.zze = o6Var;
        this.zzf = o6Var;
    }

    public static void s(k0 k0Var, int i, l0 l0Var) {
        Objects.requireNonNull(k0Var);
        b5<l0> b5Var = k0Var.zzf;
        if (!b5Var.zza()) {
            k0Var.zzf = u4.k(b5Var);
        }
        k0Var.zzf.set(i, l0Var);
    }

    public static void t(k0 k0Var, int i, o0 o0Var) {
        Objects.requireNonNull(k0Var);
        b5<o0> b5Var = k0Var.zze;
        if (!b5Var.zza()) {
            k0Var.zze = u4.k(b5Var);
        }
        k0Var.zze.set(i, o0Var);
    }

    public final int A() {
        return this.zzf.size();
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (q0.f9114a[i - 1]) {
            case 1:
                return new k0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzc", "zzd", "zze", o0.class, "zzf", l0.class, "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                l6<k0> aVar = zzj;
                if (aVar == null) {
                    synchronized (k0.class) {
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

    public final o0 r(int i) {
        return this.zze.get(i);
    }

    public final boolean u() {
        return (this.zzc & 1) != 0;
    }

    public final int v() {
        return this.zzd;
    }

    public final l0 w(int i) {
        return this.zzf.get(i);
    }

    public final List<o0> x() {
        return this.zze;
    }

    public final int y() {
        return this.zze.size();
    }

    public final List<l0> z() {
        return this.zzf;
    }
}
