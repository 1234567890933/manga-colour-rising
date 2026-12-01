package c.d.b.a.e.a;

import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
public final class r22 implements gx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal<Mac> f6996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Key f6998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6999d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    public r22(String str, Key key) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        byte b2;
        int i;
        q22 q22Var = new q22(this);
        this.f6996a = q22Var;
        this.f6997b = str;
        this.f6998c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str) {
            case "HMACSHA1":
                b2 = 0;
                break;
            case "HMACSHA256":
                b2 = 1;
                break;
            case "HMACSHA384":
                b2 = 2;
                break;
            case "HMACSHA512":
                b2 = 3;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            i = 20;
        } else if (b2 == 1) {
            i = 32;
        } else if (b2 == 2) {
            i = 48;
        } else {
            if (b2 != 3) {
                throw new NoSuchAlgorithmException(str.length() != 0 ? "unknown Hmac algorithm: ".concat(str) : new String("unknown Hmac algorithm: "));
            }
            i = 64;
        }
        this.f6999d = i;
        q22Var.get();
    }

    @Override // c.d.b.a.e.a.gx1
    public final byte[] a(byte[] bArr, int i) throws InvalidAlgorithmParameterException {
        if (i > this.f6999d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f6996a.get().update(bArr);
        return Arrays.copyOf(this.f6996a.get().doFinal(), i);
    }
}
