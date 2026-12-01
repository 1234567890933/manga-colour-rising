package c.d.b.a.f.b;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class c8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f9341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ba f9342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s7 f9343d;

    public c8(s7 s7Var, Bundle bundle, ba baVar) {
        this.f9343d = s7Var;
        this.f9341b = bundle;
        this.f9342c = baVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s7 s7Var = this.f9343d;
        k3 k3Var = s7Var.f9721d;
        if (k3Var == null) {
            s7Var.l().f.a("Failed to send default event parameters to service");
            return;
        }
        try {
            k3Var.s2(this.f9341b, this.f9342c);
        } catch (RemoteException e2) {
            this.f9343d.l().f.b("Failed to send default event parameters to service", e2);
        }
    }
}
