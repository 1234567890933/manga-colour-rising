package c.d.b.a.e.a;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class bc2 extends lc2 {
    public List<Long> h;

    public bc2(eb2 eb2Var, xl0 xl0Var, int i) {
        super(eb2Var, "ZeSpfjcZpmSP/nSxbdfatBT/f0oxz52MVtHRzi5qeL9M0cEmYANjyCo2GJEqlLAe", "tHnUzqasuVwaFm4NhdxFyrorWGVbL0dubf0ImCzGdDo=", xl0Var, i, 31);
        this.h = null;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.lc2
    public final void a() {
        /*
            r7 = this;
            c.d.b.a.e.a.xl0 r0 = r7.f5817d
            boolean r1 = r0.f7627d
            r2 = 0
            if (r1 == 0) goto Lc
            r0.g()
            r0.f7627d = r2
        Lc:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r0.f7626c
            c.d.b.a.e.a.w01 r0 = (c.d.b.a.e.a.w01) r0
            r3 = -1
            c.d.b.a.e.a.w01.x(r0, r3)
            c.d.b.a.e.a.xl0 r0 = r7.f5817d
            boolean r1 = r0.f7627d
            if (r1 == 0) goto L20
            r0.g()
            r0.f7627d = r2
        L20:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r0.f7626c
            c.d.b.a.e.a.w01 r0 = (c.d.b.a.e.a.w01) r0
            c.d.b.a.e.a.w01.y(r0, r3)
            java.util.List<java.lang.Long> r0 = r7.h
            r1 = 1
            if (r0 != 0) goto L3f
            java.lang.reflect.Method r0 = r7.f5818e
            java.lang.Object[] r3 = new java.lang.Object[r1]
            c.d.b.a.e.a.eb2 r4 = r7.f5814a
            android.content.Context r4 = r4.f4295a
            r3[r2] = r4
            r4 = 0
            java.lang.Object r0 = r0.invoke(r4, r3)
            java.util.List r0 = (java.util.List) r0
            r7.h = r0
        L3f:
            java.util.List<java.lang.Long> r0 = r7.h
            if (r0 == 0) goto L8e
            int r0 = r0.size()
            r3 = 2
            if (r0 != r3) goto L8e
            c.d.b.a.e.a.xl0 r0 = r7.f5817d
            monitor-enter(r0)
            c.d.b.a.e.a.xl0 r3 = r7.f5817d     // Catch: java.lang.Throwable -> L8b
            java.util.List<java.lang.Long> r4 = r7.h     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L8b
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: java.lang.Throwable -> L8b
            long r4 = r4.longValue()     // Catch: java.lang.Throwable -> L8b
            boolean r6 = r3.f7627d     // Catch: java.lang.Throwable -> L8b
            if (r6 == 0) goto L64
            r3.g()     // Catch: java.lang.Throwable -> L8b
            r3.f7627d = r2     // Catch: java.lang.Throwable -> L8b
        L64:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r3.f7626c     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01 r3 = (c.d.b.a.e.a.w01) r3     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01.x(r3, r4)     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.xl0 r3 = r7.f5817d     // Catch: java.lang.Throwable -> L8b
            java.util.List<java.lang.Long> r4 = r7.h     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r1 = r4.get(r1)     // Catch: java.lang.Throwable -> L8b
            java.lang.Long r1 = (java.lang.Long) r1     // Catch: java.lang.Throwable -> L8b
            long r4 = r1.longValue()     // Catch: java.lang.Throwable -> L8b
            boolean r1 = r3.f7627d     // Catch: java.lang.Throwable -> L8b
            if (r1 == 0) goto L82
            r3.g()     // Catch: java.lang.Throwable -> L8b
            r3.f7627d = r2     // Catch: java.lang.Throwable -> L8b
        L82:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r3.f7626c     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01 r1 = (c.d.b.a.e.a.w01) r1     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01.y(r1, r4)     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8b
            return
        L8b:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8b
            throw r1
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.bc2.a():void");
    }
}
