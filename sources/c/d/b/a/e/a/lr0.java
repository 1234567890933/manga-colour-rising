package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class lr0 extends jr0 {
    public lr0(Context context) {
        this.f = new lh(context, c.d.b.a.a.v.u.B.q.a(), this, this);
    }

    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        dn<InputStream> dnVar;
        xr0 xr0Var;
        synchronized (this.f5472b) {
            try {
                if (!this.f5474d) {
                    this.f5474d = true;
                    try {
                        try {
                            this.f.p().x0(this.f5475e, new ir0(this));
                        } catch (Throwable th) {
                            am amVar = c.d.b.a.a.v.u.B.g;
                            ih.c(amVar.f3527e, amVar.f).a(th, "RemoteSignalsClientTask.onConnected");
                            dnVar = this.f5471a;
                            xr0Var = new xr0(1);
                            dnVar.b(xr0Var);
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        dnVar = this.f5471a;
                        xr0Var = new xr0(1);
                        dnVar.b(xr0Var);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
