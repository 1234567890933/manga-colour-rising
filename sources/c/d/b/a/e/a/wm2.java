package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class wm2 extends tc2 implements xm2 {
    public wm2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    @Override // c.d.b.a.e.a.xm2
    public final void L(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.xm2
    public final void U1(vm2 vm2Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, vm2Var);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.a.xm2
    public final void a0(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(3, parcelX);
    }
}
