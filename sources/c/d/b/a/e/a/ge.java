package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class ge extends uc2 implements he {
    public ge() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        gd fdVar;
        if (i == 1) {
            c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
            rw0 rw0Var = (rw0) this;
            rw0Var.f7170c.f7369c = (View) c.d.b.a.c.b.J1(aVarH0);
            ((ex0) rw0Var.f7169b.f5731c).h();
        } else if (i == 2) {
            ((ex0) ((rw0) this).f7169b.f5731c).u3(0, parcel.readString());
        } else if (i == 3) {
            ((rw0) this).s((xr2) vc2.a(parcel, xr2.CREATOR));
        } else {
            if (i != 4) {
                return false;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                fdVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
                fdVar = iInterfaceQueryLocalInterface instanceof gd ? (gd) iInterfaceQueryLocalInterface : new fd(strongBinder);
            }
            rw0 rw0Var2 = (rw0) this;
            rw0Var2.f7170c.f7370d = fdVar;
            ((ex0) rw0Var2.f7169b.f5731c).h();
        }
        parcel2.writeNoException();
        return true;
    }
}
