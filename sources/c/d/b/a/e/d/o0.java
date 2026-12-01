package c.d.b.a.e.d;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends u4<o0, a> implements f6 {
    private static final o0 zzj;
    private static volatile l6<o0> zzk;
    private int zzc;
    private int zzd;
    private String zze = "";
    private m0 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    public static final class a extends u4.b<o0, a> implements f6 {
        public a() {
            super(o0.zzj);
        }

        public a(q0 q0Var) {
            super(o0.zzj);
        }
    }

    static {
        o0 o0Var = new o0();
        zzj = o0Var;
        u4.o(o0.class, o0Var);
    }

    public static a A() {
        return zzj.p();
    }

    public static void r(o0 o0Var, String str) {
        Objects.requireNonNull(o0Var);
        str.getClass();
        o0Var.zzc |= 2;
        o0Var.zze = str;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (q0.f9114a[i - 1]) {
            case 1:
                return new o0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                l6<o0> aVar = zzk;
                if (aVar == null) {
                    synchronized (o0.class) {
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

    public final boolean s() {
        return (this.zzc & 1) != 0;
    }

    public final int t() {
        return this.zzd;
    }

    public final String u() {
        return this.zze;
    }

    public final m0 v() {
        m0 m0Var = this.zzf;
        return m0Var == null ? m0.A() : m0Var;
    }

    public final boolean w() {
        return this.zzg;
    }

    public final boolean x() {
        return this.zzh;
    }

    public final boolean y() {
        return (this.zzc & 32) != 0;
    }

    public final boolean z() {
        return this.zzi;
    }
}
