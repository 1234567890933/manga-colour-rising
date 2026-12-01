package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class ui extends uc2 implements vi {
    public ui() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    public static vi D3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
        return iInterfaceQueryLocalInterface instanceof vi ? (vi) iInterfaceQueryLocalInterface : new ti(iBinder);
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (i) {
            case 1:
                V(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 2:
                f0(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 3:
                M(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 4:
                Z(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 5:
                D(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 6:
                M1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 7:
                j1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), (wi) vc2.a(parcel, wi.CREATOR));
                break;
            case 8:
                o3(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 9:
                K2(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()), parcel.readInt());
                break;
            case 10:
                H(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 11:
                e1(c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder()));
                break;
            case 12:
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
