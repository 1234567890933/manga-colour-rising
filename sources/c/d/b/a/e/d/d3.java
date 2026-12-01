package c.d.b.a.e.d;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends a implements e2 {
    public d3(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // c.d.b.a.e.d.e2
    public final Bundle I(Bundle bundle) {
        Parcel parcelX = X();
        v.c(parcelX, bundle);
        Parcel parcelH0 = h0(1, parcelX);
        Bundle bundle2 = (Bundle) v.a(parcelH0, Bundle.CREATOR);
        parcelH0.recycle();
        return bundle2;
    }
}
