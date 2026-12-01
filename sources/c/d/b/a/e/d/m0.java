package c.d.b.a.e.d;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends u4<m0, a> implements f6 {
    private static final m0 zzh;
    private static volatile l6<m0> zzi;
    private int zzc;
    private p0 zzd;
    private n0 zze;
    private boolean zzf;
    private String zzg = "";

    public static final class a extends u4.b<m0, a> implements f6 {
        public a() {
            super(m0.zzh);
        }

        public a(q0 q0Var) {
            super(m0.zzh);
        }
    }

    static {
        m0 m0Var = new m0();
        zzh = m0Var;
        u4.o(m0.class, m0Var);
    }

    public static m0 A() {
        return zzh;
    }

    public static void r(m0 m0Var, String str) {
        Objects.requireNonNull(m0Var);
        str.getClass();
        m0Var.zzc |= 8;
        m0Var.zzg = str;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (q0.f9114a[i - 1]) {
            case 1:
                return new m0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                l6<m0> aVar = zzi;
                if (aVar == null) {
                    synchronized (m0.class) {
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

    public final boolean s() {
        return (this.zzc & 1) != 0;
    }

    public final p0 t() {
        p0 p0Var = this.zzd;
        return p0Var == null ? p0.z() : p0Var;
    }

    public final boolean u() {
        return (this.zzc & 2) != 0;
    }

    public final n0 v() {
        n0 n0Var = this.zze;
        return n0Var == null ? n0.B() : n0Var;
    }

    public final boolean w() {
        return (this.zzc & 4) != 0;
    }

    public final boolean x() {
        return this.zzf;
    }

    public final boolean y() {
        return (this.zzc & 8) != 0;
    }

    public final String z() {
        return this.zzg;
    }
}
