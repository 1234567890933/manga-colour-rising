package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class q5 extends tc2 implements IInterface {
    public q5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
    }

    public final IBinder P1(c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2, c.d.b.a.c.a aVar3, int i) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, aVar2);
        vc2.d(parcelX, aVar3);
        parcelX.writeInt(210402000);
        Parcel parcelH0 = h0(1, parcelX);
        IBinder strongBinder = parcelH0.readStrongBinder();
        parcelH0.recycle();
        return strongBinder;
    }
}
