package c.d.b.a.e.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p02 extends x42<p02, m02> implements c62 {
    private static final p02 zzf;
    private int zzb;
    private f52<o02> zze = k62.f5567e;

    static {
        p02 p02Var = new p02();
        zzf = p02Var;
        x42.t(p02.class, p02Var);
    }

    public static p02 y(byte[] bArr, k42 k42Var) {
        x42 x42VarM = x42.m(zzf, bArr, 0, bArr.length, k42Var);
        x42.i(x42VarM);
        return (p02) x42VarM;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new l62(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzb", "zze", o02.class});
        }
        if (i2 == 3) {
            return new p02();
        }
        if (i2 == 4) {
            return new m02();
        }
        if (i2 != 5) {
            return null;
        }
        return zzf;
    }

    public final int v() {
        return this.zzb;
    }

    public final List<o02> w() {
        return this.zze;
    }

    public final int x() {
        return this.zze.size();
    }
}
