package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class hj0 extends c.d.b.a.a.q.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ke0 f5012a;

    public hj0(ke0 ke0Var) {
        this.f5012a = ke0Var;
    }

    public static d1 d(ke0 ke0Var) {
        a1 a1VarS = ke0Var.s();
        if (a1VarS == null) {
            return null;
        }
        try {
            return a1VarS.u();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // c.d.b.a.a.q.a
    public final void a() {
        d1 d1VarD = d(this.f5012a);
        if (d1VarD == null) {
            return;
        }
        try {
            d1VarD.f();
        } catch (RemoteException e2) {
            b.v.c.w1("Unable to call onVideoEnd()", e2);
        }
    }

    @Override // c.d.b.a.a.q.a
    public final void b() {
        d1 d1VarD = d(this.f5012a);
        if (d1VarD == null) {
            return;
        }
        try {
            d1VarD.g();
        } catch (RemoteException e2) {
            b.v.c.w1("Unable to call onVideoEnd()", e2);
        }
    }

    @Override // c.d.b.a.a.q.a
    public final void c() {
        d1 d1VarD = d(this.f5012a);
        if (d1VarD == null) {
            return;
        }
        try {
            d1VarD.c();
        } catch (RemoteException e2) {
            b.v.c.w1("Unable to call onVideoEnd()", e2);
        }
    }
}
