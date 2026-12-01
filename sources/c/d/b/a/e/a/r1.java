package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class r1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1 f6989b;

    public r1(s1 s1Var) {
        this.f6989b = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f6989b.f7193b.f7393b;
        if (gVar != null) {
            try {
                gVar.L(1);
            } catch (RemoteException e2) {
                b.v.c.w1("Could not notify onAdFailedToLoad event.", e2);
            }
        }
    }
}
