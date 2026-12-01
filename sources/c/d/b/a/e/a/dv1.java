package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class dv1 extends bu1<yx1, wx1> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ev1 f4205b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dv1(ev1 ev1Var, Class cls) {
        super(cls);
        this.f4205b = ev1Var;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final c.d.b.a.e.a.wx1 d(c.d.b.a.e.a.yx1 r4) {
        /*
            c.d.b.a.e.a.vx1 r0 = c.d.b.a.e.a.wx1.z()
            c.d.b.a.e.a.ay1 r1 = r4.v()
            boolean r2 = r0.f7627d
            r3 = 0
            if (r2 == 0) goto L12
            r0.g()
            r0.f7627d = r3
        L12:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
            c.d.b.a.e.a.wx1 r2 = (c.d.b.a.e.a.wx1) r2
            c.d.b.a.e.a.wx1.D(r2, r1)
            int r4 = r4.w()
            byte[] r4 = c.d.b.a.e.a.u22.a(r4)
            int r1 = r4.length
            c.d.b.a.e.a.x32 r4 = c.d.b.a.e.a.x32.B(r4, r3, r1)
            boolean r1 = r0.f7627d
            if (r1 == 0) goto L2f
            r0.g()
            r0.f7627d = r3
        L2f:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c
            c.d.b.a.e.a.wx1 r1 = (c.d.b.a.e.a.wx1) r1
            c.d.b.a.e.a.wx1.F(r1, r4)
            boolean r4 = r0.f7627d
            if (r4 == 0) goto L3f
            r0.g()
            r0.f7627d = r3
        L3f:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r4 = r0.f7626c
            c.d.b.a.e.a.wx1 r4 = (c.d.b.a.e.a.wx1) r4
            c.d.b.a.e.a.wx1.C(r4)
            c.d.b.a.e.a.x42 r4 = r0.i()
            c.d.b.a.e.a.wx1 r4 = (c.d.b.a.e.a.wx1) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.dv1.d(c.d.b.a.e.a.yx1):c.d.b.a.e.a.wx1");
    }

    @Override // c.d.b.a.e.a.bu1
    public final void a(b62 b62Var) throws GeneralSecurityException {
        yx1 yx1Var = (yx1) b62Var;
        v22.a(yx1Var.w());
        ev1.i(yx1Var.v());
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ b62 b(x32 x32Var) {
        return yx1.x(x32Var, k42.a());
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ wx1 c(b62 b62Var) {
        return d((yx1) b62Var);
    }
}
