package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class f1 extends u4<f1, a> implements f6 {
    private static final f1 zzf;
    private static volatile l6<f1> zzg;
    private int zzc;
    private int zzd = 1;
    private b5<b1> zze = o6.f9095e;

    public static final class a extends u4.b<f1, a> implements f6 {
        public a(k1 k1Var) {
            super(f1.zzf);
        }
    }

    public enum b implements y4 {
        RADS(1),
        PROVISIONING(2);


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8952b;

        b(int i) {
            this.f8952b = i;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "<" + b.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f8952b + " name=" + name() + '>';
        }

        @Override // c.d.b.a.e.d.y4
        public final int zza() {
            return this.f8952b;
        }
    }

    static {
        f1 f1Var = new f1();
        zzf = f1Var;
        u4.o(f1.class, f1Var);
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new f1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zzc", "zzd", m1.f9059a, "zze", b1.class});
            case 4:
                return zzf;
            case 5:
                l6<f1> aVar = zzg;
                if (aVar == null) {
                    synchronized (f1.class) {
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
}
