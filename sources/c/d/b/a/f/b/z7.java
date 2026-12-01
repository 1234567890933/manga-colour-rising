package c.d.b.a.f.b;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class z7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s7 f9867c;

    public z7(s7 s7Var, ba baVar) {
        this.f9867c = s7Var;
        this.f9866b = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        s7 s7Var = this.f9867c;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            k3Var.r0(this.f9866b);
            this.f9867c.r().z();
            this.f9867c.w(k3Var, null, this.f9866b);
            this.f9867c.F();
        } catch (RemoteException e2) {
            this.f9867c.l().f.b("Failed to send app launch to the service", e2);
        }
    }
}
