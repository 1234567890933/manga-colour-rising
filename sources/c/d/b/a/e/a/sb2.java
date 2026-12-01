package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class sb2 extends lc2 {
    public sb2(eb2 eb2Var, xl0 xl0Var, int i) {
        super(eb2Var, "+TO/Mpw5B9Ysegk2ohW075Jqflr1OZ9qfpBhm7dfWn/YVCIrMVqb+Yemq/MJcA7W", "NFKeWWLJ9pOo7U7UIrMCAjT+FIdaFD6BH0lqisOKm88=", xl0Var, i, 24);
    }

    /*  JADX ERROR: StackOverflowError in pass: MethodInvokeVisitor
        java.lang.StackOverflowError
        	at jadx.core.clsp.ClspGraph.getClsDetails(ClspGraph.java:76)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:128)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:114)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:120)
        */
    @Override // c.d.b.a.e.a.lc2
    public final void a() {
        /*
            r6 = this;
            c.d.b.a.e.a.eb2 r0 = r6.f5814a
            boolean r0 = r0.m
            if (r0 != 0) goto L26
            c.d.b.a.e.a.xl0 r0 = r6.f5817d
            monitor-enter(r0)
            c.d.b.a.e.a.xl0 r1 = r6.f5817d     // Catch: java.lang.Throwable -> L23
            java.lang.reflect.Method r2 = r6.f5818e     // Catch: java.lang.Throwable -> L23
            r3 = 1
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L23
            r4 = 0
            c.d.b.a.e.a.eb2 r5 = r6.f5814a     // Catch: java.lang.Throwable -> L23
            android.content.Context r5 = r5.f4295a     // Catch: java.lang.Throwable -> L23
            r3[r4] = r5     // Catch: java.lang.Throwable -> L23
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L23
            r1.m(r2)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            return
        L23:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r1
        L26:
            r6.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.sb2.a():void");
    }

    @Override // c.d.b.a.e.a.lc2
    public final Void b() {
        eb2 eb2Var = this.f5814a;
        if (eb2Var.p) {
            super.b();
            return null;
        }
        if (eb2Var.m) {
            c();
        }
        return null;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void c() {
        /*
            r7 = this;
            c.d.b.a.e.a.eb2 r0 = r7.f5814a
            boolean r1 = r0.g
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L9
            goto L23
        L9:
            c.d.b.a.a.u.a r1 = r0.f
            if (r1 == 0) goto Le
            goto L21
        Le:
            java.util.concurrent.Future r1 = r0.h
            if (r1 == 0) goto L21
            r4 = 2000(0x7d0, double:9.88E-321)
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L1c java.lang.Throwable -> L21
            r1.get(r4, r6)     // Catch: java.util.concurrent.TimeoutException -> L1c java.lang.Throwable -> L21
            r0.h = r2     // Catch: java.util.concurrent.TimeoutException -> L1c java.lang.Throwable -> L21
            goto L21
        L1c:
            java.util.concurrent.Future r1 = r0.h
            r1.cancel(r3)
        L21:
            c.d.b.a.a.u.a r2 = r0.f
        L23:
            if (r2 != 0) goto L26
            return
        L26:
            c.d.b.a.a.u.a$a r0 = r2.c()     // Catch: java.io.IOException -> L8e
            java.lang.String r1 = r0.f3007a     // Catch: java.io.IOException -> L8e
            int r2 = c.d.b.a.e.a.gb2.f4737a     // Catch: java.io.IOException -> L8e
            if (r1 == 0) goto L56
            java.lang.String r2 = "^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$"
            boolean r2 = r1.matches(r2)     // Catch: java.io.IOException -> L8e
            if (r2 == 0) goto L56
            java.util.UUID r1 = java.util.UUID.fromString(r1)     // Catch: java.io.IOException -> L8e
            r2 = 16
            byte[] r2 = new byte[r2]     // Catch: java.io.IOException -> L8e
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.wrap(r2)     // Catch: java.io.IOException -> L8e
            long r5 = r1.getMostSignificantBits()     // Catch: java.io.IOException -> L8e
            r4.putLong(r5)     // Catch: java.io.IOException -> L8e
            long r5 = r1.getLeastSignificantBits()     // Catch: java.io.IOException -> L8e
            r4.putLong(r5)     // Catch: java.io.IOException -> L8e
            java.lang.String r1 = c.d.b.a.e.a.wh1.H(r2, r3)     // Catch: java.io.IOException -> L8e
        L56:
            if (r1 == 0) goto L8e
            c.d.b.a.e.a.xl0 r2 = r7.f5817d     // Catch: java.io.IOException -> L8e
            monitor-enter(r2)     // Catch: java.io.IOException -> L8e
            c.d.b.a.e.a.xl0 r3 = r7.f5817d     // Catch: java.lang.Throwable -> L8b
            r3.m(r1)     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.xl0 r1 = r7.f5817d     // Catch: java.lang.Throwable -> L8b
            boolean r0 = r0.f3008b     // Catch: java.lang.Throwable -> L8b
            boolean r3 = r1.f7627d     // Catch: java.lang.Throwable -> L8b
            r4 = 0
            if (r3 == 0) goto L6e
            r1.g()     // Catch: java.lang.Throwable -> L8b
            r1.f7627d = r4     // Catch: java.lang.Throwable -> L8b
        L6e:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r1.f7626c     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01 r1 = (c.d.b.a.e.a.w01) r1     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01.i0(r1, r0)     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.xl0 r0 = r7.f5817d     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.vr0 r1 = c.d.b.a.e.a.vr0.DEVICE_IDENTIFIER_ANDROID_AD_ID     // Catch: java.lang.Throwable -> L8b
            boolean r3 = r0.f7627d     // Catch: java.lang.Throwable -> L8b
            if (r3 == 0) goto L82
            r0.g()     // Catch: java.lang.Throwable -> L8b
            r0.f7627d = r4     // Catch: java.lang.Throwable -> L8b
        L82:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r0.f7626c     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01 r0 = (c.d.b.a.e.a.w01) r0     // Catch: java.lang.Throwable -> L8b
            c.d.b.a.e.a.w01.h0(r0, r1)     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8b
            return
        L8b:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8b
            throw r0     // Catch: java.io.IOException -> L8e
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.sb2.c():void");
    }

    @Override // c.d.b.a.e.a.lc2, java.util.concurrent.Callable
    public final Object call() {
        eb2 eb2Var = this.f5814a;
        if (eb2Var.p) {
            super.b();
            return null;
        }
        if (!eb2Var.m) {
            return null;
        }
        c();
        return null;
    }
}
