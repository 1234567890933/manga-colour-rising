package c.d.b.a.f.b;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class m8 implements ServiceConnection, c.d.b.a.b.i.b.a, c.d.b.a.b.i.b.InterfaceC0081b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f9599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile t3 f9600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s7 f9601c;

    public m8(s7 s7Var) {
        this.f9601c = s7Var;
    }

    @Override // c.d.b.a.b.i.b.a
    public final void a(int i) {
        b.v.c.e("MeasurementServiceConnection.onConnectionSuspended");
        this.f9601c.l().m.a("Service connection suspended");
        this.f9601c.n().v(new q8(this));
    }

    @Override // c.d.b.a.b.i.b.InterfaceC0081b
    public final void b(c.d.b.a.b.b bVar) {
        b.v.c.e("MeasurementServiceConnection.onConnectionFailed");
        w4 w4Var = this.f9601c.f9757a;
        s3 s3Var = w4Var.i;
        s3 s3Var2 = (s3Var == null || !s3Var.i()) ? null : w4Var.i;
        if (s3Var2 != null) {
            s3Var2.i.b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.f9599a = false;
            this.f9600b = null;
        }
        this.f9601c.n().v(new p8(this));
    }

    @Override // c.d.b.a.b.i.b.a
    public final void c(Bundle bundle) {
        b.v.c.e("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                this.f9601c.n().v(new n8(this, this.f9600b.f()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f9600b = null;
                this.f9599a = false;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        b.v.c.e("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f9599a = false;
                this.f9601c.l().f.a("Service connected with null binder");
                return;
            }
            k3 m3Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    m3Var = iInterfaceQueryLocalInterface instanceof k3 ? (k3) iInterfaceQueryLocalInterface : new m3(iBinder);
                    this.f9601c.l().n.a("Bound to IMeasurementService interface");
                } else {
                    this.f9601c.l().f.b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f9601c.l().f.a("Service connect failed to get IMeasurementService");
            }
            if (m3Var == null) {
                this.f9599a = false;
                try {
                    c.d.b.a.b.j.a aVarB = c.d.b.a.b.j.a.b();
                    s7 s7Var = this.f9601c;
                    aVarB.c(s7Var.f9757a.f9794a, s7Var.f9720c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f9601c.n().v(new l8(this, m3Var));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        b.v.c.e("MeasurementServiceConnection.onServiceDisconnected");
        this.f9601c.l().m.a("Service disconnected");
        this.f9601c.n().v(new o8(this, componentName));
    }
}
