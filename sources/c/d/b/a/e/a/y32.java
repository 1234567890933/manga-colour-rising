package c.d.b.a.e.a;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class y32 extends a42 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f8486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8488e;
    public int f;
    public final int g;
    public int h;
    public int i = Integer.MAX_VALUE;

    public /* synthetic */ y32(byte[] bArr, int i, int i2) {
        this.f8486c = bArr;
        this.f8487d = i2 + i;
        this.f = i;
        this.g = i;
    }

    public final byte A() throws j52 {
        int i = this.f;
        if (i == this.f8487d) {
            throw j52.a();
        }
        byte[] bArr = this.f8486c;
        this.f = i + 1;
        return bArr[i];
    }

    public final void B(int i) throws j52 {
        if (i >= 0) {
            int i2 = this.f8487d;
            int i3 = this.f;
            if (i <= i2 - i3) {
                this.f = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw j52.a();
        }
        throw j52.b();
    }

    public final void C() {
        int i = this.f8487d + this.f8488e;
        this.f8487d = i;
        int i2 = i - this.g;
        int i3 = this.i;
        if (i2 <= i3) {
            this.f8488e = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f8488e = i4;
        this.f8487d = i - i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if (r2[r3] >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int D() {
        int i;
        int i2 = this.f;
        int i3 = this.f8487d;
        if (i3 != i2) {
            byte[] bArr = this.f8486c;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f = i4;
                return b2;
            }
            if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b2 ^ (bArr[i4] << 7);
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            byte b3 = bArr[i5];
                            i = (i9 ^ (b3 << 28)) ^ 266354560;
                            if (b3 < 0) {
                                i5 = i7 + 1;
                                if (bArr[i7] < 0) {
                                    i7 = i5 + 1;
                                    if (bArr[i5] < 0) {
                                        i5 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            i7 = i5 + 1;
                                            if (bArr[i5] < 0) {
                                                i5 = i7 + 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i5 = i7;
                }
                this.f = i5;
                return i;
            }
        }
        return (int) F();
    }

    public final long E() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = this.f;
        int i3 = this.f8487d;
        if (i3 != i2) {
            byte[] bArr = this.f8486c;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.f = i4;
                return b2;
            }
            if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b2 ^ (bArr[i4] << 7);
                if (i6 >= 0) {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 < 0) {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i5 + 1;
                            long j5 = (((long) bArr[i5]) << 28) ^ ((long) i9);
                            if (j5 >= 0) {
                                j4 = 266354560;
                            } else {
                                int i10 = i7 + 1;
                                long j6 = j5 ^ (((long) bArr[i7]) << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i7 = i10 + 1;
                                    j5 = j6 ^ (((long) bArr[i10]) << 42);
                                    if (j5 >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        i10 = i7 + 1;
                                        j6 = j5 ^ (((long) bArr[i7]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i7 = i10 + 1;
                                            j = (j6 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j < 0) {
                                                i10 = i7 + 1;
                                                if (bArr[i7] >= 0) {
                                                    j2 = j;
                                                }
                                            }
                                        }
                                        i5 = i10;
                                    }
                                }
                                j2 = j3 ^ j6;
                                i5 = i10;
                            }
                            j = j5 ^ j4;
                        }
                        this.f = i5;
                        return j2;
                    }
                    j = i8 ^ 16256;
                    i5 = i7;
                    j2 = j;
                    this.f = i5;
                    return j2;
                }
                i = i6 ^ (-128);
                j2 = i;
                this.f = i5;
                return j2;
            }
        }
        return F();
    }

    public final long F() throws j52 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bA = A();
            j |= ((long) (bA & 127)) << i;
            if ((bA & 128) == 0) {
                return j;
            }
        }
        throw j52.c();
    }

    public final int G() throws j52 {
        int i = this.f;
        if (this.f8487d - i < 4) {
            throw j52.a();
        }
        byte[] bArr = this.f8486c;
        this.f = i + 4;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long H() throws j52 {
        int i = this.f;
        if (this.f8487d - i < 8) {
            throw j52.a();
        }
        byte[] bArr = this.f8486c;
        this.f = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    @Override // c.d.b.a.e.a.a42
    public final void a(int i) {
        this.i = i;
        C();
    }

    @Override // c.d.b.a.e.a.a42
    public final boolean b() {
        return this.f == this.f8487d;
    }

    @Override // c.d.b.a.e.a.a42
    public final int c() {
        return this.f - this.g;
    }

    @Override // c.d.b.a.e.a.a42
    public final int f() throws j52 {
        if (b()) {
            this.h = 0;
            return 0;
        }
        int iD = D();
        this.h = iD;
        if ((iD >>> 3) != 0) {
            return iD;
        }
        throw j52.d();
    }

    @Override // c.d.b.a.e.a.a42
    public final void g(int i) throws j52 {
        if (this.h != i) {
            throw j52.e();
        }
    }

    @Override // c.d.b.a.e.a.a42
    public final boolean h(int i) throws j52 {
        int iF;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.f8487d - this.f < 10) {
                while (i3 < 10) {
                    if (A() < 0) {
                        i3++;
                    }
                }
                throw j52.c();
            }
            while (i3 < 10) {
                byte[] bArr = this.f8486c;
                int i4 = this.f;
                this.f = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw j52.c();
            return true;
        }
        if (i2 == 1) {
            B(8);
            return true;
        }
        if (i2 == 2) {
            B(D());
            return true;
        }
        if (i2 == 3) {
            do {
                iF = f();
                if (iF == 0) {
                    break;
                }
            } while (h(iF));
            g(((i >>> 3) << 3) | 4);
            return true;
        }
        if (i2 == 4) {
            return false;
        }
        if (i2 == 5) {
            B(4);
            return true;
        }
        int i5 = j52.f5329b;
        throw new i52();
    }

    @Override // c.d.b.a.e.a.a42
    public final double i() {
        return Double.longBitsToDouble(H());
    }

    @Override // c.d.b.a.e.a.a42
    public final float j() {
        return Float.intBitsToFloat(G());
    }

    @Override // c.d.b.a.e.a.a42
    public final long k() {
        return E();
    }

    @Override // c.d.b.a.e.a.a42
    public final long l() {
        return E();
    }

    @Override // c.d.b.a.e.a.a42
    public final int m() {
        return D();
    }

    @Override // c.d.b.a.e.a.a42
    public final long n() {
        return H();
    }

    @Override // c.d.b.a.e.a.a42
    public final int o() {
        return G();
    }

    @Override // c.d.b.a.e.a.a42
    public final boolean p() {
        return E() != 0;
    }

    @Override // c.d.b.a.e.a.a42
    public final String q() throws j52 {
        int iD = D();
        if (iD > 0) {
            int i = this.f8487d;
            int i2 = this.f;
            if (iD <= i - i2) {
                String str = new String(this.f8486c, i2, iD, h52.f4926a);
                this.f += iD;
                return str;
            }
        }
        if (iD == 0) {
            return "";
        }
        if (iD < 0) {
            throw j52.b();
        }
        throw j52.a();
    }

    @Override // c.d.b.a.e.a.a42
    public final String r() throws j52 {
        int iD = D();
        if (iD > 0) {
            int i = this.f8487d;
            int i2 = this.f;
            if (iD <= i - i2) {
                String strC = v72.c(this.f8486c, i2, iD);
                this.f += iD;
                return strC;
            }
        }
        if (iD == 0) {
            return "";
        }
        if (iD <= 0) {
            throw j52.b();
        }
        throw j52.a();
    }

    @Override // c.d.b.a.e.a.a42
    public final x32 s() throws j52 {
        int iD = D();
        if (iD > 0) {
            int i = this.f8487d;
            int i2 = this.f;
            if (iD <= i - i2) {
                x32 x32VarB = x32.B(this.f8486c, i2, iD);
                this.f += iD;
                return x32VarB;
            }
        }
        if (iD == 0) {
            return x32.f8300c;
        }
        if (iD > 0) {
            int i3 = this.f8487d;
            int i4 = this.f;
            if (iD <= i3 - i4) {
                int i5 = iD + i4;
                this.f = i5;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f8486c, i4, i5);
                x32 x32Var = x32.f8300c;
                return new u32(bArrCopyOfRange);
            }
        }
        if (iD <= 0) {
            throw j52.b();
        }
        throw j52.a();
    }

    @Override // c.d.b.a.e.a.a42
    public final int t() {
        return D();
    }

    @Override // c.d.b.a.e.a.a42
    public final int u() {
        return D();
    }

    @Override // c.d.b.a.e.a.a42
    public final int v() {
        return G();
    }

    @Override // c.d.b.a.e.a.a42
    public final long w() {
        return H();
    }

    @Override // c.d.b.a.e.a.a42
    public final int x() {
        return a42.d(D());
    }

    @Override // c.d.b.a.e.a.a42
    public final long y() {
        return a42.e(E());
    }

    @Override // c.d.b.a.e.a.a42
    public final int z(int i) {
        if (i < 0) {
            throw j52.b();
        }
        int i2 = (this.f - this.g) + i;
        int i3 = this.i;
        if (i2 > i3) {
            throw j52.a();
        }
        this.i = i2;
        C();
        return i3;
    }
}
