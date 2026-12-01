package c.d.b.a.f.b;

import android.os.RemoteException;
import c.d.b.a.e.d.hc;

/* JADX INFO: loaded from: classes.dex */
public final class w7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ba f9805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ hc f9806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s7 f9807d;

    public w7(s7 s7Var, ba baVar, hc hcVar) {
        this.f9807d = s7Var;
        this.f9805b = baVar;
        this.f9806c = hcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strK2 = null;
        try {
            try {
                if (c.d.b.a.e.d.v8.a() && this.f9807d.f9757a.g.j(r.H0) && !this.f9807d.g().y().k()) {
                    this.f9807d.l().k.a("Analytics storage consent denied; will not get app instance id");
                    this.f9807d.i().g.set(null);
                    this.f9807d.g().l.b(null);
                } else {
                    s7 s7Var = this.f9807d;
                    k3 k3Var = s7Var.f9721d;
                    if (k3Var == null) {
                        s7Var.l().f.a("Failed to get app instance id");
                    } else {
                        strK2 = k3Var.k2(this.f9805b);
                        if (strK2 != null) {
                            this.f9807d.i().g.set(strK2);
                            this.f9807d.g().l.b(strK2);
                        }
                        this.f9807d.F();
                    }
                }
            } catch (RemoteException e2) {
                this.f9807d.l().f.b("Failed to get app instance id", e2);
            }
        } finally {
            this.f9807d.f().M(this.f9806c, null);
        }
    }
}
