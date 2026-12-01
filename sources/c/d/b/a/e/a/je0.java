package c.d.b.a.e.a;

import android.os.RemoteException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class je0 extends z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5379b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final a1 f5380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final md f5381d;

    public je0(@Nullable a1 a1Var, @Nullable md mdVar) {
        this.f5380c = a1Var;
        this.f5381d = mdVar;
    }

    @Override // c.d.b.a.e.a.a1
    public final void N(boolean z) throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final void b2(d1 d1Var) {
        synchronized (this.f5379b) {
            a1 a1Var = this.f5380c;
            if (a1Var != null) {
                a1Var.b2(d1Var);
            }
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
    public final float h() {
        md mdVar = this.f5381d;
        if (mdVar != null) {
            return mdVar.Q();
        }
        return 0.0f;
    }

    @Override // c.d.b.a.e.a.a1
    public final int i() throws RemoteException {
        throw new RemoteException();
    }

    @Override // c.d.b.a.e.a.a1
    public final float j() {
        md mdVar = this.f5381d;
        if (mdVar != null) {
            return mdVar.C();
        }
        return 0.0f;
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
        synchronized (this.f5379b) {
            a1 a1Var = this.f5380c;
            if (a1Var == null) {
                return null;
            }
            return a1Var.u();
        }
    }
}
