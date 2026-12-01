package c.d.b.a.e.a;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class pn1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile w80 f6717d = w80.UNKNOWN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f6719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.d.b.a.g.f<co2> f6720c;

    public pn1(Context context, Executor executor, c.d.b.a.g.f<co2> fVar) {
        this.f6718a = context;
        this.f6719b = executor;
        this.f6720c = fVar;
    }

    public static pn1 a(final Context context, Executor executor) {
        Callable callable = new Callable(context) { // from class: c.d.b.a.e.a.nn1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Context f6310a;

            {
                this.f6310a = context;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new co2(this.f6310a, "GLAS", null);
            }
        };
        b.v.c.h(executor, "Executor must not be null");
        b.v.c.h(callable, "Callback must not be null");
        c.d.b.a.g.t tVar = new c.d.b.a.g.t();
        executor.execute(new c.d.b.a.g.v(tVar, callable));
        return new pn1(context, executor, tVar);
    }

    public final c.d.b.a.g.f<Boolean> b(int i, long j) {
        return f(i, j, null, null, null, null);
    }

    public final c.d.b.a.g.f<Boolean> c(int i, long j, Exception exc) {
        return f(i, j, exc, null, null, null);
    }

    public final c.d.b.a.g.f d(int i, long j, String str) {
        return f(i, j, null, str, null, null);
    }

    public final c.d.b.a.g.f<Boolean> e(int i, String str) {
        return f(i, 0L, null, null, null, str);
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final c.d.b.a.g.f<java.lang.Boolean> f(int r4, long r5, java.lang.Exception r7, java.lang.String r8, java.util.Map<java.lang.String, java.lang.String> r9, java.lang.String r10) {
        /*
            r3 = this;
            c.d.b.a.e.a.v40 r9 = c.d.b.a.e.a.y90.v()
            android.content.Context r0 = r3.f6718a
            java.lang.String r0 = r0.getPackageName()
            boolean r1 = r9.f7627d
            r2 = 0
            if (r1 == 0) goto L14
            r9.g()
            r9.f7627d = r2
        L14:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r9.f7626c
            c.d.b.a.e.a.y90 r1 = (c.d.b.a.e.a.y90) r1
            c.d.b.a.e.a.y90.x(r1, r0)
            boolean r0 = r9.f7627d
            if (r0 == 0) goto L24
            r9.g()
            r9.f7627d = r2
        L24:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r0 = r9.f7626c
            c.d.b.a.e.a.y90 r0 = (c.d.b.a.e.a.y90) r0
            c.d.b.a.e.a.y90.y(r0, r5)
            c.d.b.a.e.a.w80 r5 = c.d.b.a.e.a.pn1.f6717d
            boolean r6 = r9.f7627d
            if (r6 == 0) goto L36
            r9.g()
            r9.f7627d = r2
        L36:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r6 = r9.f7626c
            c.d.b.a.e.a.y90 r6 = (c.d.b.a.e.a.y90) r6
            c.d.b.a.e.a.y90.D(r6, r5)
            if (r7 == 0) goto L7c
            java.lang.Object r5 = c.d.b.a.e.a.eq1.f4396a
            java.io.StringWriter r5 = new java.io.StringWriter
            r5.<init>()
            java.io.PrintWriter r6 = new java.io.PrintWriter
            r6.<init>(r5)
            c.d.b.a.e.a.y22 r0 = c.d.b.a.e.a.e32.f4247a
            r0.c(r7, r6)
            java.lang.String r5 = r5.toString()
            boolean r6 = r9.f7627d
            if (r6 == 0) goto L5d
            r9.g()
            r9.f7627d = r2
        L5d:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r6 = r9.f7626c
            c.d.b.a.e.a.y90 r6 = (c.d.b.a.e.a.y90) r6
            c.d.b.a.e.a.y90.z(r6, r5)
            java.lang.Class r5 = r7.getClass()
            java.lang.String r5 = r5.getName()
            boolean r6 = r9.f7627d
            if (r6 == 0) goto L75
            r9.g()
            r9.f7627d = r2
        L75:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r6 = r9.f7626c
            c.d.b.a.e.a.y90 r6 = (c.d.b.a.e.a.y90) r6
            c.d.b.a.e.a.y90.A(r6, r5)
        L7c:
            if (r10 == 0) goto L8e
            boolean r5 = r9.f7627d
            if (r5 == 0) goto L87
            r9.g()
            r9.f7627d = r2
        L87:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r9.f7626c
            c.d.b.a.e.a.y90 r5 = (c.d.b.a.e.a.y90) r5
            c.d.b.a.e.a.y90.B(r5, r10)
        L8e:
            if (r8 == 0) goto La0
            boolean r5 = r9.f7627d
            if (r5 == 0) goto L99
            r9.g()
            r9.f7627d = r2
        L99:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r9.f7626c
            c.d.b.a.e.a.y90 r5 = (c.d.b.a.e.a.y90) r5
            c.d.b.a.e.a.y90.C(r5, r8)
        La0:
            c.d.b.a.g.f<c.d.b.a.e.a.co2> r5 = r3.f6720c
            java.util.concurrent.Executor r6 = r3.f6719b
            c.d.b.a.e.a.on1 r7 = new c.d.b.a.e.a.on1
            r7.<init>(r9, r4)
            c.d.b.a.g.t r5 = (c.d.b.a.g.t) r5
            java.util.Objects.requireNonNull(r5)
            c.d.b.a.g.t r4 = new c.d.b.a.g.t
            r4.<init>()
            c.d.b.a.g.q<TResult> r8 = r5.f9898b
            c.d.b.a.g.i r9 = new c.d.b.a.g.i
            int r10 = c.d.b.a.g.u.f9902a
            r9.<init>(r6, r7, r4)
            r8.b(r9)
            r5.g()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.pn1.f(int, long, java.lang.Exception, java.lang.String, java.util.Map, java.lang.String):c.d.b.a.g.f");
    }
}
