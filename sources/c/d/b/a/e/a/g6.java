package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class g6 extends tc2 implements i6 {
    public g6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    @Override // c.d.b.a.e.a.i6
    public final void v0(z5 z5Var, String str) {
        Parcel parcelX = X();
        vc2.d(parcelX, z5Var);
        parcelX.writeString(str);
        J1(1, parcelX);
    }
}
