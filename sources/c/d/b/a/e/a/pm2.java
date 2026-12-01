package c.d.b.a.e.a;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class pm2 extends im2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MessageDigest f6711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6713e;

    public pm2(int i) {
        int i2 = i >> 3;
        this.f6712d = (i & 7) > 0 ? i2 + 1 : i2;
        this.f6713e = i;
    }

    @Override // c.d.b.a.e.a.im2
    public final byte[] a(String str) {
        synchronized (this.f5232a) {
            MessageDigest messageDigestB = b();
            this.f6711c = messageDigestB;
            if (messageDigestB == null) {
                return new byte[0];
            }
            messageDigestB.reset();
            this.f6711c.update(str.getBytes(Charset.forName("UTF-8")));
            byte[] bArrDigest = this.f6711c.digest();
            int length = bArrDigest.length;
            int i = this.f6712d;
            if (length > i) {
                length = i;
            }
            byte[] bArr = new byte[length];
            System.arraycopy(bArrDigest, 0, bArr, 0, length);
            if ((this.f6713e & 7) > 0) {
                long j = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    if (i2 > 0) {
                        j <<= 8;
                    }
                    j += (long) (bArr[i2] & 255);
                }
                long j2 = j >>> (8 - (this.f6713e & 7));
                int i3 = this.f6712d;
                while (true) {
                    i3--;
                    if (i3 < 0) {
                        break;
                    }
                    bArr[i3] = (byte) (255 & j2);
                    j2 >>>= 8;
                }
            }
            return bArr;
        }
    }
}
