package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class n6 extends tc2 implements o6 {
    public n6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
    }

    @Override // c.d.b.a.e.a.o6
    public final void v2(t tVar, c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, tVar);
        vc2.d(parcelX, aVar);
        J1(1, parcelX);
    }
}
