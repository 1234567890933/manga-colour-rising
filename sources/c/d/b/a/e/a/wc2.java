package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class wc2 extends tc2 implements yc2 {
    public wc2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // c.d.b.a.e.a.yc2
    public final void B1(c.d.b.a.c.a aVar, String str) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeString("GMA_SDK");
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.yc2
    public final void F1(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(7, parcelX);
    }

    @Override // c.d.b.a.e.a.yc2
    public final void M0(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(6, parcelX);
    }

    @Override // c.d.b.a.e.a.yc2
    public final void d() {
        J1(3, X());
    }

    @Override // c.d.b.a.e.a.yc2
    public final void o1(byte[] bArr) {
        Parcel parcelX = X();
        parcelX.writeByteArray(bArr);
        J1(5, parcelX);
    }

    @Override // c.d.b.a.e.a.yc2
    public final void s1(c.d.b.a.c.a aVar, String str, String str2) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeString(str);
        parcelX.writeString(null);
        J1(8, parcelX);
    }

    @Override // c.d.b.a.e.a.yc2
    public final void z0(int[] iArr) {
        Parcel parcelX = X();
        parcelX.writeIntArray(null);
        J1(4, parcelX);
    }
}
