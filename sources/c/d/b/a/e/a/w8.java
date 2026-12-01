package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class w8 extends tc2 implements x8 {
    public w8(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
    }

    @Override // c.d.b.a.e.a.x8
    public final void t(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        J1(1, parcelX);
    }
}
