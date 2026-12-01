package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class a31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ue0 f3400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m21 f3401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u40 f3402c;

    public a31(ue0 ue0Var, mk1 mk1Var) {
        this.f3400a = ue0Var;
        final m21 m21Var = new m21(mk1Var);
        this.f3401b = m21Var;
        final ca caVar = ue0Var.f7672e;
        this.f3402c = new u40(m21Var, caVar) { // from class: c.d.b.a.e.a.z21

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final m21 f8677b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final ca f8678c;

            {
                this.f8677b = m21Var;
                this.f8678c = caVar;
            }

            @Override // c.d.b.a.e.a.u40
            public final void Q(xr2 xr2Var) {
                m21 m21Var2 = this.f8677b;
                ca caVar2 = this.f8678c;
                m21Var2.Q(xr2Var);
                if (caVar2 != null) {
                    try {
                        caVar2.s(xr2Var);
                    } catch (RemoteException e2) {
                        b.v.c.z1("#007 Could not call remote method.", e2);
                    }
                }
                if (caVar2 != null) {
                    try {
                        caVar2.G(xr2Var.f8422b);
                    } catch (RemoteException e3) {
                        b.v.c.z1("#007 Could not call remote method.", e3);
                    }
                }
            }
        };
    }
}
