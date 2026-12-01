package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class q extends tc2 implements IInterface {
    public q(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilderCreator");
    }

    public final IBinder P1(c.d.b.a.c.a aVar, String str, xc xcVar, int i) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeString(str);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(1, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        parcelH0.recycle();
        return strongBinder;
    }
}
