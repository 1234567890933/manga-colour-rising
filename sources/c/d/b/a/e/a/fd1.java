package c.d.b.a.e.a;

import c.d.b.a.e.a.b40;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class fd1<RequestComponentT extends b40<AdT>, AdT> implements pd1<RequestComponentT, AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    public RequestComponentT f4532a;

    @Override // c.d.b.a.e.a.pd1
    public final synchronized ct1<AdT> a(qd1 qd1Var, od1<RequestComponentT> od1Var) {
        b20<AdT> b20VarB;
        RequestComponentT requestcomponenttD = od1Var.a(qd1Var.f6853b).d();
        this.f4532a = requestcomponenttD;
        b20VarB = requestcomponenttD.b();
        return b20VarB.c(b20VarB.b());
    }

    @Override // c.d.b.a.e.a.pd1
    public final Object b() {
        RequestComponentT requestcomponentt;
        synchronized (this) {
            requestcomponentt = this.f4532a;
        }
        return requestcomponentt;
    }
}
