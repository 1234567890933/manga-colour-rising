package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends u4<p1, a> implements f6 {
    private static final p1 zzf;
    private static volatile l6<p1> zzg;
    private int zzc;
    private b5<q1> zzd = o6.f9095e;
    private n1 zze;

    public static final class a extends u4.b<p1, a> implements f6 {
        public a(r1 r1Var) {
            super(p1.zzf);
        }
    }

    static {
        p1 p1Var = new p1();
        zzf = p1Var;
        u4.o(p1.class, p1Var);
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (r1.f9137a[i - 1]) {
            case 1:
                return new p1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzc", "zzd", q1.class, "zze"});
            case 4:
                return zzf;
            case 5:
                l6<p1> aVar = zzg;
                if (aVar == null) {
                    synchronized (p1.class) {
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
