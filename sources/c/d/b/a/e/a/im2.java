package c.d.b.a.e.a;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public abstract class im2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static MessageDigest f5231b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5232a = new Object();

    public abstract byte[] a(String str);

    public final MessageDigest b() {
        synchronized (this.f5232a) {
            MessageDigest messageDigest = f5231b;
            if (messageDigest != null) {
                return messageDigest;
            }
            for (int i = 0; i < 2; i++) {
                try {
                    f5231b = MessageDigest.getInstance("MD5");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            return f5231b;
        }
    }
}
