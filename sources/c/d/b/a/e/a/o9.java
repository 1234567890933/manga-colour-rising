package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class o9 extends tc2 implements p9 {
    public o9(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    @Override // c.d.b.a.e.a.p9
    public final void E(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        J1(3, parcelX);
    }
}
