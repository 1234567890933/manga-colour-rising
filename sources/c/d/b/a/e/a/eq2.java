package c.d.b.a.e.a;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class eq2 extends x42<eq2, dq2> implements c62 {
    private static final c52<Integer, uo2> zzj = new cq2();
    private static final eq2 zzr;
    private int zzb;
    private long zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private b52 zzi = y42.f8499e;
    private zp2 zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;

    static {
        eq2 eq2Var = new eq2();
        zzr = eq2Var;
        x42.t(eq2.class, eq2Var);
    }

    public static eq2 K(byte[] bArr) throws j52 {
        x42 x42VarM = x42.m(zzr, bArr, 0, bArr.length, k42.a());
        x42.i(x42VarM);
        return (eq2) x42VarM;
    }

    public static dq2 L() {
        return zzr.o();
    }

    public static /* synthetic */ void N(eq2 eq2Var, long j) {
        eq2Var.zzb |= 1;
        eq2Var.zze = j;
    }

    public static void O(eq2 eq2Var, kp2 kp2Var) {
        eq2Var.zzf = kp2Var.f5696b;
        eq2Var.zzb |= 2;
    }

    public static /* synthetic */ void P(eq2 eq2Var, long j) {
        eq2Var.zzb |= 4;
        eq2Var.zzg = j;
    }

    public static /* synthetic */ void Q(eq2 eq2Var, long j) {
        eq2Var.zzb |= 8;
        eq2Var.zzh = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void R(eq2 eq2Var, Iterable iterable) {
        b52 b52Var = eq2Var.zzi;
        if (!((i32) b52Var).f5119b) {
            eq2Var.zzi = x42.k(b52Var);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            uo2 uo2Var = (uo2) it.next();
            ((y42) eq2Var.zzi).k(uo2Var.f7766b);
        }
    }

    public static /* synthetic */ void S(eq2 eq2Var, zp2 zp2Var) {
        zp2Var.getClass();
        eq2Var.zzk = zp2Var;
        eq2Var.zzb |= 16;
    }

    public static void T(eq2 eq2Var, kp2 kp2Var) {
        eq2Var.zzl = kp2Var.f5696b;
        eq2Var.zzb |= 32;
    }

    public static void U(eq2 eq2Var, kp2 kp2Var) {
        eq2Var.zzm = kp2Var.f5696b;
        eq2Var.zzb |= 64;
    }

    public static void V(eq2 eq2Var, kp2 kp2Var) {
        eq2Var.zzn = kp2Var.f5696b;
        eq2Var.zzb |= 128;
    }

    public static /* synthetic */ void W(eq2 eq2Var, int i) {
        eq2Var.zzb |= 256;
        eq2Var.zzo = i;
    }

    public static void v(eq2 eq2Var, kp2 kp2Var) {
        eq2Var.zzp = kp2Var.f5696b;
        eq2Var.zzb |= 512;
    }

    public static void w(eq2 eq2Var, hq2 hq2Var) {
        eq2Var.zzq = hq2Var.f5066b;
        eq2Var.zzb |= 1024;
    }

    public final long A() {
        return this.zzh;
    }

    public final List<uo2> B() {
        return new d52(this.zzi, zzj);
    }

    public final zp2 C() {
        zp2 zp2Var = this.zzk;
        return zp2Var == null ? zp2.A() : zp2Var;
    }

    public final kp2 D() {
        kp2 kp2VarD = kp2.d(this.zzl);
        return kp2VarD == null ? kp2.ENUM_FALSE : kp2VarD;
    }

    public final kp2 F() {
        kp2 kp2VarD = kp2.d(this.zzm);
        return kp2VarD == null ? kp2.ENUM_FALSE : kp2VarD;
    }

    public final kp2 G() {
        kp2 kp2VarD = kp2.d(this.zzn);
        return kp2VarD == null ? kp2.ENUM_FALSE : kp2VarD;
    }

    public final int H() {
        return this.zzo;
    }

    public final kp2 I() {
        kp2 kp2VarD = kp2.d(this.zzp);
        return kp2VarD == null ? kp2.ENUM_FALSE : kp2VarD;
    }

    public final hq2 J() {
        hq2 hq2VarD = hq2.d(this.zzq);
        return hq2VarD == null ? hq2.UNSPECIFIED : hq2VarD;
    }

    @Override // c.d.b.a.e.a.x42
    public final Object u(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            a52 a52Var = jp2.f5462a;
            return new l62(zzr, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဌ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005\u001e\u0006ဉ\u0004\u0007ဌ\u0005\bဌ\u0006\tဌ\u0007\nင\b\u000bဌ\t\fဌ\n", new Object[]{"zzb", "zze", "zzf", a52Var, "zzg", "zzh", "zzi", to2.f7548a, "zzk", "zzl", a52Var, "zzm", a52Var, "zzn", a52Var, "zzo", "zzp", a52Var, "zzq", gq2.f4847a});
        }
        if (i2 == 3) {
            return new eq2();
        }
        do2 do2Var = null;
        if (i2 == 4) {
            return new dq2(do2Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzr;
    }

    public final long x() {
        return this.zze;
    }

    public final kp2 y() {
        kp2 kp2VarD = kp2.d(this.zzf);
        return kp2VarD == null ? kp2.ENUM_FALSE : kp2VarD;
    }

    public final long z() {
        return this.zzg;
    }
}
