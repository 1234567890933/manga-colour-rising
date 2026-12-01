package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class mf1 extends ln1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f6038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ of1 f6039b;

    public mf1(of1 of1Var, r0 r0Var) {
        this.f6039b = of1Var;
        this.f6038a = r0Var;
    }

    @Override // c.d.b.a.e.a.ln1
    public final void n() {
        if (this.f6039b.g != null) {
            try {
                this.f6038a.c();
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
    }
}
