package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class wc extends uc2 implements xc {
    public wc() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    public static xc D3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof xc ? (xc) iInterfaceQueryLocalInterface : new vc(iBinder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        IInterface iInterfaceT;
        int i3;
        if (i != 1) {
            if (i == 2) {
                boolean zW = ((uc) this).w(parcel.readString());
                parcel2.writeNoException();
                i3 = zW;
            } else if (i == 3) {
                iInterfaceT = ((uc) this).E(parcel.readString());
            } else {
                if (i != 4) {
                    return false;
                }
                boolean zI0 = ((uc) this).i0(parcel.readString());
                parcel2.writeNoException();
                i3 = zI0;
            }
            ClassLoader classLoader = vc2.f7895a;
            parcel2.writeInt(i3);
            return true;
        }
        iInterfaceT = ((uc) this).t(parcel.readString());
        parcel2.writeNoException();
        vc2.d(parcel2, iInterfaceT);
        return true;
    }
}
