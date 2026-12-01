package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class x5 extends tc2 implements z5 {
    public x5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // c.d.b.a.e.a.z5
    public final boolean H(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        Parcel parcelH0 = h0(10, parcelX);
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.z5
    public final String f() {
        Parcel parcelH0 = h0(4, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.z5
    public final c.d.b.a.c.a m() {
        return c.a.a.a.a.n(h0(9, X()));
    }
}
