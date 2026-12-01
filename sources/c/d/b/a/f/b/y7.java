package c.d.b.a.f.b;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class y7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k7 f9848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s7 f9849c;

    public y7(s7 s7Var, k7 k7Var) {
        this.f9849c = s7Var;
        this.f9848b = k7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7Var = this.f9849c;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Failed to send current screen to service");
            return;
        }
        try {
            k7 k7Var = this.f9848b;
            if (k7Var == null) {
                k3Var.W2(0L, null, null, s7Var.f9757a.f9794a.getPackageName());
            } else {
                k3Var.W2(k7Var.f9535c, k7Var.f9533a, k7Var.f9534b, s7Var.f9757a.f9794a.getPackageName());
            }
            this.f9849c.F();
        } catch (RemoteException e2) {
            this.f9849c.l().f.b("Failed to send current screen to the service", e2);
        }
    }
}
