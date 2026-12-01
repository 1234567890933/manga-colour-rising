package c.d.b.a.e.d;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends u4<p0, a> implements f6 {
    private static final p0 zzh;
    private static volatile l6<p0> zzi;
    private int zzc;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private b5<String> zzg = o6.f9095e;

    public static final class a extends u4.b<p0, a> implements f6 {
        public a(q0 q0Var) {
            super(p0.zzh);
        }
    }

    public enum b implements y4 {
        UNKNOWN_MATCH_TYPE(0),
        REGEXP(1),
        BEGINS_WITH(2),
        ENDS_WITH(3),
        PARTIAL(4),
        EXACT(5),
        IN_LIST(6);


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9105b;

        b(int i) {
            this.f9105b = i;
        }

        public static b d(int i) {
            switch (i) {
                case 0:
                    return UNKNOWN_MATCH_TYPE;
                case 1:
                    return REGEXP;
                case 2:
                    return BEGINS_WITH;
                case 3:
                    return ENDS_WITH;
                case 4:
                    return PARTIAL;
                case 5:
                    return EXACT;
                case 6:
                    return IN_LIST;
                default:
                    return null;
            }
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f9105b + " name=" + name() + '>';
        }

        @Override // c.d.b.a.e.d.y4
        public final int zza() {
            return this.f9105b;
        }
    }

    static {
        p0 p0Var = new p0();
        zzh = p0Var;
        u4.o(p0.class, p0Var);
    }

    public static p0 z() {
        return zzh;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (q0.f9114a[i - 1]) {
            case 1:
                return new p0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzc", "zzd", w0.f9218a, "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                l6<p0> aVar = zzi;
                if (aVar == null) {
                    synchronized (p0.class) {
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

    public final boolean r() {
        return (this.zzc & 1) != 0;
    }

    public final b s() {
        b bVarD = b.d(this.zzd);
        return bVarD == null ? b.UNKNOWN_MATCH_TYPE : bVarD;
    }

    public final boolean t() {
        return (this.zzc & 2) != 0;
    }

    public final String u() {
        return this.zze;
    }

    public final boolean v() {
        return (this.zzc & 4) != 0;
    }

    public final boolean w() {
        return this.zzf;
    }

    public final List<String> x() {
        return this.zzg;
    }

    public final int y() {
        return this.zzg.size();
    }
}
