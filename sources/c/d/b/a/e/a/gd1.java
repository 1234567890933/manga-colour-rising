package c.d.b.a.e.a;

import c.d.b.a.e.a.b40;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class gd1<RequestComponentT extends b40<AdT>, AdT> implements pd1<RequestComponentT, AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final pd1<RequestComponentT, AdT> f4744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public RequestComponentT f4745b;

    public gd1(pd1<RequestComponentT, AdT> pd1Var) {
        this.f4744a = pd1Var;
    }

    @Override // c.d.b.a.e.a.pd1
    public final synchronized ct1<AdT> a(qd1 qd1Var, od1<RequestComponentT> od1Var) {
        RequestComponentT requestcomponentt;
        if (qd1Var.f6852a != null) {
            RequestComponentT requestcomponenttD = od1Var.a(qd1Var.f6853b).d();
            this.f4745b = requestcomponenttD;
            b20<AdT> b20VarB = requestcomponenttD.b();
            return b20VarB.c(b20VarB.a(hu0.a(qd1Var.f6852a)));
        }
        ct1<AdT> ct1VarA = this.f4744a.a(qd1Var, od1Var);
        fd1 fd1Var = (fd1) this.f4744a;
        synchronized (fd1Var) {
            requestcomponentt = fd1Var.f4532a;
        }
        this.f4745b = requestcomponentt;
        return ct1VarA;
    }

    @Override // c.d.b.a.e.a.pd1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final synchronized RequestComponentT b() {
        return this.f4745b;
    }
}
