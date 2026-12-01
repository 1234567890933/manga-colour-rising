package c.d.b.a.f.b;

import android.os.RemoteException;
import c.d.b.a.e.d.hc;

/* JADX INFO: loaded from: classes.dex */
public final class e8 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f9383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f9384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hc f9385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s7 f9386e;

    public e8(s7 s7Var, p pVar, String str, hc hcVar) {
        this.f9386e = s7Var;
        this.f9383b = pVar;
        this.f9384c = str;
        this.f9385d = hcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrB0 = null;
        try {
            try {
                s7 s7Var = this.f9386e;
                k3 k3Var = s7Var.f9721d;
                if (k3Var == null) {
                    s7Var.l().f.a("Discarding data. Failed to send event to service to bundle");
                } else {
                    bArrB0 = k3Var.B0(this.f9383b, this.f9384c);
                    this.f9386e.F();
                }
            } catch (RemoteException e2) {
                this.f9386e.l().f.b("Failed to send event to the service to bundle", e2);
            }
        } finally {
            this.f9386e.f().P(this.f9385d, bArrB0);
        }
    }
}
