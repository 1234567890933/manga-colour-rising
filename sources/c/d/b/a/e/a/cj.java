package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class cj extends tc2 implements ej {
    public cj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // c.d.b.a.e.a.ej
    public final void G2(aj ajVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, ajVar);
        J1(3, parcelX);
    }

    @Override // c.d.b.a.e.a.ej
    public final void b0(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(5, parcelX);
    }

    @Override // c.d.b.a.e.a.ej
    public final void c() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.ej
    public final void d() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.ej
    public final void h() {
        J1(6, X());
    }

    @Override // c.d.b.a.e.a.ej
    public final void x3(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(4, parcelX);
    }
}
