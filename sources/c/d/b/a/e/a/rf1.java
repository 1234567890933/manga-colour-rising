package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class rf1 extends ln1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f7087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ sf1 f7088b;

    public rf1(sf1 sf1Var, w wVar) {
        this.f7088b = sf1Var;
        this.f7087a = wVar;
    }

    @Override // c.d.b.a.e.a.ln1
    public final void n() {
        if (this.f7088b.f7268e != null) {
            try {
                this.f7087a.c();
            } catch (RemoteException e2) {
                b.v.c.z1("#007 Could not call remote method.", e2);
            }
        }
    }
}
