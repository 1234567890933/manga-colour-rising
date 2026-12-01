package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class s6 extends tc2 implements u6 {
    public s6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener");
    }

    @Override // c.d.b.a.e.a.u6
    public final boolean q0(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        Parcel parcelH0 = h0(2, parcelX);
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }
}
