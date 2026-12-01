package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class v12 implements st1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<Cipher> f7834b = new u12();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKey f7835a;

    public v12(byte[] bArr) throws InvalidAlgorithmParameterException {
        v22.a(bArr.length);
        this.f7835a = new SecretKeySpec(bArr, "AES");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    @Override // c.d.b.a.e.a.st1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        AlgorithmParameterSpec ivParameterSpec;
        int length = bArr.length;
        if (length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[length + 28];
        byte[] bArrA = u22.a(12);
        System.arraycopy(bArrA, 0, bArr3, 0, 12);
        int length2 = bArrA.length;
        if (wh1.a0()) {
            try {
                i = Class.forName("android.os.Build$VERSION").getDeclaredField("SDK_INT").getInt(null);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                i = -1;
            }
            if (i <= 19) {
                ivParameterSpec = new IvParameterSpec(bArrA, 0, length2);
            } else {
                ivParameterSpec = new GCMParameterSpec(128, bArrA, 0, length2);
            }
        } else {
            ivParameterSpec = new GCMParameterSpec(128, bArrA, 0, length2);
        }
        ThreadLocal<Cipher> threadLocal = f7834b;
        threadLocal.get().init(1, this.f7835a, ivParameterSpec);
        if (bArr2.length != 0) {
            threadLocal.get().updateAAD(bArr2);
        }
        int iDoFinal = threadLocal.get().doFinal(bArr, 0, length, bArr3, 12);
        if (iDoFinal == length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - length)));
    }
}
