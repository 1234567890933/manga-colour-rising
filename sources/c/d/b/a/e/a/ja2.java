package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class ja2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Cipher f5351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f5352b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f5353c = new Object();

    public static final Cipher c() {
        Cipher cipher;
        synchronized (f5353c) {
            if (f5351a == null) {
                f5351a = Cipher.getInstance("AES/CBC/PKCS5Padding");
            }
            cipher = f5351a;
        }
        return cipher;
    }

    public final String a(byte[] bArr, byte[] bArr2) throws ia2 {
        byte[] bArrDoFinal;
        byte[] iv;
        int length = bArr.length;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f5352b) {
                c().init(1, secretKeySpec, (SecureRandom) null);
                bArrDoFinal = c().doFinal(bArr2);
                iv = c().getIV();
            }
            int length2 = bArrDoFinal.length + iv.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(iv).put(bArrDoFinal);
            byteBufferAllocate.flip();
            byte[] bArr3 = new byte[length2];
            byteBufferAllocate.get(bArr3);
            return wh1.H(bArr3, false);
        } catch (InvalidKeyException e2) {
            throw new ia2(e2);
        } catch (NoSuchAlgorithmException e3) {
            throw new ia2(e3);
        } catch (BadPaddingException e4) {
            throw new ia2(e4);
        } catch (IllegalBlockSizeException e5) {
            throw new ia2(e5);
        } catch (NoSuchPaddingException e6) {
            throw new ia2(e6);
        }
    }

    public final byte[] b(byte[] bArr, String str) {
        byte[] bArrDoFinal;
        int length = bArr.length;
        try {
            byte[] bArrB0 = wh1.B0(str, false);
            int length2 = bArrB0.length;
            if (length2 <= 16) {
                throw new ia2();
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length2);
            byteBufferAllocate.put(bArrB0);
            byteBufferAllocate.flip();
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[length2 - 16];
            byteBufferAllocate.get(bArr2);
            byteBufferAllocate.get(bArr3);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            synchronized (f5352b) {
                c().init(2, secretKeySpec, new IvParameterSpec(bArr2));
                bArrDoFinal = c().doFinal(bArr3);
            }
            return bArrDoFinal;
        } catch (IllegalArgumentException e2) {
            throw new ia2(e2);
        } catch (InvalidAlgorithmParameterException e3) {
            throw new ia2(e3);
        } catch (InvalidKeyException e4) {
            throw new ia2(e4);
        } catch (NoSuchAlgorithmException e5) {
            throw new ia2(e5);
        } catch (BadPaddingException e6) {
            throw new ia2(e6);
        } catch (IllegalBlockSizeException e7) {
            throw new ia2(e7);
        } catch (NoSuchPaddingException e8) {
            throw new ia2(e8);
        }
    }
}
