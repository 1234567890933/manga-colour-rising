package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class p12 implements o22 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal<Cipher> f6589d = new o12();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f6590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6592c;

    public p12(byte[] bArr, int i) throws GeneralSecurityException {
        v22.a(bArr.length);
        this.f6590a = new SecretKeySpec(bArr, "AES");
        int blockSize = f6589d.get().getBlockSize();
        this.f6592c = blockSize;
        if (i < 12 || i > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.f6591b = i;
    }

    @Override // c.d.b.a.e.a.o22
    public final byte[] a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i = this.f6591b;
        int i2 = Integer.MAX_VALUE - i;
        if (length > i2) {
            throw new GeneralSecurityException(c.a.a.a.a.o(43, "plaintext length can not exceed ", i2));
        }
        byte[] bArr2 = new byte[i + length];
        byte[] bArrA = u22.a(i);
        System.arraycopy(bArrA, 0, bArr2, 0, this.f6591b);
        int i3 = this.f6591b;
        Cipher cipher = f6589d.get();
        byte[] bArr3 = new byte[this.f6592c];
        System.arraycopy(bArrA, 0, bArr3, 0, this.f6591b);
        cipher.init(1, this.f6590a, new IvParameterSpec(bArr3));
        if (cipher.doFinal(bArr, 0, length, bArr2, i3) == length) {
            return bArr2;
        }
        throw new GeneralSecurityException("stored output's length does not match input's length");
    }
}
