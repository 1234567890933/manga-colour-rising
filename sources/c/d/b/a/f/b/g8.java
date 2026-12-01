package c.d.b.a.f.b;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class g8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s7 f9434c;

    public g8(s7 s7Var, ba baVar) {
        this.f9434c = s7Var;
        this.f9433b = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7Var = this.f9434c;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Failed to send consent settings to service");
            return;
        }
        try {
            k3Var.C0(this.f9433b);
            this.f9434c.F();
        } catch (RemoteException e2) {
            this.f9434c.l().f.b("Failed to send consent settings to the service", e2);
        }
    }
}
