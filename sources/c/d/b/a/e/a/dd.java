package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public abstract class dd extends uc2 implements ed {
    public dd() {
        super("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    public static ed D3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
        return iInterfaceQueryLocalInterface instanceof ed ? (ed) iInterfaceQueryLocalInterface : new cd(iBinder);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        aj ziVar;
        switch (i) {
            case 1:
                c();
                parcel2.writeNoException();
                return true;
            case 2:
                d();
                parcel2.writeNoException();
                return true;
            case 3:
                e0(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 4:
                f();
                parcel2.writeNoException();
                return true;
            case 5:
                i();
                parcel2.writeNoException();
                return true;
            case 6:
                h();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationResponseMetadata");
                    if (iInterfaceQueryLocalInterface instanceof hd) {
                    }
                }
                parcel2.writeNoException();
                return true;
            case 8:
                j();
                parcel2.writeNoException();
                return true;
            case 9:
                D2(parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 10:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
                    if (iInterfaceQueryLocalInterface2 instanceof z5) {
                    }
                }
                parcel.readString();
                parcel2.writeNoException();
                return true;
            case 11:
                p();
                parcel2.writeNoException();
                return true;
            case 12:
                parcel.readString();
                parcel2.writeNoException();
                return true;
            case 13:
                u();
                parcel2.writeNoException();
                return true;
            case 14:
                H2((wi) vc2.a(parcel, wi.CREATOR));
                parcel2.writeNoException();
                return true;
            case 15:
                l();
                parcel2.writeNoException();
                return true;
            case 16:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 == null) {
                    ziVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    ziVar = iInterfaceQueryLocalInterface3 instanceof aj ? (aj) iInterfaceQueryLocalInterface3 : new zi(strongBinder3);
                }
                Z0(ziVar);
                parcel2.writeNoException();
                return true;
            case 17:
                i2(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 18:
                o();
                parcel2.writeNoException();
                return true;
            case 19:
                parcel2.writeNoException();
                return true;
            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                q();
                parcel2.writeNoException();
                return true;
            case 21:
                q2(parcel.readString());
                parcel2.writeNoException();
                return true;
            case 22:
                u3(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 23:
                K0((xr2) vc2.a(parcel, xr2.CREATOR));
                parcel2.writeNoException();
                return true;
            case 24:
                t3((xr2) vc2.a(parcel, xr2.CREATOR));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
