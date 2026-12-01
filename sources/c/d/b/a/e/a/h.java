package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class h extends tc2 implements j {
    public h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // c.d.b.a.e.a.j
    public final void a() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.j
    public final void g3(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(2, parcelX);
    }
}
