package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public final class w12 implements wt1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Collection<Integer> f8070c = Arrays.asList(64);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f8071d = new byte[16];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p22 f8072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f8073b;

    public w12(byte[] bArr) throws InvalidKeyException {
        Collection<Integer> collection = f8070c;
        int length = bArr.length;
        if (collection.contains(Integer.valueOf(length))) {
            int i = length >> 1;
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, i);
            this.f8073b = Arrays.copyOfRange(bArr, i, length);
            this.f8072a = new p22(bArrCopyOfRange);
            return;
        }
        StringBuilder sb = new StringBuilder(59);
        sb.append("invalid key size: ");
        sb.append(length);
        sb.append(" bytes; key must have 64 bytes");
        throw new InvalidKeyException(sb.toString());
    }

    @Override // c.d.b.a.e.a.wt1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrJ1;
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipherA = f22.f4461e.a("AES/CTR/NoPadding");
        byte[][] bArr3 = {bArr2, bArr};
        byte[] bArrA = this.f8072a.a(f8071d, 16);
        for (char c2 = 0; c2 <= 0; c2 = 1) {
            byte[] bArr4 = bArr3[0];
            if (bArr4 == null) {
                bArr4 = new byte[0];
            }
            bArrA = wh1.j1(wh1.f0(bArrA), this.f8072a.a(bArr4, 16));
        }
        byte[] bArr5 = bArr3[1];
        int length = bArr5.length;
        if (length >= 16) {
            int length2 = bArrA.length;
            if (length < length2) {
                throw new IllegalArgumentException("xorEnd requires a.length >= b.length");
            }
            int i = length - length2;
            bArrJ1 = Arrays.copyOf(bArr5, length);
            for (int i2 = 0; i2 < bArrA.length; i2++) {
                int i3 = i + i2;
                bArrJ1[i3] = (byte) (bArrJ1[i3] ^ bArrA[i2]);
            }
        } else {
            bArrJ1 = wh1.j1(wh1.C0(bArr5), wh1.f0(bArrA));
        }
        byte[] bArrA2 = this.f8072a.a(bArrJ1, 16);
        byte[] bArr6 = (byte[]) bArrA2.clone();
        bArr6[8] = (byte) (bArr6[8] & 127);
        bArr6[12] = (byte) (bArr6[12] & 127);
        cipherA.init(1, new SecretKeySpec(this.f8073b, "AES"), new IvParameterSpec(bArr6));
        return wh1.g0(bArrA2, cipherA.doFinal(bArr));
    }
}
