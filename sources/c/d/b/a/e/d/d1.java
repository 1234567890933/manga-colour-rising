package c.d.b.a.e.d;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends u4<d1, a> implements f6 {
    private static final d1 zzd;
    private static volatile l6<d1> zze;
    private b5<e1> zzc = o6.f9095e;

    public static final class a extends u4.b<d1, a> implements f6 {
        public a() {
            super(d1.zzd);
        }

        public a(k1 k1Var) {
            super(d1.zzd);
        }

        public final a k(e1.a aVar) {
            if (this.f9197d) {
                h();
                this.f9197d = false;
            }
            d1.t((d1) this.f9196c, (e1) ((u4) aVar.j()));
            return this;
        }
    }

    static {
        d1 d1Var = new d1();
        zzd = d1Var;
        u4.o(d1.class, d1Var);
    }

    public static void t(d1 d1Var, e1 e1Var) {
        Objects.requireNonNull(d1Var);
        b5<e1> b5Var = d1Var.zzc;
        if (!b5Var.zza()) {
            d1Var.zzc = u4.k(b5Var);
        }
        d1Var.zzc.add(e1Var);
    }

    public static a u() {
        return zzd.p();
    }

    @Override // c.d.b.a.e.d.u4
    public final Object m(int i, Object obj, Object obj2) {
        switch (k1.f9033a[i - 1]) {
            case 1:
                return new d1();
            case 2:
                return new a(null);
            case 3:
                return new q6(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", e1.class});
            case 4:
                return zzd;
            case 5:
                l6<d1> aVar = zze;
                if (aVar == null) {
                    synchronized (d1.class) {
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

    public final e1 r() {
        return this.zzc.get(0);
    }

    public final List<e1> s() {
        return this.zzc;
    }
}
