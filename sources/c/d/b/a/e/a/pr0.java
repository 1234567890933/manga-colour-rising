package c.d.b.a.e.a;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class pr0 extends jr0 {
    public String g;
    public int h = 1;

    public pr0(Context context) {
        this.f = new lh(context, c.d.b.a.a.v.u.B.q.a(), this, this);
    }

    @Override // c.d.b.a.e.a.jr0, c.d.b.a.b.i.b.InterfaceC0081b
    public final void b(c.d.b.a.b.b bVar) {
        b.v.c.h1("Cannot connect to remote service, fallback to local instance.");
        this.f5471a.b(new xr0(1));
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
                        int i = this.h;
                        if (i == 2) {
                            this.f.p().k1(this.f5475e, new ir0(this));
                        } else if (i == 3) {
                            this.f.p().A2(this.g, new ir0(this));
                        } else {
                            this.f5471a.b(new xr0(1));
                        }
                    } catch (RemoteException | IllegalArgumentException unused) {
                        dnVar = this.f5471a;
                        xr0Var = new xr0(1);
                        dnVar.b(xr0Var);
                    } catch (Throwable th) {
                        am amVar = c.d.b.a.a.v.u.B.g;
                        ih.c(amVar.f3527e, amVar.f).a(th, "RemoteUrlAndCacheKeyClientTask.onConnected");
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
