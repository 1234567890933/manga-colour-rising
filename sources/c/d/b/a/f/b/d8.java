package c.d.b.a.f.b;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class d8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s7 f9362c;

    public d8(s7 s7Var, ba baVar) {
        this.f9362c = s7Var;
        this.f9361b = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7Var = this.f9362c;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            k3Var.n1(this.f9361b);
            this.f9362c.F();
        } catch (RemoteException e2) {
            this.f9362c.l().f.b("Failed to send measurementEnabled to the service", e2);
        }
    }
}
