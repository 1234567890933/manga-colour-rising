package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class mm2 extends im2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MessageDigest f6091c;

    @Override // c.d.b.a.e.a.im2
    public final byte[] a(String str) {
        byte[] bArr;
        byte[] bArrArray;
        String[] strArrSplit = str.split(" ");
        int length = strArrSplit.length;
        int i = 4;
        if (length == 1) {
            int iJ = wh1.j(strArrSplit[0]);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(iJ);
            bArrArray = byteBufferAllocate.array();
        } else {
            if (length < 5) {
                bArr = new byte[length + length];
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    int iJ2 = wh1.j(strArrSplit[i2]);
                    int i3 = (iJ2 >> 16) ^ ((char) iJ2);
                    byte[] bArr2 = {(byte) i3, (byte) (i3 >> 8)};
                    int i4 = i2 + i2;
                    bArr[i4] = bArr2[0];
                    bArr[i4 + 1] = bArr2[1];
                }
            } else {
                bArr = new byte[length];
                for (int i5 = 0; i5 < strArrSplit.length; i5++) {
                    int iJ3 = wh1.j(strArrSplit[i5]);
                    bArr[i5] = (byte) ((iJ3 >> 24) ^ (((iJ3 & 255) ^ ((iJ3 >> 8) & 255)) ^ ((iJ3 >> 16) & 255)));
                }
            }
            bArrArray = bArr;
        }
        this.f6091c = b();
        synchronized (this.f5232a) {
            MessageDigest messageDigest = this.f6091c;
            if (messageDigest == null) {
                return new byte[0];
            }
            messageDigest.reset();
            this.f6091c.update(bArrArray);
            byte[] bArrDigest = this.f6091c.digest();
            int length2 = bArrDigest.length;
            if (length2 <= 4) {
                i = length2;
            }
            byte[] bArr3 = new byte[i];
            System.arraycopy(bArrDigest, 0, bArr3, 0, i);
            return bArr3;
        }
    }
}
