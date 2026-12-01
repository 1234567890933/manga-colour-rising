package c.d.b.a.e.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class el extends tc2 implements gl {
    public el(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // c.d.b.a.e.a.gl
    public final void K(String str, String str2) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.a.gl
    public final void S(String str, String str2, Bundle bundle) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        parcelX.writeString(str2);
        vc2.b(parcelX, bundle);
        J1(3, parcelX);
    }

    @Override // c.d.b.a.e.a.gl
    public final void w(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        J1(2, parcelX);
    }
}
