package c.d.b.a.e.a;

import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes.dex */
public final class fw1 extends bu1<xy1, vy1> {
    public fw1(gw1 gw1Var, Class cls) {
        super(cls);
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ void a(b62 b62Var) throws InvalidAlgorithmParameterException {
        xy1 xy1Var = (xy1) b62Var;
        if (xy1Var.v() == 64) {
            return;
        }
        int iV = xy1Var.v();
        StringBuilder sb = new StringBuilder(61);
        sb.append("invalid key size: ");
        sb.append(iV);
        sb.append(". Valid keys must have 64 bytes.");
        throw new InvalidAlgorithmParameterException(sb.toString());
    }

    @Override // c.d.b.a.e.a.bu1
    public final /* bridge */ /* synthetic */ b62 b(x32 x32Var) {
        return xy1.w(x32Var, k42.a());
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // c.d.b.a.e.a.bu1
    public final c.d.b.a.e.a.vy1 c(c.d.b.a.e.a.b62 r4) {
        /*
            r3 = this;
            c.d.b.a.e.a.xy1 r4 = (c.d.b.a.e.a.xy1) r4
            c.d.b.a.e.a.uy1 r0 = c.d.b.a.e.a.vy1.y()
            int r4 = r4.v()
            byte[] r4 = c.d.b.a.e.a.u22.a(r4)
            int r1 = r4.length
            r2 = 0
            c.d.b.a.e.a.x32 r4 = c.d.b.a.e.a.x32.B(r4, r2, r1)
            boolean r1 = r0.f7627d
            if (r1 == 0) goto L1d
            r0.g()
            r0.f7627d = r2
        L1d:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c
            c.d.b.a.e.a.vy1 r1 = (c.d.b.a.e.a.vy1) r1
            c.d.b.a.e.a.vy1.B(r1, r4)
            boolean r4 = r0.f7627d
            if (r4 == 0) goto L2d
            r0.g()
            r0.f7627d = r2
        L2d:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r4 = r0.f7626c
            c.d.b.a.e.a.vy1 r4 = (c.d.b.a.e.a.vy1) r4
            c.d.b.a.e.a.vy1.A(r4)
            c.d.b.a.e.a.x42 r4 = r0.i()
            c.d.b.a.e.a.vy1 r4 = (c.d.b.a.e.a.vy1) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.fw1.c(c.d.b.a.e.a.b62):java.lang.Object");
    }
}
