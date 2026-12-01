package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class fj extends tc2 implements hj {
    public fj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // c.d.b.a.e.a.hj
    public final void G(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.hj
    public final void c() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.hj
    public final void s(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(3, parcelX);
    }
}
