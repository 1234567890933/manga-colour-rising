package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g72 {
    public static final g72 f = new g72(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f4719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f4720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4722e;

    public g72() {
        this(0, new int[8], new Object[8], true);
    }

    public g72(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f4721d = -1;
        this.f4718a = i;
        this.f4719b = iArr;
        this.f4720c = objArr;
        this.f4722e = z;
    }

    public static g72 a() {
        return new g72(0, new int[8], new Object[8], true);
    }

    public final int b() {
        int iU;
        int iV;
        int iU2;
        int i = this.f4721d;
        if (i != -1) {
            return i;
        }
        int iU3 = 0;
        for (int i2 = 0; i2 < this.f4718a; i2++) {
            int i3 = this.f4719b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        x32 x32Var = (x32) this.f4720c[i2];
                        int iU4 = f42.u(i4 << 3);
                        int iM = x32Var.m();
                        iU3 = f42.u(iM) + iM + iU4 + iU3;
                    } else if (i5 == 3) {
                        int iS = f42.s(i4);
                        iU = iS + iS;
                        iV = ((g72) this.f4720c[i2]).b();
                    } else {
                        if (i5 != 5) {
                            int i6 = j52.f5329b;
                            throw new IllegalStateException(new i52());
                        }
                        ((Integer) this.f4720c[i2]).intValue();
                        iU2 = f42.u(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.f4720c[i2]).longValue();
                    iU2 = f42.u(i4 << 3) + 8;
                }
                iU3 = iU2 + iU3;
            } else {
                long jLongValue = ((Long) this.f4720c[i2]).longValue();
                iU = f42.u(i4 << 3);
                iV = f42.v(jLongValue);
            }
            iU3 = iV + iU + iU3;
        }
        this.f4721d = iU3;
        return iU3;
    }

    public final void c(int i, Object obj) {
        if (!this.f4722e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.f4718a;
        int[] iArr = this.f4719b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.f4719b = Arrays.copyOf(iArr, i3);
            this.f4720c = Arrays.copyOf(this.f4720c, i3);
        }
        int[] iArr2 = this.f4719b;
        int i4 = this.f4718a;
        iArr2[i4] = i;
        this.f4720c[i4] = obj;
        this.f4718a = i4 + 1;
    }

    public final void d(g42 g42Var) {
        if (this.f4718a != 0) {
            for (int i = 0; i < this.f4718a; i++) {
                int i2 = this.f4719b[i];
                Object obj = this.f4720c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    g42Var.f4699a.h(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    g42Var.f4699a.i(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    g42Var.f4699a.l(i3, (x32) obj);
                } else if (i4 == 3) {
                    g42Var.f4699a.d(i3, 3);
                    ((g72) obj).d(g42Var);
                    g42Var.f4699a.d(i3, 4);
                } else {
                    if (i4 != 5) {
                        int i5 = j52.f5329b;
                        throw new RuntimeException(new i52());
                    }
                    g42Var.f4699a.g(i3, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g72)) {
            return false;
        }
        g72 g72Var = (g72) obj;
        int i = this.f4718a;
        if (i == g72Var.f4718a) {
            int[] iArr = this.f4719b;
            int[] iArr2 = g72Var.f4719b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.f4720c;
            Object[] objArr2 = g72Var.f4720c;
            int i3 = this.f4718a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f4718a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f4719b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.f4720c;
        int i6 = this.f4718a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
