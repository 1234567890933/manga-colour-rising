package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class me extends uc2 implements ne {
    public me() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        md kdVar;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                kdVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
                kdVar = iInterfaceQueryLocalInterface instanceof md ? (md) iInterfaceQueryLocalInterface : new kd(strongBinder);
            }
            gy0 gy0Var = (gy0) this;
            gy0Var.f4884c.f5098c = kdVar;
            ((ex0) gy0Var.f4883b.f5731c).h();
        } else if (i == 2) {
            ((ex0) ((gy0) this).f4883b.f5731c).u3(0, parcel.readString());
        } else {
            if (i != 3) {
                return false;
            }
            ((ex0) ((gy0) this).f4883b.f5731c).K0((xr2) vc2.a(parcel, xr2.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
