package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class dj extends uc2 implements ej {
    public dj() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        aj ziVar;
        switch (i) {
            case 1:
                ((go0) this).c();
                break;
            case 2:
                ((go0) this).d();
                break;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    ziVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    ziVar = iInterfaceQueryLocalInterface instanceof aj ? (aj) iInterfaceQueryLocalInterface : new zi(strongBinder);
                }
                ((go0) this).G2(ziVar);
                break;
            case 4:
                int i3 = parcel.readInt();
                ho0 ho0Var = ((go0) this).f4826b;
                ho0Var.f5046b.d(ho0Var.f5045a, i3);
                break;
            case 5:
                xr2 xr2Var = (xr2) vc2.a(parcel, xr2.CREATOR);
                ho0 ho0Var2 = ((go0) this).f4826b;
                ho0Var2.f5046b.d(ho0Var2.f5045a, xr2Var.f8422b);
                break;
            case 6:
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
