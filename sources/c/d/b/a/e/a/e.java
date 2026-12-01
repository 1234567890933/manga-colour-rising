package c.d.b.a.e.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class e extends tc2 implements g {
    public e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener");
    }

    @Override // c.d.b.a.e.a.g
    public final void L(int i) {
        Parcel parcelX = X();
        parcelX.writeInt(i);
        J1(2, parcelX);
    }

    @Override // c.d.b.a.e.a.g
    public final void a() {
        J1(1, X());
    }

    @Override // c.d.b.a.e.a.g
    public final void a0(xr2 xr2Var) {
        Parcel parcelX = X();
        vc2.b(parcelX, xr2Var);
        J1(8, parcelX);
    }

    @Override // c.d.b.a.e.a.g
    public final void c() {
        J1(3, X());
    }

    @Override // c.d.b.a.e.a.g
    public final void d() {
        J1(4, X());
    }

    @Override // c.d.b.a.e.a.g
    public final void f() {
        J1(6, X());
    }

    @Override // c.d.b.a.e.a.g
    public final void g() {
        J1(5, X());
    }

    @Override // c.d.b.a.e.a.g
    public final void i() {
        J1(7, X());
    }
}
