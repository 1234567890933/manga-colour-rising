package c.d.b.a.e.a;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ts0 implements us1<ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wh f7564a;

    public ts0(wh whVar) {
        this.f7564a = whVar;
    }

    @Override // c.d.b.a.e.a.us1
    public final void a(Throwable th) {
        try {
            wh whVar = this.f7564a;
            xr2 xr2VarM0 = b.v.c.m0(th);
            String message = th.getMessage();
            int i = wp1.f8213a;
            whVar.q3(new c.d.b.a.a.v.b.r(message == null || message.isEmpty() ? xr2VarM0.f8423c : th.getMessage(), xr2VarM0.f8422b));
        } catch (RemoteException e2) {
            b.v.c.O0("Service can't call client", e2);
        }
    }

    @Override // c.d.b.a.e.a.us1
    public final /* bridge */ /* synthetic */ void b(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            this.f7564a.q1(parcelFileDescriptor);
        } catch (RemoteException e2) {
            b.v.c.O0("Service can't call client", e2);
        }
    }
}
