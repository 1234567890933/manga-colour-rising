package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class cg extends tc2 implements eg {
    public cg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
    }

    @Override // c.d.b.a.e.a.eg
    public final bg d0(c.d.b.a.c.a aVar, xc xcVar, int i) {
        bg zfVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(1, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            zfVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            zfVar = iInterfaceQueryLocalInterface instanceof bg ? (bg) iInterfaceQueryLocalInterface : new zf(strongBinder);
        }
        parcelH0.recycle();
        return zfVar;
    }
}
