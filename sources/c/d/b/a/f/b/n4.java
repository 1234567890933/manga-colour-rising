package c.d.b.a.f.b;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class n4 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o4 f9617b;

    public n4(o4 o4Var, String str) {
        this.f9617b = o4Var;
        this.f9616a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f9617b.f9638a.l().i.a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            int i = c.d.b.a.e.d.e3.f8930b;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            c.d.b.a.e.d.e2 d3Var = iInterfaceQueryLocalInterface instanceof c.d.b.a.e.d.e2 ? (c.d.b.a.e.d.e2) iInterfaceQueryLocalInterface : new c.d.b.a.e.d.d3(iBinder);
            if (d3Var == null) {
                this.f9617b.f9638a.l().i.a("Install Referrer Service implementation was not found");
            } else {
                this.f9617b.f9638a.l().n.a("Install Referrer Service connected");
                this.f9617b.f9638a.n().v(new q4(this, d3Var, this));
            }
        } catch (Exception e2) {
            this.f9617b.f9638a.l().i.b("Exception occurred while calling Install Referrer API", e2);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f9617b.f9638a.l().n.a("Install Referrer Service disconnected");
    }
}
