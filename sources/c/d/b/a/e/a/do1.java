package c.d.b.a.e.a;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class do1 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            bp1.f3767b = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException unused) {
        } finally {
            bp1.f3770e.countDown();
        }
    }
}
