package c.d.b.a.e.a;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes.dex */
public final class wu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f8250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final i12 f8251c;

    static {
        new bv1();
        f8249a = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
        new kv1();
        f8250b = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        new nv1();
        new hv1();
        new uv1();
        new yv1();
        new qv1();
        new bw1();
        f8251c = i12.w();
        try {
            a();
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    public static void a() {
        boolean z;
        dx1.a();
        uu1.c(new bv1(), true);
        uu1.c(new hv1(), true);
        uu1.c(new kv1(), true);
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            z = true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            z = false;
        }
        if (z) {
            uu1.c(new nv1(), true);
        }
        uu1.c(new qv1(), true);
        uu1.c(new uv1(), true);
        uu1.c(new yv1(), true);
        uu1.c(new bw1(), true);
        uu1.e(new yu1());
    }
}
