package c.d.b.a.e.a;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public final class u22 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<SecureRandom> f7614a = new t22();

    public static byte[] a(int i) {
        byte[] bArr = new byte[i];
        f7614a.get().nextBytes(bArr);
        return bArr;
    }
}
