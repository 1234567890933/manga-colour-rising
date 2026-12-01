package c.d.b.a.e.a;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public final class gv1 extends bu1<fy1, dy1> {
    public gv1(hv1 hv1Var, Class cls) {
        super(cls);
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ void a(b62 b62Var) throws GeneralSecurityException {
        fy1 fy1Var = (fy1) b62Var;
        v22.a(fy1Var.w());
        if (fy1Var.v().v() != 12 && fy1Var.v().v() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ b62 b(x32 x32Var) {
        return fy1.x(x32Var, k42.a());
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.bu1
    public final c.d.b.a.e.a.dy1 c(c.d.b.a.e.a.b62 r5) {
        /*
            r4 = this;
            c.d.b.a.e.a.fy1 r5 = (c.d.b.a.e.a.fy1) r5
            c.d.b.a.e.a.cy1 r0 = c.d.b.a.e.a.dy1.z()
            int r1 = r5.w()
            byte[] r1 = c.d.b.a.e.a.u22.a(r1)
            int r2 = r1.length
            r3 = 0
            c.d.b.a.e.a.x32 r1 = c.d.b.a.e.a.x32.B(r1, r3, r2)
            boolean r2 = r0.f7627d
            if (r2 == 0) goto L1d
            r0.g()
            r0.f7627d = r3
        L1d:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c
            c.d.b.a.e.a.dy1 r2 = (c.d.b.a.e.a.dy1) r2
            c.d.b.a.e.a.dy1.D(r2, r1)
            c.d.b.a.e.a.hy1 r5 = r5.v()
            boolean r1 = r0.f7627d
            if (r1 == 0) goto L31
            r0.g()
            r0.f7627d = r3
        L31:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c
            c.d.b.a.e.a.dy1 r1 = (c.d.b.a.e.a.dy1) r1
            c.d.b.a.e.a.dy1.C(r1, r5)
            boolean r5 = r0.f7627d
            if (r5 == 0) goto L41
            r0.g()
            r0.f7627d = r3
        L41:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r5 = r0.f7626c
            c.d.b.a.e.a.dy1 r5 = (c.d.b.a.e.a.dy1) r5
            c.d.b.a.e.a.dy1.B(r5)
            c.d.b.a.e.a.x42 r5 = r0.i()
            c.d.b.a.e.a.dy1 r5 = (c.d.b.a.e.a.dy1) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.gv1.c(c.d.b.a.e.a.b62):java.lang.Object");
    }
}
