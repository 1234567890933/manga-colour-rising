package c.d.b.a.e.d;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends u4<v0, a> implements f6 {
    private static final v0 zzf;
    private static volatile l6<v0> zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    public static final class a extends u4.b<v0, a> implements f6 {
        public a(x0 x0Var) {
            super(v0.zzf);
        }
    }

    static {
        v0 v0Var = new v0();
        zzf = v0Var;
        u4.o(v0.class, v0Var);
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (x0.f9230a[i - 1]) {
            case 1:
                return new v0();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                l6<v0> aVar = zzg;
                if (aVar == null) {
                    synchronized (v0.class) {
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

    public final String r() {
        return this.zzd;
    }

    public final String s() {
        return this.zze;
    }
}
