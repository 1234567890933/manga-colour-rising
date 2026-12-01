package c.d.b.a.e.a;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class be implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c.d.a.a f3688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ de f3689c;

    public be(de deVar, c.d.a.a aVar) {
        this.f3689c = deVar;
        this.f3688b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f3689c.f4084a.e0(b.v.c.g0(this.f3688b));
        } catch (RemoteException e2) {
            b.v.c.z1("#007 Could not call remote method.", e2);
        }
    }
}
