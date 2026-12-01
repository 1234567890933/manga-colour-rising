package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class a22 implements st1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y12 f3396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y12 f3397b;

    public a22(byte[] bArr) {
        this.f3396a = b(bArr, 1);
        this.f3397b = b(bArr, 0);
    }

    @Override // c.d.b.a.e.a.st1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length > (Integer.MAX_VALUE - this.f3396a.c()) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f3396a.c() + length + 16);
        if (byteBufferAllocate.remaining() < this.f3396a.c() + length + 16) {
            throw new IllegalArgumentException("Given ByteBuffer output is too small");
        }
        int iPosition = byteBufferAllocate.position();
        this.f3396a.d(byteBufferAllocate, bArr);
        byteBufferAllocate.position(iPosition);
        byte[] bArr3 = new byte[this.f3396a.c()];
        byteBufferAllocate.get(bArr3);
        byteBufferAllocate.limit(byteBufferAllocate.limit() - 16);
        byte[] bArr4 = new byte[32];
        this.f3397b.e(bArr3, 0).get(bArr4);
        int length2 = bArr2.length;
        int i = length2 & 15;
        int i2 = i == 0 ? length2 : (length2 + 16) - i;
        int iRemaining = byteBufferAllocate.remaining();
        int i3 = iRemaining % 16;
        int i4 = (i3 == 0 ? iRemaining : (iRemaining + 16) - i3) + i2;
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i4 + 16).order(ByteOrder.LITTLE_ENDIAN);
        byteBufferOrder.put(bArr2);
        byteBufferOrder.position(i2);
        byteBufferOrder.put(byteBufferAllocate);
        byteBufferOrder.position(i4);
        byteBufferOrder.putLong(length2);
        byteBufferOrder.putLong(iRemaining);
        byte[] bArrArray = byteBufferOrder.array();
        long jP0 = (wh1.p0(bArr4, 0) >> 0) & 67108863;
        long jP1 = (wh1.p0(bArr4, 3) >> 2) & 67108863 & 67108611;
        long jP2 = (wh1.p0(bArr4, 6) >> 4) & 67108863 & 67092735;
        long jP3 = (wh1.p0(bArr4, 9) >> 6) & 67108863 & 66076671;
        long jP4 = (wh1.p0(bArr4, 12) >> 8) & 67108863 & 1048575;
        long j = jP1 * 5;
        long j2 = jP2 * 5;
        long j3 = jP3 * 5;
        long j4 = jP4 * 5;
        int i5 = 17;
        byte[] bArr5 = new byte[17];
        long j5 = 0;
        int i6 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long j9 = 0;
        while (true) {
            int length3 = bArrArray.length;
            if (i6 >= length3) {
                ByteBuffer byteBuffer = byteBufferAllocate;
                long j10 = j6 + (j5 >> 26);
                long j11 = j10 & 67108863;
                long j12 = j7 + (j10 >> 26);
                long j13 = j12 & 67108863;
                long j14 = j8 + (j12 >> 26);
                long j15 = j14 & 67108863;
                long j16 = ((j14 >> 26) * 5) + j9;
                long j17 = j16 & 67108863;
                long j18 = (j5 & 67108863) + (j16 >> 26);
                long j19 = j17 + 5;
                long j20 = (j19 >> 26) + j18;
                long j21 = j11 + (j20 >> 26);
                long j22 = j13 + (j21 >> 26);
                long j23 = (j15 + (j22 >> 26)) - 67108864;
                long j24 = j23 >> 63;
                long j25 = ~j24;
                long j26 = (j20 & 67108863 & j25) | (j18 & j24);
                long j27 = (j11 & j24) | (j21 & 67108863 & j25);
                long j28 = (j13 & j24) | (j22 & 67108863 & j25);
                long jP5 = wh1.p0(bArr4, 16) + (((j17 & j24) | (j19 & 67108863 & j25) | (j26 << 26)) & 4294967295L);
                long jP6 = wh1.p0(bArr4, 20) + (((j26 >> 6) | (j27 << 20)) & 4294967295L) + (jP5 >> 32);
                long jP7 = wh1.p0(bArr4, 24) + (((j27 >> 12) | (j28 << 14)) & 4294967295L) + (jP6 >> 32);
                long jP8 = wh1.p0(bArr4, 28);
                byte[] bArr6 = new byte[16];
                wh1.i1(bArr6, jP5 & 4294967295L, 0);
                wh1.i1(bArr6, jP6 & 4294967295L, 4);
                wh1.i1(bArr6, jP7 & 4294967295L, 8);
                wh1.i1(bArr6, ((((j28 >> 18) | (((j15 & j24) | (j23 & j25)) << 8)) & 4294967295L) + jP8 + (jP7 >> 32)) & 4294967295L, 12);
                byteBuffer.limit(byteBuffer.limit() + 16);
                byteBuffer.put(bArr6);
                return byteBuffer.array();
            }
            int iMin = Math.min(16, length3 - i6);
            System.arraycopy(bArrArray, i6, bArr5, 0, iMin);
            bArr5[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr5, iMin + 1, i5, (byte) 0);
            }
            long jP9 = j9 + ((wh1.p0(bArr5, 0) >> 0) & 67108863);
            long jP10 = j5 + ((wh1.p0(bArr5, 3) >> 2) & 67108863);
            long jP11 = j6 + ((wh1.p0(bArr5, 6) >> 4) & 67108863);
            long jP12 = j7 + ((wh1.p0(bArr5, 9) >> 6) & 67108863);
            long jP13 = j8 + (((wh1.p0(bArr5, 12) >> 8) & 67108863) | ((long) (bArr5[16] << 24)));
            long j29 = (jP13 * j) + (jP12 * j2) + (jP11 * j3) + (jP10 * j4) + (jP9 * jP0);
            long j30 = (jP13 * j2) + (jP12 * j3) + (jP11 * j4) + (jP10 * jP0) + (jP9 * jP1) + (j29 >> 26);
            long j31 = (jP13 * j3) + (jP12 * j4) + (jP11 * jP0) + (jP10 * jP1) + (jP9 * jP2) + (j30 >> 26);
            long j32 = (jP13 * j4) + (jP12 * jP0) + (jP11 * jP1) + (jP10 * jP2) + (jP9 * jP3) + (j31 >> 26);
            long j33 = jP13 * jP0;
            long j34 = j33 + (jP12 * jP1) + (jP11 * jP2) + (jP10 * jP3) + (jP9 * jP4) + (j32 >> 26);
            long j35 = ((j34 >> 26) * 5) + (j29 & 67108863);
            j9 = j35 & 67108863;
            long j36 = (j30 & 67108863) + (j35 >> 26);
            i6 += 16;
            byteBufferAllocate = byteBufferAllocate;
            j8 = j34 & 67108863;
            j7 = j32 & 67108863;
            j6 = j31 & 67108863;
            j5 = j36;
            i5 = 17;
        }
    }

    public abstract y12 b(byte[] bArr, int i);
}
