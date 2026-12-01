package c.d.b.a.e.a;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z32 extends a42 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InputStream f8686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f8687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8688e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j = Integer.MAX_VALUE;

    public z32(InputStream inputStream) {
        Charset charset = h52.f4926a;
        this.f8686c = inputStream;
        this.f8687d = new byte[4096];
        this.f8688e = 0;
        this.g = 0;
        this.i = 0;
    }

    public final byte A() throws j52 {
        if (this.g == this.f8688e) {
            D(1);
        }
        byte[] bArr = this.f8687d;
        int i = this.g;
        this.g = i + 1;
        return bArr[i];
    }

    public final void B(int i) throws j52 {
        int i2 = this.f8688e;
        int i3 = this.g;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.g = i3 + i;
            return;
        }
        if (i < 0) {
            throw j52.b();
        }
        int i5 = this.i;
        int i6 = i5 + i3;
        int i7 = this.j;
        if (i6 + i > i7) {
            B((i7 - i5) - i3);
            throw j52.a();
        }
        this.i = i6;
        this.f8688e = 0;
        this.g = 0;
        while (i4 < i) {
            try {
                long j = i - i4;
                long jSkip = this.f8686c.skip(j);
                if (jSkip < 0 || jSkip > j) {
                    String strValueOf = String.valueOf(this.f8686c.getClass());
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 92);
                    sb.append(strValueOf);
                    sb.append("#skip returned invalid result: ");
                    sb.append(jSkip);
                    sb.append("\nThe InputStream implementation is buggy.");
                    throw new IllegalStateException(sb.toString());
                }
                if (jSkip == 0) {
                    break;
                } else {
                    i4 += (int) jSkip;
                }
            } finally {
                this.i += i4;
                C();
            }
        }
        if (i4 >= i) {
            return;
        }
        int i8 = this.f8688e;
        int i9 = i8 - this.g;
        this.g = i8;
        while (true) {
            D(1);
            int i10 = i - i9;
            int i11 = this.f8688e;
            if (i10 <= i11) {
                this.g = i10;
                return;
            } else {
                i9 += i11;
                this.g = i11;
            }
        }
    }

    public final void C() {
        int i = this.f8688e + this.f;
        this.f8688e = i;
        int i2 = this.i + i;
        int i3 = this.j;
        if (i2 <= i3) {
            this.f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f = i4;
        this.f8688e = i - i4;
    }

    public final void D(int i) throws j52 {
        if (E(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.i) - this.g) {
            throw j52.a();
        }
        throw new j52("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final boolean E(int i) throws IOException {
        int i2 = this.g;
        int i3 = this.f8688e;
        if (i2 + i <= i3) {
            StringBuilder sb = new StringBuilder(77);
            sb.append("refillBuffer() called when ");
            sb.append(i);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        int i4 = this.i;
        if (i > (Integer.MAX_VALUE - i4) - i2 || i4 + i2 + i > this.j) {
            return false;
        }
        if (i2 > 0) {
            if (i3 > i2) {
                byte[] bArr = this.f8687d;
                System.arraycopy(bArr, i2, bArr, 0, i3 - i2);
            }
            i4 = this.i + i2;
            this.i = i4;
            i3 = this.f8688e - i2;
            this.f8688e = i3;
            this.g = 0;
        }
        int i5 = this.f8686c.read(this.f8687d, i3, Math.min(4096 - i3, (Integer.MAX_VALUE - i4) - i3));
        if (i5 == 0 || i5 < -1 || i5 > 4096) {
            String strValueOf = String.valueOf(this.f8686c.getClass());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 91);
            sb2.append(strValueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(i5);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        }
        if (i5 <= 0) {
            return false;
        }
        this.f8688e += i5;
        C();
        if (this.f8688e >= i) {
            return true;
        }
        return E(i);
    }

    public final byte[] F(int i, boolean z) throws IOException {
        byte[] bArrG = G(i);
        if (bArrG != null) {
            return bArrG;
        }
        int i2 = this.g;
        int i3 = this.f8688e;
        int i4 = i3 - i2;
        this.i += i3;
        this.g = 0;
        this.f8688e = 0;
        List<byte[]> listH = H(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f8687d, i2, bArr, 0, i4);
        for (byte[] bArr2 : (ArrayList) listH) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    public final byte[] G(int i) throws IOException {
        if (i == 0) {
            return h52.f4927b;
        }
        if (i < 0) {
            throw j52.b();
        }
        int i2 = this.i;
        int i3 = this.g;
        int i4 = i2 + i3 + i;
        if ((-2147483647) + i4 > 0) {
            throw new j52("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.j;
        if (i4 > i5) {
            B((i5 - i2) - i3);
            throw j52.a();
        }
        int i6 = this.f8688e - i3;
        int i7 = i - i6;
        if (i7 >= 4096 && i7 > this.f8686c.available()) {
            return null;
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f8687d, this.g, bArr, 0, i6);
        this.i += this.f8688e;
        this.g = 0;
        this.f8688e = 0;
        while (i6 < i) {
            int i8 = this.f8686c.read(bArr, i6, i - i6);
            if (i8 == -1) {
                throw j52.a();
            }
            this.i += i8;
            i6 += i8;
        }
        return bArr;
    }

    public final List<byte[]> H(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.f8686c.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw j52.a();
                }
                this.i += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if (r2[r3] >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int I() {
        int i;
        int i2 = this.g;
        int i3 = this.f8688e;
        if (i3 != i2) {
            byte[] bArr = this.f8687d;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.g = i4;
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
                this.g = i5;
                return i;
            }
        }
        return (int) K();
    }

    public final long J() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = this.g;
        int i3 = this.f8688e;
        if (i3 != i2) {
            byte[] bArr = this.f8687d;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.g = i4;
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
                        this.g = i5;
                        return j2;
                    }
                    j = i8 ^ 16256;
                    i5 = i7;
                    j2 = j;
                    this.g = i5;
                    return j2;
                }
                i = i6 ^ (-128);
                j2 = i;
                this.g = i5;
                return j2;
            }
        }
        return K();
    }

    public final long K() throws j52 {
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

    public final int L() throws j52 {
        int i = this.g;
        if (this.f8688e - i < 4) {
            D(4);
            i = this.g;
        }
        byte[] bArr = this.f8687d;
        this.g = i + 4;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long M() throws j52 {
        int i = this.g;
        if (this.f8688e - i < 8) {
            D(8);
            i = this.g;
        }
        byte[] bArr = this.f8687d;
        this.g = i + 8;
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    @Override // c.d.b.a.e.a.a42
    public final void a(int i) {
        this.j = i;
        C();
    }

    @Override // c.d.b.a.e.a.a42
    public final boolean b() {
        return this.g == this.f8688e && !E(1);
    }

    @Override // c.d.b.a.e.a.a42
    public final int c() {
        return this.i + this.g;
    }

    @Override // c.d.b.a.e.a.a42
    public final int f() throws j52 {
        if (b()) {
            this.h = 0;
            return 0;
        }
        int I = I();
        this.h = I;
        if ((I >>> 3) != 0) {
            return I;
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
            if (this.f8688e - this.g < 10) {
                while (i3 < 10) {
                    if (A() < 0) {
                        i3++;
                    }
                }
                throw j52.c();
            }
            while (i3 < 10) {
                byte[] bArr = this.f8687d;
                int i4 = this.g;
                this.g = i4 + 1;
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
            B(I());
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
        return Double.longBitsToDouble(M());
    }

    @Override // c.d.b.a.e.a.a42
    public final float j() {
        return Float.intBitsToFloat(L());
    }

    @Override // c.d.b.a.e.a.a42
    public final long k() {
        return J();
    }

    @Override // c.d.b.a.e.a.a42
    public final long l() {
        return J();
    }

    @Override // c.d.b.a.e.a.a42
    public final int m() {
        return I();
    }

    @Override // c.d.b.a.e.a.a42
    public final long n() {
        return M();
    }

    @Override // c.d.b.a.e.a.a42
    public final int o() {
        return L();
    }

    @Override // c.d.b.a.e.a.a42
    public final boolean p() {
        return J() != 0;
    }

    @Override // c.d.b.a.e.a.a42
    public final String q() throws j52 {
        int I = I();
        if (I > 0) {
            int i = this.f8688e;
            int i2 = this.g;
            if (I <= i - i2) {
                String str = new String(this.f8687d, i2, I, h52.f4926a);
                this.g += I;
                return str;
            }
        }
        if (I == 0) {
            return "";
        }
        if (I > this.f8688e) {
            return new String(F(I, false), h52.f4926a);
        }
        D(I);
        String str2 = new String(this.f8687d, this.g, I, h52.f4926a);
        this.g += I;
        return str2;
    }

    @Override // c.d.b.a.e.a.a42
    public final String r() throws IOException {
        byte[] bArrF;
        int I = I();
        int i = this.g;
        int i2 = this.f8688e;
        if (I <= i2 - i && I > 0) {
            bArrF = this.f8687d;
            this.g = i + I;
        } else {
            if (I == 0) {
                return "";
            }
            if (I <= i2) {
                D(I);
                bArrF = this.f8687d;
                this.g = I;
            } else {
                bArrF = F(I, false);
            }
            i = 0;
        }
        return v72.c(bArrF, i, I);
    }

    @Override // c.d.b.a.e.a.a42
    public final x32 s() throws IOException {
        int I = I();
        int i = this.f8688e;
        int i2 = this.g;
        if (I <= i - i2 && I > 0) {
            x32 x32VarB = x32.B(this.f8687d, i2, I);
            this.g += I;
            return x32VarB;
        }
        if (I == 0) {
            return x32.f8300c;
        }
        byte[] bArrG = G(I);
        if (bArrG != null) {
            return x32.B(bArrG, 0, bArrG.length);
        }
        int i3 = this.g;
        int i4 = this.f8688e;
        int i5 = i4 - i3;
        this.i += i4;
        this.g = 0;
        this.f8688e = 0;
        List<byte[]> listH = H(I - i5);
        byte[] bArr = new byte[I];
        System.arraycopy(this.f8687d, i3, bArr, 0, i5);
        for (byte[] bArr2 : (ArrayList) listH) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i5, length);
            i5 += length;
        }
        return new u32(bArr);
    }

    @Override // c.d.b.a.e.a.a42
    public final int t() {
        return I();
    }

    @Override // c.d.b.a.e.a.a42
    public final int u() {
        return I();
    }

    @Override // c.d.b.a.e.a.a42
    public final int v() {
        return L();
    }

    @Override // c.d.b.a.e.a.a42
    public final long w() {
        return M();
    }

    @Override // c.d.b.a.e.a.a42
    public final int x() {
        return a42.d(I());
    }

    @Override // c.d.b.a.e.a.a42
    public final long y() {
        return a42.e(J());
    }

    @Override // c.d.b.a.e.a.a42
    public final int z(int i) throws j52 {
        if (i < 0) {
            throw j52.b();
        }
        int i2 = this.i + this.g + i;
        int i3 = this.j;
        if (i2 > i3) {
            throw j52.a();
        }
        this.j = i2;
        C();
        return i3;
    }
}
