package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class ml extends tc2 implements ol {
    public ml(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
    }

    @Override // c.d.b.a.e.a.ol
    public final ll d0(c.d.b.a.c.a aVar, xc xcVar, int i) {
        ll hlVar;
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(2, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        if (strongBinder == null) {
            hlVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            hlVar = iInterfaceQueryLocalInterface instanceof ll ? (ll) iInterfaceQueryLocalInterface : new hl(strongBinder);
        }
        parcelH0.recycle();
        return hlVar;
    }
}
