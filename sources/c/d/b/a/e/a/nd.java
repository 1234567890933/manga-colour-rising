package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class nd extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6244b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile d1 f6245c;

    @Override // c.d.b.a.e.a.a1
    public final void N(boolean z) throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final void b2(d1 d1Var) {
        synchronized (this.f6244b) {
            this.f6245c = d1Var;
        }
    }

    @Override // c.d.b.a.e.a.a1
    public final void c() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final void d() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final boolean f() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final float h() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final int i() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final float j() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final void l() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final float m() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final boolean n() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final boolean p() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final d1 u() {
        d1 d1Var;
        synchronized (this.f6244b) {
            d1Var = this.f6245c;
        }
        return d1Var;
    }
}
