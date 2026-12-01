package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class jc extends a implements hc {
    public jc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // c.d.b.a.e.d.hc
    public final void I(Bundle bundle) {
        Parcel parcelX = X();
        v.c(parcelX, bundle);
        J1(1, parcelX);
    }
}
