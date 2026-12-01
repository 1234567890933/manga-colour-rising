package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class s12 implements st1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal<Cipher> f7196e = new q12();
    public static final ThreadLocal<Cipher> f = new r12();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f7197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecretKeySpec f7199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7200d;

    public s12(byte[] bArr, int i) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (i != 12 && i != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f7200d = i;
        v22.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f7199c = secretKeySpec;
        Cipher cipher = f7196e.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrC = c(cipher.doFinal(new byte[16]));
        this.f7197a = bArrC;
        this.f7198b = c(bArrC);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
        return bArr3;
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i = 0;
        while (i < 15) {
            byte b2 = bArr[i];
            int i2 = i + 1;
            bArr2[i] = (byte) (((b2 + b2) ^ ((bArr[i2] & 255) >>> 7)) & 255);
            i = i2;
        }
        byte b3 = bArr[15];
        bArr2[15] = (byte) ((b3 + b3) ^ ((bArr[0] & 128) != 0 ? 135 : 0));
        return bArr2;
    }

    @Override // c.d.b.a.e.a.st1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i = this.f7200d;
        if (length > (Integer.MAX_VALUE - i) - 16) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[i + length + 16];
        byte[] bArrA = u22.a(i);
        System.arraycopy(bArrA, 0, bArr3, 0, this.f7200d);
        Cipher cipher = f7196e.get();
        cipher.init(1, this.f7199c);
        byte[] bArrD = d(cipher, 0, bArrA, 0, bArrA.length);
        byte[] bArrD2 = d(cipher, 1, bArr2, 0, bArr2.length);
        Cipher cipher2 = f.get();
        cipher2.init(1, this.f7199c, new IvParameterSpec(bArrD));
        cipher2.doFinal(bArr, 0, length, bArr3, this.f7200d);
        byte[] bArrD3 = d(cipher, 2, bArr3, this.f7200d, length);
        int i2 = length + this.f7200d;
        for (int i3 = 0; i3 < 16; i3++) {
            bArr3[i2 + i3] = (byte) ((bArrD2[i3] ^ bArrD[i3]) ^ bArrD3[i3]);
        }
        return bArr3;
    }

    public final byte[] d(Cipher cipher, int i, byte[] bArr, int i2, int i3) throws BadPaddingException, IllegalBlockSizeException {
        int length;
        byte[] bArrB;
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i;
        if (i3 == 0) {
            return cipher.doFinal(b(bArr2, this.f7197a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i4 = 0;
        int i5 = 0;
        while (i3 - i5 > 16) {
            for (int i6 = 0; i6 < 16; i6++) {
                bArrDoFinal[i6] = (byte) (bArrDoFinal[i6] ^ bArr[(i2 + i5) + i6]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i5 += 16;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i5 + i2, i2 + i3);
        if (bArrCopyOfRange.length == 16) {
            bArrB = b(bArrCopyOfRange, this.f7197a);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(this.f7198b, 16);
            while (true) {
                length = bArrCopyOfRange.length;
                if (i4 >= length) {
                    break;
                }
                bArrCopyOf[i4] = (byte) (bArrCopyOf[i4] ^ bArrCopyOfRange[i4]);
                i4++;
            }
            bArrCopyOf[length] = (byte) (bArrCopyOf[length] ^ 128);
            bArrB = bArrCopyOf;
        }
        return cipher.doFinal(b(bArrDoFinal, bArrB));
    }
}
