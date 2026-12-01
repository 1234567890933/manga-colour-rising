package c.d.b.a.e.a;

import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes.dex */
@ParametersAreNonnullByDefault
public final class ec<I, O> implements ec<I, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final sb<O> f4300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final tb<I> f4301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nb f4302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4303d;

    public ec(nb nbVar, String str, tb<I> tbVar, sb<O> sbVar) {
        this.f4302c = nbVar;
        this.f4303d = str;
        this.f4301b = tbVar;
        this.f4300a = sbVar;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final c.d.b.a.e.a.ct1<O> a(I r1) {
        /*
            r0 = this;
            c.d.b.a.e.a.ct1 r1 = r0.b(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.ec.a(java.lang.Object):c.d.b.a.e.a.ct1");
    }

    public final ct1<O> b(I i) {
        dn dnVar = new dn();
        hb hbVarB = this.f4302c.b(null);
        hbVarB.a(new bc(this, hbVarB, i, dnVar), new cc(dnVar, hbVarB));
        return dnVar;
    }
}
