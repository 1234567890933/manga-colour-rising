package c.d.b.a.e.a;

import c.d.b.a.e.a.b62;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes.dex */
public class au1<PrimitiveT, KeyProtoT extends b62> implements zt1<PrimitiveT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final du1<KeyProtoT> f3588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<PrimitiveT> f3589b;

    public au1(du1<KeyProtoT> du1Var, Class<PrimitiveT> cls) {
        if (!du1Var.f().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", du1Var.toString(), cls.getName()));
        }
        this.f3588a = du1Var;
        this.f3589b = cls;
    }

    public final b62 a(x32 x32Var) throws GeneralSecurityException {
        try {
            bu1<?, KeyProtoT> bu1VarG = this.f3588a.g();
            b62 b62VarB = bu1VarG.b(x32Var);
            bu1VarG.a(b62VarB);
            return bu1VarG.c(b62VarB);
        } catch (j52 e2) {
            String name = this.f3588a.g().f3802a.getName();
            throw new GeneralSecurityException(name.length() != 0 ? "Failures parsing proto of type ".concat(name) : new String("Failures parsing proto of type "), e2);
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final c.d.b.a.e.a.g02 b(c.d.b.a.e.a.x32 r5) {
        /*
            r4 = this;
            c.d.b.a.e.a.du1<KeyProtoT extends c.d.b.a.e.a.b62> r0 = r4.f3588a     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.bu1 r0 = r0.g()     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.b62 r5 = r0.b(r5)     // Catch: c.d.b.a.e.a.j52 -> L5d
            r0.a(r5)     // Catch: c.d.b.a.e.a.j52 -> L5d
            java.lang.Object r5 = r0.c(r5)     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.e02 r0 = c.d.b.a.e.a.g02.y()     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.du1<KeyProtoT extends c.d.b.a.e.a.b62> r1 = r4.f3588a     // Catch: c.d.b.a.e.a.j52 -> L5d
            java.lang.String r1 = r1.a()     // Catch: c.d.b.a.e.a.j52 -> L5d
            boolean r2 = r0.f7627d     // Catch: c.d.b.a.e.a.j52 -> L5d
            r3 = 0
            if (r2 == 0) goto L25
            r0.g()     // Catch: c.d.b.a.e.a.j52 -> L5d
            r0.f7627d = r3     // Catch: c.d.b.a.e.a.j52 -> L5d
        L25:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r2 = r0.f7626c     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.g02 r2 = (c.d.b.a.e.a.g02) r2     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.g02.B(r2, r1)     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.x32 r5 = r5.b()     // Catch: c.d.b.a.e.a.j52 -> L5d
            boolean r1 = r0.f7627d     // Catch: c.d.b.a.e.a.j52 -> L5d
            if (r1 == 0) goto L39
            r0.g()     // Catch: c.d.b.a.e.a.j52 -> L5d
            r0.f7627d = r3     // Catch: c.d.b.a.e.a.j52 -> L5d
        L39:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.g02 r1 = (c.d.b.a.e.a.g02) r1     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.g02.C(r1, r5)     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.du1<KeyProtoT extends c.d.b.a.e.a.b62> r5 = r4.f3588a     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.f02 r5 = r5.b()     // Catch: c.d.b.a.e.a.j52 -> L5d
            boolean r1 = r0.f7627d     // Catch: c.d.b.a.e.a.j52 -> L5d
            if (r1 == 0) goto L4f
            r0.g()     // Catch: c.d.b.a.e.a.j52 -> L5d
            r0.f7627d = r3     // Catch: c.d.b.a.e.a.j52 -> L5d
        L4f:
            MessageType extends c.d.b.a.e.a.x42<MessageType, BuilderType> r1 = r0.f7626c     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.g02 r1 = (c.d.b.a.e.a.g02) r1     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.g02.D(r1, r5)     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.x42 r5 = r0.i()     // Catch: c.d.b.a.e.a.j52 -> L5d
            c.d.b.a.e.a.g02 r5 = (c.d.b.a.e.a.g02) r5     // Catch: c.d.b.a.e.a.j52 -> L5d
            return r5
        L5d:
            r5 = move-exception
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.String r1 = "Unexpected proto"
            r0.<init>(r1, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.au1.b(c.d.b.a.e.a.x32):c.d.b.a.e.a.g02");
    }

    public final PrimitiveT c(KeyProtoT keyprotot) throws GeneralSecurityException {
        if (Void.class.equals(this.f3589b)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.f3588a.d(keyprotot);
        return (PrimitiveT) this.f3588a.e(keyprotot, this.f3589b);
    }
}
