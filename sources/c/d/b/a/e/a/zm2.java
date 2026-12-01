package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class zm2 extends tc2 implements an2 {
    public zm2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
    }

    @Override // c.d.b.a.e.a.an2
    public final void W(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(3, parcelX);
    }

    @Override // c.d.b.a.e.a.an2
    public final void b() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.an2
    public final void d() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.an2
    public final void e() {
        J1(2, X());
    }
}
