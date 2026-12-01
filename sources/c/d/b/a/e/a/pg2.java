package c.d.b.a.e.a;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class pg2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f6667a = {hk2.g("isom"), hk2.g("iso2"), hk2.g("iso3"), hk2.g("iso4"), hk2.g("iso5"), hk2.g("iso6"), hk2.g("avc1"), hk2.g("hvc1"), hk2.g("hev1"), hk2.g("mp41"), hk2.g("mp42"), hk2.g("3g2a"), hk2.g("3g2b"), hk2.g("3gr6"), hk2.g("3gs6"), hk2.g("3ge6"), hk2.g("3gg6"), hk2.g("M4V "), hk2.g("M4A "), hk2.g("f4v "), hk2.g("kddi"), hk2.g("M4VP"), hk2.g("qt  "), hk2.g("MSNV")};

    public static boolean a(if2 if2Var, boolean z) throws InterruptedException, EOFException {
        boolean z2;
        long j = if2Var.f5174b;
        if (j == -1 || j > 4096) {
            j = 4096;
        }
        int i = (int) j;
        dk2 dk2Var = new dk2(64);
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 < i) {
                dk2Var.a(8);
                if2Var.c(dk2Var.f4128a, 0, 8);
                long jK = dk2Var.k();
                int iL = dk2Var.l();
                int i3 = 16;
                if (jK == 1) {
                    if2Var.c(dk2Var.f4128a, 8, 8);
                    dk2Var.d(16);
                    jK = dk2Var.o();
                } else {
                    i3 = 8;
                }
                long j2 = i3;
                if (jK < j2) {
                    return false;
                }
                i2 += i3;
                if (iL != bg2.C) {
                    if (iL == bg2.L || iL == bg2.N) {
                        z2 = true;
                        return !z3 && z == z2;
                    }
                    if ((((long) i2) + jK) - j2 < i) {
                        int i4 = (int) (jK - j2);
                        i2 += i4;
                        if (iL == bg2.f3710b) {
                            if (i4 < 8) {
                                return false;
                            }
                            dk2Var.a(i4);
                            if2Var.c(dk2Var.f4128a, 0, i4);
                            int i5 = i4 >> 2;
                            for (int i6 = 0; i6 < i5; i6++) {
                                if (i6 != 1) {
                                    int iL2 = dk2Var.l();
                                    if ((iL2 >>> 8) != hk2.g("3gp")) {
                                        int[] iArr = f6667a;
                                        int length = iArr.length;
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= 24) {
                                                continue;
                                            } else if (iArr[i7] != iL2) {
                                                i7++;
                                            }
                                        }
                                    }
                                    z3 = true;
                                    break;
                                }
                                dk2Var.g(4);
                            }
                            if (!z3) {
                                return false;
                            }
                        } else if (i4 != 0) {
                            if2Var.d(i4, false);
                        }
                    }
                }
            }
            z2 = false;
            if (z3) {
            }
        }
    }
}
