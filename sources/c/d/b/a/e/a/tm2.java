package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class tm2 extends uc2 implements vm2 {
    public tm2() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        IInterface iInterfaceC;
        ym2 ym2Var = null;
        an2 zm2Var = null;
        switch (i) {
            case 2:
                iInterfaceC = c();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceC);
                return true;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdPresentationCallback");
                    ym2Var = iInterfaceQueryLocalInterface instanceof ym2 ? (ym2) iInterfaceQueryLocalInterface : new ym2(strongBinder);
                }
                L2(ym2Var);
                parcel2.writeNoException();
                return true;
            case 4:
                c.d.b.a.c.a aVarH0 = c.d.b.a.c.a.AbstractBinderC0082a.h0(parcel.readStrongBinder());
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
                    zm2Var = iInterfaceQueryLocalInterface2 instanceof an2 ? (an2) iInterfaceQueryLocalInterface2 : new zm2(strongBinder2);
                }
                x1(aVarH0, zm2Var);
                parcel2.writeNoException();
                return true;
            case 5:
                iInterfaceC = g();
                parcel2.writeNoException();
                vc2.d(parcel2, iInterfaceC);
                return true;
            case 6:
                ClassLoader classLoader = vc2.f7895a;
                F0(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case 7:
                S0(u0.D3(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
