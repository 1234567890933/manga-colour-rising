package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class v6 extends tc2 implements w6 {
    public v6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
    }

    @Override // c.d.b.a.e.a.w6
    public final void d() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.w6
    public final void t2(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        J1(1, parcelX);
    }
}
