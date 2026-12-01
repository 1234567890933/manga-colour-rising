package c.d.b.a.a.v.b;

import android.os.IBinder;
import android.os.Parcel;
import c.d.b.a.e.a.tc2;
import c.d.b.a.e.a.vc2;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends tc2 implements g0 {
    public e0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // c.d.b.a.a.v.b.g0
    public final boolean zze(c.d.b.a.c.a aVar, String str, String str2) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeString(str);
        parcelX.writeString(str2);
        Parcel parcelH0 = h0(1, parcelX);
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.a.v.b.g0
    public final void zzf(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(2, parcelX);
    }
}
