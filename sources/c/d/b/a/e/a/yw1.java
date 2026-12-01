package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class yw1 extends bu1<lx1, jx1> {
    public yw1(Class cls) {
        super(cls);
    }

    @Override // c.d.b.a.e.a.bu1
    public final void a(b62 b62Var) throws GeneralSecurityException {
        lx1 lx1Var = (lx1) b62Var;
        zw1.h(lx1Var.w());
        if (lx1Var.v() != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ b62 b(x32 x32Var) {
        return lx1.x(x32Var, k42.a());
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.bu1
    public final c.d.b.a.e.a.jx1 c(c.d.b.a.e.a.b62 r5) {
        /*
            r4 = this;
            c.d.b.a.e.a.lx1 r5 = (c.d.b.a.e.a.lx1) r5
            c.d.b.a.e.a.ix1 r0 = c.d.b.a.e.a.jx1.z()
            boolean r1 = r0.f7627d
            r2 = 0
            if (r1 == 0) goto L10
            r0.g()
            r0.f7627d = r2
        L10:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c
            c.d.b.a.e.a.jx1 r1 = (c.d.b.a.e.a.jx1) r1
            c.d.b.a.e.a.jx1.B(r1)
            int r1 = r5.v()
            byte[] r1 = c.d.b.a.e.a.u22.a(r1)
            int r3 = r1.length
            c.d.b.a.e.a.x32 r1 = c.d.b.a.e.a.x32.B(r1, r2, r3)
            boolean r3 = r0.f7627d
            if (r3 == 0) goto L2d
            r0.g()
            r0.f7627d = r2
        L2d:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r0.f7626c
            c.d.b.a.e.a.jx1 r3 = (c.d.b.a.e.a.jx1) r3
            c.d.b.a.e.a.jx1.C(r3, r1)
            c.d.b.a.e.a.nx1 r5 = r5.w()
            boolean r1 = r0.f7627d
            if (r1 == 0) goto L41
            r0.g()
            r0.f7627d = r2
        L41:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c
            c.d.b.a.e.a.jx1 r1 = (c.d.b.a.e.a.jx1) r1
            c.d.b.a.e.a.jx1.D(r1, r5)
            c.d.b.a.e.a.x42 r5 = r0.i()
            c.d.b.a.e.a.jx1 r5 = (c.d.b.a.e.a.jx1) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.yw1.c(c.d.b.a.e.a.b62):java.lang.Object");
    }
}
