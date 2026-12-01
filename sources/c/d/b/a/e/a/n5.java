package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class n5 extends tc2 implements p5 {
    public n5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // c.d.b.a.e.a.p5
    public final void A3(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(7, parcelX);
    }

    @Override // c.d.b.a.e.a.p5
    public final void M(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(6, parcelX);
    }

    @Override // c.d.b.a.e.a.p5
    public final void Q2(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(9, parcelX);
    }

    @Override // c.d.b.a.e.a.p5
    public final void c2(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(3, parcelX);
    }

    @Override // c.d.b.a.e.a.p5
    public final void f0(c.d.b.a.c.a aVar, int i) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        parcelX.writeInt(i);
        J1(5, parcelX);
    }

    @Override // c.d.b.a.e.a.p5
    public final void l3(j5 j5Var) {
        Parcel parcelX = X();
        vc2.d(parcelX, j5Var);
        J1(8, parcelX);
    }

    @Override // c.d.b.a.e.a.p5
    public final c.d.b.a.c.a w(String str) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        return c.a.a.a.a.n(h0(2, parcelX));
    }

    @Override // c.d.b.a.e.a.p5
    public final void w2(String str, c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        parcelX.writeString(str);
        vc2.d(parcelX, aVar);
        J1(1, parcelX);
    }
}
