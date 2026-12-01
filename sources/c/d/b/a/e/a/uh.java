package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class uh extends tc2 implements wh {
    public uh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // c.d.b.a.e.a.wh
    public final void q1(ParcelFileDescriptor parcelFileDescriptor) {
        Parcel parcelX = X();
        vc2.b(parcelX, parcelFileDescriptor);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.a.wh
    public final void q3(c.d.b.a.a.v.b.r rVar) {
        Parcel parcelX = X();
        vc2.b(parcelX, rVar);
        J1(2, parcelX);
    }
}
