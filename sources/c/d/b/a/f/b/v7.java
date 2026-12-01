package c.d.b.a.f.b;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class v7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s7 f9781c;

    public v7(s7 s7Var, ba baVar) {
        this.f9781c = s7Var;
        this.f9780b = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7Var = this.f9781c;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            k3Var.d3(this.f9780b);
        } catch (RemoteException e2) {
            this.f9781c.l().f.b("Failed to reset data on the service: remote exception", e2);
        }
        this.f9781c.F();
    }
}
