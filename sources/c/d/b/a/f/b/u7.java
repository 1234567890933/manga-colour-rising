package c.d.b.a.f.b;

import android.os.Bundle;
import android.os.RemoteException;
import c.d.b.a.e.d.hc;

/* JADX INFO: loaded from: classes.dex */
public final class u7 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f9762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ba f9763e;
    public final /* synthetic */ hc f;
    public final /* synthetic */ s7 g;

    public u7(s7 s7Var, String str, String str2, boolean z, ba baVar, hc hcVar) {
        this.g = s7Var;
        this.f9760b = str;
        this.f9761c = str2;
        this.f9762d = z;
        this.f9763e = baVar;
        this.f = hcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = new Bundle();
        try {
            try {
                s7 s7Var = this.g;
                k3 k3Var = s7Var.f9721d;
                if (k3Var == null) {
                    s7Var.l().f.c("Failed to get user properties; not connected to service", this.f9760b, this.f9761c);
                } else {
                    bundle = w9.A(k3Var.n0(this.f9760b, this.f9761c, this.f9762d, this.f9763e));
                    this.g.F();
                }
            } catch (RemoteException e2) {
                this.g.l().f.c("Failed to get user properties; remote exception", this.f9760b, e2);
            }
        } finally {
            this.g.f().L(this.f, bundle);
        }
    }
}
