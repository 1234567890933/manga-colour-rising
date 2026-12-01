package c.d.b.a.e.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class i12 extends x42<i12, h12> implements c62 {
    private static final i12 zzf;
    private String zzb = "";
    private f52<l02> zze = k62.f5567e;

    static {
        i12 i12Var = new i12();
        zzf = i12Var;
        x42.t(i12.class, i12Var);
    }

    public static i12 w() {
        return zzf;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zzb", "zze", l02.class});
        }
        if (i2 == 3) {
            return new i12();
        }
        if (i2 == 4) {
            return new h12();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final List<l02> v() {
        return this.zze;
    }
}
