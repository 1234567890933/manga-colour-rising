package c.d.b.a.e.a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class p22 implements gx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKey f6598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f6600c;

    public p22(byte[] bArr) throws InvalidKeyException, InvalidAlgorithmParameterException {
        v22.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f6598a = secretKeySpec;
        Cipher cipherA = f22.f4461e.a("AES/ECB/NoPadding");
        cipherA.init(1, secretKeySpec);
        byte[] bArrF0 = wh1.f0(cipherA.doFinal(new byte[16]));
        this.f6599b = bArrF0;
        this.f6600c = wh1.f0(bArrF0);
    }

    @Override // c.d.b.a.e.a.gx1
    public final byte[] a(byte[] bArr, int i) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherA = f22.f4461e.a("AES/ECB/NoPadding");
        cipherA.init(1, this.f6598a);
        int length = bArr.length;
        int iMax = Math.max(1, (int) Math.ceil(((double) length) / 16.0d));
        byte[] bArrD0 = iMax * 16 == length ? wh1.D0(bArr, (iMax - 1) * 16, this.f6599b, 0, 16) : wh1.j1(wh1.C0(Arrays.copyOfRange(bArr, (iMax - 1) * 16, length)), this.f6600c);
        byte[] bArrDoFinal = new byte[16];
        for (int i2 = 0; i2 < iMax - 1; i2++) {
            bArrDoFinal = cipherA.doFinal(wh1.D0(bArrDoFinal, 0, bArr, i2 * 16, 16));
        }
        return Arrays.copyOf(cipherA.doFinal(wh1.j1(bArrD0, bArrDoFinal)), i);
    }
}
