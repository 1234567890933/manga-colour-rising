package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class dx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final i12 f4217a;

    static {
        new cx1();
        f4217a = i12.w();
        try {
            a();
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }

    public static void a() {
        uu1.c(new cx1(), true);
        uu1.c(new zw1(), true);
        uu1.e(new fx1());
    }
}
