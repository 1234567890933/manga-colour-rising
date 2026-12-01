package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ba extends tc2 implements ca {
    public ba(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
    }

    @Override // c.d.b.a.e.a.ca
    public final void G(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.ca
    public final void I1(y9 y9Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, y9Var);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.a.ca
    public final void s(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(3, parcelX);
    }
}
