package c.d.b.a.e.a;

import android.os.RemoteException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes.dex */
public final class q21 implements tr2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    public d f6799b;

    @Override // c.d.b.a.e.a.tr2
    public final synchronized void z() {
        d dVar = this.f6799b;
        if (dVar != null) {
            try {
                dVar.a();
            } catch (RemoteException e2) {
                b.v.c.w1("Remote Exception at onAdClicked.", e2);
            }
        }
    }
}
