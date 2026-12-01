package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class hw1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f5092a;

    static {
        new gw1();
        f5092a = "type.googleapis.com/google.crypto.tink.AesSivKey";
        i12.w();
        i12.w();
        try {
            uu1.c(new gw1(), true);
            uu1.e(new jw1());
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }
}
