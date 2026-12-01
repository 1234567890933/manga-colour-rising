package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class z9 extends tc2 implements aa {
    public z9(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }

    @Override // c.d.b.a.e.a.aa
    public final void G(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.aa
    public final void c() {
        J1(1, X());
    }
}
