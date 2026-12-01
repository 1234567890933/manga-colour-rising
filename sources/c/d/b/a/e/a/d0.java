package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends tc2 implements f0 {
    public d0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
    }

    @Override // c.d.b.a.e.a.f0
    public final void b() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.f0
    public final void c() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.f0
    public final void e() {
        J1(3, X());
    }

    @Override // c.d.b.a.e.a.f0
    public final void t0(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(1, parcelX);
    }
}
