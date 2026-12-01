package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class zi extends tc2 implements aj {
    public zi(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    @Override // c.d.b.a.e.a.aj
    public final String c() {
        Parcel parcelH0 = h0(1, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.aj
    public final int d() {
        Parcel parcelH0 = h0(2, X());
        int i = parcelH0.readInt();
        parcelH0.recycle();
        return i;
    }
}
