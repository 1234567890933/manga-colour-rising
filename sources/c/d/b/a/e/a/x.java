package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class x extends tc2 implements y {
    public x(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAppEventListener");
    }

    @Override // c.d.b.a.e.a.y
    public final void K(String str, String str2) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        J1(1, parcelX);
    }
}
