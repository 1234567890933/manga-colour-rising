package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements b {
    public d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // c.d.b.a.e.d.b
    public final void O0(String str, String str2, Bundle bundle, long j) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        v.c(parcelX, bundle);
        parcelX.writeLong(j);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.d.b
    public final int zza() {
        Parcel parcelH0 = h0(2, X());
        int i = parcelH0.readInt();
        parcelH0.recycle();
        return i;
    }
}
