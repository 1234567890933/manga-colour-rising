package c.d.b.a.e.a;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class bp1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3766a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static MessageDigest f3767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f3768c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f3769d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CountDownLatch f3770e = new CountDownLatch(1);

    public static void a() {
        synchronized (f3769d) {
            if (!f3766a) {
                f3766a = true;
                new Thread(new do1()).start();
            }
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static java.lang.String b(c.d.b.a.e.a.w01 r10, java.lang.String r11) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.bp1.b(c.d.b.a.e.a.w01, java.lang.String):java.lang.String");
    }

    public static byte[] c(byte[] bArr) {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        synchronized (f3768c) {
            a();
            MessageDigest messageDigest2 = null;
            try {
                if (f3770e.await(2L, TimeUnit.SECONDS) && (messageDigest = f3767b) != null) {
                    messageDigest2 = messageDigest;
                }
            } catch (InterruptedException unused) {
            }
            if (messageDigest2 == null) {
                throw new NoSuchAlgorithmException("Cannot compute hash");
            }
            messageDigest2.reset();
            messageDigest2.update(bArr);
            bArrDigest = f3767b.digest();
        }
        return bArrDigest;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static byte[] d(byte[] r8, java.lang.String r9, boolean r10) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.bp1.d(byte[], java.lang.String, boolean):byte[]");
    }
}
