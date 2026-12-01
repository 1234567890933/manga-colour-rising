package c.d.b.a.e.a;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class lb2 extends lc2 {
    public final Activity h;
    public final View i;

    public lb2(eb2 eb2Var, xl0 xl0Var, int i, View view, Activity activity) {
        super(eb2Var, "7mdpcltNaXXo8PfCdJoZshDRPEbPZzmjvlXGv7n3Rk3Lhd78nQfgxvBjm8VI5YqG", "LFWc43IQVhg6kajraXYrztUvi4AV9mJ/POEfBDCkHX4=", xl0Var, i, 62);
        this.i = view;
        this.h = activity;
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
            r10 = this;
            android.view.View r0 = r10.i
            if (r0 != 0) goto L5
            return
        L5:
            c.d.b.a.e.a.o2<java.lang.Boolean> r0 = c.d.b.a.e.a.w2.r1
            c.d.b.a.e.a.ct2 r1 = c.d.b.a.e.a.ct2.j
            c.d.b.a.e.a.u2 r1 = r1.f
            java.lang.Object r0 = r1.a(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.reflect.Method r1 = r10.f5818e
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            android.view.View r3 = r10.i
            r4 = 0
            r2[r4] = r3
            android.app.Activity r3 = r10.h
            r5 = 1
            r2[r5] = r3
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            r6 = 2
            r2[r6] = r3
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            c.d.b.a.e.a.xl0 r2 = r10.f5817d
            monitor-enter(r2)
            c.d.b.a.e.a.xl0 r3 = r10.f5817d     // Catch: java.lang.Throwable -> L49
            r7 = r1[r4]     // Catch: java.lang.Throwable -> L49
            java.lang.Long r7 = (java.lang.Long) r7     // Catch: java.lang.Throwable -> L49
            long r7 = r7.longValue()     // Catch: java.lang.Throwable -> L49
            boolean r9 = r3.f7627d     // Catch: java.lang.Throwable -> L49
            if (r9 == 0) goto L4b
            r3.g()     // Catch: java.lang.Throwable -> L49
            r3.f7627d = r4     // Catch: java.lang.Throwable -> L49
            goto L4b
        L49:
            r0 = move-exception
            goto L86
        L4b:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r3.f7626c     // Catch: java.lang.Throwable -> L49
            c.d.b.a.e.a.w01 r3 = (c.d.b.a.e.a.w01) r3     // Catch: java.lang.Throwable -> L49
            c.d.b.a.e.a.w01.b0(r3, r7)     // Catch: java.lang.Throwable -> L49
            c.d.b.a.e.a.xl0 r3 = r10.f5817d     // Catch: java.lang.Throwable -> L49
            r5 = r1[r5]     // Catch: java.lang.Throwable -> L49
            java.lang.Long r5 = (java.lang.Long) r5     // Catch: java.lang.Throwable -> L49
            long r7 = r5.longValue()     // Catch: java.lang.Throwable -> L49
            boolean r5 = r3.f7627d     // Catch: java.lang.Throwable -> L49
            if (r5 == 0) goto L65
            r3.g()     // Catch: java.lang.Throwable -> L49
            r3.f7627d = r4     // Catch: java.lang.Throwable -> L49
        L65:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r3.f7626c     // Catch: java.lang.Throwable -> L49
            c.d.b.a.e.a.w01 r3 = (c.d.b.a.e.a.w01) r3     // Catch: java.lang.Throwable -> L49
            c.d.b.a.e.a.w01.c0(r3, r7)     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L84
            c.d.b.a.e.a.xl0 r0 = r10.f5817d     // Catch: java.lang.Throwable -> L49
            r1 = r1[r6]     // Catch: java.lang.Throwable -> L49
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L49
            boolean r3 = r0.f7627d     // Catch: java.lang.Throwable -> L49
            if (r3 == 0) goto L7d
            r0.g()     // Catch: java.lang.Throwable -> L49
            r0.f7627d = r4     // Catch: java.lang.Throwable -> L49
        L7d:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r0.f7626c     // Catch: java.lang.Throwable -> L49
            c.d.b.a.e.a.w01 r0 = (c.d.b.a.e.a.w01) r0     // Catch: java.lang.Throwable -> L49
            c.d.b.a.e.a.w01.d0(r0, r1)     // Catch: java.lang.Throwable -> L49
        L84:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L49
            return
        L86:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L49
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.lb2.a():void");
    }
}
