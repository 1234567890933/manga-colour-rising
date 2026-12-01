package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends tc2 implements l0 {
    public k0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMuteThisAdReason");
    }

    @Override // c.d.b.a.e.a.l0
    public final String c() {
        Parcel parcelH0 = h0(1, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.l0
    public final String d() {
        Parcel parcelH0 = h0(2, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }
}
