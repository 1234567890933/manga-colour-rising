package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class gl1 extends tc2 implements il1 {
    public gl1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.omid.IOmid");
    }

    @Override // c.d.b.a.e.a.il1
    public final void D(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(7, parcelX);
    }

    @Override // c.d.b.a.e.a.il1
    public final c.d.b.a.c.a T2(String str, c.d.b.a.c.a aVar, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        vc2.d(parcelX, aVar);
        parcelX.writeString("");
        parcelX.writeString("javascript");
        parcelX.writeString(str4);
        parcelX.writeString("Google");
        parcelX.writeString(str6);
        parcelX.writeString(str7);
        parcelX.writeString(str8);
        return c.a.a.a.a.n(h0(11, parcelX));
    }

    @Override // c.d.b.a.e.a.il1
    public final boolean V(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        Parcel parcelH0 = h0(2, parcelX);
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.il1
    public final void e2(c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, aVar2);
        J1(5, parcelX);
    }

    @Override // c.d.b.a.e.a.il1
    public final String f() {
        Parcel parcelH0 = h0(6, X());
        String string = parcelH0.readString();
        parcelH0.recycle();
        return string;
    }

    @Override // c.d.b.a.e.a.il1
    public final void i3(c.d.b.a.c.a aVar, c.d.b.a.c.a aVar2) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        vc2.d(parcelX, aVar2);
        J1(8, parcelX);
    }

    @Override // c.d.b.a.e.a.il1
    public final c.d.b.a.c.a s0(String str, c.d.b.a.c.a aVar, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        vc2.d(parcelX, aVar);
        parcelX.writeString("");
        parcelX.writeString("javascript");
        parcelX.writeString(str4);
        parcelX.writeString(str5);
        parcelX.writeString(str6);
        parcelX.writeString(str7);
        parcelX.writeString(str8);
        return c.a.a.a.a.n(h0(10, parcelX));
    }

    @Override // c.d.b.a.e.a.il1
    public final c.d.b.a.c.a y1(String str, c.d.b.a.c.a aVar, String str2, String str3, String str4, String str5) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        vc2.d(parcelX, aVar);
        parcelX.writeString("");
        parcelX.writeString("javascript");
        parcelX.writeString(str4);
        parcelX.writeString(str5);
        return c.a.a.a.a.n(h0(9, parcelX));
    }

    @Override // c.d.b.a.e.a.il1
    public final void zzf(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(4, parcelX);
    }
}
