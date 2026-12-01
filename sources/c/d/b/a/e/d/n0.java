package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends u4<n0, b> implements f6 {
    private static final n0 zzi;
    private static volatile l6<n0> zzj;
    private int zzc;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    public enum a implements y4 {
        UNKNOWN_COMPARISON_TYPE(0),
        LESS_THAN(1),
        GREATER_THAN(2),
        EQUAL(3),
        BETWEEN(4);


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9075b;

        a(int i) {
            this.f9075b = i;
        }

        public static a d(int i) {
            if (i == 0) {
                return UNKNOWN_COMPARISON_TYPE;
            }
            if (i == 1) {
                return LESS_THAN;
            }
            if (i == 2) {
                return GREATER_THAN;
            }
            if (i == 3) {
                return EQUAL;
            }
            if (i != 4) {
                return null;
            }
            return BETWEEN;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + a.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f9075b + " name=" + name() + '>';
        }

        @Override // c.d.b.a.e.d.y4
        public final int zza() {
            return this.f9075b;
        }
    }

    public static final class b extends u4.b<n0, b> implements f6 {
        public b(q0 q0Var) {
            super(n0.zzi);
        }
    }

    static {
        n0 n0Var = new n0();
        zzi = n0Var;
        u4.o(n0.class, n0Var);
    }

    public static n0 B() {
        return zzi;
    }

    public final String A() {
        return this.zzh;
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (q0.f9114a[i - 1]) {
            case 1:
                return new n0();
            case 2:
                return new b(null);
            case 3:
                return new q6(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzc", "zzd", r0.f9136a, "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                l6<n0> aVar = zzj;
                if (aVar == null) {
                    synchronized (n0.class) {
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

    public final boolean r() {
        return (this.zzc & 1) != 0;
    }

    public final a s() {
        a aVarD = a.d(this.zzd);
        return aVarD == null ? a.UNKNOWN_COMPARISON_TYPE : aVarD;
    }

    public final boolean t() {
        return (this.zzc & 2) != 0;
    }

    public final boolean u() {
        return this.zze;
    }

    public final boolean v() {
        return (this.zzc & 4) != 0;
    }

    public final String w() {
        return this.zzf;
    }

    public final boolean x() {
        return (this.zzc & 8) != 0;
    }

    public final String y() {
        return this.zzg;
    }

    public final boolean z() {
        return (this.zzc & 16) != 0;
    }
}
