package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class u1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1 f7603b;

    public u1(v1 v1Var) {
        this.f7603b = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f7603b.f7831b;
        if (gVar != null) {
            try {
                gVar.L(1);
            } catch (RemoteException e2) {
                b.v.c.w1("Could not notify onAdFailedToLoad event.", e2);
            }
        }
    }
}
