package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class pw1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final i12 f6770a;

    static {
        new ow1();
        new mw1();
        f6770a = i12.w();
        i12.w();
        i12.w();
        try {
            wu1.a();
            uu1.d(new mw1(), new ow1(), true);
            uu1.e(new rw1());
            uu1.e(new uw1());
        } catch (GeneralSecurityException e2) {
            throw new ExceptionInInitializerError(e2);
        }
    }
}
