package c.d.b.a.e.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class rh extends uc2 implements sh {
    public rh() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // c.d.b.a.e.a.uc2
    public final boolean C3(int i, Parcel parcel, Parcel parcel2, int i2) {
        wh uhVar = null;
        if (i != 1) {
            if (i == 2) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                    if (iInterfaceQueryLocalInterface instanceof th) {
                    }
                }
            } else if (i == 4) {
                xh xhVar = (xh) vc2.a(parcel, xh.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    uhVar = iInterfaceQueryLocalInterface2 instanceof wh ? (wh) iInterfaceQueryLocalInterface2 : new uh(strongBinder2);
                }
                ((xs0) this).W0(xhVar, uhVar);
            } else if (i == 5) {
                xh xhVar2 = (xh) vc2.a(parcel, xh.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    uhVar = iInterfaceQueryLocalInterface3 instanceof wh ? (wh) iInterfaceQueryLocalInterface3 : new uh(strongBinder3);
                }
                xs0 xs0Var = (xs0) this;
                xs0Var.J3(xs0Var.G3(xhVar2, Binder.getCallingUid()), uhVar);
            } else if (i == 6) {
                xh xhVar3 = (xh) vc2.a(parcel, xh.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    uhVar = iInterfaceQueryLocalInterface4 instanceof wh ? (wh) iInterfaceQueryLocalInterface4 : new uh(strongBinder4);
                }
                xs0 xs0Var2 = (xs0) this;
                xs0Var2.J3(xs0Var2.E3(xhVar3, Binder.getCallingUid()), uhVar);
            } else {
                if (i != 7) {
                    return false;
                }
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    uhVar = iInterfaceQueryLocalInterface5 instanceof wh ? (wh) iInterfaceQueryLocalInterface5 : new uh(strongBinder5);
                }
                xs0 xs0Var3 = (xs0) this;
                xs0Var3.J3(xs0Var3.F3(string), uhVar);
            }
            parcel2.writeNoException();
        } else {
            parcel2.writeNoException();
            vc2.c(parcel2, null);
        }
        return true;
    }
}
