package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class bx1 extends bu1<zz1, xz1> {
    public bx1(cx1 cx1Var, Class cls) {
        super(cls);
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* synthetic */ void a(b62 b62Var) throws GeneralSecurityException {
        zz1 zz1Var = (zz1) b62Var;
        if (zz1Var.w() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        cx1.i(zz1Var.v());
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ b62 b(x32 x32Var) {
        return zz1.x(x32Var, k42.a());
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.bu1
    public final c.d.b.a.e.a.xz1 c(c.d.b.a.e.a.b62 r5) {
        /*
            r4 = this;
            c.d.b.a.e.a.zz1 r5 = (c.d.b.a.e.a.zz1) r5
            c.d.b.a.e.a.wz1 r0 = c.d.b.a.e.a.xz1.z()
            boolean r1 = r0.f7627d
            r2 = 0
            if (r1 == 0) goto L10
            r0.g()
            r0.f7627d = r2
        L10:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c
            c.d.b.a.e.a.xz1 r1 = (c.d.b.a.e.a.xz1) r1
            c.d.b.a.e.a.xz1.C(r1)
            c.d.b.a.e.a.c02 r1 = r5.v()
            boolean r3 = r0.f7627d
            if (r3 == 0) goto L24
            r0.g()
            r0.f7627d = r2
        L24:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r3 = r0.f7626c
            c.d.b.a.e.a.xz1 r3 = (c.d.b.a.e.a.xz1) r3
            c.d.b.a.e.a.xz1.D(r3, r1)
            int r5 = r5.w()
            byte[] r5 = c.d.b.a.e.a.u22.a(r5)
            int r1 = r5.length
            c.d.b.a.e.a.x32 r5 = c.d.b.a.e.a.x32.B(r5, r2, r1)
            boolean r1 = r0.f7627d
            if (r1 == 0) goto L41
            r0.g()
            r0.f7627d = r2
        L41:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c
            c.d.b.a.e.a.xz1 r1 = (c.d.b.a.e.a.xz1) r1
            c.d.b.a.e.a.xz1.F(r1, r5)
            c.d.b.a.e.a.x42 r5 = r0.i()
            c.d.b.a.e.a.xz1 r5 = (c.d.b.a.e.a.xz1) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.bx1.c(c.d.b.a.e.a.b62):java.lang.Object");
    }
}
