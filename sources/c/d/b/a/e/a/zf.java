package c.d.b.a.e.a;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class zf extends tc2 implements bg {
    public zf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    @Override // c.d.b.a.e.a.bg
    public final void g() {
        J1(3, X());
    }

    @Override // c.d.b.a.e.a.bg
    public final void l0(Intent intent) {
        Parcel parcelX = X();
        vc2.b(parcelX, intent);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.a.bg
    public final void p0(c.d.b.a.c.a aVar, String str, String str2) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        J1(2, parcelX);
    }
}
