package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class u extends tc2 implements IInterface {
    public u(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator");
    }

    public final IBinder P1(c.d.b.a.c.a aVar, hs2 hs2Var, String str, xc xcVar, int i, int i2) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.b(parcelX, hs2Var);
        parcelX.writeString(str);
        vc2.d(parcelX, xcVar);
        parcelX.writeInt(210402000);
        parcelX.writeInt(i2);
        Parcel parcelH0 = h0(2, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        parcelH0.recycle();
        return strongBinder;
    }
}
