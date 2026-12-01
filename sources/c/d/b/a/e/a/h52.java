package c.d.b.a.e.a;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class h52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f4926a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f4927b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f4927b = bArr;
        ByteBuffer.wrap(bArr);
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int b(boolean z) {
        return z ? 1231 : 1237;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static java.lang.Object c(java.lang.Object r1, java.lang.Object r2) {
        /*
            c.d.b.a.e.a.b62 r1 = (c.d.b.a.e.a.b62) r1
            c.d.b.a.e.a.g32 r1 = r1.a()
            c.d.b.a.e.a.b62 r2 = (c.d.b.a.e.a.b62) r2
            java.util.Objects.requireNonNull(r1)
            c.d.b.a.e.a.u42 r1 = (c.d.b.a.e.a.u42) r1
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r1.f7625b
            java.lang.Class r0 = r0.getClass()
            boolean r0 = r0.isInstance(r2)
            if (r0 == 0) goto L25
            c.d.b.a.e.a.h32 r2 = (c.d.b.a.e.a.h32) r2
            c.d.b.a.e.a.x42 r2 = (c.d.b.a.e.a.x42) r2
            r1.j(r2)
            c.d.b.a.e.a.x42 r1 = r1.h()
            return r1
        L25:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "mergeFrom(MessageLite) can only merge messages of the same type."
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.h52.c(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
