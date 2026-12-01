package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xf extends c.d.b.a.a.y.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a7 f8355a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wf f8357c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c.d.b.a.a.y.b.AbstractC0079b> f8356b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Object> f8358d = new ArrayList();

    public xf(a7 a7Var) {
        this.f8355a = a7Var;
        wf wfVar = null;
        try {
            List listD = a7Var.d();
            if (listD != null) {
                for (Object obj : listD) {
                    l5 l5VarD3 = obj instanceof IBinder ? y4.D3((IBinder) obj) : null;
                    if (l5VarD3 != null) {
                        this.f8356b.add(new wf(l5VarD3));
                    }
                }
            }
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
        try {
            List listV = this.f8355a.v();
            if (listV != null) {
                for (Object obj2 : listV) {
                    l0 l0VarD3 = obj2 instanceof IBinder ? m1.D3((IBinder) obj2) : null;
                    if (l0VarD3 != null) {
                        this.f8358d.add(new m0(l0VarD3));
                    }
                }
            }
        } catch (RemoteException e3) {
            b.v.c.p1("", e3);
        }
        try {
            l5 l5VarF = this.f8355a.f();
            if (l5VarF != null) {
                wfVar = new wf(l5VarF);
            }
        } catch (RemoteException e4) {
            b.v.c.p1("", e4);
        }
        this.f8357c = wfVar;
        try {
            if (this.f8355a.l() != null) {
                new vf(this.f8355a.l());
            }
        } catch (RemoteException e5) {
            b.v.c.p1("", e5);
        }
    }

    @Override // c.d.b.a.a.y.b
    public final void a() {
        try {
            this.f8355a.n();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
        }
    }

    @Override // c.d.b.a.a.y.b
    public final String b() {
        try {
            return this.f8355a.g();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            return null;
        }
    }

    @Override // c.d.b.a.a.y.b
    public final String c() {
        try {
            return this.f8355a.i();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            return null;
        }
    }

    @Override // c.d.b.a.a.y.b
    public final String d() {
        try {
            return this.f8355a.c();
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            return null;
        }
    }

    @Override // c.d.b.a.a.y.b
    public final c.d.b.a.a.m e() {
        try {
            if (this.f8355a.x() != null) {
                return new p1(this.f8355a.x());
            }
            return null;
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            return null;
        }
    }

    @Override // c.d.b.a.a.y.b
    public final Double f() {
        try {
            double dJ = this.f8355a.j();
            if (dJ == -1.0d) {
                return null;
            }
            return Double.valueOf(dJ);
        } catch (RemoteException e2) {
            b.v.c.p1("", e2);
            return null;
        }
    }
}
