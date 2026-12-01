package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends c.d.b.a.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5106a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c.d.b.a.a.c f5107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j1 f5108c;

    public i1(j1 j1Var) {
        this.f5108c = j1Var;
    }

    @Override // c.d.b.a.a.c
    public final void b() {
        synchronized (this.f5106a) {
            c.d.b.a.a.c cVar = this.f5107b;
            if (cVar != null) {
                cVar.b();
            }
        }
    }

    @Override // c.d.b.a.a.c
    public final void c(c.d.b.a.a.l lVar) {
        a1 a1VarO;
        j1 j1Var = this.f5108c;
        c.d.b.a.a.q qVar = j1Var.f5298c;
        t tVar = j1Var.i;
        if (tVar != null) {
            try {
                a1VarO = tVar.O();
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
                a1VarO = null;
            }
        } else {
            a1VarO = null;
        }
        qVar.c(a1VarO);
        synchronized (this.f5106a) {
            c.d.b.a.a.c cVar = this.f5107b;
            if (cVar != null) {
                cVar.c(lVar);
            }
        }
    }

    @Override // c.d.b.a.a.c
    public final void d() {
        synchronized (this.f5106a) {
            c.d.b.a.a.c cVar = this.f5107b;
            if (cVar != null) {
                cVar.d();
            }
        }
    }

    @Override // c.d.b.a.a.c
    public final void e() {
        a1 a1VarO;
        j1 j1Var = this.f5108c;
        c.d.b.a.a.q qVar = j1Var.f5298c;
        t tVar = j1Var.i;
        if (tVar != null) {
            try {
                a1VarO = tVar.O();
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
                a1VarO = null;
            }
        } else {
            a1VarO = null;
        }
        qVar.c(a1VarO);
        synchronized (this.f5106a) {
            c.d.b.a.a.c cVar = this.f5107b;
            if (cVar != null) {
                cVar.e();
            }
        }
    }

    @Override // c.d.b.a.a.c
    public final void g() {
        synchronized (this.f5106a) {
            c.d.b.a.a.c cVar = this.f5107b;
            if (cVar != null) {
                cVar.g();
            }
        }
    }
}
