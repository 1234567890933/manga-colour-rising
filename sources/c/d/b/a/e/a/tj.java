package c.d.b.a.e.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class tj implements yj {
    public static final List<Future<Void>> l = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("lock")
    public final c82 f7497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("lock")
    public final LinkedHashMap<String, x82> f7498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("lock")
    public final List<String> f7499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("lock")
    public final List<String> f7500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f7501e;
    public boolean f;
    public final wj g;
    public final Object h;
    public HashSet<String> i;
    public boolean j;
    public boolean k;

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public tj(android.content.Context r5, c.d.b.a.e.a.tm r6, c.d.b.a.e.a.wj r7, java.lang.String r8, c.d.b.a.e.a.vj r9, byte[] r10) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.tj.<init>(android.content.Context, c.d.b.a.e.a.tm, c.d.b.a.e.a.wj, java.lang.String, c.d.b.a.e.a.vj, byte[]):void");
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.yj
    public final void a(java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9, int r10) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.tj.a(java.lang.String, java.util.Map, int):void");
    }

    @Override // c.d.b.a.e.a.yj
    public final boolean b() {
        return this.g.f8167d && !this.j;
    }

    @Override // c.d.b.a.e.a.yj
    public final void c(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.g.f8167d && !this.j) {
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e2) {
                        e = e2;
                        b.v.c.p1("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e3) {
                    e = e3;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            b.v.c.t1("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e4) {
                        b.v.c.p1("Fail to capture the webview", e4);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                b.v.c.C0("Failed to capture the webview bitmap.");
                return;
            }
            this.j = true;
            Runnable runnable = new Runnable(this, bitmap) { // from class: c.d.b.a.e.a.oj

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final tj f6491b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final Bitmap f6492c;

                {
                    this.f6491b = this;
                    this.f6492c = bitmap;
                }

                /*  JADX ERROR: Type inference failed with stack overflow
                    jadx.core.utils.exceptions.JadxOverflowException
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                    */
                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        r6 = this;
                        c.d.b.a.e.a.tj r0 = r6.f6491b
                        android.graphics.Bitmap r1 = r6.f6492c
                        java.util.Objects.requireNonNull(r0)
                        c.d.b.a.e.a.x32 r2 = c.d.b.a.e.a.x32.f8300c
                        c.d.b.a.e.a.v32 r2 = new c.d.b.a.e.a.v32
                        r3 = 128(0x80, float:1.8E-43)
                        r2.<init>(r3)
                        android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.PNG
                        r4 = 0
                        r1.compress(r3, r4, r2)
                        java.lang.Object r1 = r0.h
                        monitor-enter(r1)
                        c.d.b.a.e.a.c82 r0 = r0.f7497a     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.p82 r3 = c.d.b.a.e.a.s82.v()     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.x32 r2 = r2.a()     // Catch: java.lang.Throwable -> L6d
                        boolean r5 = r3.f7627d     // Catch: java.lang.Throwable -> L6d
                        if (r5 == 0) goto L2c
                        r3.g()     // Catch: java.lang.Throwable -> L6d
                        r3.f7627d = r4     // Catch: java.lang.Throwable -> L6d
                    L2c:
                        MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r3.f7626c     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.s82 r5 = (c.d.b.a.e.a.s82) r5     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.s82.z(r5, r2)     // Catch: java.lang.Throwable -> L6d
                        boolean r2 = r3.f7627d     // Catch: java.lang.Throwable -> L6d
                        if (r2 == 0) goto L3c
                        r3.g()     // Catch: java.lang.Throwable -> L6d
                        r3.f7627d = r4     // Catch: java.lang.Throwable -> L6d
                    L3c:
                        MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r3.f7626c     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.s82 r2 = (c.d.b.a.e.a.s82) r2     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.s82.y(r2)     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.r82 r2 = c.d.b.a.e.a.r82.TYPE_CREATIVE     // Catch: java.lang.Throwable -> L6d
                        boolean r5 = r3.f7627d     // Catch: java.lang.Throwable -> L6d
                        if (r5 == 0) goto L4e
                        r3.g()     // Catch: java.lang.Throwable -> L6d
                        r3.f7627d = r4     // Catch: java.lang.Throwable -> L6d
                    L4e:
                        MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r3.f7626c     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.s82 r5 = (c.d.b.a.e.a.s82) r5     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.s82.x(r5, r2)     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.x42 r2 = r3.i()     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.s82 r2 = (c.d.b.a.e.a.s82) r2     // Catch: java.lang.Throwable -> L6d
                        boolean r3 = r0.f7627d     // Catch: java.lang.Throwable -> L6d
                        if (r3 == 0) goto L64
                        r0.g()     // Catch: java.lang.Throwable -> L6d
                        r0.f7627d = r4     // Catch: java.lang.Throwable -> L6d
                    L64:
                        MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r0.f7626c     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.c92 r0 = (c.d.b.a.e.a.c92) r0     // Catch: java.lang.Throwable -> L6d
                        c.d.b.a.e.a.c92.I(r0, r2)     // Catch: java.lang.Throwable -> L6d
                        monitor-exit(r1)     // Catch: java.lang.Throwable -> L6d
                        return
                    L6d:
                        r0 = move-exception
                        monitor-exit(r1)     // Catch: java.lang.Throwable -> L6d
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.oj.run():void");
                }
            };
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                runnable.run();
            } else {
                zm.f8791a.execute(runnable);
            }
        }
    }

    @Override // c.d.b.a.e.a.yj
    public final void d() {
        synchronized (this.h) {
            this.f7498b.keySet();
            ct1 ct1VarA = hu0.a(Collections.emptyMap());
            is1 is1Var = new is1(this) { // from class: c.d.b.a.e.a.pj

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final tj f6684a;

                {
                    this.f6684a = this;
                }

                /*  JADX ERROR: Type inference failed with stack overflow
                    jadx.core.utils.exceptions.JadxOverflowException
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                    */
                @Override // c.d.b.a.e.a.is1
                public final c.d.b.a.e.a.ct1 a(java.lang.Object r12) {
                    /*
                        Method dump skipped, instruction units count: 554
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.pj.a(java.lang.Object):c.d.b.a.e.a.ct1");
                }
            };
            dt1 dt1Var = zm.f;
            ct1 ct1VarS = hu0.s(ct1VarA, is1Var, dt1Var);
            ct1 ct1VarR = hu0.r(ct1VarS, 10L, TimeUnit.SECONDS, zm.f8794d);
            ((ur1) ct1VarS).d(new vs1(ct1VarS, new sj(ct1VarR)), dt1Var);
            l.add(ct1VarR);
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.yj
    public final void t(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.h
            monitor-enter(r0)
            r1 = 0
            if (r5 != 0) goto L1c
            c.d.b.a.e.a.c82 r5 = r4.f7497a     // Catch: java.lang.Throwable -> L12
            boolean r2 = r5.f7627d     // Catch: java.lang.Throwable -> L12
            if (r2 == 0) goto L14
            r5.g()     // Catch: java.lang.Throwable -> L12
            r5.f7627d = r1     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r5 = move-exception
            goto L30
        L14:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r5.f7626c     // Catch: java.lang.Throwable -> L12
            c.d.b.a.e.a.c92 r5 = (c.d.b.a.e.a.c92) r5     // Catch: java.lang.Throwable -> L12
            c.d.b.a.e.a.c92.H(r5)     // Catch: java.lang.Throwable -> L12
            goto L2e
        L1c:
            c.d.b.a.e.a.c82 r2 = r4.f7497a     // Catch: java.lang.Throwable -> L12
            boolean r3 = r2.f7627d     // Catch: java.lang.Throwable -> L12
            if (r3 == 0) goto L27
            r2.g()     // Catch: java.lang.Throwable -> L12
            r2.f7627d = r1     // Catch: java.lang.Throwable -> L12
        L27:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r2.f7626c     // Catch: java.lang.Throwable -> L12
            c.d.b.a.e.a.c92 r1 = (c.d.b.a.e.a.c92) r1     // Catch: java.lang.Throwable -> L12
            c.d.b.a.e.a.c92.G(r1, r5)     // Catch: java.lang.Throwable -> L12
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            return
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.tj.t(java.lang.String):void");
    }

    @Override // c.d.b.a.e.a.yj
    public final wj zza() {
        return this.g;
    }
}
