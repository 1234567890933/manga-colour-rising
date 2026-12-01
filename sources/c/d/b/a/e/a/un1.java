package c.d.b.a.e.a;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class un1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Looper f7748b;

    public un1(Context context, Looper looper) {
        this.f7747a = context;
        this.f7748b = looper;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void a(java.lang.String r5) {
        /*
            r4 = this;
            c.d.b.a.e.a.ko1 r0 = c.d.b.a.e.a.no1.v()
            android.content.Context r1 = r4.f7747a
            java.lang.String r1 = r1.getPackageName()
            boolean r2 = r0.f7627d
            r3 = 0
            if (r2 == 0) goto L14
            r0.g()
            r0.f7627d = r3
        L14:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
            c.d.b.a.e.a.no1 r2 = (c.d.b.a.e.a.no1) r2
            c.d.b.a.e.a.no1.y(r2, r1)
            c.d.b.a.e.a.mo1 r1 = c.d.b.a.e.a.mo1.BLOCKED_IMPRESSION
            boolean r2 = r0.f7627d
            if (r2 == 0) goto L26
            r0.g()
            r0.f7627d = r3
        L26:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
            c.d.b.a.e.a.no1 r2 = (c.d.b.a.e.a.no1) r2
            c.d.b.a.e.a.no1.x(r2, r1)
            c.d.b.a.e.a.ho1 r1 = c.d.b.a.e.a.io1.v()
            boolean r2 = r1.f7627d
            if (r2 == 0) goto L3a
            r1.g()
            r1.f7627d = r3
        L3a:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r1.f7626c
            c.d.b.a.e.a.io1 r2 = (c.d.b.a.e.a.io1) r2
            c.d.b.a.e.a.io1.y(r2, r5)
            c.d.b.a.e.a.go1 r5 = c.d.b.a.e.a.go1.BLOCKED_REASON_BACKGROUND
            boolean r2 = r1.f7627d
            if (r2 == 0) goto L4c
            r1.g()
            r1.f7627d = r3
        L4c:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r1.f7626c
            c.d.b.a.e.a.io1 r2 = (c.d.b.a.e.a.io1) r2
            c.d.b.a.e.a.io1.x(r2, r5)
            boolean r5 = r0.f7627d
            if (r5 == 0) goto L5c
            r0.g()
            r0.f7627d = r3
        L5c:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r0.f7626c
            c.d.b.a.e.a.no1 r5 = (c.d.b.a.e.a.no1) r5
            c.d.b.a.e.a.x42 r1 = r1.i()
            c.d.b.a.e.a.io1 r1 = (c.d.b.a.e.a.io1) r1
            c.d.b.a.e.a.no1.z(r5, r1)
            c.d.b.a.e.a.x42 r5 = r0.i()
            c.d.b.a.e.a.no1 r5 = (c.d.b.a.e.a.no1) r5
            android.content.Context r0 = r4.f7747a
            android.os.Looper r1 = r4.f7748b
            c.d.b.a.e.a.vn1 r2 = new c.d.b.a.e.a.vn1
            r2.<init>(r0, r1, r5)
            java.lang.Object r5 = r2.f7982c
            monitor-enter(r5)
            boolean r0 = r2.f7983d     // Catch: java.lang.Throwable -> L89
            if (r0 != 0) goto L87
            r0 = 1
            r2.f7983d = r0     // Catch: java.lang.Throwable -> L89
            c.d.b.a.e.a.ro1 r0 = r2.f7980a     // Catch: java.lang.Throwable -> L89
            r0.a()     // Catch: java.lang.Throwable -> L89
        L87:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L89
            return
        L89:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L89
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.un1.a(java.lang.String):void");
    }
}
