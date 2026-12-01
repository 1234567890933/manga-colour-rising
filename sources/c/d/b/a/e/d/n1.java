package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends u4<n1, a> implements f6 {
    private static final n1 zzd;
    private static volatile l6<n1> zze;
    private b5<o1> zzc = o6.f9095e;

    public static final class a extends u4.b<n1, a> implements f6 {
        public a(r1 r1Var) {
            super(n1.zzd);
        }
    }

    static {
        n1 n1Var = new n1();
        zzd = n1Var;
        u4.o(n1.class, n1Var);
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (r1.f9137a[i - 1]) {
            case 1:
                return new n1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", o1.class});
            case 4:
                return zzd;
            case 5:
                l6<n1> aVar = zze;
                if (aVar == null) {
                    synchronized (n1.class) {
                        aVar = zze;
                        if (aVar == null) {
                            aVar = new u4.a<>(zzd);
                            zze = aVar;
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
