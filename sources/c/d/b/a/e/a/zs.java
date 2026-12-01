package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class zs extends tc2 implements bt {
    public zs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.measurement.IMeasurementManager");
    }

    @Override // c.d.b.a.e.a.bt
    public final void J0(c.d.b.a.c.a aVar, ys ysVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, ysVar);
        J1(2, parcelX);
    }
}
