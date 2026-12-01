package c.d.b.a.e.a;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class mg extends tc2 implements og {
    public mg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // c.d.b.a.e.a.og
    public final void H(c.d.b.a.c.a aVar) {
        Parcel parcelX = X();
        vc2.d(parcelX, aVar);
        J1(13, parcelX);
    }

    @Override // c.d.b.a.e.a.og
    public final void S1(Bundle bundle) {
        Parcel parcelX = X();
        vc2.b(parcelX, bundle);
        Parcel parcelH0 = h0(6, parcelX);
        if (parcelH0.readInt() != 0) {
            bundle.readFromParcel(parcelH0);
        }
        parcelH0.recycle();
    }

    @Override // c.d.b.a.e.a.og
    public final void Z1(int i, int i2, Intent intent) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        parcelX.writeInt(i2);
        vc2.b(parcelX, intent);
        J1(12, parcelX);
    }

    @Override // c.d.b.a.e.a.og
    public final void a3(Bundle bundle) {
        Parcel parcelX = X();
        vc2.b(parcelX, bundle);
        J1(1, parcelX);
    }

    @Override // c.d.b.a.e.a.og
    public final void c() {
        J1(10, X());
    }

    @Override // c.d.b.a.e.a.og
    public final void d() {
        J1(14, X());
    }

    @Override // c.d.b.a.e.a.og
    public final boolean g() {
        Parcel parcelH0 = h0(11, X());
        ClassLoader classLoader = vc2.f7895a;
        boolean z = parcelH0.readInt() != 0;
        parcelH0.recycle();
        return z;
    }

    @Override // c.d.b.a.e.a.og
    public final void h() {
        J1(3, X());
    }

    @Override // c.d.b.a.e.a.og
    public final void i() {
        J1(2, X());
    }

    @Override // c.d.b.a.e.a.og
    public final void j() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.og
    public final void k() {
        J1(5, X());
    }

    @Override // c.d.b.a.e.a.og
    public final void l() {
        J1(8, X());
    }

    @Override // c.d.b.a.e.a.og
    public final void n() {
        J1(7, X());
    }

    @Override // c.d.b.a.e.a.og
    public final void r() {
        J1(9, X());
    }
}
