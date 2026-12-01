package c.d.b.a.e.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class tb2 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final eb2 f7449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xl0 f7450b;

    public tb2(eb2 eb2Var, xl0 xl0Var) {
        this.f7449a = eb2Var;
        this.f7450b = xl0Var;
    }

    /*  JADX ERROR: StackOverflowError in pass: MethodInvokeVisitor
        java.lang.StackOverflowError
        	at jadx.core.clsp.ClspGraph.getClsDetails(ClspGraph.java:76)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:128)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:114)
        	at jadx.core.dex.nodes.utils.MethodUtils.processMethodArgsOverloaded(MethodUtils.java:120)
        */
    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            r6 = this;
            c.d.b.a.e.a.eb2 r0 = r6.f7449a
            java.util.concurrent.Future r0 = r0.k
            if (r0 == 0) goto L9
            r0.get()
        L9:
            c.d.b.a.e.a.eb2 r0 = r6.f7449a
            c.d.b.a.e.a.w01 r0 = r0.j
            if (r0 == 0) goto L26
            c.d.b.a.e.a.xl0 r1 = r6.f7450b     // Catch: java.lang.Throwable -> L26
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L26
            c.d.b.a.e.a.xl0 r2 = r6.f7450b     // Catch: java.lang.Throwable -> L23
            byte[] r0 = r0.E()     // Catch: java.lang.Throwable -> L23
            c.d.b.a.e.a.k42 r3 = c.d.b.a.e.a.k42.a()     // Catch: java.lang.Throwable -> L23
            r4 = 0
            int r5 = r0.length     // Catch: java.lang.Throwable -> L23
            r2.k(r0, r4, r5, r3)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            goto L26
        L23:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L23
            throw r0     // Catch: java.lang.Throwable -> L26 java.lang.Throwable -> L26
        L26:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.tb2.call():java.lang.Object");
    }
}
